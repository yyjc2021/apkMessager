package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mcf.MsysError;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

/* renamed from: X.Oj1, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51041Oj1 implements MailboxCallback {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ C1290166a A03;
    public final /* synthetic */ InterfaceC55932Rsi A04;
    public final /* synthetic */ InterfaceC56067RvH A05;
    public final /* synthetic */ InterfaceC164947n1 A06;
    public final /* synthetic */ C1291766s A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ String A09;

    public C51041Oj1(Context context, Uri uri, Uri uri2, C1290166a c1290166a, InterfaceC55932Rsi interfaceC55932Rsi, InterfaceC56067RvH interfaceC56067RvH, InterfaceC164947n1 interfaceC164947n1, C1291766s c1291766s, Number number, String str) {
        this.A04 = interfaceC55932Rsi;
        this.A03 = c1290166a;
        this.A07 = c1291766s;
        this.A05 = interfaceC56067RvH;
        this.A08 = number;
        this.A06 = interfaceC164947n1;
        this.A00 = context;
        this.A09 = str;
        this.A02 = uri;
        this.A01 = uri2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e1 A[Catch: all -> 0x0119, TRY_LEAVE, TryCatch #0 {all -> 0x0119, blocks: (B:33:0x00c6, B:36:0x00cc, B:39:0x00e1, B:42:0x00ef, B:45:0x00f5, B:48:0x010c), top: B:64:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010c A[Catch: all -> 0x0119, TRY_LEAVE, TryCatch #0 {all -> 0x0119, blocks: (B:33:0x00c6, B:36:0x00cc, B:39:0x00e1, B:42:0x00ef, B:45:0x00f5, B:48:0x010c), top: B:64:0x00b5 }] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.net.Uri, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.InputStream] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws IOException {
        Throwable e;
        BT8 bt8;
        RuntimeException runtimeExceptionA06;
        InterfaceC55932Rsi interfaceC55932Rsi;
        SgF sgF = (SgF) obj;
        C24750yX.A0G(sgF, 0);
        int iIntValue = sgF.A02.intValue();
        MsysError msysError = sgF.A01;
        if (msysError != null) {
            InterfaceC55932Rsi interfaceC55932Rsi2 = this.A04;
            C18960nH.A0E("[MP] ArmadilloMediaDownloader", AnonymousClass001.A0Z(msysError, "file based download media error: ", AnonymousClass001.A0k()));
            e = AnonymousClass001.A0T(AbstractC36438HSt.A0y(msysError, "file based download media error: ").toString());
            C51034Ois c51034Ois = C51034Ois.A00;
            String domain = msysError.getDomain();
            C24750yX.A0C(domain);
            bt8 = new BT8(msysError.getCode(), domain, msysError.getUserInfo());
            interfaceC55932Rsi = interfaceC55932Rsi2;
        } else {
            ?? r1 = sgF.A00;
            if (r1 == 0) {
                return;
            }
            InterfaceC55932Rsi interfaceC55932Rsi3 = this.A04;
            C1290166a c1290166a = this.A03;
            C1291766s c1291766s = this.A07;
            InterfaceC56067RvH interfaceC56067RvH = this.A05;
            Number number = this.A08;
            InterfaceC164947n1 interfaceC164947n1 = this.A06;
            Context context = this.A00;
            String str = this.A09;
            Uri uri = this.A02;
            Uri uri2 = this.A01;
            String path = r1.getPath();
            if (path != null) {
                File fileA0G = AnonymousClass001.A0G(path);
                try {
                    if (fileA0G.exists() && fileA0G.canRead()) {
                        long length = fileA0G.length();
                        if (length > 0) {
                            String str2 = c1290166a != null ? c1290166a.A05 : null;
                            List listA0N = (str2 == null || str2.length() == 0) ? C17700kr.A00 : AbstractC18130li.A0N(str2, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                            int i = c1291766s.A00;
                            try {
                                if (C66y.A00(Integer.valueOf(i))) {
                                    byte[] bArrA1Z = AbstractC44812L6r.A1Z(C24750yX.A03(r1));
                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrA1Z);
                                    if (c1290166a == null || !c1290166a.A0C || interfaceC56067RvH == null) {
                                        interfaceC55932Rsi3.CQ6(byteArrayInputStream, bArrA1Z.length, false);
                                        r1 = byteArrayInputStream;
                                    } else {
                                        C51034Ois c51034Ois2 = C51034Ois.A00;
                                        if (!C51034Ois.A00(interfaceC55932Rsi3, interfaceC56067RvH, interfaceC164947n1, fileA0G, listA0N, i, number.intValue())) {
                                            r1 = byteArrayInputStream;
                                        }
                                    }
                                } else {
                                    FileInputStream fileInputStream = new FileInputStream(fileA0G);
                                    if (c1290166a == null || !c1290166a.A0C || interfaceC56067RvH == null) {
                                        interfaceC55932Rsi3.CQ6(fileInputStream, (int) length, false);
                                        C143006mP.A02(context, uri, uri2, str);
                                        r1 = fileInputStream;
                                    } else {
                                        C51034Ois c51034Ois3 = C51034Ois.A00;
                                        if (!C51034Ois.A00(interfaceC55932Rsi3, interfaceC56067RvH, interfaceC164947n1, fileA0G, listA0N, i, number.intValue())) {
                                            r1 = fileInputStream;
                                        }
                                    }
                                }
                                r1.close();
                                return;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    C0GM.A00(r1, th);
                                    throw th2;
                                }
                            }
                        }
                        C18960nH.A0E("[MP] ArmadilloMediaDownloader", AbstractC10760Rg.A0W("Illegal file size = ", length));
                        runtimeExceptionA06 = AnonymousClass001.A0T(AbstractC10760Rg.A0u("Illegal file size = ", ", path = ", path, length));
                    } else {
                        C18960nH.A0E("[MP] ArmadilloMediaDownloader", "File does not exist or cannot be read");
                        runtimeExceptionA06 = AbstractC10760Rg.A06("File does not exist or cannot be read, path = ", path);
                    }
                    interfaceC55932Rsi3.C4p(null, runtimeExceptionA06, iIntValue);
                    return;
                } catch (IOException | SecurityException e2) {
                    e = e2;
                }
            } else {
                C18960nH.A0E("[MP] ArmadilloMediaDownloader", "Failed to get File from callback");
                e = AnonymousClass001.A0T("Failed to get File from callback");
            }
            bt8 = null;
            interfaceC55932Rsi = interfaceC55932Rsi3;
        }
        interfaceC55932Rsi.C4p(bt8, e, iIntValue);
    }
}
