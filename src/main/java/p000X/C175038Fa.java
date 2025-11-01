package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175038Fa implements InterfaceC22297AjK {
    public FbUserSession A00;
    public boolean A01;
    public final /* synthetic */ C8CV A02;

    public C175038Fa(FbUserSession fbUserSession, C8CV c8cv, boolean z) {
        this.A02 = c8cv;
        this.A00 = fbUserSession;
        this.A01 = z;
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        this.A02.A04(this.A00, th);
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        C208129uN c208129uN;
        InterfaceC22263Aij interfaceC22263Aij;
        C208129uN c208129uN2;
        C53568QOk c53568QOk;
        final C8CV c8cv = this.A02;
        final FbUserSession fbUserSession = this.A00;
        boolean z = this.A01;
        synchronized (c8cv) {
            C24750yX.A0G(fbUserSession, 0);
            C175338Gh c175338Gh = (C175338Gh) C1C7.A04(fbUserSession, 66073);
            InterfaceC22263Aij interfaceC22263Aij2 = c8cv.A07;
            c175338Gh.A00(interfaceC22263Aij2 == null ? null : interfaceC22263Aij2.Adb());
            InterfaceC22263Aij interfaceC22263Aij3 = c8cv.A07;
            if (interfaceC22263Aij3 == null) {
                C18960nH.A03(C8CV.class, "onCameraOpened but camera device is null.");
            } else {
                try {
                    C8CW c8cw = c8cv.A0E;
                    int i = c8cv.A02;
                    InterfaceC22253AiZ interfaceC22253AiZAdV = interfaceC22263Aij3.AdV();
                    C174378Ce c174378CeA02 = C8CW.A02(c8cw, interfaceC22253AiZAdV != null ? interfaceC22253AiZAdV.B78() : null, i);
                    c8cv.A0A = c174378CeA02;
                    c8cv.A01 = c174378CeA02.A01;
                    c8cv.A00 = c174378CeA02.A00;
                    C8Cs c8Cs = c8cv.A0L;
                    C24750yX.A0F(c8Cs);
                    C18N.A14(c8Cs.A09).execute(new ARR(c174378CeA02, c8Cs));
                    int i2 = c8cv.A02;
                    InterfaceC22253AiZ interfaceC22253AiZAdV2 = interfaceC22263Aij3.AdV();
                    C174378Ce c174378CeA022 = C8CW.A02(c8cw, interfaceC22253AiZAdV2 != null ? interfaceC22253AiZAdV2.B5a() : null, i2);
                    int i3 = c8cv.A02;
                    InterfaceC22253AiZ interfaceC22253AiZAdV3 = interfaceC22263Aij3.AdV();
                    C174378Ce c174378CeA023 = C8CW.A02(c8cw, interfaceC22253AiZAdV3 != null ? interfaceC22253AiZAdV3.BNY() : null, i3);
                    c208129uN = new C208129uN(null, c174378CeA022.A01, c174378CeA022.A00, c174378CeA023.A01, c174378CeA023.A00, c8cv.A05.getDefaultDisplay().getRotation());
                } catch (Exception e) {
                    c8cv.A04(fbUserSession, e);
                    c208129uN = null;
                }
                c8cv.A09 = c208129uN;
                if (c208129uN == null) {
                    c8cv.A04(fbUserSession, AnonymousClass001.A0L("mCameraSettings null"));
                } else {
                    Integer numA03 = null;
                    Integer num = null;
                    Map mapEmptyMap = Collections.emptyMap();
                    C177158Rg c177158Rg = c8cv.A0J;
                    boolean z2 = C177158Rg.A00(c177158Rg).A03;
                    if (c177158Rg.A03() != null && ((numA03 = c177158Rg.A03()) == null || numA03.intValue() <= 0)) {
                        numA03 = null;
                    }
                    Integer numA02 = ((C123985sb) C273418w.A0D(c8cv.A0N)).A02(fbUserSession);
                    if (numA02 != null && ((C8I7) C1C7.A02(null, fbUserSession, 66475)).A0F()) {
                        numA03 = numA02;
                        if (numA02.intValue() <= 0) {
                            numA03 = null;
                        }
                        if (numA02.intValue() <= 0) {
                            numA02 = null;
                        }
                        num = numA02;
                    }
                    c8cv.A06 = new C53568QOk(null, null, null, null, null, null, null, null, num, numA03, null, mapEmptyMap, 1.0f, z2, false);
                    C8D2 c8d2 = c8cv.A0T;
                    if (c8d2 != null && (interfaceC22263Aij = c8cv.A07) != null && (c208129uN2 = c8cv.A09) != null) {
                        C174378Ce c174378Ce = c8cv.A0A;
                        c8d2.A0I = C0RG.A00;
                        c8d2.A00 = c208129uN2.A05;
                        Context context = c8d2.A0Q;
                        Handler handler = c8d2.A0R;
                        C200899g2 c200899g2 = new C200899g2();
                        c200899g2.A00 = AbstractC93734aB.A1C(c8d2);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A6J a6jA00 = AbstractC201839hy.A00(context, handler, c200899g2, c8d2.A0Z, c8d2.A0d, c8d2.A0e, c8d2.A0K, c8d2.A00, c8d2.A0M, c8d2.A0N, c8d2.A0L);
                        c8d2.A06 = a6jA00;
                        a6jA00.A0A(interfaceC22263Aij, c208129uN2, c174378Ce);
                        A6J a6j = c8d2.A06;
                        c8d2.A0L(a6j, a6j.A0N);
                        c8d2.A08 = c8d2.A06;
                        C8D2 c8d22 = c8cv.A0T;
                        if (c8d22 != null && (c53568QOk = c8cv.A06) != null) {
                            A9L a9l = new A9L(fbUserSession, c8cv) { // from class: X.9Bz
                                public final FbUserSession A00;
                                public final /* synthetic */ C8CV A01;

                                {
                                    this.A01 = c8cv;
                                    this.A00 = fbUserSession;
                                }

                                @Override // p000X.InterfaceC22158Agm
                                public void onError(Throwable th) {
                                    C8CV c8cv2 = this.A01;
                                    FbUserSession fbUserSession2 = this.A00;
                                    c8cv2.A04(fbUserSession2, th);
                                    c8cv2.A03(fbUserSession2, new C9C0(fbUserSession2, c8cv2, false, false));
                                }

                                @Override // p000X.InterfaceC22158Agm
                                public void onSuccess() {
                                    this.A01.A0D.Btj();
                                }
                            };
                            boolean zA1T = AnonymousClass001.A1T(c53568QOk.A04);
                            if (C8D2.A09(c8d22)) {
                                A6J a6j2 = c8d22.A06;
                                A9O a9o = new A9O(a9l, c8d22, zA1T);
                                synchronized (a6j2) {
                                    a6j2.A0f = true;
                                    a6j2.A0A = a9o;
                                    a6j2.A06 = c53568QOk;
                                    if (a6j2.A0d == null && a6j2.A0c == null) {
                                        a6j2.A0U = Boolean.valueOf(z);
                                    } else {
                                        A6J.A06(a6j2, z);
                                    }
                                }
                            }
                        }
                    }
                    int i4 = c8cv.A01;
                    int i5 = c8cv.A00;
                    boolean zA1W = C18O.A1W(c8cv.A08, EnumC174368Cd.FRONT);
                    C8Cs c8Cs2 = c8cv.A0L;
                    C24750yX.A0F(c8Cs2);
                    C8D2 c8d23 = c8Cs2.A0K;
                    if (c8d23 != null) {
                        C8CV c8cv2 = c8Cs2.A0G;
                        int i6 = c8cv2.A02;
                        int i7 = (i6 == 1 || i6 == 3) ? c8cv2.A01 : c8cv2.A00;
                        int i8 = (i6 == 1 || i6 == 3) ? c8cv2.A00 : c8cv2.A01;
                        C9CD c9cd = c8Cs2.A0C;
                        if (c9cd == null) {
                            C0NH c0nhA0I = C18N.A0I(c8Cs2.A0H);
                            InterfaceC22235AiE interfaceC22235AiEA04 = C8BY.A04(c8Cs2.A0B);
                            boolean z3 = !((InterfaceC22260Aig) c8Cs2.A08.get()).BWf();
                            C0Js c0Js = (C0Js) c8Cs2.A07.get();
                            int iA00 = c8Cs2.A02.A00();
                            boolean zBXU = c8d23.A0Y.A01.BXU(80);
                            Integer num2 = C0RG.A01;
                            AbstractC93764aE.A0i();
                            C9CD c9cd2 = new C9CD(c0nhA0I, c0Js, interfaceC22235AiEA04, num2, i7, i8, iA00, i4, i5, z3, zBXU, C18N.A1X(C1CO.A08(), 36312522558608648L));
                            c8Cs2.A0C = c9cd2;
                            if (c8Cs2.A00 >= 2) {
                                c8d23.A0M(c9cd2);
                            }
                        } else if (c9cd.A07 != i7 || c9cd.A06 != i8 || c9cd.A03 != i4 || c9cd.A02 != i5 || c9cd.A05 != c8Cs2.A02.A00()) {
                            C9CD c9cd3 = c8Cs2.A0C;
                            c9cd3.A0D = Integer.valueOf(i7);
                            c9cd3.A0C = Integer.valueOf(i8);
                            c9cd3.A03 = i4;
                            c9cd3.A02 = i5;
                            c9cd3.A05 = c8Cs2.A02.A00();
                        }
                        c8Cs2.A0C.A0G = zA1W;
                    }
                    ((InterfaceC22260Aig) c8Cs2.A08.get()).Bsu();
                }
            }
        }
    }
}
