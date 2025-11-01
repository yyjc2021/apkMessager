package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class EN0 {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final PrivacyContext A01;

    public EN0() {
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "FBLegacyBroker");
        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
        this.A01 = privacyContextNewPrivacyContextWithTransportKeyNative;
    }

    public static void A00(C62112rg c62112rg, ThreadKey threadKey, String str) {
        c62112rg.A7f(TraceFieldType.RequestID, str);
        HashMap map = new HashMap();
        map.put("mailbox_type", Integer.toString(C5SD.A00(threadKey)));
        map.put("is_group_invite", Boolean.toString(threadKey.A11()));
        c62112rg.A6Z("extra_data_map", map);
        c62112rg.Beo();
    }

    public final void A01(C39A c39a, EnumC28011By enumC28011By, ImmutableList immutableList, String str, int i) {
        C18P.A1J(c39a, enumC28011By);
        C18O.A1O(immutableList, 4, str);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1574));
        if (c62112rgA0A.isSampled()) {
            int iA00 = EN1.A00(enumC28011By);
            c62112rgA0A.A5q(c39a, "entry_point");
            c62112rgA0A.A6X("actioned_unread_thread_count", ECH.A0t(c62112rgA0A, C18N.A0l(immutableList.size()), "actioned_thread_count", i));
            C62112rg.A07(c62112rgA0A, "action", 4);
            C62112rg.A07(c62112rgA0A, "folder", iA00);
            c62112rgA0A.A7f(TraceFieldType.RequestID, str);
            c62112rgA0A.Beo();
        }
    }

    public final void A02(C39A c39a, EnumC28011By enumC28011By, String str, int i, int i2, int i3) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1575));
        if (c62112rgA0A.isSampled()) {
            int iA00 = EN1.A00(enumC28011By);
            c62112rgA0A.A5q(c39a, "entry_point");
            c62112rgA0A.A6X("actioned_unread_thread_count", ECH.A0t(c62112rgA0A, C18N.A0l(i2), "actioned_thread_count", i3));
            C62112rg.A07(c62112rgA0A, "action", i);
            C62112rg.A07(c62112rgA0A, "folder", iA00);
            c62112rgA0A.A7f(TraceFieldType.RequestID, str);
            c62112rgA0A.Beo();
        }
    }

    public final void A03(EnumC28011By enumC28011By, ThreadKey threadKey, String str) {
        C18Q.A0W(threadKey, enumC28011By, str);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "message_requests_info_banner_shown");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7h(EN1.A02(enumC28011By, threadKey), "thread");
            c62112rgA0A.A0F("action");
            c62112rgA0A.A7f(TraceFieldType.RequestID, str);
            c62112rgA0A.Beo();
        }
    }

    public final void A04(EnumC28011By enumC28011By, ThreadKey threadKey, String str, int i) {
        C24750yX.A0I(threadKey, enumC28011By);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1582));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7h(EN1.A02(enumC28011By, threadKey), "thread");
            C62112rg.A07(c62112rgA0A, "action", i);
            A00(c62112rgA0A, threadKey, str);
        }
    }

    public final void A05(EnumC28011By enumC28011By, ThreadKey threadKey, String str, int i) {
        C18P.A1J(enumC28011By, str);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1583));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7h(EN1.A02(enumC28011By, threadKey), "thread");
            C62112rg.A07(c62112rgA0A, "action", i);
            A00(c62112rgA0A, threadKey, str);
        }
    }

    public final void A06(ThreadKey threadKey, String str, int i, int i2, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1573));
        if (c62112rgA0A.isSampled()) {
            EnumC28011By enumC28011ByA00 = str != null ? EnumC28011By.A00(str) : EnumC28011By.A0S;
            long jA0w = threadKey != null ? threadKey.A0w() : -1L;
            C30594ETv c30594ETv = new C30594ETv();
            c30594ETv.A06("fbid", Long.valueOf(jA0w));
            AbstractC22352AkD.A1A(EN1.A01(threadKey), c30594ETv);
            AbstractC165607oQ.A1I(c30594ETv, "folder", EN1.A00(enumC28011ByA00));
            C30597ETy c30597ETy = new C30597ETy();
            AbstractC165607oQ.A1I(c30597ETy, "media_type", z ? 1 : 0);
            AbstractC165607oQ.A1I(c30597ETy, "from_state", i);
            AbstractC165607oQ.A1I(c30597ETy, "to_state", i2);
            c62112rgA0A.A7h(c30597ETy, "data");
            AbstractC93744aC.A19(c30594ETv, c62112rgA0A);
        }
    }
}
