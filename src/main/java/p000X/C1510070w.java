package p000X;

import com.facebook.stickers.model.Sticker;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.70w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1510070w implements InterfaceC21900AcK {
    public final Sticker A00;

    public C1510070w() {
        this.A00 = null;
    }

    @NeverInline
    public C1510070w(C157037Xp c157037Xp) {
        this.A00 = c157037Xp.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C1510070w) && C24750yX.areEqual(this.A00, ((C1510070w) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }
}
