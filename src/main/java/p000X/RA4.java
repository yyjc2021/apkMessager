package p000X;

import android.graphics.RectF;
import android.net.Uri;
import android.opengl.Matrix;
import java.nio.FloatBuffer;
import kotlin.Deprecated;

/* loaded from: classes10.dex */
public final class RA4 implements InterfaceC22245AiP, InterfaceC55715RnG {
    public RA9 A00;
    public C52601Pq8 A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A0N;
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return "LiteRelativeImageOverlayRenderer";
    }

    @Override // p000X.InterfaceC55715RnG
    public boolean BY5() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean C24(C8DF c8df, long j) {
        float f;
        C24750yX.A0G(c8df, 0);
        if (!this.A03) {
            C52601Pq8 c52601Pq8 = this.A01;
            if (c52601Pq8 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            float fA01 = 0.0f;
            if (c52601Pq8.A03) {
                float[] fArr = c8df.A02;
                if (fArr == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                float[] fArr2 = new float[4];
                Matrix.multiplyMV(fArr2, 0, fArr, 0, new float[]{-1.0f, 1.0f, 0.0f, 0.0f}, 0);
                float f2 = fArr2[1];
                float[] fArr3 = new float[4];
                Matrix.multiplyMV(fArr3, 0, fArr, 0, new float[]{-1.0f, 1.0f, 0.0f, 0.0f}, 0);
                float f3 = fArr3[1];
                fA01 = (0.0f * f3) + ((1.0f - f2) / AbstractC165607oQ.A01(1.0f, -1.0f));
                f = (c52601Pq8.A00 * f3) + fA01;
            } else {
                f = 0.0f + c52601Pq8.A00;
            }
            float f4 = 0.0f + c52601Pq8.A01;
            float fA012 = AbstractC165607oQ.A01(1.0f, -1.0f);
            float f5 = ((0.0f * fA012) - 1.0f) + 0.0f;
            float f6 = ((1.0f - fA01) * fA012) - 1.0f;
            float f7 = ((f4 * fA012) - 1.0f) + 0.0f;
            float f8 = ((1.0f - f) * fA012) - 1.0f;
            RA9 ra9 = this.A00;
            String str = c52601Pq8.A02;
            Uri uriA04 = str == null ? null : C0C4.A04(str);
            Uri uri = ra9.A04;
            if (uri == null || !uri.equals(uriA04)) {
                RA9.A00(ra9, AnonymousClass001.A1T(uriA04));
                ra9.A0B.A00 = uriA04;
                ra9.A04 = uriA04;
            }
            float[] fArr4 = AbstractC53313QBu.A00;
            fArr4[0] = f5;
            fArr4[1] = f8;
            fArr4[2] = f7;
            fArr4[3] = f8;
            AbstractC50866Og1.A1W(fArr4, f5, f6, f7);
            fArr4[7] = f6;
            ra9.A0B.A01 = fArr4;
            FloatBuffer floatBuffer = ra9.A08.A01;
            floatBuffer.put(fArr4);
            floatBuffer.position(0);
            this.A03 = true;
        }
        return this.A00.C24(c8df, j);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYY(int i, int i2) {
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        C24750yX.A0G(interfaceC55907Rs9, 0);
        this.A00.CYc(interfaceC55907Rs9);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYd(RectF rectF) {
        C24750yX.A0G(rectF, 0);
        this.A00.CYd(rectF);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
        this.A00.CYe();
    }

    @Override // p000X.InterfaceC22245AiP
    public void CwE(InterfaceC55818RqE interfaceC55818RqE) {
    }

    @Override // p000X.InterfaceC22245AiP
    @Deprecated(message = "")
    public boolean D8y() {
        return false;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean isEnabled() {
        return this.A00.isEnabled();
    }
}
