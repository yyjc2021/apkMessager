package p000X;

import android.graphics.RectF;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.QZx */
/* loaded from: classes10.dex */
public final class C53734QZx {
    public static final RectF A0P = AbstractC50864Ofz.A0R();
    public float A00;
    public int A01;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public C53448QHu A0F;
    public C52872Pus A0G;
    public Integer A0H;
    public String A0I;
    public List A0J;
    public Map A0K;
    public Map A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public RectF A0E = A0P;
    public int A04 = -1;
    public int A02 = 30;
    public int A03 = 10;
    public int A0D = -1;

    public final int A00() {
        C52872Pus c52872Pus = this.A0G;
        if (c52872Pus != null) {
            Pfp pfp = Pfp.A0C;
            Pfp pfp2 = c52872Pus.A02;
            if (pfp == pfp2 || 1 != c52872Pus.A01 || Pfp.A0B != pfp2) {
                int i = this.A04;
                if (i != -1) {
                    return i;
                }
                int i2 = this.A01;
                int iMin = Math.min(Math.max((int) (i2 * 0.85d), 655000), i2);
                this.A04 = iMin;
                return iMin;
            }
        }
        return this.A01;
    }

    public String toString() {
        Integer numValueOf;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("sourceWidth", Integer.valueOf(this.A08));
        mapA0w.put("sourceHeight", Integer.valueOf(this.A06));
        mapA0w.put("sourceRotationDegreesClockwise", Integer.valueOf(this.A07));
        mapA0w.put("targetWidth", Integer.valueOf(this.A0C));
        mapA0w.put("targetHeight", Integer.valueOf(this.A0A));
        mapA0w.put("outputAspectRatio", Float.valueOf(this.A00));
        mapA0w.put("shouldRetainAspectRatio", Boolean.valueOf(this.A0O));
        mapA0w.put("targetRotationDegreesClockwise", Integer.valueOf(this.A0B));
        mapA0w.put("outputRotationDegreesClockwise", Integer.valueOf(this.A05));
        mapA0w.put("cropRectangle", this.A0E);
        Integer num = this.A0H;
        if (num != null) {
            numValueOf = Integer.valueOf(1 - num.intValue() != 0 ? 0 : 1);
        } else {
            numValueOf = null;
        }
        mapA0w.put("videoMirroringMode", numValueOf);
        mapA0w.put("baselineBitRate", Integer.valueOf(this.A01));
        mapA0w.put("mainHighBitRate", Integer.valueOf(this.A04));
        mapA0w.put("frameRate", Integer.valueOf(this.A02));
        mapA0w.put("iframeinterval", Integer.valueOf(this.A03));
        mapA0w.put("videoBitrateMode", Integer.valueOf(this.A0D));
        mapA0w.put("videoTranscodeProfileLevelParams", this.A0G);
        mapA0w.put("glRenderers", this.A0J);
        mapA0w.put("debugStats", this.A0I);
        mapA0w.put("forceAvcEncoding", Boolean.valueOf(this.A0M));
        return AbstractC54086QoK.A03(C53734QZx.class, mapA0w);
    }
}
