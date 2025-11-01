package com.facebook.messenger.plugins.encryptedbackupsdasmconfigprovider;

import com.encryptedbackups.dasmconfigcreator.EncryptedBackupsDasmConfigCreator;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import p000X.C24750yX;
import p000X.C56697SSg;

/* loaded from: classes11.dex */
public final class OrcaEncryptedBackupsDasmConfigProviderPluginPremailbox extends Premailbox {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrcaEncryptedBackupsDasmConfigProviderPluginPremailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(messengerSessionedMCPContext);
        C24750yX.A0G(messengerSessionedMCPContext, 1);
    }

    @Override // com.facebook.messenger.plugins.encryptedbackupsdasmconfigprovider.Premailbox
    /* renamed from: OrcaEncryptedBackupsDasmConfigProviderPluginPremailboxExtensionsDestroy */
    public void mo108x98538c8a() {
    }

    @Override // com.facebook.messenger.plugins.encryptedbackupsdasmconfigprovider.Premailbox
    /* renamed from: OrcaEncryptedBackupsDasmConfigProviderPlugin_MEBDasmConfigProviderCopySchemaVersion */
    public String mo109x9d43b882() {
        return "25089434330687077";
    }

    @Override // com.facebook.messenger.plugins.encryptedbackupsdasmconfigprovider.Premailbox
    /* renamed from: OrcaEncryptedBackupsDasmConfigProviderPlugin_MEBDasmConfigProviderCreateDasmConfig */
    public C56697SSg mo110x6957a9d5() {
        return EncryptedBackupsDasmConfigCreator.getInstance().createDasmConfig();
    }
}
