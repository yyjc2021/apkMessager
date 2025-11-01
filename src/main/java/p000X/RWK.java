package p000X;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.opengl.GLES20;
import com.facebook.orca.R;

/* loaded from: classes10.dex */
public final class RWK implements Runnable {
    public static final String __redex_internal_original_name = "GradientBackgroundDrawer";
    public GradientDrawable.Orientation A00;
    public InterfaceC55640Rm3 A01;
    public C51047Oj9 A02;
    public int A03;
    public int A04;
    public final C8DC A05;
    public final InterfaceC55907Rs9 A06;

    public RWK(InterfaceC55907Rs9 interfaceC55907Rs9) {
        C24750yX.A0G(interfaceC55907Rs9, 1);
        this.A06 = interfaceC55907Rs9;
        C8DB c8dbA0S = AbstractC50865Og0.A0S();
        c8dbA0S.A00(new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}), "aPosition");
        this.A05 = new C8DC(c8dbA0S);
        this.A00 = GradientDrawable.Orientation.BOTTOM_TOP;
    }

    public void A00() {
        this.A02 = this.A06.AIx(R.raw.underlay_vs, R.raw.underlay_fs, true);
    }

    public final void A01(GradientDrawable.Orientation orientation, int i, int i2) {
        this.A04 = i;
        this.A03 = i2;
        this.A00 = orientation;
        InterfaceC55640Rm3 interfaceC55640Rm3 = this.A01;
        if (interfaceC55640Rm3 != null) {
            interfaceC55640Rm3.CrX();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.A02 == null) {
            A00();
        }
        C51047Oj9 c51047Oj9 = this.A02;
        C24750yX.A0F(c51047Oj9);
        C51046Oj8 c51046Oj8A01 = c51047Oj9.A01();
        GradientDrawable.Orientation orientation = this.A00;
        int[] iArr = QBN.A00;
        int i = iArr[orientation.ordinal()];
        float f = 1.0f;
        switch (i) {
            case 3:
            case 5:
            case 8:
                f = -1.0f;
                break;
            case 4:
            case 6:
            case 7:
                break;
            default:
                f = 0.0f;
                break;
        }
        float f2 = 0.0f;
        switch (i) {
            case 2:
            case 6:
            case 8:
                f2 = 1.0f;
                break;
            case 3:
            case 4:
                break;
            case 5:
            case 7:
            default:
                f2 = -1.0f;
                break;
        }
        GLES20.glUniform2f(C51046Oj8.A00(c51046Oj8A01, "uGradientStartPoint"), f, f2);
        int i2 = iArr[this.A00.ordinal()];
        float f3 = -1.0f;
        switch (i2) {
            case 3:
            case 5:
            case 8:
                f3 = 1.0f;
                break;
            case 4:
            case 6:
            case 7:
                break;
            default:
                f3 = 0.0f;
                break;
        }
        float f4 = 0.0f;
        switch (i2) {
            case 2:
            case 6:
            case 8:
                f4 = -1.0f;
                break;
            case 3:
            case 4:
                break;
            case 5:
            case 7:
            default:
                f4 = 1.0f;
                break;
        }
        GLES20.glUniform2f(C51046Oj8.A00(c51046Oj8A01, "uGradientEndPoint"), f3, f4);
        GLES20.glUniform4f(C51046Oj8.A00(c51046Oj8A01, "uStartColor"), Color.red(this.A04) / 255.0f, Color.green(this.A04) / 255.0f, Color.blue(this.A04) / 255.0f, 1.0f);
        GLES20.glUniform4f(C51046Oj8.A00(c51046Oj8A01, "uEndColor"), Color.red(this.A03) / 255.0f, Color.green(this.A03) / 255.0f, Color.blue(this.A03) / 255.0f, 1.0f);
        c51046Oj8A01.A01(this.A05);
    }
}
