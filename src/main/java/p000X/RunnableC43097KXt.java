package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.KXt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43097KXt implements Runnable {
    public static final String __redex_internal_original_name = "MontageMediaDownloader$downloadCompositionToDevice$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C40828JUf A01;
    public final /* synthetic */ MontageBackgroundColor A02;
    public final /* synthetic */ boolean A03;

    public RunnableC43097KXt(FbUserSession fbUserSession, C40828JUf c40828JUf, MontageBackgroundColor montageBackgroundColor, boolean z) {
        this.A01 = c40828JUf;
        this.A00 = fbUserSession;
        this.A02 = montageBackgroundColor;
        this.A03 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026e A[Catch: all -> 0x02e1, PHI: r13 r17
      0x026e: PHI (r13v4 int) = (r13v2 int), (r13v1 int) binds: [B:117:0x0264, B:113:0x025b] A[DONT_GENERATE, DONT_INLINE]
      0x026e: PHI (r17v4 int) = (r17v2 int), (r17v1 int) binds: [B:117:0x0264, B:113:0x025b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x02e1, blocks: (B:3:0x0024, B:9:0x0036, B:11:0x0040, B:13:0x004c, B:15:0x0055, B:17:0x0061, B:22:0x0079, B:23:0x007f, B:25:0x0087, B:27:0x008f, B:29:0x0097, B:32:0x009f, B:21:0x0068, B:137:0x02dc, B:138:0x02e0, B:34:0x00a3, B:35:0x00af, B:37:0x00b7, B:39:0x00bf, B:41:0x00c7, B:45:0x00d1, B:47:0x00e2, B:51:0x00f4, B:53:0x0100, B:55:0x0106, B:57:0x0112, B:58:0x0117, B:60:0x0131, B:61:0x0133, B:63:0x017e, B:65:0x0186, B:67:0x018e, B:69:0x0197, B:71:0x01a5, B:74:0x01c1, B:76:0x01c7, B:77:0x01d2, B:78:0x01d6, B:80:0x01e0, B:81:0x01e8, B:83:0x01f2, B:85:0x01fc, B:94:0x022e, B:96:0x0237, B:104:0x0245, B:119:0x026e, B:120:0x0275, B:132:0x02ce, B:135:0x02d3, B:118:0x0266, B:106:0x024f, B:136:0x02d7, B:122:0x028d, B:124:0x0293, B:126:0x02a0, B:127:0x02a4, B:130:0x02b4, B:131:0x02ba), top: B:141:0x0024, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        C2D2 c2d2A0O;
        int i;
        int i2;
        int i3;
        double d;
        double d2;
        double d3;
        double d4;
        boolean z;
        boolean z2;
        C2D2 c2d2A0Q;
        Uri uriB5V;
        C2D2 c2d2A0O2;
        boolean z3;
        C62082rd c62082rdA00;
        C40828JUf c40828JUf = this.A01;
        KDA kda = c40828JUf.A0C;
        C40882JWl c40882JWl = new C40882JWl(this.A00, c40828JUf, this.A02, this.A03);
        KD9 kd9 = kda.A0Q;
        JVW jvw = kd9.A0K;
        FbUserSession fbUserSession = kd9.A08;
        C42349K4c c42349K4c = jvw.A00;
        CallerContext callerContext = C42349K4c.A1j;
        KDA kda2 = c42349K4c.A1L;
        C24750yX.A0G(fbUserSession, 0);
        JXK jxk = kda2.A0R;
        try {
            Integer numB15 = jxk.A08.B15();
            int iIntValue = numB15.intValue();
            if (iIntValue == 2) {
                InterfaceC44621Kzf interfaceC44621Kzf = jxk.A08;
                if (!interfaceC44621Kzf.BYn()) {
                    throw C18N.A0k();
                }
                C42041JuR c42041JuR = jxk.A02;
                if (c42041JuR.A10()) {
                    int iBNn = interfaceC44621Kzf.BNn();
                    int iBNH = interfaceC44621Kzf.BNH();
                    int iBNe = interfaceC44621Kzf.BNe();
                    int iAyf = interfaceC44621Kzf.Ayf();
                    C5VV c5vvAyL = interfaceC44621Kzf.AyL();
                    CanvasEditorView canvasEditorViewBNr = interfaceC44621Kzf.BNr();
                    int i4 = iBNH;
                    int width = canvasEditorViewBNr.getWidth();
                    int height = canvasEditorViewBNr.getHeight();
                    int i5 = iBNe;
                    if (iAyf == 1) {
                        i5 = 0;
                        if (iBNe != 0) {
                            i5 = 3;
                            if (iBNe != 1) {
                                if (iBNe == 2) {
                                    i5 = 2;
                                } else {
                                    if (iBNe != 3) {
                                        throw AnonymousClass001.A0L("Invalid rotation.");
                                    }
                                    i5 = 1;
                                }
                            }
                        }
                    }
                    C5VV c5vv = C5VV.A03;
                    if (c5vvAyL == c5vv) {
                        i3 = 1;
                        if (i5 != 0) {
                            if (i5 == 1) {
                                i3 = 0;
                            } else if (i5 != 2) {
                                if (i5 != 3) {
                                    throw AnonymousClass001.A0L("Invalid rotation.");
                                }
                                i3 = 0;
                            }
                        }
                    } else if (c5vvAyL == C5VV.A04 && i5 == 0) {
                        i3 = 1;
                        if (iBNH <= iBNn) {
                        }
                    } else {
                        i3 = i5;
                    }
                    if (iAyf == 1 || iAyf == 2) {
                        if (iBNe != 0 && iBNe != 2) {
                            i4 = iBNn;
                            iBNn = iBNH;
                        }
                        if (c5vvAyL == c5vv) {
                            d = i4;
                            d2 = width / d;
                            d3 = height;
                            d4 = iBNn;
                        } else {
                            d = iBNn;
                            d2 = width / d;
                            d3 = height;
                            d4 = i4;
                        }
                        double dMin = Math.min(d2, d3 / d4);
                        int i6 = (int) (d4 * dMin);
                        int i7 = new int[]{(int) (dMin * d), i6}[0];
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c2d2A0O = c42041JuR.A0O(i7, i6, i3);
                    }
                } else {
                    c2d2A0O = null;
                }
                try {
                    if (c42041JuR.A14()) {
                        Preconditions.checkNotNull(c42041JuR.A0R);
                        C40756JRb c40756JRb = c42041JuR.A0R.A08.A02;
                        if (c40756JRb != null) {
                            i = c40756JRb.A01;
                            i2 = c40756JRb.A00;
                        } else {
                            i = -1;
                            i2 = -2;
                        }
                    }
                    c40882JWl.A00(interfaceC44621Kzf.BNj(), c2d2A0O, c42041JuR.A0U().isEmpty() ^ true ? jxk.A05.AL1() : null, interfaceC44621Kzf.AyL(), interfaceC44621Kzf.Ayf(), i, i2);
                    C2D2.A04(c2d2A0O);
                    return;
                } catch (Throwable th) {
                    C2D2.A04(c2d2A0O);
                    throw th;
                }
            }
            if (iIntValue != 1) {
                if (iIntValue != 3) {
                    throw C18O.A0W("Unknown content type: ", JEH.A00(numB15));
                }
                if (jxk.A08.B15() != C0RG.A0N) {
                    throw C18N.A0k();
                }
                C40903JXg c40903JXg = jxk.A03;
                boolean zA1W = C18O.A1W(c40903JXg.A00(), C6HZ.A03);
                C41977Jt8 c41977Jt8 = c40903JXg.A00.A1G;
                C37443Hqk c37443Hqk = c41977Jt8.A06;
                View view = null;
                if (c37443Hqk != null && (c62082rdA00 = C37443Hqk.A00(c37443Hqk, c41977Jt8.A09.A0I())) != null) {
                    view = c62082rdA00.mView;
                }
                if (!zA1W || view == null) {
                    C42041JuR c42041JuR2 = jxk.A02;
                    CanvasEditorView canvasEditorView = c42041JuR2.A0a;
                    c2d2A0O2 = c42041JuR2.A0O(canvasEditorView.getWidth(), canvasEditorView.getHeight(), 0);
                } else {
                    c2d2A0O2 = jxk.A02.A0Q(view);
                }
                C42041JuR c42041JuR3 = jxk.A02;
                if (c42041JuR3.A10() || !jxk.A06.BYg() || jxk.A07.Ba8()) {
                    z3 = true;
                } else {
                    z3 = false;
                    if (c42041JuR3.A12()) {
                    }
                }
                JXK.A00(c2d2A0O2, c40882JWl, jxk, z3);
                return;
            }
            C42041JuR c42041JuR4 = jxk.A02;
            if (c42041JuR4.A10() || !jxk.A06.BYg() || jxk.A07.Ba8()) {
                z = true;
            } else {
                z = false;
                if (c42041JuR4.A12()) {
                }
            }
            if (!z) {
                C273418w.A0G(jxk.A01);
                z2 = (C6HW.A03(jxk.A03.A01()) && C18N.A1X(C1CO.A03(), 72341671764827609L)) ? false : true;
            }
            InterfaceC44621Kzf interfaceC44621Kzf2 = jxk.A08;
            InterfaceC44619Kzd interfaceC44619KzdA0V = interfaceC44621Kzf2.BNr().A0V();
            if (z2 && (uriB5V = interfaceC44621Kzf2.B5V()) != null) {
                int iAyf2 = interfaceC44621Kzf2.Ayf();
                C5VV c5vvAyL2 = interfaceC44621Kzf2.AyL();
                if (c40882JWl.A02 != null) {
                    C40828JUf.A00(c40882JWl.A01);
                }
                C40828JUf c40828JUf2 = c40882JWl.A01;
                FbUserSession fbUserSession2 = c40882JWl.A00;
                MediaResourceSendSource mediaResourceSendSource = new MediaResourceSendSource(AbstractC157977az.A01(c40828JUf2.A0D, iAyf2, true), AbstractC157977az.A02(iAyf2, false), null);
                MediaResourceCameraPosition mediaResourceCameraPositionA00 = AbstractC157977az.A00(iAyf2);
                if (c5vvAyL2 == null) {
                    c5vvAyL2 = C5VV.A04;
                }
                C2AH c2ahA02 = C2AA.A02(new C42727KIz(fbUserSession2, (JTO) C273418w.A0D(c40828JUf2.A06), new C40825JUc(null, c5vvAyL2, C5VT.A0S, EnumC113715Vc.A03, mediaResourceCameraPositionA00, mediaResourceSendSource, null, null, null, null, 0, 0)), new C1FJ(uriB5V), ECH.A18(c40828JUf2.A04));
                C137366cA c137366cA = (C137366cA) C273418w.A0D(c40828JUf2.A05);
                CallerContext callerContext2 = c40828JUf2.A02;
                Context context = c40828JUf2.A00;
                InterfaceC165107nL interfaceC165107nL = c40828JUf2.A0E;
                RequestPermissionsConfig requestPermissionsConfig = C137366cA.A05;
                c137366cA.A03(context, fbUserSession2, callerContext2, interfaceC165107nL, c2ahA02, null, false);
                return;
            }
            if (jxk.A07.Ba8()) {
                C53779Qay c53779QayB6h = jxk.A09.B6h();
                if (c53779QayB6h != null) {
                    C53779Qay.A01(new C42546KBs(c40882JWl, jxk), c53779QayB6h);
                    return;
                }
                return;
            }
            C42041JuR c42041JuR5 = jxk.A02;
            if (!c42041JuR5.A0U().isEmpty()) {
                InterfaceC44444Kwm interfaceC44444Kwm = jxk.A05;
                c40882JWl.A00(interfaceC44444Kwm.AMA(), null, interfaceC44444Kwm.AL1(), interfaceC44621Kzf2.AyL(), interfaceC44621Kzf2.Ayf(), -1, -2);
            } else {
                if (interfaceC44619KzdA0V == null) {
                    throw AnonymousClass001.A0P("Unhandled case for MontageMediaType.PHOTO");
                }
                MontageBackgroundColor montageBackgroundColorAaq = interfaceC44621Kzf2.Aaq();
                if (montageBackgroundColorAaq != null) {
                    c42041JuR5.A0r(montageBackgroundColorAaq);
                    c2d2A0Q = c42041JuR5.A0P(interfaceC44619KzdA0V.BNo());
                } else {
                    c2d2A0Q = c42041JuR5.A0Q(interfaceC44619KzdA0V.BNo());
                }
                JXK.A00(c2d2A0Q, c40882JWl, jxk, z);
            }
        } catch (Throwable unused) {
            C40828JUf c40828JUf3 = c40882JWl.A01;
            C273418w.A0E(c40828JUf3.A0A).execute(new KS2(c40828JUf3));
        }
    }
}
