package p000X;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rsys.cowatchad.gen.CowatchAd;
import com.google.common.base.Preconditions;

/* renamed from: X.Jzy */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42241Jzy implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2313$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public ViewOnClickListenerC42241Jzy(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2313$t = i;
        this.A00 = obj4;
        this.A02 = obj3;
        this.A03 = obj2;
        this.A01 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        IllegalStateException illegalStateExceptionA0O;
        int i2;
        K4W k4w;
        FbUserSession fbUserSession;
        Context contextA00;
        String str;
        K4W k4w2;
        FbUserSession fbUserSession2;
        Context contextA002;
        CowatchAd cowatchAd;
        EnumC113315Th enumC113315Th;
        C0X0 c0x0BH4;
        switch (this.f2313$t) {
            case 0:
                iA05 = C0DX.A05(-968316075);
                ((InterfaceC44417KwL) this.A01).BxH();
                AbstractC22359AkK.A1Q(C273418w.A0A(((C40925JYe) this.A03).A00), C18N.A0T(((AnonymousClass498) AbstractC272018e.A05(69207)).A07));
                ((Dialog) this.A00).dismiss();
                i = 883091911;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(763244325);
                C37736Hvn c37736Hvn = (C37736Hvn) this.A00;
                EditText editText = (EditText) this.A03;
                Preconditions.checkNotNull(editText);
                c37736Hvn.A03 = AbstractC22356AkH.A0p(editText);
                c37736Hvn.A04 = "submit_comment";
                ((Dialog) this.A02).dismiss();
                InterfaceC44571Kyr interfaceC44571KyrAIs = ((C41761Jn6) c37736Hvn).A02.AIs();
                interfaceC44571KyrAIs.D5b(c37736Hvn.A06);
                interfaceC44571KyrAIs.D1J(c37736Hvn.A05);
                interfaceC44571KyrAIs.D3E(DialogInterfaceOnClickListenerC42096JvP.A00(this, 3), ((Context) this.A01).getResources().getString(R.string.ok));
                interfaceC44571KyrAIs.AIm().show();
                i = -168672486;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(-2144643874);
                ((InterfaceC164787ml) this.A02).Cgy((FbUserSession) this.A03, (Context) this.A01);
                i = -1097011154;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(442269718);
                ((InterfaceC164787ml) this.A02).Cgy((FbUserSession) this.A03, (Context) this.A01);
                i = 1838475884;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(1453750148);
                ((InterfaceC164787ml) this.A02).Cgy((FbUserSession) this.A03, (Context) this.A01);
                i = 1507510966;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(1332349160);
                LithoView lithoView = ((C135316Wb) this.A03).A01;
                if (lithoView != null && lithoView.getVisibility() == 0) {
                    C5Vq c5Vq = (C5Vq) this.A01;
                    C5Vq.A01(C5Vq.A00(c5Vq, "com.facebook.orca.chatheads.ACTION_HIDE_INBOX_ATTENTION_BADGE"), (FbUserSession) this.A02, c5Vq);
                }
                ((C47847MpI) this.A00).A00.A00();
                i = -520691360;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(1289633192);
                if ("hide".equals(view.getTag())) {
                    k4w2 = (K4W) this.A03;
                    fbUserSession2 = (FbUserSession) this.A02;
                    contextA002 = C41681s6.A00((C41681s6) this.A00);
                    cowatchAd = (CowatchAd) this.A01;
                    enumC113315Th = EnumC113315Th.A0B;
                } else {
                    if (!"report".equals(view.getTag())) {
                        if ("why".equals(view.getTag())) {
                            k4w = (K4W) this.A03;
                            fbUserSession = (FbUserSession) this.A02;
                            contextA00 = C41681s6.A00((C41681s6) this.A00);
                            str = ((CowatchAd) this.A01).adPreferenceUri;
                            if (str == null) {
                                illegalStateExceptionA0O = AnonymousClass001.A0P("Required value was null.");
                                i2 = 261815252;
                                break;
                            }
                            K4W.A00(contextA00, fbUserSession, k4w, str);
                        } else if ("what".equals(view.getTag())) {
                            k4w = (K4W) this.A03;
                            fbUserSession = (FbUserSession) this.A02;
                            contextA00 = C41681s6.A00((C41681s6) this.A00);
                            str = ((CowatchAd) this.A01).adHelpUri;
                            if (str == null) {
                                illegalStateExceptionA0O = AnonymousClass001.A0P("Required value was null.");
                                i2 = 1685014926;
                                break;
                            }
                            K4W.A00(contextA00, fbUserSession, k4w, str);
                        }
                        i = -1404775733;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    k4w2 = (K4W) this.A03;
                    fbUserSession2 = (FbUserSession) this.A02;
                    contextA002 = C41681s6.A00((C41681s6) this.A00);
                    cowatchAd = (CowatchAd) this.A01;
                    enumC113315Th = EnumC113315Th.A0L;
                }
                CallerContext callerContext = K4W.A0B;
                FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(contextA002, FragmentActivity.class);
                if (fragmentActivity != null && (c0x0BH4 = fragmentActivity.BH4()) != null && cowatchAd.pageId != null) {
                    C35161Glb c35161Glb = new C35161Glb(k4w2, 8);
                    HRJ hrj = (HRJ) C273418w.A0D(k4w2.A07);
                    C51S c51s = (C51S) C273418w.A0D(k4w2.A09);
                    String str2 = cowatchAd.pageId;
                    C24750yX.A0F(str2);
                    ThreadKey threadKeyA02 = c51s.A02(Long.parseLong(str2));
                    if (threadKeyA02 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String str3 = cowatchAd.clientToken;
                    C24750yX.A0B(str3);
                    hrj.D9n(c0x0BH4, fbUserSession2, EnumC113335Tj.A0k, threadKeyA02, enumC113315Th, str3);
                    ((HRJ) C273418w.A0D(k4w2.A07)).A5R(c35161Glb);
                    C273418w.A0G(k4w2.A06);
                }
                C273418w.A0G(k4w2.A06);
                i = -1404775733;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(800893014);
                GJL gjl = new GJL();
                Message message = ((C181488gO) this.A02).A03;
                gjl.A06 = message.A0V;
                gjl.A05 = message;
                CallToActionContextParams callToActionContextParams = new CallToActionContextParams(gjl);
                C273418w c273418w = ((IYL) this.A03).A00;
                if (c273418w == null) {
                    illegalStateExceptionA0O = AnonymousClass001.A0O();
                    i2 = 1621577671;
                    break;
                } else {
                    ((C34411GQb) C273418w.A0D(c273418w)).A03((FbUserSession) this.A01, callToActionContextParams, (CallToAction) this.A00);
                    i = 116233945;
                    C0DX.A0B(i, iA05);
                    return;
                }
            case 8:
                iA05 = C0DX.A05(1639810522);
                GJL gjl2 = new GJL();
                Message message2 = (Message) this.A02;
                gjl2.A06 = message2.A0V;
                gjl2.A05 = message2;
                CallToActionContextParams callToActionContextParams2 = new CallToActionContextParams(gjl2);
                IYM iym = (IYM) this.A03;
                CallerContext callerContext2 = IYM.A0A;
                C34411GQb c34411GQb = iym.A04;
                if (c34411GQb != null) {
                    c34411GQb.A03((FbUserSession) this.A01, callToActionContextParams2, (CallToAction) this.A00);
                }
                i = -1924417271;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(-1155086217);
                InterfaceC165107nL interfaceC165107nL = (InterfaceC165107nL) this.A02;
                Fragment fragment = (Fragment) this.A03;
                interfaceC165107nL.AHf(new C42659KGd(1, this.A00, fragment, this.A01), AbstractC105624xc.A00(fragment.getContext(), new String[]{"android.permission.READ_EXTERNAL_STORAGE"}));
                i = 1159734508;
                C0DX.A0B(i, iA05);
                return;
            default:
                iA05 = C0DX.A05(308039070);
                ((InterfaceC44561Kyh) this.A03).BsP(((View) this.A00).getContext(), (I8B) this.A01);
                i = 1673982391;
                C0DX.A0B(i, iA05);
                return;
        }
        C0DX.A0B(i2, iA05);
        throw illegalStateExceptionA0O;
    }
}
