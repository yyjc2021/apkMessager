package p000X;

import android.graphics.Rect;
import android.media.Image;
import android.util.Pair;
import java.nio.ByteBuffer;

/* renamed from: X.QZp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53726QZp {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public Pair A04;
    public Float A05;
    public Long A06;
    public Long A07;
    public boolean A08;
    public byte[] A09;
    public float[] A0A;
    public C53468QIs[] A0B;
    public Rect A0C;

    public static void A00(Image image, C53729QZs c53729QZs, C53726QZp c53726QZp, boolean z) {
        float[] fArr = (float[]) c53729QZs.A00(C53729QZs.A0Q);
        c53726QZp.A02(image, (Pair) c53729QZs.A00(C53729QZs.A0N), (Float) c53729QZs.A00(C53729QZs.A0M), (Long) c53729QZs.A00(C53729QZs.A0O), (Long) c53729QZs.A00(C53729QZs.A0K), fArr, z);
    }

    public void A01() {
        if (this.A0B != null) {
            int i = 0;
            while (true) {
                C53468QIs[] c53468QIsArr = this.A0B;
                if (i >= c53468QIsArr.length) {
                    break;
                }
                C53468QIs c53468QIs = c53468QIsArr[i];
                ByteBuffer byteBuffer = c53468QIs.A02;
                if (byteBuffer != null) {
                    byteBuffer.clear();
                    c53468QIs.A02 = null;
                }
                i++;
            }
            this.A0B = null;
        }
        this.A09 = null;
        this.A0A = null;
        this.A04 = null;
        this.A07 = null;
        this.A05 = null;
        this.A06 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Image image, Pair pair, Float f, Long l, Long l2, float[] fArr, boolean z) {
        int length;
        this.A08 = z;
        Image.Plane[] planes = image.getPlanes();
        C53468QIs[] c53468QIsArr = this.A0B;
        if (c53468QIsArr != null) {
            int length2 = c53468QIsArr.length;
            length = planes.length;
            if (length2 != length) {
                length = planes.length;
                this.A0B = new C53468QIs[length];
            }
        }
        for (int i = 0; i < length; i++) {
            C53468QIs[] c53468QIsArr2 = this.A0B;
            if (c53468QIsArr2[i] == null) {
                c53468QIsArr2[i] = new C53468QIs();
            }
            c53468QIsArr2[i].A02 = planes[i].getBuffer();
            this.A0B[i].A00 = planes[i].getPixelStride();
            this.A0B[i].A01 = planes[i].getRowStride();
        }
        this.A0A = fArr;
        this.A04 = pair;
        this.A07 = l;
        this.A05 = f;
        this.A06 = l2;
        this.A01 = image.getFormat();
        this.A03 = image.getTimestamp();
        this.A02 = image.getWidth();
        this.A00 = image.getHeight();
        this.A0C = image.getCropRect();
    }
}
