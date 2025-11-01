package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.6Dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130856Dp extends C79K {
    public final InterfaceC1519178w A00;
    public final EnumC130866Dq A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final InterfaceC21902AcM A05;

    public C130856Dp(C6FR c6fr) {
        super(c6fr);
        this.A05 = C5W3.A02;
        String str = c6fr.A02;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A02 = str;
        EnumC130866Dq enumC130866Dq = c6fr.A01;
        if (enumC130866Dq == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A01 = enumC130866Dq;
        this.A00 = c6fr.A00;
        this.A03 = c6fr.A03;
        this.A04 = c6fr.A04;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        return new C6FR(this);
    }

    @Override // p000X.C79K, p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return (obj instanceof C130856Dp) && super.A06(obj);
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A05;
    }

    @Override // p000X.C79K, p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C130856Dp) {
                C130856Dp c130856Dp = (C130856Dp) obj;
                if (!C24750yX.areEqual(this.A02, c130856Dp.A02) || this.A01 != c130856Dp.A01 || !C24750yX.areEqual(this.A00, c130856Dp.A00) || !C24750yX.areEqual(this.A03, c130856Dp.A03) || this.A04 != c130856Dp.A04 || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C79K, p000X.AbstractC187088rA
    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A02, super.hashCode() * 31))) + C18P.A06(this.A03)) * 31, this.A04);
    }

    @Override // p000X.C79K, p000X.AbstractC187088rA
    public String toString() {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("[AdminMessage text=%s super=%s]", this.A02, super.toString());
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }
}
