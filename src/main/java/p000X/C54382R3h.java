package p000X;

import android.net.Uri;
import java.io.File;

/* renamed from: X.R3h, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54382R3h implements C48Y {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C22I A02;
    public final /* synthetic */ C1290166a A03;
    public final /* synthetic */ InterfaceC164187lj A04;
    public final /* synthetic */ InterfaceC164947n1 A05;
    public final /* synthetic */ C1291466p A06;
    public final /* synthetic */ File A07;
    public final /* synthetic */ File A08;
    public final /* synthetic */ Integer A09;
    public final /* synthetic */ String A0A;

    public C54382R3h(C22I c22i, C1290166a c1290166a, InterfaceC164187lj interfaceC164187lj, InterfaceC164947n1 interfaceC164947n1, C1291466p c1291466p, File file, File file2, Integer num, String str, int i, long j) {
        this.A05 = interfaceC164947n1;
        this.A00 = i;
        this.A06 = c1291466p;
        this.A01 = j;
        this.A03 = c1290166a;
        this.A08 = file;
        this.A07 = file2;
        this.A09 = num;
        this.A04 = interfaceC164187lj;
        this.A02 = c22i;
        this.A0A = str;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C1291466p c1291466p = (C1291466p) obj;
        InterfaceC164947n1 interfaceC164947n1 = this.A05;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(this.A00, "fetch_full_meta_for_eb_end");
        }
        if (c1291466p == null) {
            C18960nH.A0E("[MP] MediaManager", "No full attachment's meta data for EB restore");
            c1291466p = this.A06;
        }
        long j = this.A01;
        C1290166a c1290166a = this.A03;
        C1291766s c1291766sA01 = AbstractC99344kW.A01(c1290166a, interfaceC164947n1, c1291466p, j);
        if (c1291766sA01 != null) {
            String str = this.A0A;
            byte[] bArr = c1291766sA01.A0C;
            byte[] bArr2 = c1291766sA01.A0A;
            byte[] bArr3 = c1291766sA01.A0B;
            long j2 = c1291766sA01.A03;
            int i = c1291766sA01.A00;
            byte[] bArr4 = c1291766sA01.A0D;
            c1291766sA01 = new C1291766s(c1291766sA01.A04, str, c1291766sA01.A06, c1291766sA01.A07, bArr, bArr2, bArr3, bArr4, i, c1291766sA01.A02, c1291766sA01.A01, j2, c1291766sA01.A09, c1291766sA01.A08);
        }
        Uri uriA00 = AbstractC99344kW.A00(this.A08, c1291466p.A0G);
        C1291766s c1291766s = c1291766sA01;
        C1291466p c1291466p2 = c1291466p;
        C1290466e c1290466e = new C1290466e(uriA00, C143006mP.A00.A03(uriA00, c1290166a, c1291466p, this.A07, null), null, c1291766s, c1291466p2, this.A09, c1291466p.A0F, false);
        AbstractC99344kW.A05(this.A02, this.A04, interfaceC164947n1, c1290466e, "handleMetaDataAferEncryptedBackup.fetchFullMeta", null, this.A00);
    }
}
