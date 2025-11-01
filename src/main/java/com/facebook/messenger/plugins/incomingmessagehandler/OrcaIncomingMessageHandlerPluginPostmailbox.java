package com.facebook.messenger.plugins.incomingmessagehandler;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC29061Hl;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C112715Pz;
import p000X.C114285Ys;
import p000X.C18P;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2AA;
import p000X.C33456Fpv;
import p000X.C35631Gwg;
import p000X.C89764Gp;
import p000X.ECF;
import p000X.ECH;
import p000X.ECW;
import p000X.ED8;
import p000X.HKC;

/* loaded from: classes7.dex */
public final class OrcaIncomingMessageHandlerPluginPostmailbox extends Postmailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(OrcaIncomingMessageHandlerPluginPostmailbox.class, "mailboxShim", "getMailboxShim()Lcom/facebook/shim/mca/MailboxShim;"), new C072509z(OrcaIncomingMessageHandlerPluginPostmailbox.class, "msysLookupService", "getMsysLookupService()Lcom/facebook/messaging/msys/core/lookupservice/MsysLookupService;"), new C072509z(OrcaIncomingMessageHandlerPluginPostmailbox.class, "msysNotificationHandler", "getMsysNotificationHandler()Lcom/facebook/messaging/msys/pushnotifications/MsysPushNotificationHandler;"), new C072509z(OrcaIncomingMessageHandlerPluginPostmailbox.class, "executorService", "getExecutorService()Ljava/util/concurrent/ExecutorService;")};
    public static final C33456Fpv Companion = new C33456Fpv();

    @Deprecated
    public static final String TAG = "OrcaIncomingMessageHandlerPluginPostmailbox";
    public final C273418w executorService$delegate;
    public final FbUserSession fbUserSession;
    public final C273418w mailboxShim$delegate;
    public final C273418w msysLookupService$delegate;
    public final C273418w msysNotificationHandler$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrcaIncomingMessageHandlerPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
        FbUserSession fbUserSession = this.mAppContext.fbUserSession;
        this.fbUserSession = fbUserSession;
        this.mailboxShim$delegate = AbstractC29061Hl.A02(fbUserSession, 66406);
        this.msysLookupService$delegate = AbstractC29061Hl.A02(fbUserSession, 49289);
        this.msysNotificationHandler$delegate = AbstractC29061Hl.A02(fbUserSession, 100462);
        this.executorService$delegate = ECF.A0Y();
    }

    private final ExecutorService getExecutorService() {
        return ECH.A18(this.executorService$delegate);
    }

    private final C112715Pz getMailboxShim() {
        return (C112715Pz) C273418w.A0D(this.mailboxShim$delegate);
    }

    private final C114285Ys getMsysLookupService() {
        return (C114285Ys) C273418w.A0D(this.msysLookupService$delegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C89764Gp getMsysNotificationHandler() {
        return (C89764Gp) C273418w.A0D(this.msysNotificationHandler$delegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadThreadByThreadKey(ThreadKey threadKey, Function1 function1) {
        C114285Ys msysLookupService = getMsysLookupService();
        C1E6.A0E(ED8.A00(threadKey, function1, 72), C2AA.A01(ECW.A00(msysLookupService, 23), C114285Ys.A00(threadKey, msysLookupService, null, false)), ECH.A18(this.executorService$delegate));
    }

    private final void loadThreadPkByJID(long j, Function1 function1) {
        getMailboxShim().A05(new C35631Gwg(j, function1, 2), j);
    }

    private final ThreadKey mapThreadPkToThreadKey(long j) {
        return ThreadKey.A02(j);
    }

    @Override // com.facebook.messenger.plugins.incomingmessagehandler.Postmailbox
    /* renamed from: OrcaIncomingMessageHandlerPlugin_ACTMegnitionIncomingMessageHandlingHandle */
    public void mo121x2d1128c0(long j, long j2, long j3, long j4, byte[] bArr) {
        C24750yX.A0G(bArr, 4);
        loadThreadPkByJID(j2, new HKC(1, j, j3, j4, bArr, this));
    }
}
