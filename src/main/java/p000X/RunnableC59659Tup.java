package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messageexpiration.appjob.MessageExpirationHandler;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Tup, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59659Tup implements Runnable {
    public static final String __redex_internal_original_name = "MessageExpirationHandler$onAppStartup$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessageExpirationHandler A01;

    public RunnableC59659Tup(FbUserSession fbUserSession, MessageExpirationHandler messageExpirationHandler) {
        this.A00 = fbUserSession;
        this.A01 = messageExpirationHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TVh tVhA01;
        Integer num;
        String str;
        String strBGH;
        Integer num2;
        int iIntValue;
        C22I c22iA00;
        int i;
        FbUserSession fbUserSession = this.A00;
        MessageExpirationHandler messageExpirationHandler = this.A01;
        InterfaceC76673fl interfaceC76673fl = messageExpirationHandler.A00.A00.A00;
        C46947MXo c46947MXo = (C46947MXo) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 131741);
        if (c46947MXo.A00() <= 0) {
            SettableFuture settableFutureA0f = C18N.A0f();
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c46947MXo.A02);
            C56244Ryt c56244Ryt = new C56244Ryt(settableFutureA0f, 14);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c56244Ryt);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C56232Ryg(mailboxFeatureA0Z, mailboxFutureImplA06, 8), false);
            C273418w.A0J(c46947MXo.A03, new LFk(c46947MXo, 18), settableFutureA0f);
        }
        C273418w.A0G(messageExpirationHandler.A02);
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36320661523088029L)) {
            C119605kR c119605kR = (C119605kR) C273418w.A0D(messageExpirationHandler.A01);
            C24750yX.A0G(fbUserSession, 0);
            SettableFuture settableFutureA00 = C119605kR.A00(fbUserSession);
            C273418w.A0J(c119605kR.A02, new S1W(c119605kR, 15), settableFutureA00);
        }
        if (!MessageExpirationHandler.A00(messageExpirationHandler)) {
            C22K c22k = (C22K) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 131126);
            D9I d9iA00 = C22K.A00(c22k);
            Integer num3 = C0RG.A01;
            C24750yX.A0G(num3, 0);
            C273418w.A0C(d9iA00.A01).markerStart(D9I.A00(num3));
            C22I c22iA002 = C22I.A00();
            C22K.A00(c22k).A05(num3, "STATE_SYNC_STATE_UPDATE_START");
            TVh tVhA012 = C22K.A01(c22k);
            boolean zAc7 = TVh.A02(tVhA012).Ac7(TVh.A03(tVhA012, C1DM.A74), false);
            boolean zA05 = c22k.A05();
            if (zAc7) {
                if (zA05) {
                    tVhA01 = C22K.A01(c22k);
                    num = C0RG.A0C;
                }
                C24750yX.A0G(num, 0);
                C48c c48cA01 = TVh.A01(tVhA01);
                C28061Ce c28061Ce = C1DM.A77;
                C28061Ce c28061CeA03 = TVh.A03(tVhA01, c28061Ce);
                switch (num.intValue()) {
                }
                c48cA01.CkF(c28061CeA03, str);
                c48cA01.commitImmediately();
                C22K.A00(c22k).A05(num3, "STATE_SYNC_STATE_UPDATE_END");
                TVh tVhA013 = C22K.A01(c22k);
                strBGH = TVh.A02(tVhA013).BGH(TVh.A03(tVhA013, c28061Ce));
                if (strBGH == null) {
                }
                String str2 = "DISABLED";
                if (!strBGH.equals("DISABLED")) {
                }
                D9I d9iA002 = C22K.A00(c22k);
                iIntValue = num2.intValue();
                switch (iIntValue) {
                }
                C273418w.A0C(d9iA002.A01).markerAnnotate(D9I.A00(num3), "STATE_SYNC_STATE", str2);
                if (c22k.A05()) {
                }
                c22iA002.A04(new C58822TdG(1, c22k, fbUserSession, messageExpirationHandler));
                if (c46947MXo.A00() <= 0) {
                }
            } else {
                if (zA05) {
                    tVhA01 = C22K.A01(c22k);
                    num = num3;
                } else {
                    tVhA01 = C22K.A01(c22k);
                    num = C0RG.A00;
                }
                C24750yX.A0G(num, 0);
                C48c c48cA012 = TVh.A01(tVhA01);
                C28061Ce c28061Ce2 = C1DM.A77;
                C28061Ce c28061CeA032 = TVh.A03(tVhA01, c28061Ce2);
                switch (num.intValue()) {
                    case 0:
                        str = "DISABLED";
                        break;
                    case 1:
                        str = "INIT";
                        break;
                    default:
                        str = "ENABLED";
                        break;
                }
                c48cA012.CkF(c28061CeA032, str);
                c48cA012.commitImmediately();
                C22K.A00(c22k).A05(num3, "STATE_SYNC_STATE_UPDATE_END");
                TVh tVhA0132 = C22K.A01(c22k);
                strBGH = TVh.A02(tVhA0132).BGH(TVh.A03(tVhA0132, c28061Ce2));
                if (strBGH == null) {
                    strBGH = "DISABLED";
                }
                String str22 = "DISABLED";
                if (!strBGH.equals("DISABLED")) {
                    num2 = C0RG.A00;
                } else if (strBGH.equals("INIT")) {
                    num2 = num3;
                } else {
                    if (!strBGH.equals("ENABLED")) {
                        throw AnonymousClass001.A0L(strBGH);
                    }
                    num2 = C0RG.A0C;
                }
                D9I d9iA0022 = C22K.A00(c22k);
                iIntValue = num2.intValue();
                switch (iIntValue) {
                    case 0:
                        break;
                    case 1:
                        str22 = "INIT";
                        break;
                    default:
                        str22 = "ENABLED";
                        break;
                }
                C273418w.A0C(d9iA0022.A01).markerAnnotate(D9I.A00(num3), "STATE_SYNC_STATE", str22);
                if (c22k.A05()) {
                    D9I d9iA003 = C22K.A00(c22k);
                    C273418w.A0C(d9iA003.A01).markerEnd(D9I.A00(num3), (short) 4);
                    c22iA002.A03();
                } else {
                    if (iIntValue != 1) {
                        D9I d9iA004 = C22K.A00(c22k);
                        if (iIntValue != 2) {
                            C273418w.A0C(d9iA004.A01).markerEnd(D9I.A00(num3), (short) 4);
                        } else {
                            d9iA004.A05(num3, "STATE_SYNC_ENABLED_PHASE_START");
                            TVh tVhA014 = C22K.A01(c22k);
                            c22iA00 = C22I.A00();
                            C273418w.A0E(tVhA014.A04).execute(new RunnableC59660Tuq(c22iA00, tVhA014));
                            i = 15;
                        }
                    } else {
                        C22K.A00(c22k).A05(num3, "STATE_SYNC_INIT_PHASE_START");
                        c22iA00 = C22I.A00();
                        ((C99364kY) C273418w.A0D(c22k.A01)).A00().addResultCallback(new C56232Ryg(c22iA00, c22k, 16));
                        i = 14;
                    }
                    C58828TdM.A00(c22iA00, c22iA002, c22k, i);
                }
                c22iA002.A04(new C58822TdG(1, c22k, fbUserSession, messageExpirationHandler));
                if (c46947MXo.A00() <= 0) {
                    return;
                }
            }
        }
        D9I d9i = (D9I) C273418w.A0D(messageExpirationHandler.A03);
        Integer num4 = C0RG.A00;
        C24750yX.A0G(num4, 0);
        C273418w.A0C(d9i.A01).markerStart(D9I.A00(num4));
        TVh tVh = (TVh) AbstractC29061Hl.A05(messageExpirationHandler.A00.A00.A00, fbUserSession, 131124);
        if (TVh.A02(tVh).Ac7(TVh.A03(tVh, C1DM.A73), false)) {
            ((D9I) C273418w.A0D(messageExpirationHandler.A03)).A05(num4, "MESSAGE_EXPIRATION_CURRENTLY_ENABLED");
            TVh.A06(tVh, TVh.A01(tVh), C1DM.A6z, true);
        } else if (TVh.A02(tVh).Ac7(TVh.A03(tVh, C1DM.A6p), false)) {
            ((D9I) C273418w.A0D(messageExpirationHandler.A03)).A05(num4, "MEDIA_EXPIRATION_CURRENTLY_ENABLED");
        }
        if (TVh.A02(tVh).Ac7(TVh.A03(tVh, C1DM.A6z), false)) {
            ((D9I) C273418w.A0D(messageExpirationHandler.A03)).A05(num4, "MESSAGE_EXPIRATION_PREVIOUSLY_TRIGGERED");
        }
        if (TVh.A02(tVh).Ac7(TVh.A03(tVh, C1DM.A6o), false)) {
            ((D9I) C273418w.A0D(messageExpirationHandler.A03)).A05(num4, "MEDIA_EXPIRATION_PREVIOUSLY_TRIGGERED");
        }
        D9I d9i2 = (D9I) C273418w.A0D(messageExpirationHandler.A03);
        C24750yX.A0I(fbUserSession, num4);
        C273418w.A0C(d9i2.A01).markerEnd(D9I.A00(num4), (short) 2);
    }
}
