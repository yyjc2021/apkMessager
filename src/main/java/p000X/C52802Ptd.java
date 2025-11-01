package p000X;

import java.util.HashMap;
import java.util.List;

/* renamed from: X.Ptd */
/* loaded from: classes10.dex */
public final class C52802Ptd {
    public double A00;
    public double A01;
    public double A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public long A0Q;
    public long A0R;
    public long A0S;
    public C53992Qki A0T;
    public C53992Qki A0U;
    public C53992Qki A0V;
    public C53992Qki A0W;
    public C53992Qki A0X;
    public Integer A0Y;
    public String A0Z;
    public HashMap A0a;
    public List A0b;
    public List A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public boolean A0w;
    public boolean A0x;
    public boolean A0y;
    public boolean A0z;
    public boolean A10;
    public boolean A11;
    public boolean A12;
    public boolean A13;
    public boolean A14;
    public boolean A15;
    public boolean A16;
    public boolean A17;
    public boolean A18;
    public boolean A19;
    public boolean A1A;
    public boolean A1B;
    public boolean A1C;
    public boolean A1D;
    public boolean A1E;
    public boolean A1F;
    public boolean A1G;
    public boolean A1H;
    public boolean A1I;
    public boolean A1J;
    public boolean A1K;
    public boolean A1L;
    public boolean A1M;
    public boolean A1N;
    public boolean A1O;
    public boolean A1P;
    public boolean A1Q;
    public boolean A1R;
    public boolean A1S;
    public boolean A1T;
    public boolean A1U;
    public boolean A1V;
    public boolean A1W;
    public boolean A1X;
    public boolean A1Y;
    public boolean A1Z;
    public boolean A1a;
    public boolean A1b;
    public boolean A1c;
    public boolean A1d;
    public boolean A1e;
    public boolean A1f;
    public boolean A1g;
    public boolean A1h;
    public boolean A1i;
    public boolean A1j;
    public boolean A1k;
    public boolean A1l;
    public boolean A1m;
    public boolean A1n;
    public boolean A1o;
    public boolean A1p;
    public boolean A1q;
    public boolean A1r;
    public float[] A1s;
    public int[] A1t;
    public int[] A1u;

    public String A00() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (this.A17) {
            sbA0k.append("focusMode=");
            sbA0k.append(this.A0D);
        }
        if (this.A1P) {
            sbA0k.append("lensFocusDistance=");
            sbA0k.append(this.A05);
        }
        if (this.A0l) {
            sbA0k.append(",autoExposureEnabled=");
            sbA0k.append(this.A0k);
        }
        if (this.A0d) {
            sbA0k.append(",antibanding=");
            sbA0k.append(this.A07);
        }
        if (this.A0x) {
            sbA0k.append(",colorEffect=");
            sbA0k.append(this.A09);
        }
        if (this.A0n) {
            sbA0k.append(",autoExposureLock=");
            sbA0k.append(this.A0m);
        }
        if (this.A0r) {
            sbA0k.append(",autoWhiteBalanceLock=");
            sbA0k.append(this.A0q);
        }
        if (this.A14) {
            sbA0k.append(",flashMode=");
            sbA0k.append(this.A0C);
        }
        if (this.A10) {
            sbA0k.append(",exposureCompensation=");
            sbA0k.append(this.A0B);
        }
        if (this.A16) {
            sbA0k.append(",focusAreas=");
            List list = this.A0b;
            C06D.A02(list);
            sbA0k.append(AbstractC53883Qhv.A04(list));
        }
        if (this.A1M) {
            sbA0k.append(",jpegQuality=");
            sbA0k.append(this.A0F);
        }
        if (this.A1N) {
            sbA0k.append(",jpegThumbnailQuality=");
            sbA0k.append(this.A0G);
        }
        if (this.A1O) {
            sbA0k.append(",jpegThumbnailSize=");
            C53992Qki c53992Qki = this.A0T;
            C06D.A02(c53992Qki);
            C53992Qki.A01(c53992Qki, sbA0k);
        }
        if (this.A1T) {
            sbA0k.append(",meteringAreas=");
            List list2 = this.A0c;
            C06D.A02(list2);
            sbA0k.append(AbstractC53883Qhv.A04(list2));
        }
        if (this.A1X) {
            sbA0k.append(",pictureFormat=");
            sbA0k.append(this.A0J);
        }
        if (this.A1Y) {
            sbA0k.append(",pictureSize=");
            C53992Qki c53992Qki2 = this.A0U;
            C06D.A02(c53992Qki2);
            C53992Qki.A01(c53992Qki2, sbA0k);
        }
        if (this.A1q) {
            sbA0k.append(",yuvPictureSize=");
            C53992Qki c53992Qki3 = this.A0X;
            C06D.A02(c53992Qki3);
            C53992Qki.A01(c53992Qki3, sbA0k);
        }
        if (this.A1Z) {
            sbA0k.append(",previewFormat=");
            sbA0k.append(this.A0K);
        }
        if (this.A1b) {
            sbA0k.append(",previewFrameRate=");
            sbA0k.append(this.A0L);
        }
        if (this.A1a) {
            sbA0k.append(",previewFrameRateRange=");
            int[] iArr = this.A1u;
            C06D.A02(iArr);
            sbA0k.append(AbstractC50863Ofy.A0G(iArr));
            sbA0k.append('-');
            sbA0k.append(iArr[1]);
        }
        if (this.A1c) {
            sbA0k.append(",previewSize=");
            C53992Qki c53992Qki4 = this.A0V;
            C06D.A02(c53992Qki4);
            C53992Qki.A01(c53992Qki4, sbA0k);
        }
        if (this.A1h) {
            sbA0k.append(",sceneMode=");
            sbA0k.append(this.A0M);
        }
        if (this.A1o) {
            sbA0k.append(",videoStabilizationEnabled=");
            sbA0k.append(this.A1n);
        }
        if (this.A1e) {
            sbA0k.append(",previewStabilizationEnabled=");
            sbA0k.append(this.A1d);
        }
        if (this.A1V) {
            sbA0k.append(",opticalStabilizationEnabled=");
            sbA0k.append(this.A1U);
        }
        if (this.A1m) {
            sbA0k.append(",videoSize=");
            C53992Qki c53992Qki5 = this.A0W;
            C06D.A02(c53992Qki5);
            C53992Qki.A01(c53992Qki5, sbA0k);
        }
        if (this.A1k) {
            sbA0k.append(",videoRecorderFrameRate=");
            Integer num = this.A0Y;
            C06D.A02(num);
            sbA0k.append(num);
        }
        if (this.A1p) {
            sbA0k.append(",whiteBalance=");
            sbA0k.append(this.A0O);
        }
        if (this.A1r) {
            sbA0k.append(",zoom=");
            sbA0k.append(this.A0P);
        }
        if (this.A1i) {
            sbA0k.append(",smoothZoom=");
            sbA0k.append(this.A06);
        }
        if (this.A1I) {
            sbA0k.append(",hdrSceneModeEnabled=");
            sbA0k.append(this.A1H);
        }
        if (this.A1g) {
            sbA0k.append(",recordingHint=");
            sbA0k.append(this.A1f);
        }
        if (this.A1A) {
            sbA0k.append(",gpsAltitude=");
            sbA0k.append(this.A00);
        }
        if (this.A1B) {
            sbA0k.append(",gpsLatitude=");
            sbA0k.append(this.A01);
        }
        if (this.A1C) {
            sbA0k.append(",gpsLongitude=");
            sbA0k.append(this.A02);
        }
        if (this.A1D) {
            sbA0k.append(",gpsProcessingMethod=");
            sbA0k.append(this.A0Z);
        }
        if (this.A1E) {
            sbA0k.append(",gpsTimestamp=");
            sbA0k.append(this.A0R);
        }
        if (this.A1W) {
            sbA0k.append(",photoRotation=");
            sbA0k.append(this.A0I);
        }
        if (this.A1L) {
            sbA0k.append(",isoSensitivity=");
            sbA0k.append(this.A0E);
        }
        if (this.A13) {
            sbA0k.append(",exposureTime=");
            sbA0k.append(this.A0Q);
        }
        if (this.A0y) {
            sbA0k.append(",control3aMode=");
            sbA0k.append(this.A0A);
        }
        if (this.A0e) {
            sbA0k.append(",aperture=");
            sbA0k.append(this.A03);
        }
        if (this.A0u) {
            sbA0k.append(",colorCorrectionGains=");
            sbA0k.append(this.A1s);
        }
        if (this.A0v) {
            sbA0k.append(",colorCorrectionMode=");
            sbA0k.append(this.A08);
        }
        if (this.A0w) {
            sbA0k.append(",colorCorrectionTransform=");
            sbA0k.append(this.A1t);
        }
        if (this.A19) {
            sbA0k.append(",frameMetaDataEnabled=");
            sbA0k.append(this.A18);
        }
        if (this.A0h) {
            sbA0k.append(",arCoreEnabled=");
            sbA0k.append(this.A0g);
        }
        if (this.A1S) {
            sbA0k.append(",lowLightMode=");
            sbA0k.append(this.A0H);
        }
        if (this.A0t) {
            sbA0k.append(",bokehMode=");
            sbA0k.append(this.A0s);
        }
        if (this.A15) {
            sbA0k.append(",flashStrength=");
            sbA0k.append(this.A04);
        }
        if (this.A1j) {
            sbA0k.append(",streamUseCase=");
            sbA0k.append(this.A0S);
        }
        if (this.A1G) {
            sbA0k.append(",hdrHLG10CreationEnabled=");
            sbA0k.append(this.A1F);
        }
        if (this.A1R) {
            sbA0k.append(",lowLightBoostModeEnabled=");
            sbA0k.append(this.A1Q);
        }
        if (!this.A0z) {
            return sbA0k.toString();
        }
        C06D.A02(null);
        throw C0RU.createAndThrow();
    }
}
