package p000X;

import android.media.MediaCodecInfo;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class QQN {
    public final ArrayList A00(C53733QZw c53733QZw, C54044Qmv c54044Qmv, QQI qqi) {
        return A01(c53733QZw, c54044Qmv, qqi, 1280, 2600000, 10, false, false);
    }

    public final ArrayList A01(C53733QZw c53733QZw, C54044Qmv c54044Qmv, QQI qqi, int i, int i2, int i3, boolean z, boolean z2) {
        C53868Qhf c53868Qhf;
        boolean zA1Z;
        C53749QaG c53749QaG;
        int i4 = i;
        C24750yX.A0G(qqi, 1);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        MediaCodecInfo.CodecCapabilities codecCapabilitiesA01 = AbstractC54022QmM.A01();
        int iMax = (codecCapabilitiesA01 == null || codecCapabilitiesA01.getVideoCapabilities() == null) ? Integer.MAX_VALUE : (int) Math.max(AbstractC50864Ofz.A08(codecCapabilitiesA01.getVideoCapabilities().getSupportedHeights()), AbstractC50864Ofz.A08(codecCapabilitiesA01.getVideoCapabilities().getSupportedWidths()));
        InterfaceC55878RrX interfaceC55878RrX = qqi.A0b;
        if (i2 > 0 && interfaceC55878RrX != null && c53733QZw != null) {
            if (z2) {
                c53868Qhf = new C53868Qhf(i4, -1, i2, z, i3);
            } else {
                if (iMax < i4 && qqi.A02.A04()) {
                    i4 = iMax;
                }
                c53868Qhf = new C53868Qhf(-1, i4, i2, z, i3);
            }
            QSV qsv = qqi.A02;
            C53734QZx c53734QZxA03 = AbstractC54022QmM.A03(c53733QZw, qqi.A0S, c53868Qhf, c54044Qmv, qsv.A0J(), qsv.A04());
            if (qqi.A0h) {
                c53749QaG = new C53749QaG(c53734QZxA03, PeU.A02, false, false);
            } else {
                boolean z3 = false;
                long j = qqi.A07;
                if (j < 0) {
                    j = 0;
                }
                long j2 = qqi.A06;
                if (j2 < 0) {
                    j2 = c53733QZw.A07;
                }
                long j3 = j2 - j;
                if (j3 <= 0) {
                    j3 = -1;
                }
                boolean zA1X = qsv instanceof C51856P6n ? ((C51856P6n) qsv).A01 ? true : C18N.A1X(C1CO.A08(), 36324518402283167L) : false;
                if (!interfaceC55878RrX.ADk() || zA1X) {
                    zA1Z = false;
                } else {
                    zA1Z = ECH.A1Z((j3 > LocationComponentOptions.STALE_STATE_DELAY_MS ? 1 : (j3 == LocationComponentOptions.STALE_STATE_DELAY_MS ? 0 : -1)));
                    if (j3 > LocationComponentOptions.STALE_STATE_DELAY_MS) {
                    }
                    c53749QaG = new C53749QaG(c53734QZxA03, PeU.A05, zA1Z, z3);
                }
                z3 = true;
                c53749QaG = new C53749QaG(c53734QZxA03, PeU.A05, zA1Z, z3);
            }
            arrayListA0t.add(c53749QaG);
        }
        arrayListA0t.addAll(A02(c54044Qmv, qqi));
        return arrayListA0t;
    }

    public final ArrayList A02(C54044Qmv c54044Qmv, QQI qqi) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (qqi.A02.A0O() && C54085QoJ.A05(c54044Qmv, qqi)) {
            arrayListA0t.add(new C53749QaG(null, PeU.A02, false, false));
        }
        if (C54085QoJ.A06(c54044Qmv, qqi)) {
            arrayListA0t.add(new C53749QaG(null, PeU.A03, false, false));
        }
        return arrayListA0t;
    }
}
