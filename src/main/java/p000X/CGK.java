package p000X;

import com.facebook.stickers.model.Sticker;

/* loaded from: classes6.dex */
public final class CGK extends CQ3 {
    public final int A00;
    public final Sticker A01;
    public final COR A02;

    public CGK(Sticker sticker, COR cor, int i) {
        C24750yX.A0G(sticker, 1);
        this.A01 = sticker;
        this.A02 = cor;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CGK) {
                CGK cgk = (CGK) obj;
                if (!C24750yX.areEqual(this.A01, cgk.A01) || this.A02 != cgk.A02 || this.A00 != cgk.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, C18N.A06(this.A01)) + this.A00;
    }
}
