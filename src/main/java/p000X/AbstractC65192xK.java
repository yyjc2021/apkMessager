package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.2xK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC65192xK {
    public static StringBuilder A02(C60912pV c60912pV) {
        C24750yX.A0G(c60912pV, 0);
        StringBuilder sb = new StringBuilder();
        sb.append(c60912pV.A02);
        return sb;
    }

    public static void A03(C60912pV c60912pV, C60852pO c60852pO, StringBuilder sb) {
        sb.append(" ");
        sb.append(c60912pV.A03);
        sb.append(" ");
        C60852pO.A00(c60912pV, sb);
        C60852pO.A01(c60852pO, sb);
    }

    public void A04(C60912pV c60912pV, IOException iOException) {
        String message;
        if (this instanceof C60832pL) {
            C60832pL c60832pL = (C60832pL) this;
            C24750yX.A0G(c60912pV, 0);
            if (iOException != null) {
                message = iOException.getMessage();
                if (message == null) {
                    message = AnonymousClass001.A0X(iOException);
                    C24750yX.A0C(message);
                }
            } else {
                message = "success";
            }
            c60832pL.A03.markerPoint(c60832pL.A00, c60912pV.A02, "load_batch_finish", message);
            return;
        }
        if (this instanceof C60852pO) {
            C60852pO c60852pO = (C60852pO) this;
            StringBuilder sbA02 = A02(c60912pV);
            sbA02.append(" ");
            sbA02.append("onLoadBatchComplete");
            sbA02.append(" ");
            sbA02.append("exception: ");
            Object obj = iOException;
            if (iOException == null) {
                obj = StrictModeDI.empty;
            }
            sbA02.append(obj);
            A03(c60912pV, c60852pO, sbA02);
        }
    }

    public void A05(C60912pV c60912pV, IOException iOException, String str) {
        String message;
        if (!(this instanceof C60832pL)) {
            if (this instanceof C60852pO) {
                C24750yX.A0I(c60912pV, str);
                return;
            }
            return;
        }
        C60832pL c60832pL = (C60832pL) this;
        C24750yX.A0I(c60912pV, str);
        String strA0x = C18N.A0x(Locale.US, "%s%d_finish", Arrays.copyOf(AnonymousClass001.A1a("load", C60912pV.A00(c60912pV, str)), 2));
        if (iOException != null) {
            message = iOException.getMessage();
            if (message == null) {
                message = AnonymousClass001.A0X(iOException);
                C24750yX.A0C(message);
            }
        } else {
            message = "success";
        }
        c60832pL.A03.markerPoint(c60832pL.A00, c60912pV.A02, strA0x, message);
    }
}
