package com.securevault.di;

import com.securevault.data.local.PersonalInfoDao;
import com.securevault.data.local.VaultDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class AppModule_ProvidePersonalInfoDaoFactory implements Factory<PersonalInfoDao> {
  private final Provider<VaultDatabase> databaseProvider;

  public AppModule_ProvidePersonalInfoDaoFactory(Provider<VaultDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public PersonalInfoDao get() {
    return providePersonalInfoDao(databaseProvider.get());
  }

  public static AppModule_ProvidePersonalInfoDaoFactory create(
      Provider<VaultDatabase> databaseProvider) {
    return new AppModule_ProvidePersonalInfoDaoFactory(databaseProvider);
  }

  public static PersonalInfoDao providePersonalInfoDao(VaultDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePersonalInfoDao(database));
  }
}
