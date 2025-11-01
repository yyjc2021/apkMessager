package p000X;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* renamed from: X.R3i, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54383R3i implements C48Y {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ Uri A03;
    public final /* synthetic */ C22I A04;
    public final /* synthetic */ C1290166a A05;
    public final /* synthetic */ InterfaceC164187lj A06;
    public final /* synthetic */ InterfaceC164947n1 A07;
    public final /* synthetic */ C1291766s A08;
    public final /* synthetic */ C1291466p A09;
    public final /* synthetic */ File A0A;
    public final /* synthetic */ String A0B;

    public C54383R3i(Context context, Uri uri, Uri uri2, C22I c22i, C1290166a c1290166a, InterfaceC164187lj interfaceC164187lj, InterfaceC164947n1 interfaceC164947n1, C1291766s c1291766s, C1291466p c1291466p, File file, String str, int i) {
        this.A07 = interfaceC164947n1;
        this.A00 = i;
        this.A02 = uri;
        this.A09 = c1291466p;
        this.A0A = file;
        this.A05 = c1290166a;
        this.A01 = context;
        this.A0B = str;
        this.A03 = uri2;
        this.A08 = c1291766s;
        this.A06 = interfaceC164187lj;
        this.A04 = c22i;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        String str = (String) obj;
        InterfaceC164947n1 interfaceC164947n1 = this.A07;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(this.A00, "receiver_fetch_cdn_url_end");
        }
        C143006mP c143006mP = C143006mP.A00;
        Uri uri = this.A02;
        C1291466p c1291466p = this.A09;
        Uri uriA03 = c143006mP.A03(uri, this.A05, c1291466p, this.A0A, str);
        if (uriA03 != null) {
            Context context = this.A01;
            String str2 = this.A0B;
            Uri uri2 = this.A03;
            C0K4 c0k4 = AbstractC99344kW.A02;
            C143006mP.A02(context, uri2, uriA03, str2);
        }
        AbstractC99344kW.A05(this.A04, this.A06, interfaceC164947n1, new C1290466e(uri, uriA03, str != null ? C0C4.A04(str) : null, this.A08, c1291466p, C0RG.A0C, c1291466p.A0F, false), "fetchReceiverFetchCDNUrl", null, this.A00);
    }
}
