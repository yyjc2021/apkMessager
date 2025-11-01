package com.facebook.messenger.plugins.encryptedbackupsdasmconfigprovider;

import com.encryptedbackups.dasmconfigcreator.EncryptedBackupsDasmConfigCreator;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.mcftypeholder.McfTypeHolder;
import p000X.C56697SSg;

/* loaded from: classes11.dex */
public abstract class Premailbox {
    public MessengerSessionedMCPContext mAppContext;

    public Premailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: OrcaEncryptedBackupsDasmConfigProviderPlugin_MEBDasmConfigProviderCopySchemaVersionJNI */
    private String m111xbbd7fc3() {
        return "25089434330687077";
    }

    /* renamed from: OrcaEncryptedBackupsDasmConfigProviderPlugin_MEBDasmConfigProviderCreateDasmConfigJNI */
    private McfTypeHolder m112xd07da990() {
        return EncryptedBackupsDasmConfigCreator.getInstance().createDasmConfig();
    }

    /* renamed from: OrcaEncryptedBackupsDasmConfigProviderPluginPremailboxExtensionsDestroy */
    public abstract void mo108x98538c8a();

    /* renamed from: OrcaEncryptedBackupsDasmConfigProviderPlugin_MEBDasmConfigProviderCopySchemaVersion */
    public abstract String mo109x9d43b882();

    /* renamed from: OrcaEncryptedBackupsDasmConfigProviderPlugin_MEBDasmConfigProviderCreateDasmConfig */
    public abstract C56697SSg mo110x6957a9d5();
}
