package p000X;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.QYy */
/* loaded from: classes10.dex */
public final class C53717QYy {
    public static final C53717QYy $redex_init_class = null;
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final Uri A05;
    public final Object A06;
    public final String A07;
    public final Map A08;
    public final byte[] A09;

    static {
        C115885cg.A00("media3.datasource");
    }

    public C53717QYy(Uri uri, Object obj, String str, Map map, byte[] bArr, int i, int i2, long j, long j2, long j3) {
        byte[] bArr2 = bArr;
        boolean z = true;
        AbstractC116205dI.A05(C18O.A1S(((j + j2) > 0L ? 1 : ((j + j2) == 0L ? 0 : -1))));
        AbstractC116205dI.A05(C18O.A1S((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1))));
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        AbstractC116205dI.A05(z);
        AbstractC116205dI.A01(uri);
        this.A05 = uri;
        this.A04 = j;
        this.A01 = i;
        this.A09 = (bArr == null || bArr2.length == 0) ? null : bArr2;
        this.A08 = Collections.unmodifiableMap(AbstractC50863Ofy.A12(map));
        this.A03 = j2;
        this.A02 = j3;
        this.A07 = str;
        this.A00 = i2;
        this.A06 = obj;
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DataSpec[");
        int i = this.A01;
        if (i == 1) {
            str = "GET";
        } else if (i == 2) {
            str = "POST";
        } else {
            if (i != 3) {
                throw AbstractC50863Ofy.A0g();
            }
            str = "HEAD";
        }
        sbA0k.append(str);
        sbA0k.append(" ");
        sbA0k.append(this.A05);
        sbA0k.append(", ");
        sbA0k.append(this.A03);
        sbA0k.append(", ");
        sbA0k.append(this.A02);
        sbA0k.append(", ");
        sbA0k.append(this.A07);
        sbA0k.append(", ");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
