package com.securevault.di;

import com.securevault.data.local.CreditCardDao;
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
public final class AppModule_ProvideCreditCardDaoFactory implements Factory<CreditCardDao> {
  private final Provider<VaultDatabase> databaseProvider;

  public AppModule_ProvideCreditCardDaoFactory(Provider<VaultDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CreditCardDao get() {
    return provideCreditCardDao(databaseProvider.get());
  }

  public static AppModule_ProvideCreditCardDaoFactory create(
      Provider<VaultDatabase> databaseProvider) {
    return new AppModule_ProvideCreditCardDaoFactory(databaseProvider);
  }

  public static CreditCardDao provideCreditCardDao(VaultDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCreditCardDao(database));
  }
}
