package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import java.util.Map;

/* renamed from: X.67A, reason: invalid class name */
/* loaded from: classes4.dex */
public class C67A extends AbstractC36457HTv {
    public final int A00;
    public final int A01 = -16777216;
    public final String A02;
    public final boolean A03;
    public final /* synthetic */ C64T A04;

    public C67A(C64T c64t, String str, int i, boolean z) {
        this.A04 = c64t;
        this.A02 = str;
        this.A00 = i;
        this.A03 = z;
    }

    @Override // p000X.AbstractC36457HTv
    public void A02(Bitmap bitmap) {
        HZS hzsA00;
        int i = this.A01;
        if (this.A03 && (hzsA00 = ((C36508HWj) C273418w.A0D(this.A04.A00)).A00(bitmap, this.A02)) != null) {
            HZT hzt = HZT.A08;
            Map map = hzsA00.A04;
            C41791Jne c41791Jne = (C41791Jne) map.get(hzt);
            if (c41791Jne != null || (c41791Jne = (C41791Jne) map.get(HZT.A04)) != null || (c41791Jne = (C41791Jne) map.get(HZT.A03)) != null) {
                i = c41791Jne.A05;
            }
        }
        Canvas canvas = new Canvas(bitmap);
        int i2 = this.A00;
        if (i2 == 1) {
            canvas.drawColor(AbstractC43351vP.A06(i, 144));
            return;
        }
        int[] iArr = {0, AbstractC43351vP.A06(i, 111), AbstractC43351vP.A06(i, 239)};
        float[] fArr = {0.1f, 0.6f, 0.9f};
        if (i2 == 2) {
            iArr = new int[]{i & 16777215, AbstractC43351vP.A06(i, 61), AbstractC43351vP.A06(i, 191)};
            fArr = new float[]{0.1f, 0.5f, 0.99f};
        }
        Paint paint = new Paint(5);
        paint.setShader(new LinearGradient(bitmap.getWidth() / 2, 0.0f, bitmap.getWidth() / 2, bitmap.getHeight(), iArr, fArr, Shader.TileMode.CLAMP));
        canvas.drawPaint(paint);
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        String string;
        if (this instanceof C67B) {
            C67B c67b = (C67B) this;
            string = AbstractC10760Rg.A0V(c67b.A01, c67b.A00);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(this.A02);
            sb.append(this.A01);
            sb.append(this.A03);
            sb.append(this.A00);
            string = sb.toString();
        }
        return new L7M(string);
    }
}
