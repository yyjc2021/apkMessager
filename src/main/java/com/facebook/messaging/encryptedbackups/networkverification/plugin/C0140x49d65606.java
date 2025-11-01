package com.facebook.messaging.encryptedbackups.networkverification.plugin;

import com.facebook.messaging.encryptedbackups.networkverification.plugin.C0139x49bc1740;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import p000X.AbstractC22361AkM;
import p000X.AbstractC44812L6r;
import p000X.AnonymousClass001;
import p000X.C0K8;
import p000X.C18P;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C27131CpN;
import p000X.C273318u;
import p000X.C273418w;

/* renamed from: com.facebook.messaging.encryptedbackups.networkverification.plugin.MSGEncryptedBackupsNetworkVerificationKeyPersistencePluginPostmailbox */
/* loaded from: classes9.dex */
public final class C0140x49d65606 extends Postmailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = AbstractC44812L6r.A1b(C0140x49d65606.class, "networkVerificationKeyManager", "getNetworkVerificationKeyManager()Lcom/facebook/messaging/encryptedbackups/networkverification/keypersistence/NetworkVerificationKeyPersistenceManager;");
    public final C273418w networkVerificationKeyManager$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0140x49d65606(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
        this.networkVerificationKeyManager$delegate = C273318u.A00(82270);
    }

    private final C27131CpN getNetworkVerificationKeyManager() {
        return (C27131CpN) C273418w.A0D(this.networkVerificationKeyManager$delegate);
    }

    @Override // com.facebook.messaging.encryptedbackups.networkverification.plugin.Postmailbox
    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationDeleteAllCodes */
    public void mo70xb4b3f180(C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback) {
        C24750yX.A0G(mEBNetworkVerificationPersistKeyCallback, 0);
        getNetworkVerificationKeyManager().A00.edit().clear().apply();
        mEBNetworkVerificationPersistKeyCallback.run(true);
    }

    @Override // com.facebook.messaging.encryptedbackups.networkverification.plugin.Postmailbox
    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationDeleteKey */
    public void mo71xb89dcf04(Number number, C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback) {
        boolean zA0V = C24750yX.A0V(number, mEBNetworkVerificationPersistKeyCallback);
        C1BN.A0A();
        getNetworkVerificationKeyManager().A00.edit().remove(number.toString()).apply();
        mEBNetworkVerificationPersistKeyCallback.run(zA0V);
    }

    @Override // com.facebook.messaging.encryptedbackups.networkverification.plugin.Postmailbox
    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationHasKeyFromSender */
    public void mo72x8d4be174(Number number, C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback) {
        C24750yX.A0I(number, mEBNetworkVerificationPersistKeyCallback);
        mEBNetworkVerificationPersistKeyCallback.run(AnonymousClass001.A1S(getNetworkVerificationKeyManager().A00.getString(number.toString(), null)));
    }

    @Override // com.facebook.messaging.encryptedbackups.networkverification.plugin.Postmailbox
    /* renamed from: MSGEncryptedBackupsNetworkVerificationKeyPersistencePlugin_MEBNetworkVerificationPersistKey */
    public void mo73x107de39b(String str, Number number, C0139x49bc1740.MEBNetworkVerificationPersistKeyCallback mEBNetworkVerificationPersistKeyCallback) {
        boolean zA1a = AbstractC22361AkM.A1a(str, number, mEBNetworkVerificationPersistKeyCallback);
        getNetworkVerificationKeyManager().A00.edit().putString(number.toString(), str).apply();
        mEBNetworkVerificationPersistKeyCallback.run(zA1a);
    }
}
