package com.securevault.di;

import com.securevault.data.local.CredentialDao;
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
public final class AppModule_ProvideCredentialDaoFactory implements Factory<CredentialDao> {
  private final Provider<VaultDatabase> databaseProvider;

  public AppModule_ProvideCredentialDaoFactory(Provider<VaultDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CredentialDao get() {
    return provideCredentialDao(databaseProvider.get());
  }

  public static AppModule_ProvideCredentialDaoFactory create(
      Provider<VaultDatabase> databaseProvider) {
    return new AppModule_ProvideCredentialDaoFactory(databaseProvider);
  }

  public static CredentialDao provideCredentialDao(VaultDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCredentialDao(database));
  }
}
