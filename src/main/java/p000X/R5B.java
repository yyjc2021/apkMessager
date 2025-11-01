package p000X;

import android.net.Uri;
import java.io.File;

/* loaded from: classes10.dex */
public final class R5B implements InterfaceC55798Rps {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C22I A01;
    public final /* synthetic */ C1290166a A02;
    public final /* synthetic */ InterfaceC164187lj A03;
    public final /* synthetic */ InterfaceC164947n1 A04;
    public final /* synthetic */ C1291766s A05;
    public final /* synthetic */ C1291466p A06;
    public final /* synthetic */ File A07;

    public R5B(C22I c22i, C1290166a c1290166a, InterfaceC164187lj interfaceC164187lj, InterfaceC164947n1 interfaceC164947n1, C1291766s c1291766s, C1291466p c1291466p, File file, int i) {
        this.A04 = interfaceC164947n1;
        this.A00 = i;
        this.A06 = c1291466p;
        this.A07 = file;
        this.A02 = c1290166a;
        this.A05 = c1291766s;
        this.A03 = interfaceC164187lj;
        this.A01 = c22i;
    }

    @Override // p000X.InterfaceC55798Rps
    public void Bvk(C2D2 c2d2) {
        InterfaceC164947n1 interfaceC164947n1 = this.A04;
        if (interfaceC164947n1 != null) {
            int i = this.A00;
            interfaceC164947n1.markerPoint(i, "on_closable_image_ready");
            interfaceC164947n1.markerPoint(i, "handle_legacy_attachment_end");
        }
        this.A03.Bvk(c2d2);
        AbstractC99344kW.A08(interfaceC164947n1, null, this.A00, (short) 2);
    }

    @Override // p000X.InterfaceC55798Rps
    public void Ccn(Uri uri) {
        InterfaceC164947n1 interfaceC164947n1 = this.A04;
        if (interfaceC164947n1 != null) {
            int i = this.A00;
            interfaceC164947n1.markerPoint(i, "on_legacy_uri_ready");
            interfaceC164947n1.markerPoint(i, "handle_legacy_attachment_end");
        }
        C143006mP c143006mP = C143006mP.A00;
        C1291466p c1291466p = this.A06;
        C1290466e c1290466e = new C1290466e(uri, c143006mP.A03(uri, this.A02, c1291466p, this.A07, null), null, this.A05, c1291466p, C0RG.A0N, c1291466p.A0F, c1291466p.A00());
        AbstractC99344kW.A05(this.A01, this.A03, interfaceC164947n1, c1290466e, "handleLegacyAttachment", null, this.A00);
    }
}
