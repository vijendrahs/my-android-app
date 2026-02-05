package com.securevault.data.repository;

import com.securevault.data.local.CreditCardDao;
import com.securevault.data.local.PersonalInfoDao;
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
public final class VaultRepository_Factory implements Factory<VaultRepository> {
  private final Provider<CreditCardDao> creditCardDaoProvider;

  private final Provider<PersonalInfoDao> personalInfoDaoProvider;

  private final Provider<CryptoManager> cryptoManagerProvider;

  public VaultRepository_Factory(Provider<CreditCardDao> creditCardDaoProvider,
      Provider<PersonalInfoDao> personalInfoDaoProvider,
      Provider<CryptoManager> cryptoManagerProvider) {
    this.creditCardDaoProvider = creditCardDaoProvider;
    this.personalInfoDaoProvider = personalInfoDaoProvider;
    this.cryptoManagerProvider = cryptoManagerProvider;
  }

  @Override
  public VaultRepository get() {
    return newInstance(creditCardDaoProvider.get(), personalInfoDaoProvider.get(), cryptoManagerProvider.get());
  }

  public static VaultRepository_Factory create(Provider<CreditCardDao> creditCardDaoProvider,
      Provider<PersonalInfoDao> personalInfoDaoProvider,
      Provider<CryptoManager> cryptoManagerProvider) {
    return new VaultRepository_Factory(creditCardDaoProvider, personalInfoDaoProvider, cryptoManagerProvider);
  }

  public static VaultRepository newInstance(CreditCardDao creditCardDao,
      PersonalInfoDao personalInfoDao, CryptoManager cryptoManager) {
    return new VaultRepository(creditCardDao, personalInfoDao, cryptoManager);
  }
}
