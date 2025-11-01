package p000X;

import android.net.Uri;

/* renamed from: X.0dW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14390dW extends AbstractC18500mL {
    public AbstractC18500mL[] A00;

    @Override // p000X.AbstractC18500mL
    public boolean A01(Uri uri) {
        if (uri == null) {
            return false;
        }
        for (AbstractC18500mL abstractC18500mL : this.A00) {
            if (!abstractC18500mL.A01(uri)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.AbstractC18500mL
    public boolean A00() {
        return this.A00.length == 0;
    }
}
