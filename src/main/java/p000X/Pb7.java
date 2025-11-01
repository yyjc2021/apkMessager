package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.GLU;
import android.os.Process;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.View;
import com.facebook.orca.R;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class Pb7 extends AbstractTextureViewSurfaceTextureListenerC51384Os9 implements GLSurfaceView.Renderer, Choreographer.FrameCallback {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public float A0B;
    public float A0C;
    public float A0D;
    public float A0E;
    public float A0F;
    public float A0G;
    public float A0H;
    public float A0I;
    public float A0J;
    public float A0K;
    public float A0L;
    public float A0M;
    public float A0N;
    public float A0O;
    public int A0P;
    public int A0Q;
    public int A0R;
    public int A0S;
    public int A0T;
    public int A0U;
    public int A0V;
    public int A0W;
    public int A0X;
    public int A0Y;
    public int A0Z;
    public int A0a;
    public int A0b;
    public int A0c;
    public int A0d;
    public int A0e;
    public int A0f;
    public int A0g;
    public int A0h;
    public int A0i;
    public int A0j;
    public int A0k;
    public int A0l;
    public int A0m;
    public int A0n;
    public int A0o;
    public int A0p;
    public int A0q;
    public int A0r;
    public int A0s;
    public int A0t;
    public int A0u;
    public int A0v;
    public int A0w;
    public int A0x;
    public int A0y;
    public int A0z;
    public int A10;
    public int A11;
    public int A12;
    public int A13;
    public int A14;
    public int A15;
    public long A16;
    public C52855Pua A17;
    public Qm3 A18;
    public C53753QaL A19;
    public C53753QaL A1A;
    public C53753QaL A1B;
    public QRG A1C;
    public QRG A1D;
    public Integer A1E;
    public Integer A1F;
    public Integer A1G;
    public Integer A1H;
    public Integer A1I;
    public Integer A1J;
    public FloatBuffer A1K;
    public List A1L;
    public C0MK A1M;
    public C0MK A1N;
    public boolean A1O;
    public boolean A1P;
    public boolean A1Q;
    public boolean A1R;
    public boolean A1S;
    public boolean A1T;
    public boolean A1U;
    public boolean A1V;
    public float A1W;
    public float A1X;
    public float A1Y;
    public float A1Z;
    public int A1a;
    public final float A1b;
    public final float A1c;
    public final float A1d;
    public final float A1e;
    public final float A1f;
    public final float A1g;
    public final float A1h;
    public final float A1i;
    public final float A1j;
    public final float A1k;
    public final float A1l;
    public final float A1m;
    public final float A1n;
    public final float A1o;
    public final float A1p;
    public final float A1q;
    public final float A1r;
    public final float A1s;
    public final float A1t;
    public final float A1u;
    public final float A1v;
    public final float A1w;
    public final float A1x;
    public final int A1y;
    public final List A1z;
    public final List A20;
    public final C0WC A21;
    public final float A22;
    public final C0MK A23;
    public final C0MK A24;
    public final C0WF A25;

    /* JADX WARN: Removed duplicated region for block: B:86:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x026c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pb7(Context context) {
        int i;
        C52855Pua c52855Pua;
        String strA0C;
        String strA0C2;
        super(context);
        C0VW c0vw = new C0VW(PeM.A04);
        this.A21 = c0vw;
        this.A25 = c0vw;
        Integer num = C0RG.A00;
        this.A1H = num;
        this.A1u = 0.8f;
        Float fValueOf = Float.valueOf(1.0f);
        this.A23 = AbstractC50865Og0.A19(fValueOf);
        this.A24 = AbstractC50865Og0.A19(fValueOf);
        this.A1q = 0.7f;
        this.A1n = 1.2f;
        this.A22 = 1.0f;
        this.A1b = 70.0f;
        this.A1m = 350.0f;
        this.A1l = 0.7145f;
        this.A1x = 0.6055085f;
        this.A1i = 6.0f;
        this.A1h = 1.8f;
        this.A1g = 1.4f;
        this.A1j = 1.45f;
        this.A1k = 6.0f;
        Float fValueOf2 = Float.valueOf(2.0f);
        Float fValueOf3 = Float.valueOf(3.0f);
        this.A1z = AbstractC16250gj.A1H(C18N.A17(fValueOf2, fValueOf3), AbstractC50866Og1.A0s(fValueOf3, -2.4f), AbstractC50866Og1.A0s(fValueOf, 1.5f), AbstractC50866Og1.A0s(Float.valueOf(4.0f), -0.9f), AbstractC50866Og1.A0s(fValueOf, 0.6f));
        this.A18 = Qm3.A0I.A00(num);
        this.A1F = num;
        this.A08 = 1.0f;
        this.A0C = 10.0f;
        this.A0B = 10.5f;
        this.A1J = num;
        this.A1G = num;
        this.A01 = 2.8f;
        this.A1f = 2.0f;
        this.A1N = new Qm3(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143).A0G;
        this.A1M = new Qm3(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143).A0E;
        ArrayList arrayListA0u = AnonymousClass001.A0u(5);
        for (int i2 = 0; i2 < 5; i2++) {
            AbstractC50863Ofy.A1S(arrayListA0u, 0.0f);
        }
        this.A1L = arrayListA0u;
        this.A04 = 0.016666668f;
        this.A0N = 1.0f;
        this.A02 = 1.0f;
        this.A1Z = 1.0f;
        this.A1c = 10.0f;
        this.A1e = 0.65f;
        this.A1d = 0.72f;
        this.A1t = 2.0f;
        this.A1s = -6.2831855f;
        this.A1p = 0.17f;
        this.A1o = 1.0f;
        this.A1y = 10;
        this.A20 = AnonymousClass001.A0t();
        this.A05 = 1.0f;
        this.A0G = 1.0f;
        this.A1r = 0.3f;
        this.A0D = 1.0f;
        this.A0E = 1.0f;
        this.A0P = -16777216;
        this.A0R = -16777216;
        this.A0Q = -16777216;
        C53753QaL c53753QaL = C53753QaL.A07;
        this.A19 = c53753QaL;
        this.A1B = c53753QaL;
        this.A1A = c53753QaL;
        this.A0J = 0.5f;
        this.A1w = 5.0f;
        this.A1v = 0.005f;
        this.A1O = true;
        System.currentTimeMillis();
        this.A1I = num;
        this.A0O = 0.5f;
        this.A1C = new QRG(A0E(fValueOf), new Qm3(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143).A0B, new Qm3(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143).A0A, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, A03(new Qm3(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143), num, null), 1.0f, 0.0f);
        if (super.A05 != null) {
            throw AnonymousClass001.A0P(AbstractC36434HSp.A00(55));
        }
        super.A00 = 3;
        Pb6 pb6 = new Pb6(this);
        if (super.A05 != null) {
            throw AnonymousClass001.A0P(AbstractC36434HSp.A00(55));
        }
        super.A02 = pb6;
        if (super.A03 == null) {
            super.A03 = new QGY(this);
        }
        if (super.A04 == null) {
            super.A04 = new QAX();
        }
        super.A01 = this;
        C55200RcM c55200RcM = new C55200RcM(super.A07);
        c55200RcM.start();
        super.A05 = c55200RcM;
        QO3 qo3 = AbstractTextureViewSurfaceTextureListenerC51384Os9.A09;
        synchronized (qo3) {
            c55200RcM.A00 = 0;
            qo3.notifyAll();
        }
        Context context2 = getContext();
        C24750yX.A0C(context2);
        C0T6.A01("loadShaderFromResource", -1371654812);
        try {
            strA0C = A0C(context2, R.raw.voice_embodiment_vertex);
            strA0C2 = A0C(context2, R.raw.voice_embodiment_shader);
        } catch (Exception unused) {
            i = -2042956070;
        } catch (Throwable th) {
            C0T6.A00(-1209719149);
            throw th;
        }
        if (strA0C.length() != 0 && strA0C2.length() != 0) {
            c52855Pua = new C52855Pua();
            c52855Pua.A01 = strA0C;
            c52855Pua.A00 = strA0C2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C0T6.A00(556126545);
            this.A17 = c52855Pua;
            if (c52855Pua != null) {
            }
            this.A16 = System.nanoTime();
            this.A1P = true;
            Choreographer.getInstance().postFrameCallback(this);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, AbstractC43441vY.A2e);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            A0M(C0RG.A00(9)[typedArrayObtainStyledAttributes.getInt(0, 0)]);
            typedArrayObtainStyledAttributes.recycle();
            this.A1O = true;
            setOpaque(false);
        }
        i = -30845389;
        C0T6.A00(i);
        c52855Pua = null;
        this.A17 = c52855Pua;
        if (c52855Pua != null) {
            C18960nH.A0E("VoiceEmbodimentView", "Failed to load shader sources");
        } else {
            FloatBuffer floatBufferAsFloatBuffer = AbstractC44813L6s.A0l(32).asFloatBuffer();
            floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
            floatBufferAsFloatBuffer.position(0);
            this.A1K = floatBufferAsFloatBuffer;
        }
        this.A16 = System.nanoTime();
        this.A1P = true;
        Choreographer.getInstance().postFrameCallback(this);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes((AttributeSet) null, AbstractC43441vY.A2e);
        C24750yX.A0C(typedArrayObtainStyledAttributes2);
        A0M(C0RG.A00(9)[typedArrayObtainStyledAttributes2.getInt(0, 0)]);
        typedArrayObtainStyledAttributes2.recycle();
        this.A1O = true;
        setOpaque(false);
    }

    public static final float A00(float f) {
        float f2;
        int i = 0;
        float f3 = 0.0f;
        float f4 = 1.0f;
        while (true) {
            f2 = (f3 + f4) / 2.0f;
            float f5 = 1.0f - f2;
            float f6 = 3.0f * f5;
            float f7 = (f6 * f5 * f2 * 0.7f) + (f6 * f2 * f2 * 0.0f) + (f2 * f2 * f2);
            if (AbstractC165607oQ.A01(f7, f) < 0.001f) {
                break;
            }
            if (f7 < f) {
                f3 = f2;
            } else {
                f4 = f2;
            }
            i++;
            if (i >= 8) {
                f2 = (f3 + f4) / 2.0f;
                break;
            }
        }
        float f8 = 1.0f - f2;
        float f9 = 3.0f * f8;
        return (f8 * f9 * f2 * 0.0f) + (f9 * f2 * f2 * 1.0f) + (f2 * f2 * f2);
    }

    public static float A01(float f, float f2) {
        return 1.0f / (((float) Math.exp(f * f2)) + 1.0f);
    }

    public static final float A02(float f, float f2) {
        float fA01;
        float fMax = Math.max(0.0f, f - f2) % 6.0f;
        if (fMax < 3.0f) {
            float fA012 = A01(-10.0f, (fMax / 3.0f) - 0.5f);
            float fA013 = A01(10.0f, 0.5f);
            fA01 = (fA012 - fA013) / (A01(-10.0f, 0.5f) - fA013);
        } else {
            float fA014 = A01(-10.0f, ((fMax - 3.0f) / 3.0f) - 0.5f);
            float fA015 = A01(10.0f, 0.5f);
            fA01 = 1.0f - ((fA014 - fA015) / (A01(-10.0f, 0.5f) - fA015));
        }
        return fA01 * 2.6f;
    }

    private final float A03(Qm3 qm3, Integer num, C0MK c0mk) {
        float fA00;
        C0MK c0mk2;
        switch (num.intValue()) {
            case 0:
            case 1:
            case 3:
            case 5:
            case 8:
                c0mk2 = qm3.A0A;
                fA00 = C18N.A00(c0mk2.first) * 0.7f * 1.25f;
                return fA00 - 0.035f;
            case 2:
            case 7:
                fA00 = 0.9f * (c0mk != null ? C18N.A00(c0mk.second) : A04(this, qm3.A04)) * 0.7f * 1.25f;
                return fA00 - 0.035f;
            case 4:
                c0mk2 = qm3.A0H;
                fA00 = C18N.A00(c0mk2.first) * 0.7f * 1.25f;
                return fA00 - 0.035f;
            case 6:
                c0mk2 = qm3.A0C;
                fA00 = C18N.A00(c0mk2.first) * 0.7f * 1.25f;
                return fA00 - 0.035f;
            default:
                throw C18N.A16();
        }
    }

    public static float A04(Pb7 pb7, C03R c03r) {
        float fFloatValue = ((Number) c03r.first).floatValue();
        return fFloatValue + ((((Number) c03r.second).floatValue() - fFloatValue) * pb7.A0O);
    }

    public static final int A05(float f, int i, int i2) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    public static final int A06(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        A0I("glCreateShader");
        GLES20.glShaderSource(iGlCreateShader, str);
        A0I("glShaderSource");
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        throw AbstractC10760Rg.A06("Shader compilation failed: ", strGlGetShaderInfoLog);
    }

    private final int A07(String str) {
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.A1a, str);
        if (iGlGetUniformLocation == -1) {
            C18960nH.A0F("VoiceEmbodimentView", AbstractC10760Rg.A0Z("Failed to find uniform: ", str));
        }
        return iGlGetUniformLocation;
    }

    private final C53596QQt A08() {
        Float fValueOf;
        List listA0E;
        List listA1H;
        Float[] fArr;
        Float fValueOf2;
        Float fValueOf3;
        List listA1H2;
        Float[] fArr2;
        int iIntValue = this.A1H.intValue();
        if (iIntValue == 1) {
            fValueOf = Float.valueOf(1.0f);
            listA0E = A0E(fValueOf);
            Float fValueOf4 = Float.valueOf(0.5f);
            listA1H = AbstractC16250gj.A1H(fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf, fValueOf);
            fArr = new Float[6];
            Float fValueOf5 = Float.valueOf(0.65f);
            fArr[0] = fValueOf5;
            fArr[1] = fValueOf5;
            fValueOf2 = Float.valueOf(0.72f);
        } else {
            if (iIntValue == 0) {
                fValueOf = Float.valueOf(1.0f);
                listA0E = A0E(fValueOf);
                Float fValueOf6 = Float.valueOf(0.721f);
                fValueOf3 = Float.valueOf(0.781f);
                listA1H = AbstractC16250gj.A1H(fValueOf6, fValueOf6, fValueOf3, fValueOf3, fValueOf, fValueOf);
                Float fValueOf7 = Float.valueOf(0.65f);
                Float fValueOf8 = Float.valueOf(0.72f);
                listA1H2 = AbstractC16250gj.A1H(fValueOf7, fValueOf7, fValueOf8, fValueOf8, fValueOf, fValueOf);
                fArr2 = new Float[6];
                fArr2[0] = fValueOf6;
                fArr2[1] = fValueOf6;
                fArr2[2] = fValueOf3;
                fArr2[3] = fValueOf3;
                fArr2[4] = fValueOf;
                fArr2[5] = fValueOf;
                List listA1H3 = AbstractC16250gj.A1H(fArr2);
                C53596QQt c53596QQt = new C53596QQt();
                c53596QQt.A00 = listA0E;
                c53596QQt.A02 = listA1H;
                c53596QQt.A03 = listA1H2;
                c53596QQt.A01 = listA1H3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c53596QQt;
            }
            if (iIntValue == 2) {
                fValueOf = Float.valueOf(1.0f);
                listA0E = A0E(fValueOf);
                Float fValueOf9 = Float.valueOf(0.5f);
                Float fValueOf10 = Float.valueOf(0.65f);
                listA1H = AbstractC16250gj.A1H(fValueOf9, fValueOf9, fValueOf10, fValueOf10, fValueOf, fValueOf);
                Float fValueOf11 = Float.valueOf(0.72f);
                fArr = new Float[]{fValueOf10, fValueOf10, fValueOf11, fValueOf11, fValueOf, fValueOf};
                listA1H2 = AbstractC16250gj.A1H(fArr);
                fArr2 = new Float[6];
                Float fValueOf12 = Float.valueOf(0.721f);
                fArr2[0] = fValueOf12;
                fArr2[1] = fValueOf12;
                fValueOf3 = Float.valueOf(0.781f);
                fArr2[2] = fValueOf3;
                fArr2[3] = fValueOf3;
                fArr2[4] = fValueOf;
                fArr2[5] = fValueOf;
                List listA1H32 = AbstractC16250gj.A1H(fArr2);
                C53596QQt c53596QQt2 = new C53596QQt();
                c53596QQt2.A00 = listA0E;
                c53596QQt2.A02 = listA1H;
                c53596QQt2.A03 = listA1H2;
                c53596QQt2.A01 = listA1H32;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c53596QQt2;
            }
            if (iIntValue != 3) {
                throw C18N.A16();
            }
            fValueOf = Float.valueOf(1.0f);
            listA0E = A0E(fValueOf);
            Float fValueOf13 = Float.valueOf(0.6f);
            Float fValueOf14 = Float.valueOf(0.65f);
            listA1H = AbstractC16250gj.A1H(fValueOf13, fValueOf13, fValueOf14, fValueOf14, fValueOf, fValueOf);
            fArr = new Float[6];
            Float fValueOf15 = Float.valueOf(0.64f);
            fArr[0] = fValueOf15;
            fArr[1] = fValueOf15;
            fValueOf2 = Float.valueOf(0.71f);
        }
        fArr[2] = fValueOf2;
        fArr[3] = fValueOf2;
        fArr[4] = fValueOf;
        fArr[5] = fValueOf;
        listA1H2 = AbstractC16250gj.A1H(fArr);
        fArr2 = new Float[6];
        Float fValueOf122 = Float.valueOf(0.721f);
        fArr2[0] = fValueOf122;
        fArr2[1] = fValueOf122;
        fValueOf3 = Float.valueOf(0.781f);
        fArr2[2] = fValueOf3;
        fArr2[3] = fValueOf3;
        fArr2[4] = fValueOf;
        fArr2[5] = fValueOf;
        List listA1H322 = AbstractC16250gj.A1H(fArr2);
        C53596QQt c53596QQt22 = new C53596QQt();
        c53596QQt22.A00 = listA0E;
        c53596QQt22.A02 = listA1H;
        c53596QQt22.A03 = listA1H2;
        c53596QQt22.A01 = listA1H322;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53596QQt22;
    }

    public static final C53596QQt A09() {
        Float fValueOf = Float.valueOf(1.0f);
        Float fA0o = AbstractC22355AkG.A0o();
        List listA1H = AbstractC16250gj.A1H(fValueOf, fValueOf, fA0o, fA0o, fA0o, fA0o);
        Float fValueOf2 = Float.valueOf(0.55f);
        Float fValueOf3 = Float.valueOf(0.6f);
        Float fValueOf4 = Float.valueOf(0.65f);
        List listA1H2 = AbstractC16250gj.A1H(fValueOf, fValueOf2, fValueOf, fValueOf3, fValueOf, fValueOf4);
        List listA1H3 = AbstractC16250gj.A1H(fValueOf2, fValueOf, fValueOf3, fValueOf, fValueOf4, fValueOf);
        Float fValueOf5 = Float.valueOf(0.4f);
        List listA1H4 = AbstractC16250gj.A1H(fValueOf5, fValueOf5, fValueOf5, fValueOf5, fValueOf5, fValueOf5);
        C53596QQt c53596QQt = new C53596QQt();
        c53596QQt.A00 = listA1H;
        c53596QQt.A02 = listA1H2;
        c53596QQt.A03 = listA1H3;
        c53596QQt.A01 = listA1H4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53596QQt;
    }

    public static Float A0A(Object obj, float f, float f2, float f3) {
        return Float.valueOf(f3 + ((f - ((Number) obj).floatValue()) * f2));
    }

    public static Float A0B(List list, List list2, float f, int i) {
        return Float.valueOf(((Number) list.get(i)).floatValue() + ((((Number) list2.get(i)).floatValue() - ((Number) list.get(i)).floatValue()) * f));
    }

    public static final String A0C(Context context, int i) throws Resources.NotFoundException, IOException {
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i);
        try {
            C24750yX.A0F(inputStreamOpenRawResource);
            String strA0v = AbstractC44810L6p.A0v(AbstractC267816n.A01(inputStreamOpenRawResource));
            if (inputStreamOpenRawResource != null) {
                inputStreamOpenRawResource.close();
            }
            return strA0v;
        } finally {
        }
    }

    public static final ArrayList A0D(List list, List list2, float f) {
        if (list.size() != 6 || list2.size() != 6) {
            throw AnonymousClass001.A0L("Opacity lists must have size 6");
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(6);
        int i = 0;
        do {
            AbstractC50863Ofy.A1S(arrayListA0u, AbstractC36435HSq.A00(AbstractC50864Ofz.A02(list2, i), AbstractC50864Ofz.A02(list, i), f));
            i++;
        } while (i < 6);
        return arrayListA0u;
    }

    public static List A0E(Float f) {
        Float fValueOf = Float.valueOf(0.0f);
        return AbstractC16250gj.A1H(f, f, fValueOf, fValueOf, fValueOf, fValueOf);
    }

    private final C0MK A0F() {
        if (this.A1U) {
            return this.A1C.A0A;
        }
        switch (this.A1I.intValue()) {
            case 0:
            case 1:
            case 3:
            case 5:
            case 8:
                return this.A18.A0A;
            case 2:
            case 7:
                return this.A1M;
            case 4:
                return this.A18.A0H;
            case 6:
                return this.A18.A0C;
            default:
                throw C18N.A16();
        }
    }

    private final C0MK A0G() {
        if (this.A1U) {
            return this.A1C.A0B;
        }
        switch (this.A1I.intValue()) {
            case 0:
            case 1:
            case 3:
            case 5:
            case 8:
                return this.A18.A0B;
            case 2:
            case 7:
                return this.A18.A0F;
            case 4:
                return this.A1N;
            case 6:
                return this.A18.A0D;
            default:
                throw C18N.A16();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0H(float f) {
        this.A0O = f;
        if (this.A1I != C0RG.A0u) {
            Qm3 qm3 = this.A18;
            float fA04 = A04(this, qm3.A00);
            float fA042 = A04(this, qm3.A01);
            int iIntValue = this.A1I.intValue();
            float f2 = 1.0f;
            if (iIntValue != 2) {
                if (iIntValue != 4) {
                    f2 = 0.0f;
                } else if (this.A1G == C0RG.A0C) {
                    f2 = this.A0N;
                }
                this.A01 = AbstractC36435HSq.A00(fA042, fA04, f2);
            } else {
                if (this.A1G == C0RG.A0Y) {
                    f2 = 1.0f - this.A0N;
                }
                this.A01 = AbstractC36435HSq.A00(fA042, fA04, f2);
            }
        }
        Qm3 qm32 = this.A18;
        this.A0C = A04(this, qm32.A06);
        this.A0B = A04(this, qm32.A02);
        this.A1N = new C0MK(Float.valueOf(A04(this, qm32.A07)), Float.valueOf(A04(this, qm32.A08)), Float.valueOf(A04(this, qm32.A09)));
        this.A1M = new C0MK(Float.valueOf(A04(this, qm32.A03)), Float.valueOf(A04(this, qm32.A04)), Float.valueOf(A04(this, qm32.A05)));
    }

    public static final void A0I(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(": glError ");
        sbA0n.append(iGlGetError);
        sbA0n.append(' ');
        throw AnonymousClass001.A0T(AnonymousClass001.A0e(GLU.gluErrorString(iGlGetError), sbA0n));
    }

    public static void A0J(C0MK c0mk, int i) {
        GLES20.glUniform3f(i, ((Number) c0mk.first).floatValue(), ((Number) c0mk.second).floatValue(), ((Number) c0mk.third).floatValue());
    }

    public static final float[] A0K(int i) {
        return new float[]{Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f, Color.alpha(i) / 255.0f};
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void A0M(Integer num) {
        C24750yX.A0G(num, 0);
        System.currentTimeMillis();
        switch (num.intValue()) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 7:
            case 8:
                if (this.A1R) {
                    this.A1R = false;
                    float f = this.A06;
                    this.A0H = (f - (f % 6.2831855f)) - 6.2831855f;
                    this.A0F = 0.0f;
                    this.A1T = true;
                    break;
                }
                break;
            case 1:
            case 5:
            case 6:
                if (!this.A1R) {
                    this.A1R = true;
                    this.A0F = (this.A1H == C0RG.A0C && this.A1I == C0RG.A0j) ? this.A1m : this.A1b;
                    this.A1T = false;
                    break;
                } else {
                    Integer num2 = this.A1H;
                    this.A0F = (num2 == C0RG.A0C && num == C0RG.A0j && (this.A1I != num || this.A1F != num2)) ? this.A1m : this.A1b;
                    break;
                }
                break;
            default:
                throw C18N.A16();
        }
        Integer num3 = this.A1I;
        if (num3 == num && this.A1F == this.A1H) {
            return;
        }
        Integer num4 = C0RG.A0j;
        if (num3 == num4 || num != num4) {
            this.A1V = false;
        } else {
            this.A1V = true;
            this.A0F = this.A1H == C0RG.A0C ? this.A1m : this.A1b;
        }
        if (this.A1U) {
            this.A1E = num;
            QRG qrg = this.A1C;
            this.A1D = new QRG(qrg.A09, qrg.A0B, qrg.A0A, qrg.A07, qrg.A05, qrg.A06, qrg.A04, qrg.A08, this.A02, qrg.A03, qrg.A01, qrg.A02);
            this.A0N = 0.0f;
            this.A1G = this.A1I;
            this.A1J = num;
        } else {
            this.A1G = num3;
            this.A1J = num;
            Qm3 qm3A00 = Qm3.A0I.A00(this.A1F);
            switch (this.A1G.intValue()) {
                case 0:
                case 1:
                case 3:
                case 5:
                case 6:
                case 8:
                    this.A1C.A03 = A03(qm3A00, this.A1G, this.A1M);
                    QRG qrg2 = this.A1C;
                    this.A1D = new QRG(qrg2.A09, qrg2.A0B, qrg2.A0A, qrg2.A07, qrg2.A05, qrg2.A06, qrg2.A04, qrg2.A08, this.A02, qrg2.A03, qrg2.A01, qrg2.A02);
                    this.A0N = 0.0f;
                    this.A1U = true;
                    A0L();
                    break;
                case 2:
                case 7:
                    QRG qrg3 = this.A1C;
                    qrg3.A05 = this.A0B;
                    C0MK c0mk = this.A1M;
                    C24750yX.A0G(c0mk, 0);
                    qrg3.A0A = c0mk;
                    this.A1C.A03 = A03(qm3A00, this.A1G, this.A1M);
                    QRG qrg22 = this.A1C;
                    this.A1D = new QRG(qrg22.A09, qrg22.A0B, qrg22.A0A, qrg22.A07, qrg22.A05, qrg22.A06, qrg22.A04, qrg22.A08, this.A02, qrg22.A03, qrg22.A01, qrg22.A02);
                    this.A0N = 0.0f;
                    this.A1U = true;
                    A0L();
                    break;
                case 4:
                    QRG qrg4 = this.A1C;
                    qrg4.A07 = this.A0C;
                    C0MK c0mk2 = this.A1N;
                    C24750yX.A0G(c0mk2, 0);
                    qrg4.A0B = c0mk2;
                    this.A1C.A03 = A03(qm3A00, this.A1G, this.A1M);
                    QRG qrg222 = this.A1C;
                    this.A1D = new QRG(qrg222.A09, qrg222.A0B, qrg222.A0A, qrg222.A07, qrg222.A05, qrg222.A06, qrg222.A04, qrg222.A08, this.A02, qrg222.A03, qrg222.A01, qrg222.A02);
                    this.A0N = 0.0f;
                    this.A1U = true;
                    A0L();
                    break;
                default:
                    throw C18N.A16();
            }
        }
        if (this.A1I == num4 && num != num4) {
            float f2 = this.A0M;
            float f3 = 0.0f - (f2 % 6.2831855f);
            if (f3 > 0.0f) {
                f3 -= 6.2831855f;
            }
            this.A0I = f2 + f3;
            this.A1S = true;
        }
        this.A1F = this.A1H;
        this.A1I = num;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        float f;
        float f2;
        float f3;
        float f4;
        C53753QaL c53753QaL;
        Integer num;
        float f5;
        QRG qrg;
        if (this.A1P && isAttachedToWindow() && getVisibility() == 0) {
            float f6 = (float) ((j / 1.0E9d) - (this.A16 / 1.0E9d));
            this.A16 = j;
            this.A04 = f6;
            if (this.A1T) {
                float f7 = this.A0H;
                f = this.A06;
                float f8 = f7 - f;
                if (Math.abs(f8) > 0.01f) {
                    f2 = f8 * 3.0f * f6;
                    this.A06 = f + f2;
                } else {
                    this.A06 = f7;
                    this.A1T = false;
                }
            } else if (this.A1R) {
                f = this.A06;
                f2 = this.A03 * f6 * (-0.017453292f);
                this.A06 = f + f2;
            }
            float f9 = this.A03;
            this.A03 = f9 + ((this.A0F - f9) * 0.15f);
            if (this.A1U) {
                float fMin = Math.min(1.0f, this.A0N + (f6 / this.A1u));
                this.A0N = fMin;
                float fA00 = A00(fMin);
                QRG qrg2 = this.A1D;
                if (qrg2 != null) {
                    Integer num2 = this.A1H;
                    int iIntValue = num2.intValue();
                    float f10 = iIntValue != 2 ? iIntValue != 3 ? 1.0f : this.A1x : this.A1l;
                    Integer num3 = this.A1J;
                    Qm3 qm3 = this.A18;
                    float fA03 = A03(qm3, num3, this.A1M);
                    int iIntValue2 = this.A1J.intValue();
                    float f11 = iIntValue2 != 7 ? iIntValue2 != 8 ? 1.0f : this.A1k : this.A1i;
                    if (iIntValue2 != 7) {
                        f5 = 0.0f;
                        switch (iIntValue2) {
                            case 1:
                                if (iIntValue != 2 && iIntValue != 3) {
                                    f10 = this.A1e;
                                }
                            case 0:
                            case 3:
                            case 5:
                            case 8:
                                qrg = new QRG(A08().A00, qm3.A0B, qm3.A0A, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f10, fA03, f11, 0.0f);
                                float fA002 = AbstractC36435HSq.A00(qrg.A07, qrg2.A07, fA00);
                                float fA003 = AbstractC36435HSq.A00(qrg.A05, qrg2.A05, fA00);
                                float fA004 = AbstractC36435HSq.A00(qrg.A06, qrg2.A06, fA00);
                                float fA005 = AbstractC36435HSq.A00(qrg.A04, qrg2.A04, fA00);
                                List list = qrg2.A09;
                                float fA02 = AbstractC50864Ofz.A02(list, 0);
                                List list2 = qrg.A09;
                                this.A1C = new QRG(AbstractC16250gj.A1H(Float.valueOf(fA02 + ((AbstractC50864Ofz.A02(list2, 0) - AbstractC50864Ofz.A02(list, 0)) * fA00)), A0B(list, list2, fA00, 1), A0B(list, list2, fA00, 2), A0B(list, list2, fA00, 3), A0B(list, list2, fA00, 4), A0B(list, list2, fA00, 5)), new C0MK(A0A(qrg2.A0B.first, C18N.A00(qrg.A0B.first), fA00, C18N.A00(qrg2.A0B.first)), A0A(qrg2.A0B.second, C18N.A00(qrg.A0B.second), fA00, C18N.A00(qrg2.A0B.second)), A0A(qrg2.A0B.third, C18N.A00(qrg.A0B.third), fA00, C18N.A00(qrg2.A0B.third))), new C0MK(A0A(qrg2.A0A.first, C18N.A00(qrg.A0A.first), fA00, C18N.A00(qrg2.A0A.first)), A0A(qrg2.A0A.second, C18N.A00(qrg.A0A.second), fA00, C18N.A00(qrg2.A0A.second)), A0A(qrg2.A0A.third, C18N.A00(qrg.A0A.third), fA00, C18N.A00(qrg2.A0A.third))), fA002, fA003, fA004, fA005, AbstractC36435HSq.A00(qrg.A08, qrg2.A08, fA00), AbstractC36435HSq.A00(qrg.A00, qrg2.A00, fA00), AbstractC36435HSq.A00(qrg.A03, qrg2.A03, fA00), AbstractC36435HSq.A00(qrg.A01, qrg2.A01, fA00), AbstractC36435HSq.A00(qrg.A02, qrg2.A02, fA00));
                                break;
                            case 2:
                                break;
                            case 4:
                                qrg = new QRG(A08().A03, this.A1N, qm3.A0H, this.A0C, 0.0f, this.A1q, 0.0f, 0.0f, f10, fA03, f11, 0.0f);
                                float fA0022 = AbstractC36435HSq.A00(qrg.A07, qrg2.A07, fA00);
                                float fA0032 = AbstractC36435HSq.A00(qrg.A05, qrg2.A05, fA00);
                                float fA0042 = AbstractC36435HSq.A00(qrg.A06, qrg2.A06, fA00);
                                float fA0052 = AbstractC36435HSq.A00(qrg.A04, qrg2.A04, fA00);
                                List list3 = qrg2.A09;
                                float fA022 = AbstractC50864Ofz.A02(list3, 0);
                                List list22 = qrg.A09;
                                this.A1C = new QRG(AbstractC16250gj.A1H(Float.valueOf(fA022 + ((AbstractC50864Ofz.A02(list22, 0) - AbstractC50864Ofz.A02(list3, 0)) * fA00)), A0B(list3, list22, fA00, 1), A0B(list3, list22, fA00, 2), A0B(list3, list22, fA00, 3), A0B(list3, list22, fA00, 4), A0B(list3, list22, fA00, 5)), new C0MK(A0A(qrg2.A0B.first, C18N.A00(qrg.A0B.first), fA00, C18N.A00(qrg2.A0B.first)), A0A(qrg2.A0B.second, C18N.A00(qrg.A0B.second), fA00, C18N.A00(qrg2.A0B.second)), A0A(qrg2.A0B.third, C18N.A00(qrg.A0B.third), fA00, C18N.A00(qrg2.A0B.third))), new C0MK(A0A(qrg2.A0A.first, C18N.A00(qrg.A0A.first), fA00, C18N.A00(qrg2.A0A.first)), A0A(qrg2.A0A.second, C18N.A00(qrg.A0A.second), fA00, C18N.A00(qrg2.A0A.second)), A0A(qrg2.A0A.third, C18N.A00(qrg.A0A.third), fA00, C18N.A00(qrg2.A0A.third))), fA0022, fA0032, fA0042, fA0052, AbstractC36435HSq.A00(qrg.A08, qrg2.A08, fA00), AbstractC36435HSq.A00(qrg.A00, qrg2.A00, fA00), AbstractC36435HSq.A00(qrg.A03, qrg2.A03, fA00), AbstractC36435HSq.A00(qrg.A01, qrg2.A01, fA00), AbstractC36435HSq.A00(qrg.A02, qrg2.A02, fA00));
                                break;
                            case 6:
                                qrg = new QRG(A08().A01, qm3.A0D, qm3.A0C, 0.0f, 6.0f, 0.0f, this.A1n, 0.0f, f10, fA03, f11, 0.0f);
                                float fA00222 = AbstractC36435HSq.A00(qrg.A07, qrg2.A07, fA00);
                                float fA00322 = AbstractC36435HSq.A00(qrg.A05, qrg2.A05, fA00);
                                float fA00422 = AbstractC36435HSq.A00(qrg.A06, qrg2.A06, fA00);
                                float fA00522 = AbstractC36435HSq.A00(qrg.A04, qrg2.A04, fA00);
                                List list32 = qrg2.A09;
                                float fA0222 = AbstractC50864Ofz.A02(list32, 0);
                                List list222 = qrg.A09;
                                this.A1C = new QRG(AbstractC16250gj.A1H(Float.valueOf(fA0222 + ((AbstractC50864Ofz.A02(list222, 0) - AbstractC50864Ofz.A02(list32, 0)) * fA00)), A0B(list32, list222, fA00, 1), A0B(list32, list222, fA00, 2), A0B(list32, list222, fA00, 3), A0B(list32, list222, fA00, 4), A0B(list32, list222, fA00, 5)), new C0MK(A0A(qrg2.A0B.first, C18N.A00(qrg.A0B.first), fA00, C18N.A00(qrg2.A0B.first)), A0A(qrg2.A0B.second, C18N.A00(qrg.A0B.second), fA00, C18N.A00(qrg2.A0B.second)), A0A(qrg2.A0B.third, C18N.A00(qrg.A0B.third), fA00, C18N.A00(qrg2.A0B.third))), new C0MK(A0A(qrg2.A0A.first, C18N.A00(qrg.A0A.first), fA00, C18N.A00(qrg2.A0A.first)), A0A(qrg2.A0A.second, C18N.A00(qrg.A0A.second), fA00, C18N.A00(qrg2.A0A.second)), A0A(qrg2.A0A.third, C18N.A00(qrg.A0A.third), fA00, C18N.A00(qrg2.A0A.third))), fA00222, fA00322, fA00422, fA00522, AbstractC36435HSq.A00(qrg.A08, qrg2.A08, fA00), AbstractC36435HSq.A00(qrg.A00, qrg2.A00, fA00), AbstractC36435HSq.A00(qrg.A03, qrg2.A03, fA00), AbstractC36435HSq.A00(qrg.A01, qrg2.A01, fA00), AbstractC36435HSq.A00(qrg.A02, qrg2.A02, fA00));
                                break;
                            case 7:
                            default:
                                throw C18N.A16();
                        }
                    } else {
                        int iIntValue3 = num2.intValue();
                        f5 = iIntValue3 != 2 ? iIntValue3 != 3 ? this.A1h : this.A1j : this.A1g;
                    }
                    qrg = new QRG(A08().A02, qm3.A0F, this.A1M, 0.0f, this.A0B, 0.0f, this.A1n, 0.0f, f10, fA03, f11, f5);
                    float fA002222 = AbstractC36435HSq.A00(qrg.A07, qrg2.A07, fA00);
                    float fA003222 = AbstractC36435HSq.A00(qrg.A05, qrg2.A05, fA00);
                    float fA004222 = AbstractC36435HSq.A00(qrg.A06, qrg2.A06, fA00);
                    float fA005222 = AbstractC36435HSq.A00(qrg.A04, qrg2.A04, fA00);
                    List list322 = qrg2.A09;
                    float fA02222 = AbstractC50864Ofz.A02(list322, 0);
                    List list2222 = qrg.A09;
                    this.A1C = new QRG(AbstractC16250gj.A1H(Float.valueOf(fA02222 + ((AbstractC50864Ofz.A02(list2222, 0) - AbstractC50864Ofz.A02(list322, 0)) * fA00)), A0B(list322, list2222, fA00, 1), A0B(list322, list2222, fA00, 2), A0B(list322, list2222, fA00, 3), A0B(list322, list2222, fA00, 4), A0B(list322, list2222, fA00, 5)), new C0MK(A0A(qrg2.A0B.first, C18N.A00(qrg.A0B.first), fA00, C18N.A00(qrg2.A0B.first)), A0A(qrg2.A0B.second, C18N.A00(qrg.A0B.second), fA00, C18N.A00(qrg2.A0B.second)), A0A(qrg2.A0B.third, C18N.A00(qrg.A0B.third), fA00, C18N.A00(qrg2.A0B.third))), new C0MK(A0A(qrg2.A0A.first, C18N.A00(qrg.A0A.first), fA00, C18N.A00(qrg2.A0A.first)), A0A(qrg2.A0A.second, C18N.A00(qrg.A0A.second), fA00, C18N.A00(qrg2.A0A.second)), A0A(qrg2.A0A.third, C18N.A00(qrg.A0A.third), fA00, C18N.A00(qrg2.A0A.third))), fA002222, fA003222, fA004222, fA005222, AbstractC36435HSq.A00(qrg.A08, qrg2.A08, fA00), AbstractC36435HSq.A00(qrg.A00, qrg2.A00, fA00), AbstractC36435HSq.A00(qrg.A03, qrg2.A03, fA00), AbstractC36435HSq.A00(qrg.A01, qrg2.A01, fA00), AbstractC36435HSq.A00(qrg.A02, qrg2.A02, fA00));
                }
                A0L();
                if (this.A0N >= 1.0f) {
                    this.A1U = false;
                    this.A1D = null;
                    Integer num4 = this.A1I;
                    if (num4 == C0RG.A01) {
                        this.A00 = 0.0f;
                        this.A1Q = false;
                    }
                    if (num4 == C0RG.A0j && this.A1V) {
                        this.A0L = 0.0f;
                        this.A0M = 0.0f;
                        this.A1V = false;
                    }
                    if (this.A1E != null) {
                        this.A1E = null;
                    }
                }
            }
            if (this.A1I == C0RG.A01 && !this.A1U && !this.A1Q && (num = this.A1H) != C0RG.A0C && num != C0RG.A0N) {
                float fMin2 = Math.min(1.0f, this.A00 + (f6 / this.A1c));
                this.A00 = fMin2;
                this.A02 = AbstractC36435HSq.A00(this.A1d, this.A1e, 1.0f - ((float) Math.pow(1.0f - fMin2, 3.0d)));
                if (fMin2 >= 1.0f) {
                    this.A1Q = true;
                }
                A0L();
            }
            if (this.A1S) {
                float f12 = this.A0I;
                float f13 = this.A0M;
                float f14 = f12 - f13;
                if (Math.abs(f14) > 0.01f) {
                    f4 = f13 + (f14 * 3.0f * f6);
                    this.A0M = f4;
                    A0L();
                } else {
                    this.A0M = f12;
                    this.A1S = false;
                }
            } else {
                Integer num5 = this.A1I;
                Integer num6 = C0RG.A0j;
                if (num5 == num6 && (!this.A1U || (this.A1J == num6 && this.A1G == num6))) {
                    float f15 = this.A0L + (f6 / this.A1t);
                    this.A0L = f15;
                    if (f15 >= 1.0f) {
                        f15 -= 1.0f;
                        this.A0L = f15;
                    }
                    if (f15 < 0.5f) {
                        f3 = 4.0f * f15 * f15 * f15;
                    } else {
                        float f16 = f15 - 1.0f;
                        f3 = (4.0f * f16 * f16 * f16) + 1.0f;
                    }
                    f4 = this.A1s * f3;
                    this.A0M = f4;
                    A0L();
                }
            }
            Integer num7 = this.A1I;
            Integer num8 = C0RG.A0u;
            this.A0A += ((((num7 == num8 ? this.A1f : this.A01) - 0.55f) * 0.1f) + 0.55f) * f6;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int size = this.A1L.size();
            for (int i = 0; i < size; i++) {
                float fA023 = AbstractC50864Ofz.A02(this.A1L, i) + (C18N.A00(((C03R) this.A1z.get(i)).second) * (this.A1I == num8 ? this.A1f : this.A01) * f6);
                if (fA023 > 1000.0f || fA023 < -1000.0f) {
                    fA023 %= 6.2831855f;
                }
                AbstractC50863Ofy.A1S(arrayListA0t, fA023);
            }
            this.A1L = arrayListA0t;
            Integer num9 = this.A1I;
            int iIntValue4 = num9.intValue();
            this.A08 = (iIntValue4 == 1 || iIntValue4 == 5 || iIntValue4 == 0 || iIntValue4 == 3) ? Math.min(this.A08 + (3.0f * f6), 1.0f) : Math.max(this.A08 - (3.0f * f6), 0.0f);
            float f17 = this.A09;
            this.A09 = num9 == num8 ? Math.min(f17 + 0.05f, 1.0f) : Math.max(f17 - 0.05f, 0.0f);
            float fMax = this.A0K;
            float f18 = this.A07;
            float f19 = fMax - f18;
            if (Math.abs(f19) >= 0.001f) {
                fMax = Math.max(Math.min(f19, 0.005f), -0.005f) + f18;
            }
            this.A07 = fMax;
            float f20 = this.A0O;
            float f21 = this.A0J;
            if (AbstractC165607oQ.A01(f20, f21) > 0.001f) {
                float f22 = f21 - f20;
                float fAbs = Math.abs(f22);
                float fMin3 = Math.min(fAbs, Math.max(fAbs * this.A1w * f6, this.A1v));
                A0H(f22 > 0.0f ? f20 + fMin3 : f20 - fMin3);
            } else {
                A0H(f21);
            }
            float f23 = this.A0D;
            if (f23 < 1.0f) {
                float fMin4 = Math.min(1.0f, f23 + (this.A04 / this.A1r));
                this.A0D = fMin4;
                float fPow = fMin4 < 0.5f ? 2.0f * fMin4 * fMin4 : 1.0f - (((float) Math.pow(((-2.0f) * fMin4) + 2.0f, 2.0d)) / 2.0f);
                if (fMin4 > 0.0f && fMin4 < 1.0f) {
                    float f24 = this.A0E;
                    float f25 = this.A0G;
                    if (f24 != f25) {
                        this.A05 = AbstractC36435HSq.A00(f25, f24, fPow);
                    }
                    int i2 = this.A0Q;
                    int i3 = this.A0R;
                    if (i2 != i3) {
                        this.A0P = A05(fPow, i2, i3);
                    }
                    C53753QaL c53753QaL2 = this.A1A;
                    C53753QaL c53753QaL3 = this.A1B;
                    if (!C24750yX.areEqual(c53753QaL2, c53753QaL3)) {
                        C53753QaL c53753QaL4 = C53753QaL.A07;
                        int iA05 = A05(fPow, c53753QaL2.A06, c53753QaL3.A06);
                        int iA052 = A05(fPow, c53753QaL2.A00, c53753QaL3.A00);
                        int iA053 = A05(fPow, c53753QaL2.A01, c53753QaL3.A01);
                        int iA054 = A05(fPow, c53753QaL2.A02, c53753QaL3.A02);
                        int iA055 = A05(fPow, c53753QaL2.A03, c53753QaL3.A03);
                        int iA056 = A05(fPow, c53753QaL2.A04, c53753QaL3.A04);
                        int iA057 = A05(fPow, c53753QaL2.A05, c53753QaL3.A05);
                        c53753QaL = new C53753QaL();
                        c53753QaL.A06 = iA05;
                        c53753QaL.A00 = iA052;
                        c53753QaL.A01 = iA053;
                        c53753QaL.A02 = iA054;
                        c53753QaL.A03 = iA055;
                        c53753QaL.A04 = iA056;
                        c53753QaL.A05 = iA057;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
                A0L();
                if (!this.A1P && isAttachedToWindow() && getVisibility() == 0) {
                    Choreographer.getInstance().postFrameCallback(this);
                    return;
                }
                return;
            }
            this.A05 = this.A0G;
            this.A0P = this.A0R;
            c53753QaL = this.A1B;
            this.A19 = c53753QaL;
            A0L();
            if (!this.A1P) {
            }
        }
    }

    @Override // p000X.AbstractTextureViewSurfaceTextureListenerC51384Os9, android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-80316243);
        super.onAttachedToWindow();
        if (isShown() && getWidth() > 0 && getHeight() > 0) {
            requestLayout();
        }
        C0DX.A0C(873747836, iA06);
    }

    @Override // p000X.AbstractTextureViewSurfaceTextureListenerC51384Os9, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1384237219);
        this.A1P = false;
        Choreographer.getInstance().removeFrameCallback(this);
        this.A20.clear();
        super.onDetachedFromWindow();
        C0DX.A0C(553827739, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0051 A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x008d A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x009a A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00c9 A[Catch: Exception -> 0x0376, LOOP:0: B:143:0x00c3->B:145:0x00c9, LOOP_END, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00fe A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x010b A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x019a A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ac A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01c1 A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01ff A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x020d A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021b A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:113:0x0001, B:115:0x0014, B:116:0x0018, B:117:0x001a, B:130:0x004d, B:133:0x0054, B:136:0x005e, B:138:0x008d, B:139:0x0091, B:141:0x009a, B:142:0x009e, B:143:0x00c3, B:145:0x00c9, B:146:0x00d9, B:148:0x00fe, B:149:0x0102, B:151:0x010b, B:152:0x010f, B:154:0x019a, B:155:0x01a4, B:156:0x01a7, B:183:0x0228, B:167:0x01d6, B:171:0x01f1, B:172:0x01f7, B:173:0x01fa, B:189:0x023b, B:197:0x028a, B:198:0x0294, B:200:0x02b7, B:202:0x02bd, B:204:0x02c1, B:206:0x036d, B:205:0x02c8, B:190:0x0242, B:191:0x0249, B:196:0x0284, B:168:0x01dd, B:169:0x01e4, B:170:0x01eb, B:174:0x01ff, B:175:0x0205, B:176:0x0208, B:192:0x0250, B:193:0x025d, B:194:0x026a, B:195:0x0277, B:157:0x01ac, B:158:0x01b2, B:159:0x01b5, B:161:0x01bd, B:162:0x01c1, B:163:0x01c7, B:164:0x01ca, B:166:0x01d2, B:180:0x021b, B:181:0x0221, B:182:0x0224, B:186:0x0230, B:177:0x020d, B:178:0x0213, B:179:0x0216, B:188:0x0237, B:132:0x0051, B:118:0x0021, B:120:0x0027, B:126:0x003a, B:128:0x0045, B:125:0x0038, B:124:0x0035), top: B:212:0x0001 }] */
    @Override // android.opengl.GLSurfaceView.Renderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDrawFrame(GL10 gl10) {
        float f;
        float f2;
        float scaleX;
        float f3;
        float f4;
        Iterator it;
        float f5;
        float f6;
        List list;
        List listA0D;
        float f7;
        Integer num;
        Integer num2;
        List list2;
        List list3;
        try {
            AbstractC50864Ofz.A1I();
            GLES20.glUseProgram(this.A1a);
            if (!this.A1U) {
                if (this.A1I != C0RG.A01) {
                    int iIntValue = this.A1H.intValue();
                    float f8 = iIntValue != 2 ? iIntValue != 3 ? 1.0f : this.A1x : this.A1l;
                    float f9 = this.A02;
                    float f10 = f8 - f9;
                    if (Math.abs(f10) > 0.001f) {
                        f = f9 + (f10 * 0.15f);
                    }
                }
                f2 = this.A06;
                if (this.A1I != C0RG.A0j || this.A1S) {
                    f2 += this.A0M;
                }
                scaleX = getScaleX();
                if (scaleX <= 0.001f) {
                    scaleX = 1.0f;
                }
                float f11 = this.A0A;
                C0MK c0mk = new C0MK(Float.valueOf(A02(f11, 0.0f)), Float.valueOf(A02(f11, 1.15f)), Float.valueOf(A02(f11, 0.25f)));
                GLES20.glUniform1f(this.A10, f11);
                int i = this.A0u;
                if (this.A1U) {
                    switch (this.A1I.intValue()) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            f3 = 0.0f;
                            break;
                        case 4:
                            f3 = this.A0C;
                            break;
                        default:
                            throw C18N.A16();
                    }
                } else {
                    f3 = this.A1C.A07;
                }
                GLES20.glUniform1f(i, f3);
                int i2 = this.A0p;
                if (this.A1U) {
                    switch (this.A1I.intValue()) {
                        case 0:
                        case 1:
                        case 3:
                        case 4:
                        case 5:
                        case 8:
                            f4 = 0.0f;
                            break;
                        case 2:
                        case 7:
                            f4 = this.A0B;
                            break;
                        case 6:
                            f4 = 6.0f;
                            break;
                        default:
                            throw C18N.A16();
                    }
                } else {
                    f4 = this.A1C.A05;
                }
                GLES20.glUniform1f(i2, f4);
                A0J(this.A23, this.A0r);
                A0J(this.A24, this.A0w);
                GLES20.glUniform1f(this.A0W, 0.0f);
                GLES20.glUniform1f(this.A0T, 1.0f);
                List list4 = this.A1z;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list4);
                it = list4.iterator();
                while (it.hasNext()) {
                    AbstractC50863Ofy.A1S(arrayListA1R, C18N.A00(((C03R) it.next()).first));
                }
                GLES20.glUniform1fv(this.A0l, arrayListA1R.size(), AbstractC12100Xa.A17(arrayListA1R), 0);
                GLES20.glUniform1fv(this.A0z, this.A1L.size(), AbstractC12100Xa.A17(this.A1L), 0);
                int i3 = this.A0t;
                if (this.A1U) {
                    switch (this.A1I.intValue()) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            f5 = 0.0f;
                            break;
                        case 4:
                            f5 = this.A1q;
                            break;
                        default:
                            throw C18N.A16();
                    }
                } else {
                    f5 = this.A1C.A06;
                }
                GLES20.glUniform1f(i3, f5);
                int i4 = this.A0o;
                if (this.A1U) {
                    switch (this.A1I.intValue()) {
                        case 0:
                        case 1:
                        case 3:
                        case 4:
                        case 5:
                        case 8:
                            f6 = 0.0f;
                            break;
                        case 2:
                        case 6:
                        case 7:
                            f6 = this.A1n;
                            break;
                        default:
                            throw C18N.A16();
                    }
                } else {
                    f6 = this.A1C.A04;
                }
                GLES20.glUniform1f(i4, f6);
                GLES20.glUniform1f(this.A0m, this.A22);
                GLES20.glUniform1f(this.A0e, this.A02 * 1.3f);
                GLES20.glUniform1f(this.A0j, this.A1C.A01);
                GLES20.glUniform1f(this.A11, this.A1C.A02);
                GLES20.glUniform1f(this.A14, this.A1Y);
                GLES20.glUniform1f(this.A12, this.A1X);
                GLES20.glUniform1f(this.A0f, this.A1W);
                GLES20.glUniform3f(this.A0v, C18N.A00(A0G().first), C18N.A00(A0G().second), C18N.A00(A0G().third));
                GLES20.glUniform3f(this.A0q, C18N.A00(A0F().first), C18N.A00(A0F().second), C18N.A00(A0F().third));
                A0J(c0mk, this.A0n);
                if (this.A1U) {
                    switch (this.A1I.intValue()) {
                        case 0:
                        case 1:
                        case 3:
                        case 5:
                        case 8:
                            list = A08().A00;
                            listA0D = A09().A00;
                            break;
                        case 2:
                        case 7:
                            list = A08().A02;
                            listA0D = A09().A02;
                            break;
                        case 4:
                            list = A08().A03;
                            listA0D = A09().A03;
                            break;
                        case 6:
                            list = A08().A01;
                            listA0D = A09().A01;
                            break;
                        default:
                            throw C18N.A16();
                    }
                } else {
                    list = this.A1C.A09;
                    switch (this.A1G.intValue()) {
                        case 0:
                        case 1:
                        case 3:
                        case 5:
                        case 8:
                            list2 = A09().A00;
                            break;
                        case 2:
                        case 7:
                            list2 = A09().A02;
                            break;
                        case 4:
                            list2 = A09().A03;
                            break;
                        case 6:
                            list2 = A09().A01;
                            break;
                        default:
                            throw C18N.A16();
                    }
                    switch (this.A1J.intValue()) {
                        case 0:
                        case 1:
                        case 3:
                        case 5:
                        case 8:
                            list3 = A09().A00;
                            break;
                        case 2:
                        case 7:
                            list3 = A09().A02;
                            break;
                        case 4:
                            list3 = A09().A03;
                            break;
                        case 6:
                            list3 = A09().A01;
                            break;
                        default:
                            throw C18N.A16();
                    }
                    listA0D = A0D(list2, list3, A00(this.A0N));
                }
                float[] fArrA17 = AbstractC12100Xa.A17(A0D(listA0D, list, this.A05));
                GLES20.glUniform1fv(this.A0V, fArrA17.length, fArrA17, 0);
                GLES20.glUniform1f(this.A0g, this.A08);
                GLES20.glUniform1f(this.A0h, f2);
                int i5 = this.A0x;
                f7 = 0.0f;
                if (this.A1U && (((num = this.A1J) == (num2 = C0RG.A0Y) && this.A1G != num2) || (this.A1G == num2 && num != num2))) {
                    f7 = 0.0f + ((0.0f - 0.0f) * this.A0N);
                }
                GLES20.glUniform1f(i5, f7);
                GLES20.glUniform1f(this.A0i, this.A09);
                GLES20.glUniform1f(this.A0s, this.A1Z);
                GLES20.glUniform1i(this.A0y, 0);
                GLES20.glUniform1i(this.A0S, 0);
                GLES20.glUniform1f(this.A15, 0.0f);
                GLES20.glUniform1f(this.A0k, this.A05);
                GLES20.glUniform4fv(this.A0U, 1, A0K(this.A0P), 0);
                GLES20.glUniform4fv(this.A0d, 1, A0K(this.A19.A06), 0);
                GLES20.glUniform4fv(this.A0X, 1, A0K(this.A19.A00), 0);
                GLES20.glUniform4fv(this.A0Y, 1, A0K(this.A19.A01), 0);
                GLES20.glUniform4fv(this.A0Z, 1, A0K(this.A19.A02), 0);
                GLES20.glUniform4fv(this.A0a, 1, A0K(this.A19.A03), 0);
                GLES20.glUniform4fv(this.A0b, 1, A0K(this.A19.A04), 0);
                GLES20.glUniform4fv(this.A0c, 1, A0K(this.A19.A05), 0);
                GLES20.glUniform1f(this.A13, scaleX);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 0, (Buffer) this.A1K);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glDrawArrays(5, 0, 4);
            }
            f = this.A1C.A00;
            this.A02 = f;
            f2 = this.A06;
            if (this.A1I != C0RG.A0j) {
                f2 += this.A0M;
            }
            scaleX = getScaleX();
            if (scaleX <= 0.001f) {
            }
            float f112 = this.A0A;
            C0MK c0mk2 = new C0MK(Float.valueOf(A02(f112, 0.0f)), Float.valueOf(A02(f112, 1.15f)), Float.valueOf(A02(f112, 0.25f)));
            GLES20.glUniform1f(this.A10, f112);
            int i6 = this.A0u;
            if (this.A1U) {
            }
            GLES20.glUniform1f(i6, f3);
            int i22 = this.A0p;
            if (this.A1U) {
            }
            GLES20.glUniform1f(i22, f4);
            A0J(this.A23, this.A0r);
            A0J(this.A24, this.A0w);
            GLES20.glUniform1f(this.A0W, 0.0f);
            GLES20.glUniform1f(this.A0T, 1.0f);
            List list42 = this.A1z;
            ArrayList arrayListA1R2 = AnonymousClass177.A1R(list42);
            it = list42.iterator();
            while (it.hasNext()) {
            }
            GLES20.glUniform1fv(this.A0l, arrayListA1R2.size(), AbstractC12100Xa.A17(arrayListA1R2), 0);
            GLES20.glUniform1fv(this.A0z, this.A1L.size(), AbstractC12100Xa.A17(this.A1L), 0);
            int i32 = this.A0t;
            if (this.A1U) {
            }
            GLES20.glUniform1f(i32, f5);
            int i42 = this.A0o;
            if (this.A1U) {
            }
            GLES20.glUniform1f(i42, f6);
            GLES20.glUniform1f(this.A0m, this.A22);
            GLES20.glUniform1f(this.A0e, this.A02 * 1.3f);
            GLES20.glUniform1f(this.A0j, this.A1C.A01);
            GLES20.glUniform1f(this.A11, this.A1C.A02);
            GLES20.glUniform1f(this.A14, this.A1Y);
            GLES20.glUniform1f(this.A12, this.A1X);
            GLES20.glUniform1f(this.A0f, this.A1W);
            GLES20.glUniform3f(this.A0v, C18N.A00(A0G().first), C18N.A00(A0G().second), C18N.A00(A0G().third));
            GLES20.glUniform3f(this.A0q, C18N.A00(A0F().first), C18N.A00(A0F().second), C18N.A00(A0F().third));
            A0J(c0mk2, this.A0n);
            if (this.A1U) {
            }
            float[] fArrA172 = AbstractC12100Xa.A17(A0D(listA0D, list, this.A05));
            GLES20.glUniform1fv(this.A0V, fArrA172.length, fArrA172, 0);
            GLES20.glUniform1f(this.A0g, this.A08);
            GLES20.glUniform1f(this.A0h, f2);
            int i52 = this.A0x;
            f7 = 0.0f;
            if (this.A1U) {
                f7 = 0.0f + ((0.0f - 0.0f) * this.A0N);
            }
            GLES20.glUniform1f(i52, f7);
            GLES20.glUniform1f(this.A0i, this.A09);
            GLES20.glUniform1f(this.A0s, this.A1Z);
            GLES20.glUniform1i(this.A0y, 0);
            GLES20.glUniform1i(this.A0S, 0);
            GLES20.glUniform1f(this.A15, 0.0f);
            GLES20.glUniform1f(this.A0k, this.A05);
            GLES20.glUniform4fv(this.A0U, 1, A0K(this.A0P), 0);
            GLES20.glUniform4fv(this.A0d, 1, A0K(this.A19.A06), 0);
            GLES20.glUniform4fv(this.A0X, 1, A0K(this.A19.A00), 0);
            GLES20.glUniform4fv(this.A0Y, 1, A0K(this.A19.A01), 0);
            GLES20.glUniform4fv(this.A0Z, 1, A0K(this.A19.A02), 0);
            GLES20.glUniform4fv(this.A0a, 1, A0K(this.A19.A03), 0);
            GLES20.glUniform4fv(this.A0b, 1, A0K(this.A19.A04), 0);
            GLES20.glUniform4fv(this.A0c, 1, A0K(this.A19.A05), 0);
            GLES20.glUniform1f(this.A13, scaleX);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 0, (Buffer) this.A1K);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glDrawArrays(5, 0, 4);
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // p000X.AbstractTextureViewSurfaceTextureListenerC51384Os9, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.A1Y = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        this.A1X = measuredHeight;
        this.A1W = Math.min(this.A1Y, measuredHeight);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        try {
            GLES20.glViewport(0, 0, i, i2);
            this.A1Y = i;
            this.A1X = i2;
            this.A1W = Math.min(i, i2);
            GLES20.glUseProgram(this.A1a);
            A0L();
        } catch (Exception unused) {
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int i;
        int i2;
        int iA06;
        int iA062;
        C0T6.A01("VoiceEmbodimentView.onSurfaceCreated", 748882512);
        try {
            try {
                C52855Pua c52855Pua = this.A17;
                if (c52855Pua == null) {
                    C18960nH.A0E("VoiceEmbodimentView", "Failed to load shader sources");
                    i = 968598723;
                } else {
                    try {
                        int iMyTid = Process.myTid();
                        if (Process.getThreadPriority(iMyTid) >= 0) {
                            AbstractC13400bm.A01(iMyTid, -4, -1505229815);
                        }
                    } catch (Exception e) {
                        C18960nH.A0H("VoiceEmbodimentView", "Thread priority adjustment failed", e);
                    }
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    AbstractC50866Og1.A0u();
                    C0T6.A01("create_shaders", 252097704);
                    try {
                        iA06 = A06(35633, c52855Pua.A01);
                        iA062 = A06(35632, c52855Pua.A00);
                        C0T6.A00(973054233);
                        C0T6.A01("programCreate", -1481800802);
                    } catch (Throwable th) {
                        th = th;
                        i2 = 5648809;
                    }
                    try {
                        int iGlCreateProgram = GLES20.glCreateProgram();
                        GLES20.glAttachShader(iGlCreateProgram, iA06);
                        GLES20.glAttachShader(iGlCreateProgram, iA062);
                        GLES20.glLinkProgram(iGlCreateProgram);
                        int[] iArr = new int[1];
                        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                        if (iArr[0] == 0) {
                            String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(iGlCreateProgram);
                            GLES20.glDeleteProgram(iGlCreateProgram);
                            throw AbstractC10760Rg.A06("Program linking failed: ", strGlGetProgramInfoLog);
                        }
                        GLES20.glDeleteShader(iA06);
                        GLES20.glDeleteShader(iA062);
                        C0T6.A00(2132109736);
                        this.A1a = iGlCreateProgram;
                        GLES20.glBindAttribLocation(iGlCreateProgram, 0, "position");
                        this.A10 = A07("u_Time");
                        this.A0u = A07("u_OuterDistortionIntensity");
                        this.A0p = A07("u_InnerDistortionIntensity");
                        this.A0r = A07("u_InnerWaviness");
                        this.A0w = A07("u_OuterWaviness");
                        this.A0W = A07("u_CircleProgress");
                        this.A0T = A07("u_AnimationSpeed");
                        this.A0l = A07("u_Frequencies");
                        this.A0z = A07("u_Speeds");
                        this.A0t = A07("u_OuterBlurRadius");
                        this.A0o = A07("u_InnerBlurRadius");
                        this.A0m = A07("u_FullScale");
                        this.A0e = A07("u_ContainerScale");
                        this.A0j = A07("u_ExtraScale");
                        this.A11 = A07("u_TranslationY");
                        this.A14 = A07("u_ViewWidth");
                        this.A12 = A07("u_ViewHeight");
                        this.A0f = A07("u_ContainerSize");
                        this.A0v = A07("u_OuterScale");
                        this.A0q = A07("u_InnerScale");
                        this.A0n = A07("u_GradientPosition");
                        this.A0V = A07("u_BlobOpacity");
                        this.A0g = A07("u_DefaultLayerOpacity");
                        this.A0h = A07("u_DefaultLayerRotation");
                        this.A0x = A07("u_RespondingEdgeBlur");
                        this.A0i = A07("u_DisconnectedOverlayOpacity");
                        this.A0s = A07("u_MaskOpacity");
                        this.A0y = A07("u_ShowGradientDebug");
                        this.A0S = A07("u_ActiveBlob");
                        this.A15 = A07("u_WireframeOpacity");
                        this.A0k = A07("u_FillOpacity");
                        this.A0U = A07("u_BaseColor");
                        this.A0d = A07("u_ColorBackground");
                        this.A0X = A07("u_ColorAccent1a");
                        this.A0Y = A07("u_ColorAccent1b");
                        this.A0Z = A07("u_ColorAccent1c");
                        this.A0a = A07("u_ColorAccent2a");
                        this.A0b = A07("u_ColorAccent2b");
                        this.A0c = A07("u_ColorAccent2c");
                        this.A13 = A07("u_ViewScale");
                        GLES20.glUseProgram(this.A1a);
                        GLES20.glVertexAttribPointer(0, 2, 5126, false, 0, (Buffer) this.A1K);
                        GLES20.glEnableVertexAttribArray(0);
                        i = 82179760;
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = 1771156181;
                        C0T6.A00(i2);
                        throw th;
                    }
                }
            } catch (Exception e2) {
                C18960nH.A0H("VoiceEmbodimentView", "Surface creation failed", e2);
                i = -1747737515;
            }
            C0T6.A00(i);
        } catch (Throwable th3) {
            C0T6.A00(-1713138588);
            throw th3;
        }
    }

    @Override // p000X.AbstractTextureViewSurfaceTextureListenerC51384Os9, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C24750yX.A0G(surfaceTexture, 0);
        this.A21.D60(PeM.A03);
        super.onSurfaceTextureAvailable(surfaceTexture, i, i2);
    }

    @Override // android.view.TextureView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        if (!isShown()) {
            this.A1P = false;
            Choreographer.getInstance().removeFrameCallback(this);
        } else {
            this.A16 = System.nanoTime();
            this.A1P = true;
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
