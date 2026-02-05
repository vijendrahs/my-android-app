package com.securevault.data.repository;

import com.securevault.data.local.CredentialDao;
import com.securevault.util.CryptoManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class CredentialRepository_Factory implements Factory<CredentialRepository> {
  private final Provider<CredentialDao> credentialDaoProvider;

  private final Provider<CryptoManager> cryptoManagerProvider;

  public CredentialRepository_Factory(Provider<CredentialDao> credentialDaoProvider,
      Provider<CryptoManager> cryptoManagerProvider) {
    this.credentialDaoProvider = credentialDaoProvider;
    this.cryptoManagerProvider = cryptoManagerProvider;
  }

  @Override
  public CredentialRepository get() {
    return newInstance(credentialDaoProvider.get(), cryptoManagerProvider.get());
  }

  public static CredentialRepository_Factory create(Provider<CredentialDao> credentialDaoProvider,
      Provider<CryptoManager> cryptoManagerProvider) {
    return new CredentialRepository_Factory(credentialDaoProvider, cryptoManagerProvider);
  }

  public static CredentialRepository newInstance(CredentialDao credentialDao,
      CryptoManager cryptoManager) {
    return new CredentialRepository(credentialDao, cryptoManager);
  }
}
