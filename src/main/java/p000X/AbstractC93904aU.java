package p000X;

import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.io.IOException;
import java.util.Collections;

/* renamed from: X.4aU */
/* loaded from: classes4.dex */
public abstract class AbstractC93904aU {
    public static final C08060Dl A00;

    static {
        C08060Dl c08060Dl = new C08060Dl(4);
        Collections.addAll(c08060Dl, 2, 7, 4, 5);
        A00 = c08060Dl;
    }

    public static final int A00(C78303kQ c78303kQ, C49272Fd c49272Fd, C2CF c2cf, boolean z) throws IOException {
        int i;
        int i2;
        if (z && c78303kQ != null) {
            int iA02 = A02(c49272Fd, c2cf);
            C08060Dl c08060Dl = A00;
            C2CF.A03(c2cf);
            int iA01 = c08060Dl.contains(Integer.valueOf(c2cf.A00)) ? A01(c49272Fd, c2cf) : 0;
            if (iA02 == 90 || iA02 == 270 || iA01 == 5 || iA01 == 7) {
                C2CF.A03(c2cf);
                i = c2cf.A01;
                C2CF.A03(c2cf);
                i2 = c2cf.A05;
            } else {
                C2CF.A03(c2cf);
                i = c2cf.A05;
                C2CF.A03(c2cf);
                i2 = c2cf.A01;
            }
            float f = i;
            float f2 = i2;
            float fMax = Math.max(c78303kQ.A03 / f, c78303kQ.A02 / f2);
            float f3 = f * fMax;
            float f4 = c78303kQ.A00;
            if (f3 > f4) {
                fMax = f4 / f;
            }
            if (f2 * fMax > f4) {
                fMax = f4 / f2;
            }
            int i3 = (int) (c78303kQ.A01 + (fMax * 8.0f));
            if (i3 <= 8) {
                if (i3 < 1) {
                    return 1;
                }
                return i3;
            }
        }
        return 8;
    }

    public static final int A01(C49272Fd c49272Fd, C2CF c2cf) throws IOException {
        C2CF.A03(c2cf);
        int i = c2cf.A00;
        C08060Dl c08060Dl = A00;
        int iIndexOf = c08060Dl.indexOf(Integer.valueOf(i));
        if (iIndexOf < 0) {
            throw AnonymousClass001.A0L("Only accepts inverted exif orientations");
        }
        int i2 = c49272Fd.A00;
        if (i2 == -1) {
            i2 = 0;
        }
        E e = c08060Dl.get((iIndexOf + (i2 / 90)) % c08060Dl.size());
        C24750yX.A0C(e);
        return AnonymousClass001.A01(e);
    }

    public static final int A02(C49272Fd c49272Fd, C2CF c2cf) throws IOException {
        int i = 0;
        int i2 = c49272Fd.A00;
        if (i2 != -2) {
            C2CF.A03(c2cf);
            int i3 = c2cf.A02;
            if (i3 == 90 || i3 == 180 || i3 == 270) {
                C2CF.A03(c2cf);
                i = c2cf.A02;
            } else {
                i = 0;
            }
            if (i2 != -1) {
                return (i + i2) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
            }
        }
        return i;
    }
}
