package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NLB {
    public final C273418w A00 = AbstractC93734aB.A0d();

    public static void A00(C0Ma c0Ma, long j) {
        c0Ma.A00.A69("client_time", Integer.valueOf((int) j));
        c0Ma.A0C("entry_point", "marketplace_banner");
    }

    public static void A01(C0Ma c0Ma, EnumC46671MKx enumC46671MKx, McomThreadIds mcomThreadIds) {
        c0Ma.A0A("is_other_profile_test", false);
        c0Ma.A00.A69("other_profile_id", Integer.valueOf(mcomThreadIds.A00));
        c0Ma.A0C("other_profile_type", enumC46671MKx.mString);
        c0Ma.A0C("product", EnumC46670MKw.NMOR_MESSAGING_COMMERCE.mString);
        c0Ma.A0C("session_id", mcomThreadIds.A06);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0071 A[LOOP:0: B:51:0x006b->B:53:0x0071, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(FbUserSession fbUserSession, ML0 ml0, ML2 ml2, McomThreadIds mcomThreadIds, ImmutableMap immutableMap, String str) {
        C56332fO c56332fOA0I;
        ML0 ml02;
        Iterator itA15;
        C18O.A1M(fbUserSession, 0, mcomThreadIds);
        EnumC46671MKx enumC46671MKx = EnumC46671MKx.PROFILE;
        int iOrdinal = ml0.ordinal();
        if (iOrdinal == 0) {
            c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC93754aD.A0K(), "em_mkt_flows_init"), 46);
            if (!C0JZ.A00(c56332fOA0I)) {
                return;
            }
            A00(c56332fOA0I, C273418w.A00(this.A00));
            ml02 = ML0.INIT;
        } else {
            if (iOrdinal == 1) {
                c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC93754aD.A0K(), "em_mkt_flows_click"), 44);
                if (C0JZ.A00(c56332fOA0I)) {
                    A00(c56332fOA0I, C273418w.A00(this.A00));
                    c56332fOA0I.A0C(TraceFieldType.AdhocEventName, ML0.CLICK.mString);
                    AbstractC44815L6u.A19(c56332fOA0I, ml2, str);
                    A01(c56332fOA0I, enumC46671MKx, mcomThreadIds);
                    String str2 = mcomThreadIds.A04;
                    C24750yX.A0C(str2);
                    String str3 = mcomThreadIds.A01;
                    String str4 = mcomThreadIds.A02;
                    C24750yX.A0C(str4);
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    jSONObjectA15.put("message_thread_id", str2);
                    jSONObjectA15.put("invoice_id", str3);
                    jSONObjectA15.put("listing_inventory_type", str4);
                    if (immutableMap != null && !immutableMap.isEmpty()) {
                        itA15 = ECH.A15(immutableMap);
                        while (itA15.hasNext()) {
                            AbstractC44813L6s.A1C(itA15, jSONObjectA15);
                        }
                    }
                    c56332fOA0I.A0C("em_mkt_extra_data", C24750yX.A03(jSONObjectA15));
                    c56332fOA0I.Beo();
                }
                return;
            }
            InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
            if (iOrdinal != 3) {
                c56332fOA0I = ECF.A0I(C18O.A0A(interfaceC12540aGA0K, "em_mkt_flows_fail"), 45);
                if (!C0JZ.A00(c56332fOA0I)) {
                    return;
                }
                A00(c56332fOA0I, C273418w.A00(this.A00));
                ml02 = ML0.FAIL;
            } else {
                c56332fOA0I = ECF.A0I(C18O.A0A(interfaceC12540aGA0K, "em_mkt_flows_success"), 47);
                if (!C0JZ.A00(c56332fOA0I)) {
                    return;
                }
                A00(c56332fOA0I, C273418w.A00(this.A00));
                ml02 = ML0.SUCCESS;
            }
        }
        c56332fOA0I.A0C(TraceFieldType.AdhocEventName, ml02.mString);
        AbstractC44815L6u.A19(c56332fOA0I, ml2, str);
        A01(c56332fOA0I, enumC46671MKx, mcomThreadIds);
        String str22 = mcomThreadIds.A04;
        C24750yX.A0C(str22);
        String str32 = mcomThreadIds.A01;
        String str42 = mcomThreadIds.A02;
        C24750yX.A0C(str42);
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        jSONObjectA152.put("message_thread_id", str22);
        jSONObjectA152.put("invoice_id", str32);
        jSONObjectA152.put("listing_inventory_type", str42);
        if (immutableMap != null) {
            itA15 = ECH.A15(immutableMap);
            while (itA15.hasNext()) {
            }
        }
        c56332fOA0I.A0C("em_mkt_extra_data", C24750yX.A03(jSONObjectA152));
        c56332fOA0I.Beo();
    }
}
