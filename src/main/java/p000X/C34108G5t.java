package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.msys.mci.PlatformLogger;
import com.google.common.util.concurrent.ListenableFuture;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger;

/* renamed from: X.G5t */
/* loaded from: classes7.dex */
public final class C34108G5t {
    public Context A00;
    public C77713jH A01;
    public C02P A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public InterfaceC76673fl A0B;
    public C32967FgB A0C;

    /* JADX WARN: Removed duplicated region for block: B:89:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ListenableFuture A00(Intent intent, FbUserSession fbUserSession, C34108G5t c34108G5t, String str, String str2, boolean z) throws Exception {
        boolean z2;
        Message messageA0g;
        boolean zA05;
        int iHashCode;
        String str3;
        String stringExtra;
        C40991qj.A01(intent);
        C40991qj c40991qj = (C40991qj) C1C7.A03(c34108G5t.A0B, fbUserSession, 16694);
        ThreadKey threadKeyA00 = C40991qj.A00(intent);
        boolean zEquals = "direct_reply_intent".equals(str2);
        EnumC83273tb enumC83273tbA00 = AbstractC30191ECi.A00(intent);
        C02P c02p = C02P.A0Q;
        C02P c02p2 = c34108G5t.A02;
        boolean zA1W = C18O.A1W(c02p, c02p2);
        if (enumC83273tbA00 == EnumC83273tb.A3T) {
            c34108G5t.A07.get();
            z2 = C18N.A1X(C1CO.A0B(fbUserSession, 0), 36322667271638293L);
        }
        String str4 = ((FbUserSessionImpl) fbUserSession).A00;
        if (C18N.A1X(C1CO.A09(c34108G5t.A07), 2342157082256220227L) && (stringExtra = intent.getStringExtra(AbstractC93724aA.A00(1437))) != null && !stringExtra.equals(str4)) {
            str3 = "Failed to handle direct reply due to user id mismatch.";
        } else {
            if (threadKeyA00 != null) {
                if (str.trim().isEmpty()) {
                    C18960nH.A0E("RemoteInputReplyIntentHandler", "Direct reply cannot be empty or contain only whitespace.");
                    ((C82823sl) c34108G5t.A04.get()).A0I(null, threadKeyA00, enumC83273tbA00, "reply", false);
                    return new C1FJ(Boolean.FALSE);
                }
                String stringExtra2 = intent.getStringExtra("replied_message_id");
                A6P a6p = (A6P) c34108G5t.A08.get();
                String strA03 = c40991qj.A03();
                if (stringExtra2 == null) {
                    messageA0g = a6p.A0K(fbUserSession, threadKeyA00, strA03, str);
                } else {
                    C5QF c5qfA0L = ECH.A0L(fbUserSession, threadKeyA00, a6p, strA03);
                    C5QF.A00(c5qfA0L, str);
                    A6P.A0A(c5qfA0L, stringExtra2);
                    messageA0g = AbstractC93734aB.A0g(c5qfA0L);
                }
                if (z2) {
                    zA05 = c40991qj.A05(intent, messageA0g);
                } else {
                    if (zEquals) {
                        C18N.A14(c34108G5t.A0A).execute(new HA1(c34108G5t));
                    }
                    zA05 = false;
                }
                String str5 = messageA0g.A1q;
                String strA0j = str5;
                if (str5 == null) {
                    strA0j = AbstractC93744aC.A0j();
                }
                C32967FgB c32967FgB = c34108G5t.A0C;
                Integer numA00 = c32967FgB.A00(messageA0g);
                if (numA00 != null) {
                    if (numA00.intValue() == 13) {
                        if (str5 != null) {
                            iHashCode = str5.hashCode();
                            if (iHashCode != 0) {
                                AbstractC142176kw.A06(fbUserSession, Integer.valueOf(iHashCode), true);
                            }
                        } else {
                            iHashCode = 0;
                        }
                        AbstractC142176kw.A00(fbUserSession, iHashCode, threadKeyA00.A19());
                        AbstractC142176kw.A04(fbUserSession, C5QV.A1Q.toString(), iHashCode);
                        AbstractC142176kw.A03(fbUserSession, str2, iHashCode);
                        PlatformLogger.platformEventStartS2STrace(strA0j);
                        if (str5 != null) {
                            int iHashCode2 = str5.hashCode();
                            C02M.A05("FBNTextS2STracingHelper.maybeLogBS2SStart", 1917789365);
                            try {
                                Integer numValueOf = Integer.valueOf(iHashCode2);
                                FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession, numValueOf);
                                if (fBFOAMessagingSendToSentLoggerA00 != null) {
                                    fBFOAMessagingSendToSentLoggerA00.onLogBS2SStart();
                                }
                                C02M.A00(-1537028294);
                                C24750yX.A0G(strA0j, 0);
                                if (C142186kx.A00(fbUserSession, numValueOf) == null) {
                                    PlatformLogger.platformEventStructuredLoggerFBNS2SEventAnnotateBoolean(strA0j, AbstractC93724aA.A00(1171), false);
                                }
                            } catch (Throwable th) {
                                C02M.A00(1891315094);
                                throw th;
                            }
                        }
                        PlatformLogger.platformEventLogS2STraceStartPointAnnotation(strA0j, "RemoteInputReplyIntentHandler");
                        C21660s1 c21660s1 = C19510oB.A04;
                        if (c21660s1 != null) {
                            String str6 = c21660s1.A05;
                            if (str6 == null) {
                                str6 = XplatRemoteAsset.UNKNOWN;
                            }
                            PlatformLogger.platformEventStructuredLoggerFBNS2SEventAppSessionIdAnnotation(strA0j, str6);
                        }
                        PlatformLogger.platformEventStructuredLoggerFBNS2SEventThreadTypeAnnotation(strA0j, threadKeyA00.A06.toString());
                        PlatformLogger.platformEventStructuredLoggerFBNS2SEventSendEntryPointAnnotation(strA0j, C5QP.A00(c34108G5t.A00, C0RG.A0Y));
                    } else {
                        String strA01 = c32967FgB.A01(messageA0g);
                        if (strA01 != null) {
                            C5QF c5qfA0k = ECF.A0k(messageA0g);
                            c5qfA0k.A1r = strA01;
                            messageA0g = AbstractC93734aB.A0g(c5qfA0k);
                        }
                    }
                }
                C2AC c2acA02 = c40991qj.A02(C5QV.A1Q, messageA0g, c02p2 == C02P.A0X ? NavigationTrigger.A04("pages_manager_app:notification_direct_reply_text") : NavigationTrigger.A03(str2), z, !zA05);
                if (!zA05 && intent.hasExtra("notification_id") && intent.hasExtra("notification_tag")) {
                    ((AnonymousClass531) c34108G5t.A06.get()).A09(intent.getStringExtra("notification_tag"), intent.getIntExtra("notification_id", -1));
                }
                C1E6.A0C(c34108G5t.A0A, new C30275EGd(intent, fbUserSession, c40991qj, c34108G5t, messageA0g, threadKeyA00, enumC83273tbA00, zEquals, zA05, z, zA1W), c2acA02);
                return c2acA02;
            }
            str3 = "Failed to handle direct reply due to null thread key.";
        }
        C18960nH.A0G("RemoteInputReplyIntentHandler", str3);
        c34108G5t.A03.get();
        if (zEquals && zA1W) {
            c34108G5t.A04.get();
        }
        return new C1FJ(Boolean.FALSE);
    }
}
