package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.D5g */
/* loaded from: classes6.dex */
public final class C27806D5g {
    public InterfaceC12540aG A00;

    public static final C2ON A00(String str) {
        for (C2ON c2on : C2ON.values()) {
            if (str != null && C24750yX.areEqual(c2on.name(), str)) {
                return c2on;
            }
        }
        return C2ON.A0x;
    }

    public static void A01(C62112rg c62112rg, String str, String str2) {
        c62112rg.A0I("screen_type");
        c62112rg.A5q(CNF.JTBD, "section_name");
        c62112rg.A7f("extra_section_name", str);
        c62112rg.A5q(A00(str2), "entry_point");
        c62112rg.A5q(CNE.UGC, "agent_creation_type");
        c62112rg.A0E("is_bloks");
        c62112rg.Beo();
    }

    public void A02(Integer num, String str, String str2, String str3, String str4) {
        C24750yX.A0G(str2, 2);
        C62112rg c62112rgA0A = C18O.A0A(this.A00, "messenger_ai_home_agent_click");
        if (c62112rgA0A.isSampled()) {
            AbstractC22361AkM.A19(c62112rgA0A, num != null ? C18O.A0b(num) : null, str2, str);
            A01(c62112rgA0A, str3, str4);
        }
    }

    @NeverInline
    public void A03(Integer num, String str, String str2, String str3, String str4) {
        C24750yX.A0G(str2, 2);
        C62112rg c62112rgA0A = C18O.A0A(this.A00, "messenger_ai_home_agent_impression");
        if (c62112rgA0A.isSampled()) {
            AbstractC22361AkM.A19(c62112rgA0A, num != null ? C18O.A0b(num) : null, str2, str);
            A01(c62112rgA0A, str3, str4);
        }
    }

    public void A04(String str) {
        C62112rg c62112rgA0A = C18O.A0A(this.A00, "messenger_ai_home_screen_shown");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A0E("is_bloks");
            AbstractC22356AkH.A16(A00(str), c62112rgA0A);
        }
    }

    public void A05(String str) {
        C62112rg c62112rgA0A = C18O.A0A(this.A00, C18M.A00(1616));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(A00(str), "entry_point");
            c62112rgA0A.A0E("is_bloks");
            c62112rgA0A.Beo();
        }
    }

    public void A06(String str, String str2) {
        C24750yX.A0G(str, 0);
        C62112rg c62112rgA0A = C18O.A0A(this.A00, C18M.A00(1615));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("extra_section_name", str);
            c62112rgA0A.A5q(A00(str2), "entry_point");
            c62112rgA0A.A0E("is_bloks");
            c62112rgA0A.Beo();
        }
    }
}
