package com.facebook.proxygen;

/* loaded from: classes2.dex */
public class FizzSettings {
    public static boolean useLazyHttpClientInitialization;
    public final PersistentSSLCacheSettings cacheSettings;
    public int clientTestEnum;
    public final boolean compatMode;
    public int echEnabledOn;
    public String echPolicy;
    public final boolean enableCertCompression;
    public boolean enableDelegatedCredentials;
    public boolean enableECHDryRun;
    public boolean enableGreaseECH;
    public final boolean enabled;
    public int fizzChloPaddingBytes;
    public boolean fizzChloSNIExtFirst;
    public int fizzSendKeyShareMode;
    public int hostnamePolicyEnum;
    public int maxGreaseECHPayloadSize;
    public final int maxPskUses;
    public int minGreaseECHPayloadSize;
    public int paddingModulo;
    public final boolean persistentCacheEnabled;
    public int pqcKexExperimentConfig;
    public String preferredCompressionAlgorithm;
    public final boolean sendEarlyData;
    public final boolean useJavaCrypto;

    /* loaded from: classes11.dex */
    public class Builder {
        public PersistentSSLCacheSettings cacheSettings;
        public String echPolicy;
        public int hostnamePolicyEnum;
        public String preferredCompressionAlgorithm;
        public boolean enabled = false;
        public boolean persistentCacheEnabled = false;
        public boolean sendEarlyData = false;
        public boolean compatMode = true;
        public int maxPskUses = 5;
        public boolean useJavaCrypto = false;
        public boolean enableCertCompression = false;
        public int clientTestEnum = -1;
        public boolean enableDelegatedCredentials = false;
        public int paddingModulo = 0;
        public boolean enableECHDryRun = false;
        public int echEnabledOn = 0;
        public boolean enableGreaseECH = false;
        public int minGreaseECHPayloadSize = 0;
        public int maxGreaseECHPayloadSize = 0;
        public int pqcKexExperimentConfig = 0;
        public boolean fizzChloSNIExtFirst = false;
        public int fizzChloPaddingBytes = 0;
        public int fizzSendKeyShareMode = 1;

        public FizzSettings build() {
            return new FizzSettings(this.enabled, this.hostnamePolicyEnum, this.persistentCacheEnabled, this.cacheSettings, this.sendEarlyData, this.compatMode, this.maxPskUses, this.useJavaCrypto, this.enableCertCompression, this.preferredCompressionAlgorithm, this.clientTestEnum, this.enableDelegatedCredentials, this.paddingModulo, this.enableECHDryRun, this.echEnabledOn, this.echPolicy, this.enableGreaseECH, this.minGreaseECHPayloadSize, this.maxGreaseECHPayloadSize, this.pqcKexExperimentConfig, this.fizzChloSNIExtFirst, this.fizzChloPaddingBytes, this.fizzSendKeyShareMode);
        }

        public Builder setClientTestEnum(int i) {
            this.clientTestEnum = i;
            return this;
        }

        public Builder setCompatMode(boolean z) {
            this.compatMode = z;
            return this;
        }

        public Builder setECHEnabledOn(int i) {
            this.echEnabledOn = i;
            return this;
        }

        public Builder setECHPolicy(String str) {
            this.echPolicy = str;
            return this;
        }

        public Builder setEnableCertCompression(boolean z) {
            this.enableCertCompression = z;
            return this;
        }

        public Builder setEnableDelegatedCredentials(boolean z) {
            this.enableDelegatedCredentials = z;
            return this;
        }

        public Builder setEnableECHDryRun(boolean z) {
            this.enableECHDryRun = z;
            return this;
        }

        public Builder setEnableGreaseECH(boolean z) {
            this.enableGreaseECH = z;
            return this;
        }

        public Builder setEnabled(boolean z) {
            this.enabled = z;
            return this;
        }

        public Builder setFizzChloPaddingBytes(int i) {
            this.fizzChloPaddingBytes = i;
            return this;
        }

        public Builder setFizzChloSNIExtFirst(boolean z) {
            this.fizzChloSNIExtFirst = z;
            return this;
        }

        public Builder setFizzSendKeyShareMode(int i) {
            this.fizzSendKeyShareMode = i;
            return this;
        }

        public Builder setHostnamePolicy(int i) {
            this.hostnamePolicyEnum = i;
            return this;
        }

        public Builder setMaxGreaseECHPayloadSize(int i) {
            this.maxGreaseECHPayloadSize = i;
            return this;
        }

        public Builder setMaxPskUses(int i) {
            this.maxPskUses = i;
            return this;
        }

        public Builder setMinGreaseECHPayloadSize(int i) {
            this.minGreaseECHPayloadSize = i;
            return this;
        }

        public Builder setPQCKexExperimentConfig(int i) {
            this.pqcKexExperimentConfig = i;
            return this;
        }

        public Builder setPaddingModulo(int i) {
            this.paddingModulo = i;
            return this;
        }

        public Builder setPersistentCacheEnabled(boolean z) {
            this.persistentCacheEnabled = z;
            return this;
        }

        public Builder setPersistentCacheSettings(PersistentSSLCacheSettings persistentSSLCacheSettings) {
            this.cacheSettings = persistentSSLCacheSettings;
            return this;
        }

        public Builder setPreferredCompressionAlgorithm(String str) {
            this.preferredCompressionAlgorithm = str;
            return this;
        }

        public Builder setSendEarlyData(boolean z) {
            this.sendEarlyData = z;
            return this;
        }

        public Builder setUseJavaCrypto(boolean z) {
            this.useJavaCrypto = z;
            return this;
        }
    }

    public FizzSettings(boolean z, int i, boolean z2, PersistentSSLCacheSettings persistentSSLCacheSettings, boolean z3, boolean z4, int i2, boolean z5, boolean z6, String str, int i3, boolean z7, int i4, boolean z8, int i5, String str2, boolean z9, int i6, int i7, int i8, boolean z10, int i9, int i10) {
        this.enabled = z;
        this.hostnamePolicyEnum = i;
        this.persistentCacheEnabled = z2;
        this.cacheSettings = persistentSSLCacheSettings;
        this.sendEarlyData = z3;
        this.compatMode = z4;
        this.maxPskUses = i2;
        this.useJavaCrypto = z5;
        this.enableCertCompression = z6;
        this.preferredCompressionAlgorithm = str;
        this.clientTestEnum = i3;
        this.enableDelegatedCredentials = z7;
        this.paddingModulo = i4;
        this.enableECHDryRun = z8;
        this.echEnabledOn = i5;
        this.echPolicy = str2;
        this.enableGreaseECH = z9;
        this.minGreaseECHPayloadSize = i6;
        this.maxGreaseECHPayloadSize = i7;
        this.pqcKexExperimentConfig = i8;
        this.fizzChloSNIExtFirst = z10;
        this.fizzChloPaddingBytes = i9;
        this.fizzSendKeyShareMode = i10;
    }
}
