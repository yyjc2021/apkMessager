package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.TeS */
/* loaded from: classes11.dex */
public final class C58887TeS implements InterfaceC162087iA {
    public final C273418w A00 = C273518x.A00(131977);

    /* JADX WARN: Removed duplicated region for block: B:79:0x0103  */
    @Override // p000X.InterfaceC162087iA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean CtB(C51K c51k) {
        boolean z;
        String string;
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01()) {
            return false;
        }
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C5PQ c5pq = (C5PQ) C273418w.A0D(this.A00);
        if (C18N.A1X(C1CO.A0B(fbUserSessionA02, 0), 36323629343986021L)) {
            TTn tTn = new TTn(fbUserSessionA02, C5PQ.A00(c5pq), "settings_report", "SCHEDULED_WORKER");
            tTn.A05("legacy_table_source", "messenger_legacy_chat_head_events");
            C1A9 c1a9 = (C1A9) C272118f.A01(66220);
            L77 l77 = (L77) C272118f.A01(65777);
            boolean z2 = false;
            boolean zA06 = c1a9.A06(25, false);
            Boolean bool = (Boolean) AbstractC93754aD.A0l(98399);
            boolean zBooleanValue = bool.booleanValue();
            boolean zA0B = l77.A0B();
            if (zBooleanValue && zA0B) {
                z2 = true;
            }
            tTn.A05("settings_turned_on", bool.toString());
            String strA00 = ECE.A00(191);
            Boolean boolValueOf = Boolean.valueOf(zA0B);
            if (boolValueOf != null) {
                tTn.A05(strA00, boolValueOf.toString());
            }
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            if (boolValueOf2 != null) {
                tTn.A05("enabled", boolValueOf2.toString());
            }
            Boolean bool2 = (Boolean) AbstractC93754aD.A0l(66210);
            if (bool2 != null) {
                tTn.A05("permitted", bool2.toString());
            }
            Boolean boolValueOf3 = Boolean.valueOf(zA06);
            if (boolValueOf3 != null) {
                tTn.A05("HAS_CHAT_HEADS_GK", boolValueOf3.toString());
            }
            tTn.A03();
        }
        if (!AbstractC56224RyX.A1R()) {
            return true;
        }
        LCG lcg = (LCG) C273418w.A0D(c5pq.A00);
        C2R7 c2r7 = new C2R7(C18M.A00(1080));
        C1A9 c1a92 = (C1A9) C272118f.A01(66220);
        L77 l772 = (L77) C272118f.A01(65777);
        boolean zA062 = c1a92.A06(25, false);
        InterfaceC12750aj interfaceC12750aj = lcg.A02;
        Object obj = interfaceC12750aj.get();
        if (AnonymousClass001.A1U(interfaceC12750aj.get())) {
            z = l772.A0B();
        }
        c2r7.A0G("HAS_CHAT_HEADS_GK", zA062);
        Object obj2 = lcg.A03.get();
        C24750yX.A0C(obj2);
        c2r7.A0G("permitted", AnonymousClass001.A1U(obj2));
        c2r7.A0E("enabled", z ? "true" : "false");
        if (obj == null || (string = obj.toString()) == null) {
            string = "Null";
        }
        c2r7.A0E("settings_turned_on", string);
        c2r7.A0E(ECE.A00(191), l772.A0B() ? "true" : "false");
        LCG.A01(c2r7, lcg);
        FbSharedPreferences fbSharedPreferences = lcg.A01;
        C28051Cd c28051Cd = C24N.A06;
        if (fbSharedPreferences.Ac7(c28051Cd, false)) {
            return true;
        }
        C18N.A1I(fbSharedPreferences.edit(), c28051Cd, true);
        return true;
    }
}
