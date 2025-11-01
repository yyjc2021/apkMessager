package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IZN extends AbstractC41979JtA {
    public Context A00;
    public FbUserSession A01;
    public I04 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public ViewTreeObserverOnGlobalLayoutListenerC42263K0u A07;
    public JQ9 A08;
    public JQA A09;
    public J8Q A0A;
    public CaptureButton A0B;
    public String A0C;
    public boolean A0D;

    /* JADX WARN: Removed duplicated region for block: B:34:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(ViewGroup viewGroup, FbUserSession fbUserSession, IZN izn) {
        int i;
        if (izn.A0B == null) {
            J8Q j8q = izn.A0A;
            if (j8q.A01.A1N()) {
                boolean zA06 = AbstractC36435HSq.A0v(izn.A05).A06();
                i = C01932._name_removed__res_0x7f1e048a;
                if (!zA06) {
                    i = R.layout._name_removed__res_0x7f0e000a;
                }
            }
            CaptureButton captureButton = (CaptureButton) ECH.A06(viewGroup).inflate(i, viewGroup, false);
            izn.A0B = captureButton;
            captureButton.A06 = izn.A08;
            captureButton.A07 = izn.A09;
            captureButton.A0D = j8q.A01.A0B.A0a;
            C0M4 c0m4 = izn.A03;
            c0m4.get();
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36322224889875190L)) {
                c0m4.get();
                EnumC131556Ha enumC131556Ha = j8q.A02.A06.A05;
                ThreadKey threadKey = j8q.A01.A0B.A05;
                if (enumC131556Ha != null && threadKey != null && enumC131556Ha == EnumC131556Ha.A05 && !threadKey.A19() && !threadKey.A1H() && threadKey.A1R()) {
                    CaptureButton captureButton2 = izn.A0B;
                    captureButton2.A02 = -6278145;
                    captureButton2.A0M.setColor(-6278145);
                }
            }
            ViewTreeObserverOnGlobalLayoutListenerC42263K0u viewTreeObserverOnGlobalLayoutListenerC42263K0u = new ViewTreeObserverOnGlobalLayoutListenerC42263K0u();
            viewTreeObserverOnGlobalLayoutListenerC42263K0u.A00 = AbstractC93734aB.A1C(izn);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            izn.A07 = viewTreeObserverOnGlobalLayoutListenerC42263K0u;
            viewTreeObserverOnGlobalLayoutListenerC42263K0u.A00();
        }
    }

    public static void A01(FbUserSession fbUserSession, IZN izn) {
        I04 i04 = izn.A02;
        if (i04 != null && i04.A0Y) {
            i04.A07();
            izn.A02 = null;
        }
        if (izn.A0D) {
            C41883Jr4 c41883Jr4 = (C41883Jr4) izn.A04.get();
            J8Q j8q = izn.A0A;
            C6HV c6hv = j8q.A01.A0A;
            String str = izn.A0C;
            boolean zA01 = j8q.A01();
            AbstractC93754aD.A1N(fbUserSession, c6hv, 1);
            if (!C41883Jr4.A01(c41883Jr4) || str == null || C18P.A1Z(c41883Jr4.A03)) {
                return;
            }
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41883Jr4.A02), "msg_camera_did_close_record_tooltip");
            if (c62112rgA0A.isSampled() && c62112rgA0A.isSampled()) {
                AbstractC41817JoA.A02(c62112rgA0A, c6hv, true);
                AbstractC36439HSu.A1L(c62112rgA0A, str, zA01);
                c62112rgA0A.Beo();
            }
        }
    }

    @Override // p000X.AbstractC41979JtA
    public void A09() {
        super.A09();
        A01(this.A01, this);
        if (KD2.A00(super.A05).A00 == EnumC39799Iv6.A02) {
            this.A0D = false;
        }
    }

    @Override // p000X.AbstractC41979JtA
    public void A0C() {
        EnumC131556Ha enumC131556Ha;
        CaptureButton captureButton;
        super.A0C();
        FbUserSession fbUserSession = this.A01;
        C0M4 c0m4 = this.A03;
        c0m4.get();
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36322224889875190L)) {
            c0m4.get();
            J8Q j8q = this.A0A;
            EnumC131556Ha enumC131556Ha2 = j8q.A02.A06.A05;
            ThreadKey threadKey = j8q.A01.A0B.A05;
            if (enumC131556Ha2 == null || threadKey == null || enumC131556Ha2 != (enumC131556Ha = EnumC131556Ha.A05) || threadKey.A19() || threadKey.A1H() || !threadKey.A1R() || (captureButton = this.A0B) == null || captureButton.getVisibility() != 0 || A08() != EnumC39741IuA.A02) {
                return;
            }
            FbSharedPreferences fbSharedPreferencesA00 = C868642i.A00((C868642i) C273418w.A0D(((J5C) this.A06.get()).A03));
            C28051Cd c28051Cd = C57782iL.A0T;
            if (fbSharedPreferencesA00.Atr(c28051Cd, 0) >= 3 || this.A0D) {
                return;
            }
            I04 i04A01 = this.A02;
            if ((i04A01 == null || !i04A01.A0Y) && j8q.A02.A06.A05 == enumC131556Ha) {
                if (i04A01 == null) {
                    J5C j5c = (J5C) this.A06.get();
                    Context context = this.A00;
                    C24750yX.A0G(context, 1);
                    String strA0t = C18N.A0t(context, 2132027104);
                    C0DK c0dkA0H = AbstractC165637oT.A0H(context);
                    c0dkA0H.A03(strA0t);
                    SpannableString spannableStringA00 = c0dkA0H.A00();
                    i04A01 = ((JWD) C273418w.A0D(j5c.A02)).A01(context);
                    i04A01.A0H(false);
                    i04A01.A03 = 5000;
                    i04A01.A0G(C0RG.A00);
                    i04A01.A0F(spannableStringA00);
                    this.A02 = i04A01;
                }
                CaptureButton captureButton2 = this.A0B;
                if (captureButton2 != null) {
                    i04A01.A0C(captureButton2);
                }
                C41883Jr4 c41883Jr4 = (C41883Jr4) this.A04.get();
                J8Q j8q2 = this.A0A;
                C6HV c6hv = j8q2.A01.A0A;
                String str = this.A0C;
                boolean zA01 = j8q2.A01();
                C24750yX.A0G(c6hv, 1);
                if (C41883Jr4.A01(c41883Jr4) && str != null && !C18P.A1Z(c41883Jr4.A03)) {
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41883Jr4.A02), "msg_camera_did_view_record_tooltip");
                    if (c62112rgA0A.isSampled() && c62112rgA0A.isSampled()) {
                        AbstractC41817JoA.A02(c62112rgA0A, c6hv, true);
                        AbstractC36439HSu.A1L(c62112rgA0A, str, zA01);
                        c62112rgA0A.Beo();
                    }
                }
                C868642i c868642i = (C868642i) C273418w.A0D(((J5C) this.A06.get()).A03);
                C18O.A1H(C868642i.A00(c868642i).edit(), c28051Cd, C868642i.A00(c868642i).Atr(c28051Cd, 0));
                this.A0D = true;
            }
        }
    }
}
