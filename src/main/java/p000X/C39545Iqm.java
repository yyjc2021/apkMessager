package p000X;

import android.graphics.Bitmap;

/* renamed from: X.Iqm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39545Iqm extends J14 {
    public Bitmap A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39545Iqm) && C24750yX.areEqual(this.A00, ((C39545Iqm) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PhotoBitmapReady(bitmap=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
