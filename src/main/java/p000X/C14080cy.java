package p000X;

import android.net.Uri;
import java.util.Collection;

/* renamed from: X.0cy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14080cy extends AbstractC18500mL {
    public Collection A00;

    @Override // p000X.AbstractC18500mL
    public boolean A00() {
        return this.A00.isEmpty();
    }

    @Override // p000X.AbstractC18500mL
    public boolean A01(Uri uri) {
        return uri != null && this.A00.contains(uri.getPath());
    }
}
