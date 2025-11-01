package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.6EW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6EW extends AbstractC187088rA {
    public final Drawable A00;
    public final C7ZR A01;
    public final String A02;
    public final InterfaceC21902AcM A03;

    public C6EW(C7MA c7ma) {
        super(c7ma);
        this.A03 = C5W3.A0D;
        this.A02 = c7ma.A02;
        this.A00 = c7ma.A00;
        C7ZR c7zr = c7ma.A01;
        if (c7zr == null) {
            throw C18N.A0j();
        }
        this.A01 = c7zr;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C7MA c7ma = new C7MA(this);
        c7ma.A02 = this.A02;
        c7ma.A00 = this.A00;
        c7ma.A01 = this.A01;
        return c7ma;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C6EW;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A03;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C6EW) {
                C6EW c6ew = (C6EW) obj;
                if (!C24750yX.areEqual(this.A02, c6ew.A02) || !C24750yX.areEqual(this.A00, c6ew.A00) || !C24750yX.areEqual(this.A01, c6ew.A01) || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + C18P.A06(this.A02)) * 31;
        Drawable drawable = this.A00;
        return C18N.A07(this.A01, (iHashCode + (drawable != null ? drawable.hashCode() : 0)) * 31);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[LocalHotLikeMessage emojiString=");
        sbA0k.append(this.A02);
        sbA0k.append(", drawable=");
        AbstractC93764aE.A1C(sbA0k, this.A00);
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
