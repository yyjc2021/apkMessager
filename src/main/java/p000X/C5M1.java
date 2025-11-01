package p000X;

import android.graphics.Bitmap;

/* renamed from: X.5M1 */
/* loaded from: classes4.dex */
public final class C5M1 implements InterfaceC162197iL {
    public final Bitmap A00;

    public C5M1(Bitmap bitmap) {
        this.A00 = bitmap;
    }

    @Override // p000X.InterfaceC162197iL
    public String Aei() {
        return "BitmapImageSource";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
            return false;
        }
        Bitmap bitmap = this.A00;
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.fresco.vito.source.BitmapImageSource");
        return C24750yX.areEqual(bitmap, ((C5M1) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BitmapImageSource(bitmap=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
