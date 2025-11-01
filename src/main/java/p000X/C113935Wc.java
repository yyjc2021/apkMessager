package p000X;

import com.facebook.stickers.model.Sticker;

/* renamed from: X.5Wc */
/* loaded from: classes4.dex */
public final class C113935Wc extends AbstractC187088rA {
    public final Sticker A00;
    public final Boolean A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final InterfaceC21902AcM A05;

    public C113935Wc(C6FP c6fp) {
        super(c6fp);
        this.A05 = C5W3.A0O;
        String str = c6fp.A03;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        this.A03 = str;
        this.A04 = c6fp.A04;
        this.A00 = c6fp.A00;
        this.A02 = c6fp.A02;
        this.A01 = c6fp.A01;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        return new C6FP(this);
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C113935Wc;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A05;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C113935Wc) {
                C113935Wc c113935Wc = (C113935Wc) obj;
                if (!C24750yX.areEqual(this.A03, c113935Wc.A03) || !C24750yX.areEqual(this.A04, c113935Wc.A04) || !C24750yX.areEqual(this.A00, c113935Wc.A00) || !C24750yX.areEqual(this.A02, c113935Wc.A02) || !C24750yX.areEqual(this.A01, c113935Wc.A01) || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A03, super.hashCode() * 31);
        String str = this.A04;
        if (str == null) {
            str = "";
        }
        int iA042 = (AnonymousClass001.A04(str, iA04) + AnonymousClass001.A03(this.A00)) * 31;
        String str2 = this.A02;
        return AbstractC93734aB.A05(str2 != null ? str2 : "", iA042);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        return AbstractC10760Rg.A0y("[StickerMessage stickerId=", this.A03, " super=", super.toString(), ']');
    }
}
