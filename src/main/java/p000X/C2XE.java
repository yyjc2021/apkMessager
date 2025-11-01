package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.2XE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2XE implements C4BH {
    public final /* synthetic */ C2XD A00;

    public C2XE(C2XD c2xd) {
        this.A00 = c2xd;
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
    public void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map) {
        Map map2;
        Map map3;
        C2XD c2xd = this.A00;
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) c2xd.A03;
        String str2 = fbUserSessionImpl.A00;
        if (fbUserSessionImpl.A04 || !str2.equals(c2xd.A02) || map == null || (map2 = (Map) map.get("MCINotificationKeyTableUpdateActionsMap")) == null || (map3 = (Map) map2.get("contacts")) == null) {
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterable iterable = (Iterable) map3.get(18);
        Iterable iterable2 = (Iterable) map3.get(23);
        if (iterable2 != null) {
            builder.addAll(iterable2);
        }
        if (iterable != null) {
            builder.addAll(iterable);
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild.isEmpty()) {
            return;
        }
        MailboxFeature mailboxFeature = (MailboxFeature) c2xd.A05.get();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C62942t2(5, immutableListBuild, mailboxFeature, mailboxFutureImpl))) {
            mailboxFutureImpl.cancel(false);
        }
        mailboxFutureImpl.addResultCallback(new C62232rt(this, 8));
    }
}
