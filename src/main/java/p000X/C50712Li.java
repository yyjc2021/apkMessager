package p000X;

import java.io.File;
import java.util.List;

/* renamed from: X.2Li */
/* loaded from: classes2.dex */
public final class C50712Li {
    public final C32471a2 A00;
    public final C1S6 A01;
    public final C1S7 A02;
    public final C1S3 A03;
    public final File A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final List A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C50712Li(C50682Lf c50682Lf) {
        String str = c50682Lf.A05;
        if (str == null) {
            throw new IllegalStateException("Cache name must not be null");
        }
        this.A05 = str;
        C1S3 c1s3 = c50682Lf.A03;
        boolean z = false;
        if (c1s3 != null && c1s3.A02) {
            z = true;
        }
        this.A0C = z;
        this.A09 = c50682Lf.A09;
        this.A0A = c50682Lf.A0A;
        this.A0B = c50682Lf.A0B;
        this.A06 = c50682Lf.A06;
        this.A00 = c50682Lf.A00;
        this.A03 = c1s3;
        this.A01 = c50682Lf.A01;
        this.A02 = c50682Lf.A02;
        this.A08 = c50682Lf.A08;
        this.A07 = c50682Lf.A07;
        this.A04 = c50682Lf.A04;
    }
}
