package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* renamed from: X.Ois, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51034Ois {
    public static final C51034Ois A00 = new C51034Ois();
    public static final C0K4 A01 = AnonymousClass016.A00(C0RG.A00, C44882L9y.A00);

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0153: INVOKE (r7 I:X.Rsi), (r3 I:X.BT8), (r2 I:java.lang.Throwable), (r0 I:int) INTERFACE call: X.Rsi.C4p(X.BT8, java.lang.Throwable, int):void A[MD:(X.BT8, java.lang.Throwable, int):void (m)], block:B:63:0x014f */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(InterfaceC55932Rsi interfaceC55932Rsi, InterfaceC56067RvH interfaceC56067RvH, InterfaceC164947n1 interfaceC164947n1, File file, List list, int i, int i2) {
        StringBuilder sbA0k;
        String str;
        InterfaceC55932Rsi interfaceC55932RsiC4p;
        boolean z;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(i2, "media_validation_start");
        }
        try {
            Kaleidoscope.KaleidoscopeCheckResult kaleidoscopeCheckResult = (Kaleidoscope.KaleidoscopeCheckResult) interfaceC56067RvH.classify(file, null);
            int i3 = kaleidoscopeCheckResult.score;
            long j = kaleidoscopeCheckResult.reason;
            String str2 = kaleidoscopeCheckResult.mimeType;
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerAnnotate(i2, "media_validation_score", i3);
                interfaceC164947n1.markerAnnotate(i2, "media_validation_mime_type", str2);
            }
            if (i != C66z.A00(C0RG.A0C)) {
                z = (i == C66z.A00(C0RG.A0u) && AbstractC18140lj.A0d(str2, "image", false)) || i == C66z.A00(C0RG.A15) || i == C66z.A00(C0RG.A1G) || i == C66z.A00(C0RG.A0H) || i == C66z.A00(C0RG.A0K) || i == C66z.A00(C0RG.A0Z);
            }
            if (z && !list.isEmpty() && !list.contains(str2)) {
                C18960nH.A0E("[MP] ArmadilloMediaDownloader", AbstractC10760Rg.A0x("Media validation failed due to MIME type not in allowlist: ", str2, " for ", file.getPath()));
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint(i2, "media_validation_dangerous");
                }
                interfaceC55932Rsi.C4p(null, AnonymousClass001.A0T(AbstractC10760Rg.A0x("Dangerous threat due to MIME type not in allowlist: ", str2, " for path = ", file.getPath())), C66P.A0F.value);
                return false;
            }
            if (i3 >= 90) {
                C18960nH.A0E("[MP] ArmadilloMediaDownloader", AbstractC10760Rg.A0Z("Media validation failed for ", file.getPath()));
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint(i2, "media_validation_dangerous");
                }
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Dangerous threat score of = ");
                sbA0k2.append(i3);
                sbA0k2.append(" with reason = ");
                sbA0k2.append(j);
                sbA0k2.append(" for path = ");
                interfaceC55932Rsi.C4p(null, AnonymousClass001.A0T(AnonymousClass001.A0e(file.getPath(), sbA0k2)), C66P.A0F.value);
                return false;
            }
            if (i3 >= 80) {
                file.getPath();
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint(i2, "media_validation_suspicious");
                    return true;
                }
            } else {
                if (i3 < 0) {
                    String strA0Z = AbstractC10760Rg.A0Z("Media validation failed with error = ", kaleidoscopeCheckResult.errorMsg);
                    C18960nH.A0E("[MP] ArmadilloMediaDownloader", strA0Z);
                    if (interfaceC164947n1 != null) {
                        interfaceC164947n1.markerAnnotate(i2, "error", strA0Z);
                        interfaceC164947n1.markerPoint(i2, "media_validation_fail");
                    }
                    interfaceC55932Rsi.C4p(null, AnonymousClass001.A0T(AbstractC10760Rg.A0F(i3, "Negative score of = ", " with error = ", strA0Z)), C66P.A0F.value);
                    return false;
                }
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint(i2, "media_validation_safe");
                }
            }
            return true;
        } catch (C52281Pjo e) {
            e = e;
            sbA0k = AnonymousClass001.A0k();
            str = "Media validation caught native library (kaleidoscope) exception: ";
            String strA0Z2 = AnonymousClass001.A0Z(e, str, sbA0k);
            C18960nH.A0E("[MP] ArmadilloMediaDownloader", strA0Z2);
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerAnnotate(i2, "error", strA0Z2);
                interfaceC164947n1.markerPoint(i2, "media_validation_fail");
            }
            interfaceC55932RsiC4p.C4p(null, e, C66P.A0F.value);
            return false;
        } catch (IOException e2) {
            e = e2;
            sbA0k = AnonymousClass001.A0k();
            str = "Media validation caught IO exception: ";
            String strA0Z22 = AnonymousClass001.A0Z(e, str, sbA0k);
            C18960nH.A0E("[MP] ArmadilloMediaDownloader", strA0Z22);
            if (interfaceC164947n1 != null) {
            }
            interfaceC55932RsiC4p.C4p(null, e, C66P.A0F.value);
            return false;
        }
    }
}
