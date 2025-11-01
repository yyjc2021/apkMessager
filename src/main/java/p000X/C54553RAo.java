package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import java.net.URL;

/* renamed from: X.RAo */
/* loaded from: classes10.dex */
public final class C54553RAo implements InterfaceC56077RvR {
    public C54555RAq A00;
    public final C117345fP A01;
    public final C54552RAn A02;
    public final boolean A03;

    public C54553RAo(Context context, C117345fP c117345fP, boolean z) {
        C24750yX.A0G(c117345fP, 2);
        this.A01 = c117345fP;
        this.A03 = z;
        this.A02 = new C54552RAn(context, false, z);
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT2(Uri uri) {
        Exception e;
        C24750yX.A0G(uri, 0);
        AbstractC53794QbQ.A01("ExtendedVideoMetadataExtractor.extract");
        C117345fP c117345fP = this.A01;
        if (c117345fP.A02()) {
            C54555RAq c54555RAq = this.A00;
            if (c54555RAq == null) {
                c54555RAq = new C54555RAq(c117345fP, this.A03);
                this.A00 = c54555RAq;
            }
            try {
                C53733QZw c53733QZwAT2 = c54555RAq.AT2(uri);
                C53733QZw c53733QZwAT22 = this.A02.AT2(uri);
                int i = c53733QZwAT2.A02;
                int i2 = c53733QZwAT2.A01;
                if (Build.VERSION.SDK_INT >= 30) {
                    i = c53733QZwAT22.A02;
                    i2 = c53733QZwAT22.A01;
                } else {
                    String path = uri.getPath();
                    AbstractC54086QoK.A08(path);
                    C24750yX.A0G(path, 0);
                    try {
                        RBG rbgA00 = Q8X.A00(new RBC(), path);
                        if (rbgA00 != null) {
                            i = rbgA00.A01;
                            i2 = rbgA00.A00;
                        }
                    } catch (Exception e2) {
                        C18960nH.A0H("MediaFormatUtil", "Exception while extracting video media format metadata:", e2);
                    }
                }
                long j = c53733QZwAT2.A07;
                int i3 = c53733QZwAT2.A05;
                int i4 = c53733QZwAT2.A03;
                int i5 = c53733QZwAT2.A04;
                long j2 = c53733QZwAT2.A06;
                long j3 = c53733QZwAT2.A08;
                int i6 = c53733QZwAT2.A00;
                C53733QZw c53733QZw = new C53733QZw(c53733QZwAT2.A09, c53733QZwAT2.A0E, null, c53733QZwAT2.A0C, c53733QZwAT22.A0H, c53733QZwAT22.A0F, c53733QZwAT2.A0B, c53733QZwAT2.A0A, c53733QZwAT2.A0D, c53733QZwAT2.A0G, "VIDEO", null, c53733QZwAT22.A0L, i3, i4, i5, i, i2, i6, j, j2, j3, c53733QZwAT22.A0M);
                AbstractC53794QbQ.A00();
                return c53733QZw;
            } catch (Exception e3) {
                e = e3;
            }
        } else {
            e = null;
        }
        try {
            try {
                C53733QZw c53733QZwAT23 = this.A02.AT2(uri);
                AbstractC53794QbQ.A00();
                return c53733QZwAT23;
            } catch (Throwable th) {
                AbstractC53794QbQ.A00();
                throw th;
            }
        } catch (Exception e4) {
            if (e == null) {
                throw C18N.A0r("Exception in ExtendedVideoMetadataExtractor: ", e4);
            }
            StackTraceElement[] stackTrace = e.getStackTrace();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AbstractC36438HSt.A1W("\n             Exception in ExtendedVideoMetadataExtractor: ", sbA0k, e);
            sbA0k.append("\n             stack trace: ");
            sbA0k.append(stackTrace[0]);
            sbA0k.append("\n             ");
            sbA0k.append(stackTrace[1]);
            sbA0k.append("\n             ");
            sbA0k.append(stackTrace[2]);
            throw C18N.A0r(AbstractC18280lx.A0m(AnonymousClass001.A0e("\n             \n             ", sbA0k)), e4);
        }
    }

    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT3(URL url) {
        C24750yX.A0G(url, 0);
        AbstractC53794QbQ.A01("ExtendedVideoMetadataExtractor.extract");
        try {
            try {
                return this.A02.AT3(url);
            } catch (Exception e) {
                throw C18N.A0r("Exception in ExtendedVideoMetadataExtractor: ", e);
            }
        } finally {
            AbstractC53794QbQ.A00();
        }
    }
}
