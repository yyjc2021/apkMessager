package p000X;

import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.util.List;

/* renamed from: X.JUd */
/* loaded from: classes8.dex */
public final class C40826JUd {
    public Context A00;
    public FbUserSession A01;
    public C4FJ A02;
    public DialogC37024HhJ A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public InterfaceC76673fl A08;
    public J63 A09;
    public DialogInterfaceOnDismissListenerC42100JvT A0A;
    public List A0B;
    public InterfaceC12750aj A0C;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C40826JUd c40826JUd, Integer num) {
        Context context;
        FbUserSession fbUserSession;
        Dialog dialog;
        InterfaceC44460Kx2 interfaceC44460Kx2;
        DialogC39082Ift dialogC39082IftA00;
        J63 j63 = c40826JUd.A09;
        if (j63 == null || (context = c40826JUd.A00) == null || (fbUserSession = c40826JUd.A01) == null) {
            return;
        }
        DialogInterfaceOnDismissListenerC42100JvT dialogInterfaceOnDismissListenerC42100JvT = c40826JUd.A0A;
        dialogInterfaceOnDismissListenerC42100JvT.A03 = j63;
        Dialog dialog2 = dialogInterfaceOnDismissListenerC42100JvT.A00;
        Dialog dialog3 = dialog2;
        if (dialog2 != null) {
            dialog2.setOnDismissListener(null);
            dialogInterfaceOnDismissListenerC42100JvT.A00.dismiss();
            dialogInterfaceOnDismissListenerC42100JvT.A00 = null;
            dialog3 = null;
        }
        if (num == C0RG.A00) {
            DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(context);
            dialogC37896Hzm.A04(context.getString(2132023201));
            dialogC37896Hzm.A05(true);
            dialogC39082IftA00 = dialogC37896Hzm;
        } else {
            if (num == C0RG.A01) {
                String str = j63.A02;
                if (str != null) {
                    boolean z = str.equalsIgnoreCase("HIDE_AD_BUTTON");
                    boolean zA1X = C18N.A1X(C1CO.A03(), 72343965277366552L);
                    if (z && zA1X) {
                        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                        C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6A0L);
                        c38393IJqA05.A2P(dialogInterfaceOnDismissListenerC42100JvT.A03.A00);
                        C38677IUs c38677IUs = c38393IJqA05.A01;
                        c38677IUs.A00 = fbUserSession;
                        c38677IUs.A01 = new KEK(dialogInterfaceOnDismissListenerC42100JvT);
                        C38677IUs c38677IUsA2N = c38393IJqA05.A2N();
                        JYR jyr = new JYR(C41966Jsb.A02(c41681s6A0L), c41681s6A0L);
                        jyr.A00(C0DE.A04(context));
                        jyr.A0E = c38677IUsA2N;
                        dialogC39082IftA00 = jyr.A01(CallerContext.A0B("FRXNTDialogWrapper")).A00();
                    } else {
                        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(context, 0);
                        LithoView lithoView = dialogInterfaceOnDismissListenerC42100JvT.A01;
                        if (lithoView == null) {
                            C41681s6 c41681s6A0L2 = AbstractC22352AkD.A0L(context);
                            C38393IJq c38393IJqA052 = C38677IUs.A05(c41681s6A0L2);
                            c38393IJqA052.A2P(dialogInterfaceOnDismissListenerC42100JvT.A03.A00);
                            C38677IUs c38677IUs2 = c38393IJqA052.A01;
                            c38677IUs2.A00 = fbUserSession;
                            c38677IUs2.A01 = new KEK(dialogInterfaceOnDismissListenerC42100JvT);
                            LithoView lithoViewA04 = LithoView.A04(AbstractC22352AkD.A0L(context), ComponentTree.A01(c38393IJqA052.A2N(), c41681s6A0L2).A00());
                            dialogInterfaceOnDismissListenerC42100JvT.A01 = lithoViewA04;
                            AbstractC165617oR.A11(lithoViewA04, AbstractC36435HSq.A0H(context));
                            AbstractC36437HSs.A1J(dialogInterfaceOnDismissListenerC42100JvT.A01, -1, -2);
                        } else if (lithoView.getParent() != null) {
                            AbstractC36435HSq.A0j(dialogInterfaceOnDismissListenerC42100JvT.A01).removeView(dialogInterfaceOnDismissListenerC42100JvT.A01);
                        }
                        dialogC39082Ift.setContentView(dialogInterfaceOnDismissListenerC42100JvT.A01);
                        dialogC39082Ift.A09(K61.A00);
                        Window window = dialogC39082Ift.getWindow();
                        dialogC39082IftA00 = dialogC39082Ift;
                        if (window != null) {
                            window.setSoftInputMode(16);
                            window.setStatusBarColor(AbstractC22353AkE.A03(context, EnumC41571rt.A0X));
                            dialogC39082IftA00 = dialogC39082Ift;
                        }
                    }
                }
                if (dialog != null) {
                    C5ET.A00(dialog);
                    dialogInterfaceOnDismissListenerC42100JvT.A00.show();
                    dialogInterfaceOnDismissListenerC42100JvT.A00.setOnDismissListener(dialogInterfaceOnDismissListenerC42100JvT);
                }
                if (num == C0RG.A0C) {
                    if (C18N.A1X(C1CO.A08(), 36310654250321014L)) {
                        JX0 jx0 = (JX0) c40826JUd.A05.get();
                        FbUserSession fbUserSession2 = c40826JUd.A01;
                        J63 j632 = c40826JUd.A09;
                        String str2 = j632.A04;
                        String str3 = j632.A02;
                        String str4 = j632.A03;
                        C64352vo c64352voA00 = C64352vo.A00(114);
                        C84883x4 c84883x4 = jx0.A05;
                        C58472je c58472jeA00 = c84883x4.A00();
                        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                        if (str2 == null) {
                            str2 = "frx_flow_dismiss";
                        }
                        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str2, "reason");
                        c64352voA00.A0A(str2, "reason");
                        AbstractC36436HSr.A1J(c06tA0Q, c58472jeA00, "nt_context");
                        if (str3 != null) {
                            C06T.A00(c06tA0Q, str3, "entry_point");
                            c64352voA00.A08("entry_point", str3);
                        }
                        if (str4 != null) {
                            String strA00 = AbstractC165597oP.A00(28);
                            C06T.A00(c06tA0Q, str4, strA00);
                            c64352voA00.A08(strA00, str4);
                        }
                        c64352voA00.A02(c84883x4.A00(), "nt_context");
                        GraphQlQueryParamSet.A00(c06tA0Q, c64352voA00.A00, "survey_dismiss_call_input");
                        C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
                        c84793wtA0e.A0F(false);
                        C5LB c5lbA0b = AbstractC36439HSu.A0b(jx0.A02);
                        EnumC39825IvW enumC39825IvW = EnumC39825IvW.FETCH_NT_FRX_DISMISS_SURVEY;
                        jx0.A01.get();
                        C1OB c1obA02 = C1O9.A02(fbUserSession2);
                        AbstractC93734aB.A1N(c84793wtA0e, 767124943859008L);
                        c5lbA0b.A04(new C188778v3(new KJI(c40826JUd, jx0, 14), 0), c1obA02.A03(c84793wtA0e), enumC39825IvW);
                    }
                    ((AbstractC62972t5) c40826JUd.A0C.get()).A04(c40826JUd.A02, c40826JUd.A0B);
                    if (c40826JUd.A09.A04 == null) {
                        c40826JUd.A04.get();
                        AbstractC36439HSu.A1U("frx_confirmation_screen", "dismiss");
                    }
                    J63 j633 = c40826JUd.A09;
                    if (j633 == null || (interfaceC44460Kx2 = j633.A01) == null) {
                        return;
                    }
                    if (j633.A06) {
                        interfaceC44460Kx2.CYB(j633.A05);
                        return;
                    } else {
                        interfaceC44460Kx2.onCancel();
                        return;
                    }
                }
                return;
            }
            if (num != C0RG.A0C) {
                throw new IllegalStateException();
            }
            dialogInterfaceOnDismissListenerC42100JvT.A01 = null;
            dialog = dialog3;
            if (dialog != null) {
            }
            if (num == C0RG.A0C) {
            }
        }
        dialogInterfaceOnDismissListenerC42100JvT.A00 = dialogC39082IftA00;
        dialog = dialogC39082IftA00;
        if (dialog != null) {
        }
        if (num == C0RG.A0C) {
        }
    }
}
