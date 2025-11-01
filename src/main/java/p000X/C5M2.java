package p000X;

import android.graphics.drawable.Drawable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5M2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5M2 implements InterfaceC162197iL {
    public final Drawable A00;

    @NeverInline
    public C5M2(Drawable drawable) {
        C24750yX.A0G(drawable, 1);
        this.A00 = drawable;
    }

    @Override // p000X.InterfaceC162197iL
    public String Aei() {
        return "DrawableImageSource";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj != null) {
            return C24750yX.areEqual(this.A00, ((C5M2) obj).A00);
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.fresco.vito.source.DrawableImageSource");
        throw C0RU.createAndThrow();
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DrawableImageSource(drawable=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
