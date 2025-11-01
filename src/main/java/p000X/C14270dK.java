package p000X;

import android.net.Uri;
import java.util.Collection;

/* renamed from: X.0dK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14270dK extends AbstractC18500mL {
    public Integer A00;
    public Collection A01;

    @Override // p000X.AbstractC18500mL
    public boolean A01(Uri uri) {
        if (uri == null) {
            return false;
        }
        Integer num = this.A00;
        if (num == C0RG.A00) {
            return this.A01.contains(uri.getScheme());
        }
        if (num == C0RG.A01) {
            return !this.A01.contains(uri.getScheme());
        }
        return false;
    }

    @Override // p000X.AbstractC18500mL
    public boolean A00() {
        return this.A01.isEmpty();
    }
}
