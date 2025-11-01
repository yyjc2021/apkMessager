package p000X;

import android.net.Uri;

/* renamed from: X.0cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13950cl extends AbstractC18500mL {
    public boolean A00;
    public String[] A01;

    @Override // p000X.AbstractC18500mL
    public boolean A01(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            for (String str : this.A01) {
                if (host.equals(str) || (this.A00 && host.endsWith(AbstractC10760Rg.A0Z(".", str)))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.AbstractC18500mL
    public boolean A00() {
        return this.A01.length == 0;
    }
}
