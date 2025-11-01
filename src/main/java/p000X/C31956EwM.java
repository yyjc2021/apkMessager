package p000X;

import android.net.Uri;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EwM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31956EwM extends C1H4 {
    public final Uri A00;
    public final C45761zk A01;
    public final MigColorScheme A02;

    public C31956EwM(Uri uri, C45761zk c45761zk, MigColorScheme migColorScheme) {
        C18P.A1I(migColorScheme, c45761zk);
        this.A02 = migColorScheme;
        this.A01 = c45761zk;
        this.A00 = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2GG c2gg;
        C24750yX.A0G(c479229a, 0);
        Uri uri = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        if (uri != null) {
            C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
            c57392hgA05.A2Q(new C53292Zf(0.0f, 0.0f, 5.0f, 0.0f, 0.0f, 0, 60, 0, 0, 0));
            c57392hgA05.A2R(this.A02);
            c57392hgA05.A2P(uri);
            c2gg = c57392hgA05;
        } else {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A0R, this.A01);
            c2gg = c2ggA05;
        }
        c2gg.A0p(60.0f);
        c2gg.A0a(60.0f);
        c2gg.A0G();
        C1GB c1gbA2N = c2gg.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }
}
