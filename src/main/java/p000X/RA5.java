package p000X;

import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.facebook.orca.R;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes10.dex */
public final class RA5 implements InterfaceC22245AiP, InterfaceC55715RnG {
    public int A00;
    public InterfaceC55907Rs9 A01;
    public boolean A02;
    public final RK5 A03;
    public final Map A04;
    public final C8DC A05;
    public final C8DA A06;
    public final float[] A07;

    public RA5(boolean z) {
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 1);
        RK5 rk5 = new RK5();
        rk5.A00 = num;
        rk5.A01 = true;
        this.A03 = rk5;
        this.A04 = AnonymousClass001.A0w();
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        this.A07 = fArrA1Y;
        C8DA c8da = new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.A06 = c8da;
        Matrix.setIdentityM(fArrA1Y, 0);
        C8DB c8dbA0S = AbstractC50865Og0.A0S();
        c8dbA0S.A00(c8da, "aPosition");
        this.A05 = AbstractC50865Og0.A0T(c8dbA0S, new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        this.A02 = z;
    }

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return "CopyRenderer";
    }

    @Override // p000X.InterfaceC55715RnG
    public boolean BY5() {
        return true;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean C24(C8DF c8df, long j) {
        int i;
        int i2;
        boolean z;
        C24750yX.A0G(c8df, 0);
        GLES20.glClear(16640);
        RK5 rk5 = this.A03;
        if (rk5.A01 != c8df.A04()) {
            this.A04.clear();
            rk5.A01 = c8df.A04();
        }
        GLES20.glDisable(3042);
        GLES20.glDisable(2929);
        GLES20.glDisable(2884);
        InterfaceC55907Rs9 interfaceC55907Rs9 = this.A01;
        if (interfaceC55907Rs9 == null) {
            throw AnonymousClass001.A0T("cannot be null");
        }
        Map map = this.A04;
        C51047Oj9 c51047Oj9AIx = (C51047Oj9) map.get(rk5);
        if (c51047Oj9AIx == null) {
            Integer num = rk5.A00;
            if (num == C0RG.A00) {
                int i3 = this.A00;
                try {
                    if (i3 == 6) {
                        try {
                            z = this.A02;
                            interfaceC55907Rs9.AIx(R.raw.video_transcode_vs_color_convert, R.raw.video_transcode_fs_rgba_color_convert, z);
                        } catch (Exception unused) {
                            z = this.A02;
                            interfaceC55907Rs9.AIx(R.raw.lite_copy_vs, R.raw.copy_fs, z);
                        }
                        c51047Oj9AIx = interfaceC55907Rs9.AIx(R.raw.video_transcode_vs_color_convert, R.raw.video_transcode_fs_hlg_rgba_color_convert, z);
                    } else if (i3 != 7) {
                        i = R.raw.lite_copy_vs;
                        i2 = R.raw.copy_fs;
                    } else {
                        c51047Oj9AIx = interfaceC55907Rs9.AIx(R.raw.video_transcode_vs_color_convert, R.raw.video_transcode_fs_hlg_rgba_color_convert, this.A02);
                    }
                } catch (Exception unused2) {
                    c51047Oj9AIx = interfaceC55907Rs9.AIx(R.raw.lite_copy_vs, R.raw.copy_fs, this.A02);
                }
                map.put(rk5.clone(), c51047Oj9AIx);
            } else {
                if (num != C0RG.A01) {
                    throw AbstractC10760Rg.A04(AbstractC165597oP.A00(394), num != null ? 1 - num.intValue() != 0 ? "DEFAULT" : "BGRA" : StrictModeDI.empty);
                }
                i = R.raw.lite_copy_vs;
                i2 = R.raw.copy_bgra_fs;
            }
            c51047Oj9AIx = interfaceC55907Rs9.AIx(i, i2, this.A02);
            map.put(rk5.clone(), c51047Oj9AIx);
        }
        C51046Oj8 c51046Oj8A01 = c51047Oj9AIx.A01();
        C24750yX.A0C(c51046Oj8A01);
        c51046Oj8A01.A04("uSTMatrix", c8df.A04);
        c51046Oj8A01.A04("uConstMatrix", c8df.A05);
        c51046Oj8A01.A04("uSceneMatrix", c8df.A03);
        c51046Oj8A01.A04("uContentTransform", c8df.A02);
        c51046Oj8A01.A03("sTexture", c8df.A00());
        c51046Oj8A01.A01(this.A05);
        AbstractC56314S0i.A02(AbstractC165597oP.A00(498), new Object[0]);
        return true;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYY(int i, int i2) {
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        C24750yX.A0G(interfaceC55907Rs9, 0);
        this.A01 = interfaceC55907Rs9;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYd(RectF rectF) {
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
        this.A01 = null;
        this.A04.clear();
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
        return false;
    }

    public RA5() {
        this(true);
    }
}
