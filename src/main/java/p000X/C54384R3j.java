package p000X;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.Executors;

/* renamed from: X.R3j */
/* loaded from: classes10.dex */
public final class C54384R3j implements C48Y {

    /* renamed from: $t */
    public final int f3164$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;
    public final String A0A;

    public C54384R3j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, String str, int i, long j) {
        this.f3164$t = i;
        this.A08 = obj7;
        this.A00 = j;
        this.A07 = obj8;
        this.A06 = obj2;
        this.A01 = obj;
        this.A0A = str;
        this.A09 = obj3;
        this.A02 = obj5;
        this.A04 = obj4;
        this.A03 = obj9;
        this.A05 = obj6;
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x01b6  */
    @Override // p000X.C48Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C03R c03rA13;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        long j;
        C1290166a c1290166a;
        C1291766s c1291766sA01;
        if (this.f3164$t == 0) {
            Boolean bool = (Boolean) obj;
            InterfaceC164947n1 interfaceC164947n1 = (InterfaceC164947n1) this.A08;
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint((int) this.A00, "handle_cdn_uri_for_image_end");
            }
            if (bool != null && bool.booleanValue()) {
                AbstractC53945Qjb.A00((Context) this.A01, (Uri) this.A03, (Uri) this.A09, (C66R) this.A04, null, interfaceC164947n1, (C1291466p) this.A07, (C4KV) this.A05, (File) this.A06, this.A0A, this.A00);
                return;
            }
            C18960nH.A0E("[MP] LegacyAttachmentHandler", "download CDN url failed");
            C1291466p c1291466p = (C1291466p) this.A07;
            String str = c1291466p.A0E;
            if (str != null) {
                AbstractC53945Qjb.A02((Context) this.A01, (Uri) this.A09, (InterfaceC55798Rps) this.A02, interfaceC164947n1, c1291466p, (C4KV) this.A05, (File) this.A06, str, this.A0A, this.A00);
                return;
            } else {
                ((InterfaceC55798Rps) this.A02).Ccn(null);
                return;
            }
        }
        C1291466p c1291466p2 = (C1291466p) obj;
        InterfaceC164947n1 interfaceC164947n12 = (InterfaceC164947n1) this.A08;
        if (interfaceC164947n12 != null) {
            interfaceC164947n12.markerPoint((int) this.A00, c1291466p2 != null ? "fetch_full_metadata_end" : "fetch_full_metadata_fail");
        }
        if (Arrays.equals(((C1291766s) this.A07).A0B, c1291466p2 != null ? c1291466p2.A0P : null)) {
            long j2 = this.A00;
            String strA0W = AbstractC10760Rg.A0W("Media key is the same as previous payload for attachment ", j2);
            C18960nH.A0E("[MP] MediaManager", strA0W);
            if (interfaceC164947n12 != null) {
                interfaceC164947n12.markerAnnotate((int) j2, "additional_error", strA0W);
            }
        }
        C0K4 c0k4 = AbstractC99344kW.A02;
        Uri uri = (Uri) this.A06;
        if (c1291466p2 != null) {
            Integer num = c1291466p2.A07;
            int iA00 = C66z.A00(C0RG.A0u);
            if (num == null || num.intValue() != iA00) {
                c03rA13 = AbstractC22357AkI.A13(uri, false);
            } else {
                File fileA0G = AnonymousClass001.A0G(uri.getPath());
                if (fileA0G.getParentFile() != null) {
                    C143006mP c143006mP = C143006mP.A00;
                    File parentFile = fileA0G.getParentFile();
                    C24750yX.A0C(parentFile);
                    Uri uriA03 = c143006mP.A03(null, null, c1291466p2, parentFile, null);
                    if (uriA03 != null) {
                        c03rA13 = AbstractC22357AkI.A13(uriA03, true);
                    }
                } else {
                    C18960nH.A0E("[MP] MediaManager", "parent file is null for full video attachment uri");
                }
                c03rA13 = AbstractC22357AkI.A13(uri, false);
            }
        }
        if (AnonymousClass001.A1U(c03rA13.second)) {
            String path = ((Uri) c03rA13.first).getPath();
            String path2 = uri.getPath();
            if (path != null) {
                Context context = (Context) this.A01;
                String str2 = this.A0A;
                Uri uri2 = (Uri) this.A09;
                long j3 = this.A00;
                InterfaceC55932Rsi interfaceC55932Rsi = (InterfaceC55932Rsi) this.A02;
                File fileA0G2 = AnonymousClass001.A0G(path);
                if (fileA0G2.exists() && fileA0G2.isFile() && path2 != null) {
                    if (interfaceC164947n12 != null) {
                        interfaceC164947n12.markerPoint((int) j3, "generate_preview_from_video_start");
                    }
                    Executors.newCachedThreadPool().execute(new RW9(context, uri2, interfaceC55932Rsi, interfaceC164947n12, path, path2, str2, j3, true));
                    return;
                }
            }
        }
        if (c1291466p2 != null && (c1291766sA01 = AbstractC99344kW.A01((c1290166a = (C1290166a) this.A04), interfaceC164947n12, c1291466p2, (j = this.A00))) != null) {
            Context context2 = (Context) this.A01;
            C4KV c4kv = (C4KV) this.A03;
            Uri uri3 = (Uri) this.A09;
            String str3 = this.A0A;
            InterfaceC55932Rsi interfaceC55932Rsi2 = (InterfaceC55932Rsi) this.A02;
            InterfaceC56067RvH interfaceC56067RvH = (InterfaceC56067RvH) this.A05;
            Uri uri4 = (Uri) c03rA13.first;
            Uri uri5 = null;
            if (AnonymousClass001.A1U(c03rA13.second)) {
                uri5 = uri;
            }
            AbstractC99344kW.A03(context2, uri3, uri4, uri5, c1290166a, interfaceC55932Rsi2, interfaceC56067RvH, interfaceC164947n12, c1291766sA01, c4kv, str3, null, 0, -1, j, false, true);
            return;
        }
        long j4 = this.A00;
        InterfaceC55932Rsi interfaceC55932Rsi3 = (InterfaceC55932Rsi) this.A02;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Unable to fallback to full attachment download, receiverFetchId: ");
        if (c1291466p2 != null) {
            z = c1291466p2.A0J != null;
        }
        sbA0k.append(z);
        sbA0k.append(AbstractC93724aA.A00(534));
        if (c1291466p2 != null) {
            z2 = c1291466p2.A0I != null;
        }
        sbA0k.append(z2);
        sbA0k.append(AbstractC93724aA.A00(542));
        if (c1291466p2 != null) {
            z3 = c1291466p2.A0L != null;
        }
        sbA0k.append(z3);
        sbA0k.append(AbstractC93724aA.A00(530));
        if (c1291466p2 != null) {
            z4 = c1291466p2.A0G != null;
        }
        sbA0k.append(z4);
        sbA0k.append(AbstractC93724aA.A00(524));
        if (c1291466p2 != null) {
            z5 = c1291466p2.A0O != null;
        }
        sbA0k.append(z5);
        sbA0k.append(", plaintextHash: ");
        if (c1291466p2 != null) {
            z6 = c1291466p2.A0Q != null;
        }
        sbA0k.append(z6);
        sbA0k.append("mediaKey: ");
        if (c1291466p2 != null) {
            z7 = c1291466p2.A0P != null;
        }
        sbA0k.append(z7);
        sbA0k.append(AbstractC93724aA.A00(223));
        sbA0k.append(c1291466p2 != null ? c1291466p2.A0A : null);
        sbA0k.append(", directPath: ");
        sbA0k.append((c1291466p2 == null || c1291466p2.A0C == null) ? false : true);
        String strA0e = AnonymousClass001.A0e(", ", sbA0k);
        if (interfaceC164947n12 != null) {
            interfaceC164947n12.markerAnnotate((int) j4, "error", strA0e);
        }
        AbstractC99344kW.A06(interfaceC164947n12, (int) j4, (short) 3);
        interfaceC55932Rsi3.C4p(null, AnonymousClass001.A0T(strA0e), C66P.A09.value);
    }
}
