package p000X;

import android.graphics.Bitmap;

/* renamed from: X.BVh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23968BVh extends C0JW implements InterfaceC30043E6g {
    public Bitmap A00;
    public BTS A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23968BVh) {
                C23968BVh c23968BVh = (C23968BVh) obj;
                if (!C24750yX.areEqual(this.A01, c23968BVh.A01) || !C24750yX.areEqual(this.A00, c23968BVh.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }
}
