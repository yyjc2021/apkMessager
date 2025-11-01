package p000X;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.SystemClock;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;

/* loaded from: classes10.dex */
public final class RA7 implements InterfaceC22245AiP, InterfaceC55821RqH, InterfaceC55714RnF, InterfaceC55715RnG, CallerContextable {
    public static final CallerContext A0b = CallerContext.A06(RA7.class);
    public static final String __redex_internal_original_name = "OverlayRenderer";
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public RectF A0A;
    public C2D2 A0B;
    public C8DC A0C;
    public C8DA A0D;
    public C2DT A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C53908QiQ A0H;
    public QOW A0I;
    public String A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public float[] A0S;
    public int A0T;
    public Bitmap.Config A0U;
    public C51047Oj9 A0V;
    public C51047Oj9 A0W;
    public QPw A0X;
    public InterfaceC22205Ahf A0Y;
    public boolean A0Z;
    public volatile InterfaceC55818RqE A0a;

    private final void A00(long j) {
        C2D2 c2d2;
        Bitmap bitmapAPf;
        if (this.A0K) {
            C53908QiQ c53908QiQ = this.A0H;
            if (c53908QiQ.A00 != null) {
                int millis = (int) TimeUnit.MICROSECONDS.toMillis(j);
                if ((this.A0M || this.A0N) && millis != 0) {
                    this.A05 = -millis;
                    this.A0N = false;
                    this.A0M = false;
                }
                int i = millis + this.A05;
                InterfaceC55717RnI interfaceC55717RnI = c53908QiQ.A00;
                if (interfaceC55717RnI == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                bitmapAPf = interfaceC55717RnI.APf(i);
                if (bitmapAPf == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            } else {
                Uri uri = c53908QiQ.overlayUri;
                if (uri == null) {
                    return;
                }
                if (!this.A0R || (c2d2 = this.A0B) == null) {
                    try {
                        c2d2 = (C2D2) C39337InK.A00(this.A0E.A09(C2F8.A01(uri).A04(), A0b)).get();
                        this.A0B = c2d2;
                    } catch (InterruptedException | ExecutionException e) {
                        InterfaceC55818RqE interfaceC55818RqE = this.A0a;
                        if (interfaceC55818RqE != null) {
                            interfaceC55818RqE.ATE(__redex_internal_original_name, 1, this.A0J);
                        }
                        C18960nH.A0H(__redex_internal_original_name, "Failed to retrieve overlay image from Uri", e);
                        return;
                    }
                }
                if (c2d2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C4LQ c4lq = (C4LQ) c2d2.A09();
                if (!(c4lq instanceof C2D5)) {
                    if (!this.A0Q || !(c4lq instanceof C5H0)) {
                        C18960nH.A0N(__redex_internal_original_name, "Image retrieved from Uri was not a bitmap: %s", AnonymousClass001.A0Y(c4lq));
                        C2D2 c2d22 = this.A0B;
                        if (c2d22 != null) {
                            c2d22.close();
                        }
                        InterfaceC55818RqE interfaceC55818RqE2 = this.A0a;
                        if (interfaceC55818RqE2 != null) {
                            interfaceC55818RqE2.ATE(__redex_internal_original_name, AbstractC165607oQ.A11(), this.A0J);
                            return;
                        }
                        return;
                    }
                    this.A0R = true;
                    C2D2 c2d23 = this.A0B;
                    if (c2d23 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    QOW qow = this.A0I;
                    if (qow == null) {
                        AbstractC272018e.A0F((C4MP) C273418w.A0D(this.A0F));
                        try {
                            qow = new QOW(c2d23);
                            AbstractC272018e.A0D();
                            this.A0I = qow;
                        } catch (Throwable th) {
                            AbstractC272018e.A0D();
                            throw th;
                        }
                    } else if (qow.A04 != c2d23) {
                        C2D2.A04(qow.A01);
                        AbstractC272018e.A0F((C4MP) C273418w.A0D(this.A0F));
                        qow = new QOW(c2d23);
                        AbstractC272018e.A0D();
                        this.A0I = qow;
                    }
                    C2D2 c2d2A00 = qow.A00(j);
                    try {
                        A01(AbstractC22357AkI.A0C(c2d2A00));
                        c2d2A00.close();
                        return;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C0GM.A00(c2d2A00, th2);
                            throw th3;
                        }
                    }
                }
                if (C18N.A1X((InterfaceC88924Cq) C273418w.A0D(AbstractC93734aB.A0b()), 36320034456420275L)) {
                    this.A0R = true;
                }
                bitmapAPf = ((C2D5) c4lq).A04;
                C24750yX.A0C(bitmapAPf);
            }
            A01(bitmapAPf);
        }
    }

    private final void A01(Bitmap bitmap) {
        QPw qPw;
        C52664PrG c52664PrG;
        if (this.A0X != null && bitmap.getWidth() == this.A07 && bitmap.getHeight() == this.A06 && bitmap.getConfig() == this.A0U && (qPw = this.A0X) != null && (c52664PrG = qPw.A02) != null && c52664PrG.A04 == this.A0Z) {
            if (bitmap.isRecycled()) {
                InterfaceC55818RqE interfaceC55818RqE = this.A0a;
                if (interfaceC55818RqE != null) {
                    interfaceC55818RqE.ATE(__redex_internal_original_name, AbstractC22354AkF.A0s(), this.A0J);
                }
                C18960nH.A0F(__redex_internal_original_name, "Cannot write data to texture. Input bitmap is already recycled.");
                return;
            }
            QPw qPw2 = this.A0X;
            if (qPw2 == null) {
                throw AnonymousClass001.A0O();
            }
            GLES20.glBindTexture(3553, qPw2.A00);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            GLES20.glBindTexture(3553, 0);
            return;
        }
        QPw qPw3 = this.A0X;
        if (qPw3 != null) {
            qPw3.A01();
        }
        C53901QiH c53901QiH = new C53901QiH();
        C53901QiH.A01(c53901QiH);
        c53901QiH.A09 = this.A0Z;
        c53901QiH.A05 = bitmap;
        c53901QiH.A06 = false;
        this.A0X = new QPw(c53901QiH);
        this.A07 = bitmap.getWidth();
        this.A06 = bitmap.getHeight();
        this.A0U = bitmap.getConfig();
    }

    public static final void A02(RA7 ra7) {
        int i = ra7.A09;
        if (i == 0 || ra7.A08 == 0 || ra7.A04 == 0.0f) {
            return;
        }
        float f = i;
        RectF rectF = ra7.A0A;
        float fWidth = ((f * rectF.width()) / ra7.A08) * rectF.height();
        float[] fArr = ra7.A0S;
        Matrix.setIdentityM(fArr, 0);
        Matrix.translateM(fArr, 0, ra7.A02, ra7.A03, 0.0f);
        Matrix.scaleM(fArr, 0, 1.0f / fWidth, 1.0f, 1.0f);
        Matrix.rotateM(fArr, 0, -ra7.A04, 0.0f, 0.0f, 1.0f);
        Matrix.scaleM(fArr, 0, fWidth, 1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -ra7.A02, -ra7.A03, 0.0f);
    }

    public static final void A03(RA7 ra7, boolean z) {
        QPw qPw;
        ra7.A0K = true;
        ra7.A0R = false;
        if (z && (qPw = ra7.A0X) != null) {
            qPw.A01();
            ra7.A0X = null;
        }
        C2D2 c2d2 = ra7.A0B;
        if (c2d2 != null) {
            c2d2.close();
            ra7.A0B = null;
        }
        QOW qow = ra7.A0I;
        if (qow != null) {
            C2D2.A04(qow.A01);
        }
        ra7.A0I = null;
    }

    public final boolean A04(C51047Oj9 c51047Oj9, C8DF c8df, long j) {
        C2D2 c2d2;
        if (this.A0K) {
            C53908QiQ c53908QiQ = this.A0H;
            if (c53908QiQ.overlayUri != null || c53908QiQ.A00 != null) {
                A00(j);
            }
        }
        if (this.A0X == null) {
            InterfaceC55818RqE interfaceC55818RqE = this.A0a;
            if (interfaceC55818RqE != null) {
                interfaceC55818RqE.ATE(__redex_internal_original_name, 5, this.A0J);
            }
            return false;
        }
        GLES20.glEnable(3042);
        AbstractC50863Ofy.A1Q("GL_BLEND");
        GLES20.glBlendFunc(1, 771);
        GLES20.glBlendEquation(32774);
        AbstractC50863Ofy.A1Q("blendFunc");
        C51046Oj8 c51046Oj8A01 = c51047Oj9.A01();
        c51046Oj8A01.A04("uSceneMatrix", c8df.A03);
        c51046Oj8A01.A04("uRotationMatrix", this.A0S);
        c51046Oj8A01.A03("sOverlay", this.A0X);
        c51046Oj8A01.A01(this.A0C);
        if (!this.A0R && (c2d2 = this.A0B) != null) {
            c2d2.close();
            this.A0B = null;
            QOW qow = this.A0I;
            if (qow != null) {
                C2D2.A04(qow.A01);
            }
            this.A0I = null;
        }
        return true;
    }

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return __redex_internal_original_name;
    }

    @Override // p000X.InterfaceC55715RnG
    public boolean BY5() {
        return this.A0O;
    }

    @Override // p000X.InterfaceC55714RnF
    public boolean BaZ() {
        return this.A0Q;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean C24(C8DF c8df, long j) {
        C51047Oj9 c51047Oj9;
        C24750yX.A0G(c8df, 0);
        if (!c8df.A00().A02.A04 || (c51047Oj9 = this.A0V) == null) {
            c51047Oj9 = this.A0W;
            if (c51047Oj9 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            this.A0Z = true;
        }
        return A04(c51047Oj9, c8df, j);
    }

    @Override // p000X.InterfaceC55821RqH
    public void CPH(InterfaceC55820RqG interfaceC55820RqG) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        C8F8 c8f8BLR = interfaceC55820RqG.BLR();
        AbstractC204009mL abstractC204009mL = AbstractC204009mL.$redex_init_class;
        if (c8f8BLR.ordinal() == 22) {
            throw AnonymousClass001.A0R("getOverlayData");
        }
        C18960nH.A0E(__redex_internal_original_name, AbstractC165597oP.A00(377));
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYY(int i, int i2) {
        this.A09 = i;
        this.A08 = i2;
        A02(this);
        InterfaceC55818RqE interfaceC55818RqE = this.A0a;
        if (interfaceC55818RqE != null) {
            float f = this.A09;
            RectF rectF = this.A0A;
            float fWidth = ((f * rectF.width()) * this.A01) / ((this.A08 * rectF.height()) * this.A00);
            float f2 = this.A07 / this.A06;
            if (AbstractC165607oQ.A01(f2, fWidth) <= 0.01d || AbstractC165607oQ.A01(1.0f / f2, 1.0f / fWidth) <= 0.01d) {
                return;
            }
            interfaceC55818RqE.BpW(fWidth, f2);
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        int i;
        C24750yX.A0G(interfaceC55907Rs9, 0);
        if (this.A0L && (i = this.A0T) != 0) {
            this.A05 = (this.A05 + i) - ((int) SystemClock.elapsedRealtime());
            this.A0L = false;
            this.A0T = 0;
        }
        A03(this, true);
        if (this.A0P) {
            this.A0W = interfaceC55907Rs9.AIw(R.raw.lite_overlay_vs, R.raw.overlay_fs);
            try {
                this.A0V = interfaceC55907Rs9.AJQ(new int[]{R.raw.inverse_tonemap_hlg_lib});
            } catch (RuntimeException e) {
                C18960nH.A0Q(__redex_internal_original_name, e, "Could not compile HDR shader");
            }
        }
        A00(0L);
        InterfaceC22205Ahf interfaceC22205Ahf = this.A0Y;
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.CmM(this, C8F8.A0Z);
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYd(RectF rectF) {
        C24750yX.A0G(rectF, 0);
        this.A0A.set(rectF);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
        this.A0T = (int) SystemClock.elapsedRealtime();
        A03(this, true);
        InterfaceC22205Ahf interfaceC22205Ahf = this.A0Y;
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.DGv(this, C8F8.A0Z);
        }
        C51047Oj9 c51047Oj9 = this.A0W;
        if (c51047Oj9 != null) {
            c51047Oj9.A02();
            this.A0W = null;
        }
        C51047Oj9 c51047Oj92 = this.A0V;
        if (c51047Oj92 != null) {
            c51047Oj92.A02();
            this.A0V = null;
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CwE(InterfaceC55818RqE interfaceC55818RqE) {
        this.A0a = interfaceC55818RqE;
    }

    @Override // p000X.InterfaceC55821RqH
    public void D42(InterfaceC22205Ahf interfaceC22205Ahf) {
        InterfaceC22205Ahf interfaceC22205Ahf2 = this.A0Y;
        if (interfaceC22205Ahf2 != null) {
            interfaceC22205Ahf2.DGv(this, C8F8.A0Z);
        }
        this.A0Y = interfaceC22205Ahf;
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.CmM(this, C8F8.A0Z);
        }
    }

    @Override // p000X.InterfaceC22245AiP
    @Deprecated(message = "")
    public boolean D8y() {
        return false;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean isEnabled() {
        C53908QiQ c53908QiQ = this.A0H;
        return (c53908QiQ.overlayUri == null && c53908QiQ.A00 == null) ? false : true;
    }
}
