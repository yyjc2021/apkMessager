package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* renamed from: X.5CX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5CX implements E7D {
    public Drawable A00;
    public Uri A01;
    public String A02;
    public boolean A03;

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(e7d, 0), C5CX.class)) {
            return false;
        }
        C5CX c5cx = (C5CX) e7d;
        return C24750yX.areEqual(this.A01, c5cx.A01) && C24750yX.areEqual(this.A00, c5cx.A00);
    }
}
