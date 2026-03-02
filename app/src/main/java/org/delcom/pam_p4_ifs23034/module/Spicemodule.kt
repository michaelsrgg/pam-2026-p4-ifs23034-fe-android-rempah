package org.delcom.pam_p4_ifs23034.module

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.delcom.pam_p4_ifs23034.network.spices.service.ISpiceAppContainer
import org.delcom.pam_p4_ifs23034.network.spices.service.ISpiceRepository
import org.delcom.pam_p4_ifs23034.network.spices.service.SpiceAppContainer

@Module
@InstallIn(SingletonComponent::class)
object SpiceModule {
    @Provides
    fun provideSpiceContainer(): ISpiceAppContainer {
        return SpiceAppContainer()
    }

    @Provides
    fun provideSpiceRepository(container: ISpiceAppContainer): ISpiceRepository {
        return container.spiceRepository
    }
}