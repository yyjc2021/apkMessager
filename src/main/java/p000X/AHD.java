package p000X;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.view.animation.PathInterpolator;
import com.facebook.orca.R;
import com.facebook.videocodec.effects.model.MotionEffectGLConfig;
import com.facebook.videocodec.effects.model.TransformFunction;
import com.facebook.videocodec.effects.model.TransformStatusNode;
import com.google.common.collect.ImmutableList;
import kotlin.Deprecated;

/* loaded from: classes5.dex */
public final class AHD implements InterfaceC22245AiP, InterfaceC55821RqH, InterfaceC55714RnF, InterfaceC22339Ak0, InterfaceC22338Ajz {
    public long A00;
    public long A01;
    public MotionEffectGLConfig A02;
    public ImmutableList A03;
    public C51047Oj9 A04;
    public InterfaceC55907Rs9 A05;
    public InterfaceC22205Ahf A06;
    public boolean A07;
    public final float[] A08;
    public final C8DC A09;
    public volatile boolean A0A;

    public AHD() {
        C8DB c8db = new C8DB(4);
        c8db.A00 = 5;
        c8db.A00(new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}), "aPosition");
        c8db.A00(new C8DA(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}), "aTextureCoord");
        this.A09 = new C8DC(c8db);
        this.A0A = true;
        this.A08 = new float[16];
        Float fValueOf = Float.valueOf(0.0f);
        this.A03 = ImmutableList.m412of((Object) fValueOf, (Object) fValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(MotionEffectGLConfig motionEffectGLConfig) {
        if (motionEffectGLConfig != null) {
            ImmutableList immutableList = motionEffectGLConfig.A01;
            if (immutableList == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int size = immutableList.size();
            ImmutableList immutableList2 = motionEffectGLConfig.A00;
            if (immutableList2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (size != immutableList2.size() + 1) {
                C18960nH.A0E("MotionEffectRenderer", "Incorrect number of Transform Status Nodes and Transform Function Nodes");
                return;
            }
        }
        this.A02 = motionEffectGLConfig;
        this.A00 = 0L;
        this.A01 = 0L;
        if (motionEffectGLConfig != null) {
            ImmutableList immutableList3 = motionEffectGLConfig.A00;
            if (immutableList3 == null) {
                throw AnonymousClass001.A0O();
            }
            int size2 = immutableList3.size();
            for (int i = 0; i < size2; i++) {
                this.A01 += ((TransformFunction) immutableList3.get(i)).A00;
            }
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A0N;
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return "MotionEffectRenderer";
    }

    @Override // p000X.InterfaceC55714RnF
    public boolean BaZ() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22245AiP
    public boolean C24(C8DF c8df, long j) {
        float fA00;
        float fA002;
        float fA003;
        float fA004;
        C24750yX.A0G(c8df, 0);
        if (this.A02 == null) {
            return false;
        }
        boolean zA04 = c8df.A04();
        if (zA04 != this.A07) {
            this.A07 = zA04;
            C51047Oj9 c51047Oj9 = this.A04;
            if (c51047Oj9 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c51047Oj9.A02();
            InterfaceC55907Rs9 interfaceC55907Rs9 = this.A05;
            if (interfaceC55907Rs9 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            this.A04 = interfaceC55907Rs9.AIx(R.raw.motion_vs, R.raw.copy_fs, this.A07);
        }
        long jA07 = AbstractC93734aB.A07(j);
        long j2 = this.A00;
        long j3 = 0;
        if (j2 == 0) {
            this.A00 = jA07;
        } else {
            j3 = (jA07 - j2) % this.A01;
        }
        MotionEffectGLConfig motionEffectGLConfig = this.A02;
        if (motionEffectGLConfig == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableList = motionEffectGLConfig.A00;
        if (immutableList == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int size = immutableList.size();
        long j4 = 0;
        int size2 = 0;
        while (true) {
            if (size2 >= size) {
                size2 = immutableList.size() - 1;
                break;
            }
            j4 += ((TransformFunction) immutableList.get(size2)).A00;
            if (j3 < j4) {
                break;
            }
            size2++;
        }
        MotionEffectGLConfig motionEffectGLConfig2 = this.A02;
        if (motionEffectGLConfig2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableList2 = motionEffectGLConfig2.A01;
        if (immutableList2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        TransformStatusNode transformStatusNode = (TransformStatusNode) immutableList2.get(size2);
        TransformStatusNode transformStatusNode2 = (TransformStatusNode) immutableList2.get(size2 + 1);
        MotionEffectGLConfig motionEffectGLConfig3 = this.A02;
        if (motionEffectGLConfig3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableList3 = motionEffectGLConfig3.A00;
        if (immutableList3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        long j5 = 0;
        for (int i = 0; i < size2; i++) {
            j5 += ((TransformFunction) immutableList3.get(i)).A00;
        }
        float f = (j3 - j5) / ((TransformFunction) immutableList3.get(size2)).A00;
        ImmutableList immutableList4 = ((TransformFunction) immutableList3.get(size2)).A01;
        C24750yX.A0C(immutableList4);
        if (immutableList4.size() != 4) {
            C18960nH.A0E("MotionEffectRenderer", "Bezier curve from MotionEffectGLConfig is either null or malformed. Using default Bezier curve");
            fA00 = 0.66f;
            fA002 = 0.0f;
            fA003 = 0.34f;
            fA004 = 1.0f;
        } else {
            fA00 = C18N.A00(AbstractC93744aC.A0g(immutableList4, 0));
            fA002 = C18N.A00(AbstractC93744aC.A0g(immutableList4, 1));
            fA003 = C18N.A00(AbstractC93744aC.A0g(immutableList4, 2));
            fA004 = C18N.A00(AbstractC93744aC.A0g(immutableList4, 3));
        }
        float interpolation = new PathInterpolator(fA00, fA002, fA003, fA004).getInterpolation(f);
        float[] fArr = this.A08;
        Matrix.setIdentityM(fArr, 0);
        C24750yX.A0F(transformStatusNode);
        C24750yX.A0F(transformStatusNode2);
        float f2 = transformStatusNode.A00;
        float f3 = transformStatusNode.A01;
        float f4 = f2 + ((transformStatusNode2.A00 - f2) * interpolation);
        float f5 = f3 + ((transformStatusNode2.A01 - f3) * interpolation);
        this.A03 = ImmutableList.m412of((Object) Float.valueOf(f4), (Object) Float.valueOf(f5));
        Matrix.translateM(fArr, 0, f4, f5, 0.0f);
        float f6 = transformStatusNode.A03;
        float f7 = f6 + ((transformStatusNode2.A03 - f6) * interpolation);
        Matrix.scaleM(fArr, 0, f7, f7, 0.0f);
        C51047Oj9 c51047Oj92 = this.A04;
        if (c51047Oj92 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C51046Oj8 c51046Oj8A01 = c51047Oj92.A01();
        c51046Oj8A01.A04(AbstractC50862Ofx.A00(297), fArr);
        AbstractC165647oU.A13(c51046Oj8A01, c8df);
        c51046Oj8A01.A03("sTexture", c8df.A00());
        c51046Oj8A01.A01(this.A09);
        return true;
    }

    @Override // p000X.InterfaceC55821RqH
    public void CPH(InterfaceC55820RqG interfaceC55820RqG) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        C8F8 c8f8BLR = interfaceC55820RqG.BLR();
        AbstractC203999mK abstractC203999mK = AbstractC203999mK.$redex_init_class;
        if (c8f8BLR.ordinal() == 30) {
            A00(null);
        } else {
            C18960nH.A0E("MotionEffectRenderer", "Received an event we did not register for");
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYY(int i, int i2) {
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        C24750yX.A0G(interfaceC55907Rs9, 0);
        this.A07 = true;
        this.A05 = interfaceC55907Rs9;
        this.A04 = interfaceC55907Rs9.AIx(R.raw.motion_vs, R.raw.copy_fs, true);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYd(RectF rectF) {
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
        C51047Oj9 c51047Oj9 = this.A04;
        if (c51047Oj9 == null) {
            throw AnonymousClass001.A0O();
        }
        c51047Oj9.A02();
    }

    @Override // p000X.InterfaceC22245AiP
    public void CwE(InterfaceC55818RqE interfaceC55818RqE) {
    }

    @Override // p000X.InterfaceC55821RqH
    public void D42(InterfaceC22205Ahf interfaceC22205Ahf) {
        InterfaceC22205Ahf interfaceC22205Ahf2 = this.A06;
        if (interfaceC22205Ahf2 != null) {
            interfaceC22205Ahf2.DGv(this, C8F8.A0V);
        }
        this.A06 = interfaceC22205Ahf;
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.CmM(this, C8F8.A0V);
        }
    }

    @Override // p000X.InterfaceC22245AiP
    @Deprecated(message = "")
    public boolean D8y() {
        return false;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean isEnabled() {
        return this.A0A && this.A02 != null;
    }

    @Override // p000X.InterfaceC22339Ak0
    public void setEnabled(boolean z) {
        this.A0A = z;
    }
}
