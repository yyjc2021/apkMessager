package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.6EA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6EA extends AbstractC187088rA {
    public final Photo A00;
    public final String A01;
    public final InterfaceC21902AcM A02;

    public C6EA(C130826Dm c130826Dm) {
        super(c130826Dm);
        this.A02 = C5W3.A0N;
        this.A00 = c130826Dm.A00;
        this.A01 = c130826Dm.A01;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C130826Dm c130826Dm = new C130826Dm(this);
        c130826Dm.A00 = this.A00;
        c130826Dm.A01 = this.A01;
        return c130826Dm;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C6EA;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A02;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C6EA) {
                C6EA c6ea = (C6EA) obj;
                if (!C24750yX.areEqual(this.A00, c6ea.A00) || !C24750yX.areEqual(this.A01, c6ea.A01) || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        return AnonymousClass002.A03(this.A00, super.hashCode() * 31) + C18P.A06(this.A01);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        return AbstractC10760Rg.A0y("[StickerAssetMessage photoUri=", this.A00.A0G, ", super=", super.toString(), ']');
    }
}
