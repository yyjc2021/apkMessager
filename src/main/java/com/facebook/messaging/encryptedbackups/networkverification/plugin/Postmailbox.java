package com.facebook.messaging.encryptedbackups.networkverification.plugin;

import com.facebook.messaging.encryptedbackups.networkverification.plugin.C0139x49bc1740;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;

/* loaded from: classes9.dex */
public abstract class Postmailbox {
    public MessengerSessionedMCPContext mAppContext;
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mPluginContext = accountSession;
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationDeleteAllCodesJNI */
    private void m74x9835be05(C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback) {
        mo70xb4b3f180(mEBNetworkVerificationPersistKeyCallback);
    }

    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationDeleteKeyJNI */
    private void m75x45ec201(Number number, C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback) {
        mo71xb89dcf04(number, mEBNetworkVerificationPersistKeyCallback);
    }

    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationHasKeyFromSenderJNI */
    private void m76xd1525991(Number number, C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback) {
        mo72x8d4be174(number, mEBNetworkVerificationPersistKeyCallback);
    }

    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationPersistKeyJNI */
    private void m77x29dad20a(String str, Number number, C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback) {
        mo73x107de39b(str, number, mEBNetworkVerificationPersistKeyCallback);
    }

    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePluginExtensionsDestroy */
    public void m78x180b69b8() {
        this.mPluginContext = null;
    }

    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationDeleteAllCodes */
    public abstract void mo70xb4b3f180(C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback);

    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationDeleteKey */
    public abstract void mo71xb89dcf04(Number number, C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback);

    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationHasKeyFromSender */
    public abstract void mo72x8d4be174(Number number, C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback);

    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationPersistKey */
    public abstract void mo73x107de39b(String str, Number number, C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback);
}
