package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.33S, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33S extends C1H4 {
    public FbUserSession A00;
    public String A01;
    public String A02;
    public static final long A03 = Double.doubleToRawLongBits(8.0d);
    public static final long A04 = Double.doubleToRawLongBits(12.0d);
    public static final long A06 = Double.doubleToRawLongBits(2.0d);
    public static final long A07 = Double.doubleToRawLongBits(16.0d);
    public static final long A05 = Double.doubleToRawLongBits(20.0d);

    public static final C2GF A05(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, InterfaceC881248q interfaceC881248q) {
        C2GG c2ggA05 = C2GF.A05(interfaceC881248q.AgU());
        c2ggA05.A2S(c45761zk.A05(enumC34131dQ, EnumC45771zl.SIZE_16));
        long j = A07;
        c2ggA05.A1J(C2H6.A00(interfaceC881248q.BAl(), j));
        c2ggA05.A19(C2H6.A00(interfaceC881248q.BAl(), j));
        c2ggA05.A0G();
        c2ggA05.A0D();
        C2GF c2gf = c2ggA05.A00;
        C24750yX.A0C(c2gf);
        return c2gf;
    }

    public static final C9NZ A06(String str, boolean z) {
        Integer num = C0RG.A15;
        Integer num2 = C0RG.A0h;
        C29Y c29y = C29X.A02;
        return new C9NZ(C61682qx.A00(new C29X(null, new C61692qy(C0RG.A00, C28u.CENTER, 1)), C0RG.A1G, 0, z ? A06 : Double.doubleToRawLongBits(0.0d)), C29W.A08, str, num, num2, 1, true);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws JSONException {
        C1GB c479929i;
        C1GB c1gbA0m;
        EnumC34131dQ enumC34131dQ;
        C24750yX.A0G(c479229a, 0);
        boolean zA1V = C18N.A1V(C1DO.A0A, C1CO.A08(), 36321155443344730L);
        C41681s6 c41681s6 = c479229a.A06;
        boolean zA00 = AbstractC36591Ha2.A00(C41681s6.A00(c41681s6));
        C2H0 c2h0 = (!zA1V ? zA00 : !zA00) ? C2H0.LTR : C2H0.RTL;
        String str = this.A02;
        if (str == null || str.length() == 0) {
            String str2 = this.A01;
            if (str2 == null || str2.length() == 0) {
                return new C479929i();
            }
            C28u c28u = C28u.FLEX_END;
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A01;
            C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
            Integer num2 = C0RG.A0C;
            C29X c29xA01 = C61692qy.A01(C61672qw.A00(C61672qw.A00(C61692qy.A01(C61672qw.A00(c29xA00, num2, 0.0f, 1), C0RG.A0D, "show_overlay_text_time_duration", 2), C0RG.A00, 100.0f, 0), num, 100.0f, 0), C0RG.A0Y, C2GD.RELATIVE, 1);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
            C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA01, num2, 1, jDoubleToRawLongBits), C0RG.A0N, 1, jDoubleToRawLongBits);
            long j = A04;
            C29X c29xA012 = C61692qy.A01(C61682qx.A00(C61682qx.A00(c29xA002, C0RG.A1G, 0, j), C0RG.A02, 0, j), num2, c2h0, 1);
            Integer num3 = C0RG.A0j;
            C29X c29xA013 = C61692qy.A01(c29xA012, num3, true, 2);
            C2H4 c2h4A00 = C1GB.A00(c41681s6);
            C29X c29xA014 = C61692qy.A01(C61692qy.A01(C61682qx.A00(C61672qw.A00(C61672qw.A00(null, num, 1.0f, 1), num2, 0.0f, 1), C0RG.A03, 0, A03), num2, c2h0, 1), num3, true, 2);
            C41681s6 c41681s62 = c2h4A00.A00;
            C2H4 c2h4A002 = C1GB.A00(c41681s62);
            c2h4A002.A00(A06(str2, false));
            c2h4A00.A00(C2H5.A0d(c41681s62, c2h4A002, c29xA014));
            return C2H5.A0h(c41681s6, c2h4A00, c29xA013, c28u);
        }
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            JSONArray jSONArray = jSONObjectA18.getJSONArray("reaction_icons_sorted");
            C24750yX.A0F(jSONArray);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = jSONArray.getString(i);
                if ("like".equals(string)) {
                    enumC34131dQ = arrayListA0t.isEmpty() ? EnumC34131dQ.A6B : EnumC34131dQ.A4i;
                } else if ("love".equals(string)) {
                    enumC34131dQ = arrayListA0t.isEmpty() ? EnumC34131dQ.A4o : EnumC34131dQ.A4p;
                } else if ("haha".equals(string)) {
                    enumC34131dQ = arrayListA0t.isEmpty() ? EnumC34131dQ.A4C : EnumC34131dQ.A4D;
                }
                arrayListA0t.add(enumC34131dQ);
            }
            String string2 = jSONObjectA18.getString("reactions");
            String string3 = jSONObjectA18.getString("views");
            C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
            if ((arrayListA0t.isEmpty() || string2 == null) && string3 == null) {
                return new C479929i();
            }
            C28u c28u2 = C28u.FLEX_END;
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
            C29Y c29y2 = C29X.A02;
            C29X c29xA015 = C61692qy.A01(null, C0RG.A0D, "show_social_proof_info", 2);
            Integer num4 = C0RG.A00;
            C29X c29xA003 = C61672qw.A00(c29xA015, num4, 100.0f, 0);
            Integer num5 = C0RG.A01;
            C29X c29xA004 = C61672qw.A00(c29xA003, num5, 100.0f, 0);
            C2GD c2gd = C2GD.RELATIVE;
            Integer num6 = C0RG.A0Y;
            C29X c29xA016 = C61692qy.A01(c29xA004, num6, c2gd, 1);
            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(0.0d);
            Integer num7 = C0RG.A0C;
            C29X c29xA005 = C61682qx.A00(c29xA016, num7, 1, jDoubleToRawLongBits2);
            Integer num8 = C0RG.A0N;
            C29X c29xA006 = C61682qx.A00(c29xA005, num8, 1, jDoubleToRawLongBits2);
            long j2 = A04;
            C29X c29xA017 = C61692qy.A01(C61682qx.A00(C61682qx.A00(c29xA006, C0RG.A1G, 0, j2), C0RG.A02, 0, j2), num7, c2h0, 1);
            Integer num9 = C0RG.A0j;
            C29X c29xA018 = C61692qy.A01(c29xA017, num9, true, 2);
            C2H4 c2h4A003 = C1GB.A00(c41681s6);
            if (arrayListA0t.isEmpty() || string2 == null) {
                c479929i = new C479929i();
            } else {
                C29X c29xA019 = C61692qy.A01(C61692qy.A01(C61682qx.A00(C61682qx.A00(C61692qy.A01(C61672qw.A00(C61672qw.A00(null, num4, 100.0f, 0), num5, 100.0f, 0), num6, c2gd, 1), num7, 1, jDoubleToRawLongBits2), num8, 1, jDoubleToRawLongBits2), num7, c2h0, 1), num9, true, 2);
                C41681s6 c41681s63 = c2h4A003.A00;
                C2H4 c2h4A004 = C1GB.A00(c41681s63);
                C29X c29xA0110 = C61692qy.A01(C61692qy.A01(C61682qx.A00(C61672qw.A00(C61672qw.A00(null, num5, 0.0f, 1), num7, 0.0f, 1), C0RG.A03, 0, A03), num7, c2h0, 1), num9, true, 2);
                C41681s6 c41681s64 = c2h4A004.A00;
                C2H4 c2h4A005 = C1GB.A00(c41681s64);
                if (c2h0 == C2H0.LTR) {
                    Iterator it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                        c2h4A005.A00(A05((EnumC34131dQ) it.next(), c45761zk, c2h4A005));
                    }
                } else {
                    for (int size = arrayListA0t.size() - 1; -1 < size; size--) {
                        c2h4A005.A00(A05((EnumC34131dQ) arrayListA0t.get(size), c45761zk, c2h4A005));
                    }
                }
                c2h4A005.A00(A06(string2, true));
                c2h4A004.A00(C2H5.A0Y(c41681s64, c2h4A005, c29xA0110));
                c479929i = C2H5.A0m(c41681s63, c2h4A004, c29xA019, c28u2, enumC49622Gn);
            }
            c2h4A003.A00(c479929i);
            if (string3 == null) {
                c1gbA0m = new C479929i();
            } else {
                EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_END;
                C29X c29xA0111 = C61692qy.A01(C61692qy.A01(C61682qx.A00(C61682qx.A00(C61692qy.A01(C61672qw.A00(C61672qw.A00(null, num4, 100.0f, 0), num5, 100.0f, 0), num6, c2gd, 1), num7, 1, jDoubleToRawLongBits2), num8, 1, jDoubleToRawLongBits2), num7, c2h0, 1), num9, true, 2);
                C41681s6 c41681s65 = c2h4A003.A00;
                C2H4 c2h4A006 = C1GB.A00(c41681s65);
                C29X c29xA0112 = C61692qy.A01(C61692qy.A01(C61682qx.A00(C61672qw.A00(C61672qw.A00(null, num5, 0.0f, 1), num7, 0.0f, 1), C0RG.A03, 0, A03), num7, c2h0, 1), num9, true, 2);
                C41681s6 c41681s66 = c2h4A006.A00;
                C2H4 c2h4A007 = C1GB.A00(c41681s66);
                C2GG c2ggA05 = C2GF.A05(c2h4A007.A00);
                c2ggA05.A2S(c45761zk.A04(EnumC34131dQ.A5m));
                c2ggA05.A2P(-1);
                long j3 = A05;
                c2ggA05.A1J(C2H6.A00(AbstractC480329m.A01(c2h4A007), j3));
                c2ggA05.A19(C2H6.A00(AbstractC480329m.A01(c2h4A007), j3));
                c2ggA05.A0G();
                c2ggA05.A0D();
                C2GF c2gf = c2ggA05.A00;
                C24750yX.A0C(c2gf);
                c2h4A007.A00(c2gf);
                c2h4A007.A00(A06(string3, false));
                c2h4A006.A00(C2H5.A0Y(c41681s66, c2h4A007, c29xA0112));
                c1gbA0m = C2H5.A0m(c41681s65, c2h4A006, c29xA0111, c28u2, enumC49622Gn2);
            }
            c2h4A003.A00(c1gbA0m);
            return C2H5.A0m(c41681s6, c2h4A003, c29xA018, c28u2, enumC49622Gn);
        } catch (JSONException unused) {
            return new C479929i();
        }
    }
}
