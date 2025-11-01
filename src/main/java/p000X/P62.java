package p000X;

import android.opengl.GLES20;
import com.facebook.orca.R;
import com.facebook.videocodec.effects.model.SolidColorData;
import kotlin.Deprecated;

/* loaded from: classes10.dex */
public final class P62 extends AHC implements InterfaceC22245AiP {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public SolidColorData A04;
    public C8DC A05;
    public C51047Oj9 A06;
    public final C8DA A07;

    public P62() {
        C8DA c8da = new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.A07 = c8da;
        this.A00 = 255.0f;
        C8DB c8dbA0S = AbstractC50865Og0.A0S();
        c8dbA0S.A00(c8da, "aPosition");
        this.A05 = new C8DC(c8dbA0S);
    }

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A0C;
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return "SolidColorRenderer";
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean C24(C8DF c8df, long j) {
        C51047Oj9 c51047Oj9 = this.A06;
        if (c51047Oj9 == null) {
            throw AnonymousClass001.A0O();
        }
        C51046Oj8 c51046Oj8A01 = c51047Oj9.A01();
        GLES20.glUniform4f(C51046Oj8.A00(c51046Oj8A01, "vColor"), this.A03, this.A02, this.A01, this.A00);
        c51046Oj8A01.A01(this.A05);
        return true;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        C24750yX.A0G(interfaceC55907Rs9, 0);
        this.A06 = interfaceC55907Rs9.AIw(R.raw.solid_color_vs, R.raw.solid_color_fs);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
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
        return true;
    }
}
