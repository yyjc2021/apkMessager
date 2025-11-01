package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import java.util.HashMap;

/* renamed from: X.6gO */
/* loaded from: classes4.dex */
public final class C139736gO implements EBF {
    public final C273418w A02 = C273518x.A00(16518);
    public final C273418w A01 = C273518x.A00(131977);
    public final C273418w A00 = C273318u.A00(68485);

    public static final InterfaceC12540aG A00(C139736gO c139736gO) {
        return (InterfaceC12540aG) c139736gO.A02.A00.get();
    }

    public static C56332fO A01(C139736gO c139736gO) {
        return C56332fO.A04(A00(c139736gO));
    }

    public static void A02(C0Ma c0Ma, ThreadKey threadKey) {
        c0Ma.A0C("thread_type", threadKey.A06.toString());
    }

    public static void A03(C0Ma c0Ma, String str, String str2) {
        c0Ma.A0C("thread_id", str);
        c0Ma.A0C(TraceFieldType.TransportType, str2);
    }

    public static final void A04(FbUserSession fbUserSession, C139736gO c139736gO, ThreadKey threadKey, String str) {
        String strA00 = AbstractC139746gP.A00(threadKey);
        if (strA00 != null) {
            C56332fO c56332fOA01 = A01(c139736gO);
            if (C0JZ.A00(c56332fOA01)) {
                if (threadKey.A1T()) {
                    ((C131266Fs) C1C7.A05(fbUserSession, 66407)).A00(new S0J(c56332fOA01, fbUserSession, c139736gO, threadKey, str, strA00, 1), threadKey.A0w());
                } else if (threadKey.A15()) {
                    ((C5QX) C1C7.A05(fbUserSession, 100890)).A06(new S0J(c56332fOA01, fbUserSession, c139736gO, threadKey, str, strA00, 2), threadKey.A01);
                }
            }
        }
    }

    public static final void A05(FbUserSession fbUserSession, C139736gO c139736gO, ThreadKey threadKey, String str, boolean z, boolean z2) {
        String strA00;
        if (!C18N.A1V(C1DO.A07, C273418w.A09(c139736gO.A00), 36316448161541239L) || (strA00 = AbstractC139746gP.A00(threadKey)) == null) {
            return;
        }
        C56332fO c56332fOA01 = A01(c139736gO);
        if (C0JZ.A00(c56332fOA01)) {
            if (!threadKey.A1T()) {
                if (threadKey.A15()) {
                    ((C5QX) C1C7.A05(fbUserSession, 100890)).A06(new AF4(c56332fOA01, fbUserSession, threadKey, strA00, str, z), threadKey.A01);
                }
            } else {
                c56332fOA01.A0C("event_type", "message_long_press_event");
                A03(c56332fOA01, C18O.A0g(threadKey), strA00);
                c56332fOA01.A0E(Boolean.valueOf(z2));
                A02(c56332fOA01, threadKey);
                c56332fOA01.A0C("bot_response_id", str);
                c56332fOA01.Beo();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(C139736gO c139736gO, ThreadKey threadKey, String str, String str2) {
        String strA00;
        String str3;
        C56332fO c56332fOA01;
        String string;
        String string2;
        if (threadKey == null || (string2 = Long.valueOf(threadKey.A0w()).toString()) == null) {
            if (str2 != null) {
                strA00 = null;
                if (threadKey != null) {
                }
                str3 = "";
                if (strA00 == null) {
                    strA00 = "";
                }
                if (threadKey != null && (string = threadKey.A06.toString()) != null) {
                    str3 = string;
                }
                c56332fOA01 = A01(c139736gO);
                if (C0JZ.A00(c56332fOA01)) {
                    return;
                }
                c56332fOA01.A0C("event_type", "cutover_composer_block_impression_event");
                A03(c56332fOA01, str2, strA00);
                c56332fOA01.A0E(AnonymousClass001.A0K());
                c56332fOA01.A0C("thread_type", str3);
                c56332fOA01.A0C("entry_point", str);
                c56332fOA01.A0A("is_default_e2ee", C18N.A0g());
                c56332fOA01.Beo();
                return;
            }
            return;
        }
        str2 = string2;
        strA00 = AbstractC139746gP.A00(threadKey);
        str3 = "";
        if (strA00 == null) {
        }
        if (threadKey != null) {
            str3 = string;
        }
        c56332fOA01 = A01(c139736gO);
        if (C0JZ.A00(c56332fOA01)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(C139736gO c139736gO, ThreadKey threadKey, String str, String str2) {
        String strA00;
        String str3;
        C56332fO c56332fOA01;
        String string;
        String string2;
        C24750yX.A0G(str2, 3);
        if (threadKey == null || (string2 = Long.valueOf(threadKey.A0w()).toString()) == null) {
            if (str != null) {
                strA00 = null;
                if (threadKey != null) {
                }
                str3 = "";
                if (strA00 == null) {
                    strA00 = "";
                }
                if (threadKey != null && (string = threadKey.A06.toString()) != null) {
                    str3 = string;
                }
                c56332fOA01 = A01(c139736gO);
                if (C0JZ.A00(c56332fOA01)) {
                    return;
                }
                c56332fOA01.A0C("event_type", "default_e2ee_composer_block_impression_event");
                A03(c56332fOA01, str, strA00);
                c56332fOA01.A0C("thread_type", str3);
                c56332fOA01.A0C("entry_point", str2);
                c56332fOA01.A0A("is_default_e2ee", AnonymousClass001.A0K());
                c56332fOA01.Beo();
                return;
            }
            return;
        }
        str = string2;
        strA00 = AbstractC139746gP.A00(threadKey);
        str3 = "";
        if (strA00 == null) {
        }
        if (threadKey != null) {
            str3 = string;
        }
        c56332fOA01 = A01(c139736gO);
        if (C0JZ.A00(c56332fOA01)) {
        }
    }

    public final void A08(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        A04(fbUserSession, this, threadKey, "CHAT_HEAD_LONG_PRESS_ON_THREAD");
    }

    public final void A09(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        A04(fbUserSession, this, threadKey, "CHAT_HEAD_OPEN_FROM_MULTI_SELECT_OMNIPICKER_EVENT");
    }

    public final void A0A(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        A04(fbUserSession, this, threadKey, "CHAT_HEAD_OPEN_FROM_OMNIPICKER_EVENT");
    }

    public final void A0B(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        A04(fbUserSession, this, threadKey, "CHAT_HEAD_POP_EVENT");
    }

    public final void A0C(FbUserSession fbUserSession, ThreadKey threadKey, Boolean bool, Boolean bool2, String str) {
        C24750yX.A0G(str, 2);
        String strA00 = AbstractC139746gP.A00(threadKey);
        if (strA00 != null) {
            C56332fO c56332fOA04 = C56332fO.A04(A00(this));
            if (c56332fOA04.A00.isSampled()) {
                if (!threadKey.A1T() && !threadKey.A16()) {
                    if (threadKey.A15()) {
                        ((C5QX) C1C7.A02(null, fbUserSession, 100890)).A06(new S0J(c56332fOA04, threadKey, bool2, fbUserSession, str, strA00, 3), threadKey.A01);
                        return;
                    }
                    return;
                }
                C02M.A05("MessageThreadEventLogger.impression.open", -1506014772);
                c56332fOA04.A0C("event_type", "thread_impression_event");
                c56332fOA04.A0C("thread_id", String.valueOf(threadKey.A0w()));
                c56332fOA04.A0C(TraceFieldType.TransportType, strA00);
                c56332fOA04.A0E(bool);
                c56332fOA04.A0C("thread_type", threadKey.A06.toString());
                c56332fOA04.A0C("entry_point", str);
                c56332fOA04.Beo();
                C02M.A00(12800137);
            }
        }
    }

    public final void A0D(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        String strA00;
        if (!C18N.A1V(C1DO.A07, C1CO.A0B(fbUserSession, 0), 36317002209898455L) || (strA00 = AbstractC139746gP.A00(threadKey)) == null) {
            return;
        }
        C56332fO c56332fOA01 = A01(this);
        if (C0JZ.A00(c56332fOA01)) {
            if (threadKey.A15()) {
                ((C5QX) C1C7.A05(fbUserSession, 100890)).A06(new C30256EFj(c56332fOA01, threadKey, strA00, str, 0), threadKey.A01);
                return;
            }
            c56332fOA01.A0C("event_type", "thread_deletion_event");
            A03(c56332fOA01, C18O.A0g(threadKey), strA00);
            c56332fOA01.A0E(null);
            A02(c56332fOA01, threadKey);
            c56332fOA01.A0C("entry_point", str);
            c56332fOA01.Beo();
        }
    }

    public final void A0E(ThreadKey threadKey, String str) {
        boolean zA0V = C24750yX.A0V(threadKey, str);
        String strA00 = AbstractC139746gP.A00(threadKey);
        if (strA00 != null) {
            C56332fO c56332fOA01 = A01(this);
            if (C0JZ.A00(c56332fOA01)) {
                c56332fOA01.A0C("event_type", "secret_conversation_post_cutover_thread_banner_v2_impression_event");
                A03(c56332fOA01, str, strA00);
                A02(c56332fOA01, threadKey);
                c56332fOA01.A0E(Boolean.valueOf(zA0V));
                c56332fOA01.Beo();
            }
        }
    }

    public final void A0F(ThreadKey threadKey, String str, String str2) {
        String strA00;
        C24750yX.A0G(str, 1);
        if (threadKey == null || (strA00 = AbstractC139746gP.A00(threadKey)) == null) {
            strA00 = "";
        }
        C56332fO c56332fOA01 = A01(this);
        if (C0JZ.A00(c56332fOA01)) {
            c56332fOA01.A0C("event_type", "dual_thread_cutover_composer_block_impression_event");
            A03(c56332fOA01, str, strA00);
            c56332fOA01.A0E(true);
            c56332fOA01.A0C("thread_type", String.valueOf(threadKey != null ? threadKey.A06 : null));
            c56332fOA01.A0C("entry_point", str2);
            c56332fOA01.A0A("is_default_e2ee", C18N.A0g());
            c56332fOA01.Beo();
        }
    }

    public final void A0G(ThreadKey threadKey, String str, boolean z) {
        String strA00;
        C56332fO c56332fOA01 = A01(this);
        if (!C0JZ.A00(c56332fOA01) || (strA00 = AbstractC139746gP.A00(threadKey)) == null) {
            return;
        }
        HashMap mapA03 = C05A.A03(AbstractC93754aD.A1b("redirect_is_successful", String.valueOf(z)));
        if (str != null) {
            mapA03.put("redirect_skip_reason", str);
        }
        c56332fOA01.A0C("event_type", "invalid_send_redirect_event");
        A03(c56332fOA01, C18O.A0g(threadKey), strA00);
        c56332fOA01.A0E(null);
        A02(c56332fOA01, threadKey);
        c56332fOA01.A0C("entry_point", null);
        c56332fOA01.A0F(mapA03);
        c56332fOA01.Beo();
    }

    public final void A0H(ThreadKey threadKey, String str, boolean z) {
        C24750yX.A0I(threadKey, str);
        String strA00 = AbstractC139746gP.A00(threadKey);
        if (strA00 != null) {
            C56332fO c56332fOA01 = A01(this);
            if (C0JZ.A00(c56332fOA01)) {
                c56332fOA01.A0C("event_type", z ? "secret_conversation_post_cutover_thread_banner_v2_learn_more_cta_click_event" : "secret_conversation_pre_cutover_thread_banner_learn_more_cta_click_event");
                A03(c56332fOA01, str, strA00);
                A02(c56332fOA01, threadKey);
                c56332fOA01.A0E(Boolean.valueOf(z));
                c56332fOA01.Beo();
            }
        }
    }

    public final void A0I(ThreadKey threadKey, boolean z) {
        C24750yX.A0G(threadKey, 0);
        String strA00 = AbstractC139746gP.A00(threadKey);
        if (strA00 != null) {
            C56332fO c56332fOA01 = A01(this);
            if (C0JZ.A00(c56332fOA01)) {
                c56332fOA01.A0C("event_type", z ? "secret_conversation_pre_cutover_thread_banner_other_chat_cta_click_event" : "secret_conversation_open_thread_banner_cta_click_event");
                A03(c56332fOA01, C18O.A0g(threadKey), strA00);
                A02(c56332fOA01, threadKey);
                c56332fOA01.Beo();
            }
        }
    }
}
