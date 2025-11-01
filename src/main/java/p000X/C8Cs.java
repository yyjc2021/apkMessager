package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.google.common.base.Preconditions;
import java.util.concurrent.ExecutorService;

/* renamed from: X.8Cs, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Cs implements InterfaceC21937Acw {
    public int A00;
    public AudioGraphClientProvider A01;
    public C174508Cu A02;
    public C201209gf A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C177158Rg A0A;
    public C8BY A0B;
    public C9CD A0C;
    public ScaledTextureView A0D;
    public C0M4 A0E;
    public final FbUserSession A0F;
    public final C8CV A0G;
    public final C0M4 A0H = new C271818c(65727);
    public final AbstractC200789fr A0I;
    public final C174498Ct A0J;
    public volatile C8D2 A0K;

    public C8Cs(Context context, FbUserSession fbUserSession, C8CV c8cv, C177158Rg c177158Rg, C8BY c8by, int i) {
        C174498Ct c174498Ct = new C174498Ct(this);
        this.A0J = c174498Ct;
        this.A0I = new C90S(this, 0);
        this.A07 = new C271818c(65750);
        this.A08 = new C271918d(context, 66508);
        Integer num = C1C7.A00;
        this.A06 = new C29931Lm(context, fbUserSession, 65715);
        this.A0E = new C271918d(69391);
        this.A04 = new C29931Lm(context, fbUserSession, 66475);
        this.A09 = new C271818c(16398);
        this.A05 = new C271818c(16422);
        this.A0A = c177158Rg;
        this.A02 = new C174508Cu(c177158Rg);
        this.A0G = c8cv;
        this.A00 = i;
        this.A0B = c8by;
        this.A0F = fbUserSession;
        ((InterfaceC22260Aig) this.A08.get()).D43(this);
        ((InterfaceC22260Aig) this.A08.get()).D3S(c174498Ct);
        A00(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C8Cs c8Cs) {
        boolean z;
        if (c8Cs.A0K == null) {
            final C8CV c8cv = c8Cs.A0G;
            if (c8cv.A0T == null) {
                if (c8cv.A04 == null) {
                    HandlerThread handlerThreadA02 = ((C1BC) c8cv.A0Q.A00.get()).A02("OpenGL Rendering Thread", EnumC275419y.A07.androidThreadPriority);
                    c8cv.A04 = handlerThreadA02;
                    if (handlerThreadA02 == null) {
                        C24750yX.A0F(handlerThreadA02);
                    }
                    handlerThreadA02.start();
                }
                C174548Cy c174548Cy = (C174548Cy) c8cv.A0P.A00.get();
                ExecutorService executorService = (ExecutorService) c8cv.A0O.A00.get();
                C174348Cb c174348Cb = c8cv.A0B;
                int i = c8cv.A02;
                InterfaceC21929Acn interfaceC21929Acn = new InterfaceC21929Acn() { // from class: X.8D1
                    @Override // p000X.InterfaceC21929Acn
                    public void C3o(Exception exc) {
                        C8CV c8cv2 = c8cv;
                        c8cv2.A04(c8cv2.A0K, exc);
                    }
                };
                Context context = c174548Cy.A00;
                C1BC c1bc = c174548Cy.A03;
                C174558Cz c174558Cz = c174548Cy.A02;
                Handler handler = c174548Cy.A01;
                InterfaceC56158Rwx interfaceC56158Rwx = c8cv.A0R;
                HandlerThread handlerThreadA022 = c8cv.A04;
                if (handlerThreadA022 != null) {
                    z = false;
                } else {
                    handlerThreadA022 = c1bc.A02("OpenGL Rendering Thread", EnumC275419y.A07.androidThreadPriority);
                    z = true;
                }
                c8cv.A0T = new C8D2(context, handler, handlerThreadA022, interfaceC21929Acn, c174558Cz, c174348Cb, interfaceC56158Rwx, executorService, i, z);
            }
            C8D2 c8d2 = c8cv.A0T;
            if (c8d2 == null) {
                C24750yX.A0F(c8d2);
            }
            c8Cs.A0K = c8d2;
            C201209gf c201209gf = c8Cs.A03;
            if (c201209gf != null) {
                c8Cs.A03 = null;
                if (!((C177158Rg) c201209gf.A03.get()).A08()) {
                    ScaledTextureView scaledTextureView = c201209gf.A07;
                    Preconditions.checkNotNull(scaledTextureView);
                    if (scaledTextureView.isAvailable()) {
                        c8Cs.A02(c201209gf);
                    }
                }
            }
            if (c8Cs.A0C != null && c8Cs.A00 >= 2) {
                c8Cs.A0K.A0M(c8Cs.A0C);
            }
            if (c8Cs.A0D != null) {
                C8D2.A02(c8Cs.A0D, c8Cs.A0K, EnumC52169Pdz.A02, null, C8DT.A04);
            }
            C8D2 c8d22 = c8Cs.A0K;
            C0M4 c0m4 = c8Cs.A08;
            c8d22.A0P(((InterfaceC22260Aig) c0m4.get()).Aaf());
            ((InterfaceC22260Aig) c0m4.get()).CwQ(c8Cs.A01);
            ((InterfaceC22260Aig) c0m4.get()).Cl9();
            C0M4 c0m42 = c8Cs.A04;
            A01(c8Cs, ((C8I7) c0m42.get()).A03, ((C49W) c8Cs.A06.get()).BYq());
            ((C8I7) c0m42.get()).A0B(c8Cs.A0I);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C8Cs c8Cs, C8I9 c8i9, boolean z) {
        int i;
        C0M4 c0m4 = c8Cs.A0E;
        C123985sb c123985sb = (C123985sb) c0m4.get();
        FbUserSession fbUserSession = c8Cs.A0F;
        if (c123985sb.A03(fbUserSession)) {
            if (z) {
                C8CV c8cv = c8Cs.A0G;
                C24750yX.A0G(fbUserSession, 0);
                InterfaceC22263Aij interfaceC22263Aij = c8cv.A07;
                if (interfaceC22263Aij != null && interfaceC22263Aij.isOpen() && c8cv.A06 != null) {
                    C0M4 c0m42 = c8cv.A0N.A00;
                    if (((C123985sb) c0m42.get()).A02(fbUserSession) != null) {
                        boolean zA0F = ((C8I7) C1C7.A02(null, fbUserSession, 66475)).A0F();
                        C53568QOk c53568QOk = c8cv.A06;
                        C24750yX.A0F(c53568QOk);
                        if (!C24750yX.areEqual(c53568QOk.A0A, zA0F ? ((C123985sb) c0m42.get()).A02(fbUserSession) : c8cv.A0J.A03())) {
                            c8cv.A02(fbUserSession, null, false);
                        }
                    }
                }
            }
            boolean zA1W = C18O.A1W(c8i9, C8I9.A03);
            C123985sb c123985sb2 = (C123985sb) c0m4.get();
            C24750yX.A0G(fbUserSession, 0);
            float fAkV = !c123985sb2.A03(fbUserSession) ? 1.0f : (float) ((MobileConfigUnsafeContext) C1CO.A08()).AkV(C1DO.A0A, 37158326174876057L);
            if (zA1W) {
                C0M4 c0m43 = c8Cs.A04;
                if (((C8I7) c0m43.get()).A02 == null || !((C8I7) c0m43.get()).A02.A0x) {
                    fAkV = 1.0f;
                    i = 0;
                } else {
                    C177158Rg c177158Rg = c8Cs.A0A;
                    if (c177158Rg.A02() * fAkV < 1600.0f && c177158Rg.A01() * fAkV < 1600.0f) {
                        if (((C123985sb) c0m4.get()).A03(fbUserSession)) {
                            ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(37158326174876057L);
                        }
                        i = 1;
                    }
                }
            }
            C9CD c9cd = c8Cs.A0C;
            if (c9cd != null) {
                C8CV c8cv2 = c8Cs.A0G;
                int i2 = c8cv2.A02;
                int i3 = (i2 == 1 || i2 == 3) ? c8cv2.A01 : c8cv2.A00;
                c9cd.A0D = Integer.valueOf((int) (i3 * fAkV));
                c9cd.A0C = Integer.valueOf((int) (((i2 == 1 || i2 == 3) ? c8cv2.A00 : c8cv2.A01) * fAkV));
                c9cd.A04 = i;
            }
            C8D2 c8d2 = c8Cs.A0K;
            if (c8d2 != null) {
                C8DP.A00(c8d2.A0b, Float.valueOf(fAkV), 33);
                if (c8d2.A0Y.A01.BXU(80)) {
                    return;
                }
            }
            C9CD c9cd2 = c8Cs.A0C;
            if (c9cd2 != null) {
                c9cd2.A0H = c8i9 != C8I9.A02;
            }
        }
    }

    public void A02(C201209gf c201209gf) {
        if (this.A0K == null) {
            this.A03 = null;
            if (c201209gf == null) {
                return;
            } else {
                A00(this);
            }
        }
        AnonymousClass066.A00(this.A0K);
        if (c201209gf != this.A03) {
            if (c201209gf != null) {
                ScaledTextureView scaledTextureView = c201209gf.A07;
                A9Y a9y = new A9Y(scaledTextureView, this);
                C8D2 c8d2 = this.A0K;
                ScaledTextureView scaledTextureView2 = c201209gf.A07;
                AnonymousClass066.A00(scaledTextureView2);
                C8D2.A02(scaledTextureView2, c8d2, EnumC52169Pdz.A02, c201209gf.A05, null);
                this.A0K.A04 = a9y;
                if (scaledTextureView != null) {
                    c201209gf.A02 = new C208869wE(scaledTextureView, this);
                }
            } else {
                this.A0K.A04 = null;
            }
            C201209gf c201209gf2 = this.A03;
            if (c201209gf2 != null) {
                c201209gf2.A02 = null;
                ScaledTextureView scaledTextureView3 = c201209gf2.A07;
                Preconditions.checkNotNull(scaledTextureView3);
                this.A0K.A0K(scaledTextureView3);
            }
        }
        this.A03 = c201209gf;
        C18N.A14(this.A09).execute(new ARR(this.A0G.A0A, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    @Override // p000X.InterfaceC21937Acw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CvW(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        boolean z;
        C8D2 c8d2 = this.A0K;
        if (c8d2 != null) {
            if (interfaceC55821RqH != null) {
                c8d2.A0O(interfaceC55820RqG, interfaceC55821RqH);
            } else {
                c8d2.A0N(interfaceC55820RqG);
            }
        }
        C9CD c9cd = this.A0C;
        if (c9cd != null) {
            C0M4 c0m4 = this.A08;
            if (!((InterfaceC22260Aig) c0m4.get()).BWf()) {
                z = c9cd.A0Q ? false : true;
            }
            c9cd.A0J = z;
            C9CD.A01(c9cd, z);
            c9cd.A0I = ((InterfaceC22260Aig) c0m4.get()).APF();
        }
    }
}
