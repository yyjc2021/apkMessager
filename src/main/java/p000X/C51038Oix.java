package p000X;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import java.util.concurrent.Executors;

/* renamed from: X.Oix, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51038Oix implements InterfaceC55932Rsi {
    public final long A00;
    public final Context A01;
    public final Uri A02;
    public final Uri A03;
    public final Uri A04;
    public final C1290166a A05;
    public final InterfaceC55932Rsi A06;
    public final InterfaceC56067RvH A07;
    public final InterfaceC164947n1 A08;
    public final C1291766s A09;
    public final C4KV A0A;
    public final String A0B;
    public final boolean A0C;
    public final boolean A0D;

    public C51038Oix(Context context, Uri uri, Uri uri2, Uri uri3, C1290166a c1290166a, InterfaceC55932Rsi interfaceC55932Rsi, InterfaceC56067RvH interfaceC56067RvH, InterfaceC164947n1 interfaceC164947n1, C1291766s c1291766s, C4KV c4kv, String str, long j, boolean z, boolean z2) {
        this.A01 = context;
        this.A06 = interfaceC55932Rsi;
        this.A0A = c4kv;
        this.A09 = c1291766s;
        this.A00 = j;
        this.A04 = uri;
        this.A02 = uri2;
        this.A0B = str;
        this.A0C = z;
        this.A05 = c1290166a;
        this.A08 = interfaceC164947n1;
        this.A07 = interfaceC56067RvH;
        this.A0D = z2;
        this.A03 = uri3;
    }

    @Override // p000X.InterfaceC55932Rsi
    public void C4p(BT8 bt8, Throwable th, int i) {
        Object obj;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Fetch e2ee attachment failure, attachmentPk: ");
        long j = this.A00;
        sbA0k.append(j);
        sbA0k.append(", error: ");
        sbA0k.append(bt8);
        sbA0k.append(", enableFallbackToFull: ");
        boolean z = this.A0C;
        sbA0k.append(z);
        sbA0k.append(", isFallbackDownload: ");
        boolean z2 = this.A0D;
        sbA0k.append(z2);
        sbA0k.append(", media type: ");
        C1291766s c1291766s = this.A09;
        int i2 = c1291766s.A00;
        sbA0k.append(i2);
        sbA0k.append(", content type: ");
        Integer num = c1291766s.A04;
        sbA0k.append(num);
        sbA0k.append(",fileEncSha256: ");
        sbA0k.append(AnonymousClass001.A1S(c1291766s.A0A));
        sbA0k.append(", plaintextHash: ");
        sbA0k.append(AnonymousClass001.A1S(c1291766s.A0C));
        sbA0k.append("mediaKey: ");
        sbA0k.append(AnonymousClass001.A1S(c1291766s.A0B));
        sbA0k.append(AbstractC93724aA.A00(223));
        sbA0k.append(c1291766s.A03);
        sbA0k.append(", directPath: ");
        sbA0k.append(c1291766s.A05 != null);
        String string = sbA0k.toString();
        C18960nH.A0E("[MP] MediaManager", string);
        InterfaceC164947n1 interfaceC164947n1 = this.A08;
        if (interfaceC164947n1 != null) {
            int i3 = (int) j;
            interfaceC164947n1.markerAnnotate(i3, "original_fetch_attachment_error", string);
            interfaceC164947n1.markerPoint(i3, z2 ? "fallback_e2ee_attachment_fail" : "fetch_e2ee_attachment_fail");
        }
        if (z) {
            int iA00 = AbstractC1291566q.A00(C0RG.A0C);
            if (num == null || num.intValue() != iA00) {
                Context context = this.A01;
                C4KV c4kv = this.A0A;
                Uri uri = this.A04;
                Uri uri2 = this.A02;
                String str = this.A0B;
                C1290166a c1290166a = this.A05;
                InterfaceC55932Rsi interfaceC55932Rsi = this.A06;
                InterfaceC56067RvH interfaceC56067RvH = this.A07;
                C0K4 c0k4 = AbstractC99344kW.A02;
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint((int) j, "fetch_full_metadata_start");
                }
                ((C1290566f) AbstractC99344kW.A02.getValue()).A01(c1290166a, c4kv, j).A04(new C54384R3j(context, uri2, uri, c1290166a, interfaceC55932Rsi, interfaceC56067RvH, interfaceC164947n1, c1291766s, c4kv, str, 1, j));
                return;
            }
        }
        if (interfaceC164947n1 != null) {
            int i4 = (int) j;
            interfaceC164947n1.markerAnnotate(i4, AbstractC93724aA.A00(1553), i);
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("download attachment failed/");
            String string2 = null;
            sbA0k2.append(bt8 != null ? bt8.A02 : null);
            sbA0k2.append('/');
            sbA0k2.append(bt8 != null ? Integer.valueOf(bt8.A00) : null);
            sbA0k2.append('/');
            sbA0k2.append(i2);
            sbA0k2.append('/');
            sbA0k2.append(num);
            sbA0k2.append('/');
            if (bt8 != null && (obj = bt8.A01) != null) {
                string2 = obj.toString();
            }
            interfaceC164947n1.markerAnnotate(i4, "error", AnonymousClass001.A0e(string2, sbA0k2));
        }
        AbstractC99344kW.A06(interfaceC164947n1, (int) j, (short) 3);
        this.A06.C4p(bt8, th, i);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CQ6(InputStream inputStream, int i, boolean z) {
        Uri uri = this.A02;
        Uri uri2 = this.A03;
        if (uri2 != null) {
            String path = uri.getPath();
            String path2 = uri2.getPath();
            if (path != null && path2 != null) {
                Context context = this.A01;
                String str = this.A0B;
                Uri uri3 = this.A04;
                long j = this.A00;
                InterfaceC55932Rsi interfaceC55932Rsi = this.A06;
                InterfaceC164947n1 interfaceC164947n1 = this.A08;
                boolean z2 = this.A0D;
                C0K4 c0k4 = AbstractC99344kW.A02;
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint((int) j, "generate_preview_from_video_start");
                }
                Executors.newCachedThreadPool().execute(new RW9(context, uri3, interfaceC55932Rsi, interfaceC164947n1, path, path2, str, j, z2));
                return;
            }
        }
        InterfaceC164947n1 interfaceC164947n12 = this.A08;
        if (interfaceC164947n12 != null) {
            interfaceC164947n12.markerPoint((int) this.A00, this.A0D ? "fallback_e2ee_attachment_end" : "fetch_e2ee_attachment_end");
        }
        AbstractC99344kW.A06(interfaceC164947n12, (int) this.A00, (short) 2);
        this.A06.CQ6(inputStream, i, this.A0D);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CXJ(String str, byte[] bArr, long j, long j2, long j3, boolean z) {
        this.A06.CXJ(str, bArr, j, j2, j3, z);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CXK(String str, Uri uri) {
        InterfaceC164947n1 interfaceC164947n1 = this.A08;
        if (interfaceC164947n1 != null) {
            int i = (int) this.A00;
            interfaceC164947n1.markerPoint(i, "stream_data_complete");
            interfaceC164947n1.markerPoint(i, "fetch_e2ee_attachment_end");
        }
        AbstractC99344kW.A06(interfaceC164947n1, (int) this.A00, (short) 2);
        this.A06.CXK(str, uri);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CXL(String str, String str2) {
        this.A06.CXL(str, str2);
    }
}
