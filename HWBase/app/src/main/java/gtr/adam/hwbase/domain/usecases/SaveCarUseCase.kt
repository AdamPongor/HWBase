package gtr.adam.hwbase.domain.usecases

import android.content.Context
import android.util.Log
import gtr.adam.hwbase.data.datasource.HWRepository
import gtr.adam.hwbase.domain.dataconverters.asHWEntity
import gtr.adam.hwbase.domain.dataconverters.asHWModelUI
import gtr.adam.hwbase.ui.model.HWModelUI
import gtr.adam.hwbase.ui.util.getImgDir
import gtr.adam.hwbase.ui.util.tempImgDir
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.File

class SaveCarUseCase (
    private val context: Context,
    private val repository: HWRepository
){
    suspend operator fun invoke(car: HWModelUI, owned: Boolean) {
        val id = if (car.id == null){
             repository.saveCar(car.asHWEntity(owned))
        } else {
            repository.updateCar(car.asHWEntity(owned))
            car.id
        }

        Log.d("xd", car.path.toString() + "  " + tempImgDir + "  " + id)
        val tempPath = File(context.filesDir, tempImgDir).absolutePath
        when (car.path) {
            tempPath -> {
                Log.d("xd", "xddd")
                val newImgFile = File(context.filesDir, getImgDir(id))
                File(car.path).renameTo(newImgFile)
                val newCar = car.copy(id = id, path = newImgFile.absolutePath)
                repository.updateCar(newCar.asHWEntity(owned))
            }
            null -> {
                val oldImgFile = File(context.filesDir, getImgDir(id))
                oldImgFile.delete()
            }
        }
    }
}