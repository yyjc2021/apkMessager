package p000X;

import android.net.Uri;

/* loaded from: classes6.dex */
public final class CAY extends AbstractC26053CPw {
    public final int A00;
    public final int A01;
    public final Uri A02;
    public final Integer A03;
    public final boolean A04;

    public CAY(Uri uri, Integer num, int i, int i2, boolean z) {
        this.A03 = num;
        this.A02 = uri;
        this.A00 = i;
        this.A01 = i2;
        this.A04 = z;
        if (num == null && uri == null) {
            throw AnonymousClass001.A0P("Must provide either animation resource or uri");
        }
    }
}
