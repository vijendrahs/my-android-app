package com.securevault.di;

import android.content.Context;
import com.securevault.data.local.VaultDatabase;
import com.securevault.util.CryptoManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppModule_ProvideVaultDatabaseFactory implements Factory<VaultDatabase> {
  private final Provider<Context> contextProvider;

  private final Provider<CryptoManager> cryptoManagerProvider;

  public AppModule_ProvideVaultDatabaseFactory(Provider<Context> contextProvider,
      Provider<CryptoManager> cryptoManagerProvider) {
    this.contextProvider = contextProvider;
    this.cryptoManagerProvider = cryptoManagerProvider;
  }

  @Override
  public VaultDatabase get() {
    return provideVaultDatabase(contextProvider.get(), cryptoManagerProvider.get());
  }

  public static AppModule_ProvideVaultDatabaseFactory create(Provider<Context> contextProvider,
      Provider<CryptoManager> cryptoManagerProvider) {
    return new AppModule_ProvideVaultDatabaseFactory(contextProvider, cryptoManagerProvider);
  }

  public static VaultDatabase provideVaultDatabase(Context context, CryptoManager cryptoManager) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideVaultDatabase(context, cryptoManager));
  }
}
