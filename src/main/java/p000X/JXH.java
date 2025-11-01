package p000X;

import android.content.Context;
import java.util.Set;

/* loaded from: classes8.dex */
public final class JXH {
    public static final Set A09 = AnonymousClass001.A0y(new String[]{"zero_fup_interstitial", "freemium_fup_interstitial", "freemium_non_dismissible_fup_interstitial"});
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public L0J A08;

    public C39295IlT A00(String str, String str2, String str3, boolean z) {
        if (!AbstractC93734aB.A0t(this.A05).A07(A09)) {
            return null;
        }
        C0M4 c0m4 = this.A05;
        String str4 = "zero_fup_interstitial";
        if (!AbstractC93734aB.A0t(c0m4).A06("zero_fup_interstitial")) {
            str4 = "freemium_fup_interstitial";
            if (!AbstractC93734aB.A0t(c0m4).A05("freemium_fup_interstitial")) {
                str4 = "freemium_non_dismissible_fup_interstitial";
                if (!AbstractC93734aB.A0t(c0m4).A05("freemium_non_dismissible_fup_interstitial")) {
                    str4 = "";
                }
            }
        }
        C36881iW c36881iW = (C36881iW) this.A06.get();
        C24750yX.A0G(c36881iW, 2);
        C39295IlT c39295IlT = new C39295IlT(str3, true, true);
        c39295IlT.A01();
        c39295IlT.A02(c36881iW, str);
        c39295IlT.A5J("interstitial_type", str4);
        c39295IlT.A03("is_interstitial_shown", z);
        c39295IlT.A5J("zr_status", c36881iW.A0I(C36881iW.A02(), ""));
        if (str2 == null) {
            return c39295IlT;
        }
        c39295IlT.A5J("location", str2);
        return c39295IlT;
    }
}
