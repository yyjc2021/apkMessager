package p000X;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.facebook.orca.R;
import kotlin.Deprecated;

/* loaded from: classes10.dex */
public final class RA9 implements InterfaceC22340Ak1, InterfaceC55715RnG {
    public int A00;
    public int A01;
    public Bitmap.Config A02;
    public RectF A03;
    public Uri A04;
    public C2D2 A05;
    public C8DC A06;
    public QPw A07;
    public C8DA A08;
    public InterfaceC55819RqF A09;
    public Pdt A0A;
    public QZS A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public float[] A0H;
    public C51047Oj9 A0I;
    public C51047Oj9 A0J;
    public C8DS A0K;
    public volatile InterfaceC55818RqE A0L;

    public static final void A00(RA9 ra9, boolean z) {
        ra9.A0C = true;
        QPw qPw = ra9.A07;
        if (z && qPw != null) {
            qPw.A01();
            ra9.A07 = null;
        }
        C2D2 c2d2 = ra9.A05;
        if (c2d2 != null) {
            c2d2.close();
        }
        ra9.A05 = null;
        ra9.A0A = null;
    }

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A0N;
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return "LiteOverlayRenderer";
    }

    @Override // p000X.InterfaceC55715RnG
    public boolean BY5() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC22340Ak1
    public boolean BZQ() {
        return this.A0E;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    @Override // p000X.InterfaceC22245AiP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean C24(C8DF c8df, long j) {
        C51047Oj9 c51047Oj9;
        C24750yX.A0G(c8df, 0);
        C8DS c8ds = this.A0K;
        if (c8ds == null || c8ds.A00 != C8DT.A06) {
            if (!c8df.A00().A02.A04 || (c51047Oj9 = this.A0I) == null) {
                c51047Oj9 = this.A0J;
                if (c51047Oj9 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            } else {
                this.A0F = true;
            }
            if (this.A0C && this.A0B.A00 != null) {
                A00(this, true);
                Uri uri = this.A0B.A00;
                if (uri != null) {
                    InterfaceC55819RqF interfaceC55819RqF = this.A09;
                    if (interfaceC55819RqF == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C2D2 c2d2Be6 = interfaceC55819RqF.Be6(null, uri);
                    Pdt pdt = Pdt.A03;
                    this.A0A = pdt;
                    if (c2d2Be6 == null) {
                        throw C18P.A0d(uri, "Fail to load image for ", AnonymousClass001.A0k());
                    }
                    this.A05 = c2d2Be6;
                    Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2Be6);
                    QPw qPw = this.A07;
                    if (qPw == null) {
                        C53901QiH c53901QiH = new C53901QiH();
                        C53901QiH.A01(c53901QiH);
                        c53901QiH.A05 = bitmapA0C;
                        c53901QiH.A06 = false;
                        c53901QiH.A09 = this.A0F;
                        this.A07 = new QPw(c53901QiH);
                        this.A01 = bitmapA0C.getWidth();
                        this.A00 = bitmapA0C.getHeight();
                        this.A02 = bitmapA0C.getConfig();
                        if (this.A0A == pdt) {
                            this.A0C = false;
                        }
                    } else if (bitmapA0C.getWidth() != this.A01 || bitmapA0C.getHeight() != this.A00 || bitmapA0C.getConfig() != this.A02 || qPw.A02.A04 != this.A0F) {
                        qPw.A01();
                        C53901QiH c53901QiH2 = new C53901QiH();
                        C53901QiH.A01(c53901QiH2);
                        c53901QiH2.A05 = bitmapA0C;
                        c53901QiH2.A06 = false;
                        c53901QiH2.A09 = this.A0F;
                        this.A07 = new QPw(c53901QiH2);
                        this.A01 = bitmapA0C.getWidth();
                        this.A00 = bitmapA0C.getHeight();
                        this.A02 = bitmapA0C.getConfig();
                        if (this.A0A == pdt) {
                        }
                    } else {
                        if (bitmapA0C.isRecycled()) {
                            throw AnonymousClass001.A0T("bitmap is recycled");
                        }
                        GLES20.glBindTexture(3553, qPw.A00);
                        GLUtils.texImage2D(3553, 0, bitmapA0C, 0);
                        GLES20.glBindTexture(3553, 0);
                        if (this.A0A == pdt) {
                        }
                    }
                }
            }
            if (this.A07 == null) {
                InterfaceC55818RqE interfaceC55818RqE = this.A0L;
                if (interfaceC55818RqE != null) {
                    interfaceC55818RqE.ATE("LiteOverlayRenderer", null, null);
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
            c51046Oj8A01.A04("uRotationMatrix", this.A0H);
            c51046Oj8A01.A03("sOverlay", this.A07);
            c51046Oj8A01.A01(this.A06);
            C2D2 c2d2 = this.A05;
            if (c2d2 != null) {
                c2d2.close();
                this.A05 = null;
                return true;
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYY(int i, int i2) {
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        C24750yX.A0G(interfaceC55907Rs9, 0);
        A00(this, true);
        if (this.A0G) {
            this.A0J = interfaceC55907Rs9.AIw(R.raw.lite_overlay_vs, R.raw.lite_overlay_fs);
            try {
                this.A0I = interfaceC55907Rs9.AJQ(new int[]{R.raw.inverse_tonemap_hlg_lib});
            } catch (RuntimeException e) {
                C18960nH.A0Q("LiteOverlayRenderer", e, "Could not compile HDR shader");
            }
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYd(RectF rectF) {
        C24750yX.A0G(rectF, 0);
        this.A03.set(rectF);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
        A00(this, true);
        C51047Oj9 c51047Oj9 = this.A0J;
        C51047Oj9 c51047Oj92 = this.A0I;
        if (c51047Oj9 != null) {
            c51047Oj9.A02();
            this.A0J = null;
        }
        if (c51047Oj92 != null) {
            c51047Oj92.A02();
            this.A0I = null;
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CwE(InterfaceC55818RqE interfaceC55818RqE) {
        this.A0L = interfaceC55818RqE;
    }

    @Override // p000X.InterfaceC22340Ak1
    public void CyS(C8DS c8ds) {
        C24750yX.A0G(c8ds, 0);
        this.A0K = c8ds;
    }

    @Override // p000X.InterfaceC22245AiP
    @Deprecated(message = "")
    public boolean D8y() {
        return false;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean isEnabled() {
        return this.A0B.A00 != null;
    }
}
