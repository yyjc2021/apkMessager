package p000X;

/* renamed from: X.4e3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95754e3 {
    public final void A00(String str, String str2) {
        C95774e5 c95774e5 = AbstractC95744e2.A00;
        if (!str.startsWith("sup:")) {
            str = AbstractC10760Rg.A0Z("sup:", str);
        }
        C24750yX.A0G(str, 0);
        if (C18960nH.A01.BYv(3) || !c95774e5.A00) {
            return;
        }
        C18960nH.A0F(str, str2);
    }

    public final void A01(String str, String str2) {
        C24750yX.A0G(str2, 1);
        if (!C24750yX.A0W("sup:", 1, str)) {
            str = AbstractC10760Rg.A0Z("sup:", str);
        }
        C24750yX.A0G(str, 0);
    }

    public final void A02(String str, String str2, Throwable th) {
        if (!C24750yX.A0W("sup:", 1, str)) {
            str = AbstractC10760Rg.A0Z("sup:", str);
        }
        C24750yX.A0G(str, 0);
        C18960nH.A0I(str, str2, th);
    }

    public final void A03(String str, Throwable th) {
        String strA0Z = C24750yX.A0W("sup:", 1, "sup:BaseBitrateLadderProvider") ? "sup:BaseBitrateLadderProvider" : AbstractC10760Rg.A0Z("sup:", "sup:BaseBitrateLadderProvider");
        C24750yX.A0G(strA0Z, 0);
        C18960nH.A0H(strA0Z, str, th);
    }
}
