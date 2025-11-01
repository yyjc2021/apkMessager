package p000X;

import android.net.Uri;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class QMR {
    public final C273418w A00 = C273318u.A00(148327);

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C78303kQ A00(Uri uri, FbUserSession fbUserSession, String str, int i) {
        int i2;
        int iA00;
        int iA08;
        float fMin;
        C24750yX.A0G(fbUserSession, 0);
        Pair pairA02 = C2CG.A02(uri);
        boolean z = true;
        if (!C18N.A1X(C1CO.A08(), 36312629943735660L)) {
            String path = uri.getPath();
            if (path != null) {
                try {
                    i = new C54098Qox(path).A0V("Orientation", 0);
                    if (i != 6) {
                        i2 = 8;
                        if (i != i2) {
                        }
                    }
                } catch (IOException unused) {
                }
            }
        } else if (i != 90) {
            i2 = 270;
            if (i != i2) {
                z = false;
            }
        }
        if (pairA02 == null) {
            C0M4 c0m4 = this.A00.A00;
            iA00 = C54058QnI.A00(c0m4);
            iA08 = ((C54058QnI) c0m4.get()).A08();
            fMin = 2048.0f;
        } else {
            Number number = (Number) (!z ? pairA02.first : pairA02.second);
            Object obj = !z ? pairA02.second : pairA02.first;
            C0M4 c0m42 = this.A00.A00;
            int iA002 = C54058QnI.A00(c0m42);
            int iA082 = ((C54058QnI) c0m42.get()).A08();
            int iA0D = AbstractC50863Ofy.A0D(number);
            int iA0D2 = AbstractC50863Ofy.A0D((Number) obj);
            float f = iA0D;
            if (f <= 2048.0f) {
                boolean z2 = ((float) iA0D2) > 2048.0f;
                if (z2 && C063805w.A00(FbInjector.A00()) >= 2013) {
                    float f2 = f / iA0D2;
                    int iMax = Math.max(C54058QnI.A00(c0m42), ((C54058QnI) c0m42.get()).A08());
                    return new C78303kQ(iA0D, iA0D2, Math.max(f2 < ((C54058QnI) c0m42.get()).A06() ? Math.max((((C54058QnI) c0m42.get()).A06() * 2048.0f) / f2, iMax) : iMax, 2048.0f), 1.0f);
                }
                if (f > 2048.0f || iA0D2 > 2048.0f) {
                    float f3 = iA002;
                    if ((f3 > 2048.0f || iA082 > 2048.0f) && (C063805w.A00(FbInjector.A00()) >= 2013 || (C063805w.A00(FbInjector.A00()) > 2010 && (str == null || !str.equals("FEED_COMPOSER"))))) {
                        float f4 = iA0D2;
                        float fMin2 = Math.min(f3 / f, iA082 / f4);
                        iA00 = (int) (f * fMin2);
                        iA08 = (int) (f4 * fMin2);
                        float fMax = Math.max(iA00, iA08);
                        fMin = 2048.0f;
                        if (fMax > 2048.0f) {
                            fMin = Math.min(4096.0f, fMax);
                        }
                    }
                }
            }
        }
        return new C78303kQ(iA00, iA08, fMin, 0.6666667f);
    }
}
