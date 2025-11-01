package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gaj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractViewOnClickListenerC34511Gaj implements View.OnClickListener, View.OnTouchListener {
    public final int[] A02 = new int[2];
    public boolean A01 = false;
    public View.OnTouchListener A00 = null;

    /* JADX WARN: Removed duplicated region for block: B:40:0x0130  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String strA0v;
        int[] iArr;
        C34840GgH c34840GgH;
        HMQ hmq;
        C41681s6 c41681s6;
        C2Pl c2Pl;
        double dA03;
        boolean z;
        FbUserSession fbUserSession;
        InterfaceC44228KtA interfaceC44228KtA;
        boolean zA0V;
        FbUserSession fbUserSession2;
        double d;
        String str;
        HT4 ht4A0G;
        int iA05 = C0DX.A05(-423800257);
        int[] iArr2 = this.A01 ? this.A02 : new int[]{view.getWidth() / 2, view.getHeight() / 2};
        if (!(this instanceof F1E)) {
            if (this instanceof F1G) {
                F1G f1g = (F1G) this;
                boolean zA0Q = C24750yX.A0Q(0, view, iArr2);
                f1g.A09.A00(zA0Q);
                FZM fzm = f1g.A06;
                InterfaceC36408HRi interfaceC36408HRi = f1g.A08;
                String strAaJ = interfaceC36408HRi.AaJ();
                if (strAaJ == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                EIM eimAyG = interfaceC36408HRi.AyG();
                if (eimAyG == null || (str = eimAyG.A05) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str2 = f1g.A0A;
                String str3 = ((EIG) interfaceC36408HRi).A01.A0G;
                if (str3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FXF fxf = fzm.A02;
                if (fxf == null) {
                    GmS gmS = new GmS(fzm);
                    String strA00 = C18M.A00(2074);
                    fxf = new FXF();
                    fxf.A01 = strA00;
                    fxf.A02 = "snacks_actions";
                    fxf.A00 = gmS;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    fzm.A02 = fxf;
                }
                G91 g91 = new G91();
                g91.A00("thread_id", str3);
                g91.A00("media_id", str);
                g91.A00("viewer_session_id", str2);
                g91.A00("story_owner", strAaJ);
                c34840GgH = null;
                GIB.A00(g91, fzm.A00, fxf, (GIB) C273418w.A0D(fzm.A01));
                C41681s6 c41681s62 = f1g.A05;
                EJK ejk = f1g.A04;
                strA0v = ejk.A0t(-1469381355);
                boolean z2 = f1g.A0B;
                C31671EqY c31671EqY = f1g.A03;
                if (c31671EqY != null) {
                    ImmutableList immutableListA0x = c31671EqY.A0x();
                    String strA0l = (immutableListA0x.isEmpty() || (ht4A0G = AbstractC165607oQ.A0G(immutableListA0x, 0)) == null) ? null : ht4A0G.A0l();
                    if (z2 || strA0v == null) {
                        if (strA0l == null) {
                            strA0l = c41681s62.A0P(2132031725);
                        }
                        strA0v = strA0l;
                    }
                    FbUserSession fbUserSession3 = f1g.A00;
                    C58462jc c58462jcAcP = ejk.AcP();
                    if (c58462jcAcP == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    dA03 = ECF.A03(c58462jcAcP);
                    HMQ hmq2 = f1g.A02;
                    InterfaceC44228KtA interfaceC44228KtA2 = f1g.A01;
                    hmq = hmq2;
                    c41681s6 = c41681s62;
                    c2Pl = f1g.A07;
                    iArr = iArr2;
                    z = zA0Q;
                    fbUserSession = fbUserSession3;
                    interfaceC44228KtA = interfaceC44228KtA2;
                }
                C0DX.A0B(-1187228184, iA05);
            }
            if (!(this instanceof F1F)) {
                F1H f1h = (F1H) this;
                boolean zA0Q2 = C24750yX.A0Q(0, view, iArr2);
                float f = iArr2[0];
                float f2 = iArr2[zA0Q2 ? 1 : 0];
                EKN ekn = f1h.A07;
                ekn.A00(zA0Q2);
                String string = f1h.A0B;
                if (string.length() == 0) {
                    string = view.getContext().getString(2132024701);
                }
                C24750yX.A0F(string);
                boolean zA1O = AnonymousClass001.A1O(f1h.A0A.length());
                boolean z3 = !zA1O;
                if (zA1O || !"TEXT_WITH_IMAGE".equals(f1h.A0C) || f / view.getWidth() <= 0.8d || f2 / view.getHeight() >= 0.2d) {
                    if ("NF_RESHARE_TEXT_WITH_IMAGE".equals(f1h.A0C)) {
                        view.post(new HFY(view, f1h.A01, f1h.A02, new C34840GgH(ekn, 5), f1h.A03, new C34841GgI(f1h.A06, f1h.A09, f1h.A08), C18N.A0t(view.getContext(), 2132024713), new int[]{(int) f, (int) f2}, f1h.A00, z3));
                    } else {
                        strA0v = AbstractC22353AkE.A0v(view.getContext(), "https://m.facebook.com/coronavirus_info/".equals(f1h.A0D) ? 2132023467 : 2132024706);
                        FbUserSession fbUserSession4 = f1h.A01;
                        double d2 = f1h.A00;
                        iArr = new int[]{(int) f, (int) f2};
                        HMQ hmq3 = f1h.A03;
                        C41681s6 c41681s63 = f1h.A04;
                        C34840GgH c34840GgH2 = new C34840GgH(ekn, 5);
                        InterfaceC44228KtA interfaceC44228KtA3 = f1h.A02;
                        c34840GgH = c34840GgH2;
                        hmq = hmq3;
                        c41681s6 = c41681s63;
                        c2Pl = f1h.A05;
                        dA03 = d2;
                        z = zA0Q2 ? 1 : 0;
                        fbUserSession = fbUserSession4;
                        interfaceC44228KtA = interfaceC44228KtA3;
                    }
                }
                C0DX.A0B(-1187228184, iA05);
            }
            F1F f1f = (F1F) this;
            zA0V = false;
            boolean zA0Q3 = C24750yX.A0Q(0, view, iArr2);
            EKN ekn2 = f1f.A07;
            ekn2.A00(zA0Q3);
            fbUserSession2 = f1f.A01;
            String str4 = f1f.A08;
            String str5 = ((EIG) f1f.A06).A01.A0G;
            if (str5 == null) {
                throw AnonymousClass001.A0O();
            }
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "reshared_post_tap");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("reshare_post_id", str4);
                AbstractC165617oR.A13(c62112rgA0A, str5);
            }
            d = f1f.A00;
            String str6 = f1f.A09;
            HMQ hmq4 = f1f.A02;
            C41681s6 c41681s64 = f1f.A03;
            interfaceC44228KtA = null;
            c34840GgH = new C34840GgH(ekn2, 5);
            hmq = hmq4;
            c41681s6 = c41681s64;
            c2Pl = f1f.A05;
            strA0v = str6;
            C32059EyJ.A06(view, fbUserSession, interfaceC44228KtA, c34840GgH, hmq, c41681s6, c2Pl, strA0v, iArr, dA03, z);
            C0DX.A0B(-1187228184, iA05);
        }
        F1E f1e = (F1E) this;
        zA0V = C24750yX.A0V(view, iArr2);
        G9Y g9y = f1e.A04;
        fbUserSession2 = f1e.A01;
        interfaceC44228KtA = null;
        g9y.A00(fbUserSession2, "reshared_fb_shorts_sticker", f1e.A07);
        EKN ekn3 = f1e.A06;
        ekn3.A00(zA0V);
        d = f1e.A00;
        HMQ hmq5 = f1e.A02;
        C41681s6 c41681s65 = f1e.A03;
        C34840GgH c34840GgH3 = new C34840GgH(ekn3, 5);
        C2Pl c2Pl2 = f1e.A05;
        strA0v = C18N.A0t(view.getContext(), 2132031722);
        c34840GgH = c34840GgH3;
        hmq = hmq5;
        c41681s6 = c41681s65;
        c2Pl = c2Pl2;
        iArr = iArr2;
        dA03 = d;
        z = zA0V;
        fbUserSession = fbUserSession2;
        C32059EyJ.A06(view, fbUserSession, interfaceC44228KtA, c34840GgH, hmq, c41681s6, c2Pl, strA0v, iArr, dA03, z);
        C0DX.A0B(-1187228184, iA05);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            int[] iArr = this.A02;
            iArr[0] = (int) motionEvent.getX();
            iArr[1] = (int) motionEvent.getY();
            this.A01 = true;
        }
        View.OnTouchListener onTouchListener = this.A00;
        Preconditions.checkNotNull(onTouchListener);
        return onTouchListener.onTouch(view, motionEvent);
    }
}
