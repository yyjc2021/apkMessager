package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.model.BatchOperationState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.H8x */
/* loaded from: classes7.dex */
public final class C35959H8x implements C4LW {

    /* renamed from: $t */
    public final int f2051$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C35959H8x(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f2051$t = i;
        this.A00 = obj4;
        this.A03 = obj6;
        this.A02 = obj3;
        this.A01 = obj;
        this.A05 = obj2;
        this.A04 = obj5;
    }

    private void A00(MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam) {
        GTB gtb = (GTB) this.A00;
        FbUserSession fbUserSession = (FbUserSession) this.A02;
        Context context = (Context) this.A01;
        Uri uri = (Uri) this.A05;
        MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParamA01 = GTB.A01(messengerInAppBrowserLaunchParam);
        GTB.A03(null, context, null, uri, fbUserSession, gtb, (Message) this.A04, messengerInAppBrowserLaunchParamA01, null, GTB.A08(fbUserSession, messengerInAppBrowserLaunchParamA01));
    }

    private final void A01(MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam) {
        C34411GQb c34411GQb = (C34411GQb) this.A05;
        GTB gtb = (GTB) C273418w.A0D(c34411GQb.A0B);
        FbUserSession fbUserSession = (FbUserSession) this.A02;
        Context context = c34411GQb.A00;
        gtb.A0E(context, ((CallToAction) this.A00).A00, fbUserSession, messengerInAppBrowserLaunchParam);
        ((C5w7) C273418w.A0D(c34411GQb.A0F)).A0J(context, fbUserSession, ((CallToActionContextParams) this.A01).A05);
        C34421GQn c34421GQn = (C34421GQn) C273418w.A0D(c34411GQb.A05);
        Message message = (Message) this.A03;
        c34421GQn.A03(C0RG.A01, message != null ? message.A1f : null, null, true);
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2051$t) {
            case 2:
                ((G9P) ((GTB) this.A00).A0C.get()).A00("MessengerBrowserLauncher", AnonymousClass001.A0Z(th, "Failed to add CTM browser ad context. Error: ", AnonymousClass001.A0k()));
                A00((MessengerInAppBrowserLaunchParam) this.A03);
                break;
            case 3:
                A01((MessengerInAppBrowserLaunchParam) this.A04);
                break;
            case 4:
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A03;
                MigColorScheme migColorScheme = (MigColorScheme) this.A01;
                C31979Ewj.A07((View) this.A04, interfaceC881248q, (C35465Gsm) this.A00, migColorScheme);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws Resources.NotFoundException {
        String strA0t;
        INJ inj;
        HT4 ht4A0F;
        HT4 ht4A0D;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht42;
        HT4 ht4A0F2;
        HT4 ht4A0D2;
        HT4 ht43;
        HT4 ht4A0J2;
        List list;
        switch (this.f2051$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                String strA0t2 = null;
                if (abstractC1519679d == null || (ht42 = (HT4) abstractC1519679d.A03) == null || (ht4A0F2 = AbstractC165607oQ.A0F(ht42, C30678EaD.class, -35272535)) == null || (ht4A0D2 = ECH.A0D(ht4A0F2, C30677EaC.class, 1827863267)) == null || (ht43 = (HT4) ht4A0D2.A0N(C30676EaB.class, -1238495476)) == null || (ht4A0J2 = C18N.A0J(ht43, C30675EaA.class, 1627027229, -1525814742)) == null) {
                    strA0t = null;
                    if (abstractC1519679d != null) {
                    }
                    ((C2JG) this.A01).A05(new C22373AkZ(strA0t, 8));
                    ((C2JG) this.A00).A05(new C22373AkZ(strA0t2, 9));
                    C2JG c2jg = (C2JG) this.A03;
                    inj = (INJ) this.A05;
                    c2jg.A05(new C29717DxA(inj, strA0t, strA0t2, 2));
                    if (!C24750yX.areEqual(strA0t, inj.A03) && C24750yX.areEqual(strA0t2, inj.A06)) {
                        ((C2JG) this.A04).A02();
                        ((C95214d3) AbstractC165617oR.A0o(this.A02)).A0E(inj.A04);
                        break;
                    }
                } else {
                    strA0t = ht4A0J2.A0t(-651211379);
                }
                HT4 ht44 = (HT4) abstractC1519679d.A03;
                if (ht44 != null && (ht4A0F = AbstractC165607oQ.A0F(ht44, C30678EaD.class, -35272535)) != null && (ht4A0D = ECH.A0D(ht4A0F, C30677EaC.class, 1827863267)) != null && (ht4 = (HT4) ht4A0D.A0N(C30676EaB.class, -1238495476)) != null && (ht4A0J = C18N.A0J(ht4, C30675EaA.class, 1627027229, -1525814742)) != null) {
                    strA0t2 = ht4A0J.A0t(-390873297);
                }
                ((C2JG) this.A01).A05(new C22373AkZ(strA0t, 8));
                ((C2JG) this.A00).A05(new C22373AkZ(strA0t2, 9));
                C2JG c2jg2 = (C2JG) this.A03;
                inj = (INJ) this.A05;
                c2jg2.A05(new C29717DxA(inj, strA0t, strA0t2, 2));
                if (!C24750yX.areEqual(strA0t, inj.A03)) {
                }
                break;
            case 1:
                ThreadKey threadKey = (ThreadKey) obj;
                if (threadKey != null) {
                    Context context = (Context) this.A00;
                    InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) this.A03;
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    String str = ((User) this.A04).A0a.displayName;
                    View view = (View) this.A05;
                    Function1 function1 = (Function1) this.A02;
                    if (str != null) {
                        String strA11 = AbstractC22359AkK.A11(context.getResources(), str, 2132032866);
                        C0BN c0bn = new C0BN();
                        C39318Imr c39318Imr = new C39318Imr(fbUserSession, threadKey, interfaceC164647mX, function1, c0bn);
                        C40986JaG c40986JaGA00 = AbstractC40470JFp.A00(null, view, strA11, 0);
                        c40986JaGA00.A01 = c39318Imr;
                        C39319Imt c39319Imt = c40986JaGA00.A02;
                        AbstractC40250J6n abstractC40250J6n = c39319Imt.A01;
                        if (abstractC40250J6n != null && (list = c39319Imt.A0G) != null) {
                            list.remove(abstractC40250J6n);
                        }
                        List listA0t = c39319Imt.A0G;
                        if (listA0t == null) {
                            listA0t = AnonymousClass001.A0t();
                            c39319Imt.A0G = listA0t;
                        }
                        listA0t.add(c39318Imr);
                        c39319Imt.A01 = c39318Imr;
                        c40986JaGA00.A02(AbstractC210139zO.A00(context, C0RG.A01));
                        c40986JaGA00.A04(AbstractC210139zO.A00(context, C0RG.A0c));
                        int iA00 = AbstractC210139zO.A00(context, C0RG.A0F);
                        View viewRequireViewById = c40986JaGA00.A02.A0C.requireViewById(R.id._name_removed__res_0x7f0b14b6);
                        C24750yX.A0K(viewRequireViewById, "null cannot be cast to non-null type android.widget.Button");
                        ((TextView) viewRequireViewById).setTextColor(iA00);
                        c40986JaGA00.A05(ViewOnClickListenerC34510Gai.A00(c0bn, 7), 2132032865);
                        AbstractC37304Hmt abstractC37304Hmt = c40986JaGA00.A02.A0C;
                        C24750yX.A0C(abstractC37304Hmt);
                        abstractC37304Hmt.setElevation(Float.MAX_VALUE);
                        AbstractC37304Hmt abstractC37304Hmt2 = c40986JaGA00.A02.A0C;
                        C24750yX.A0C(abstractC37304Hmt2);
                        abstractC37304Hmt2.setTranslationY(context.getResources().getDimension(C01882._name_removed__res_0x7f190107));
                        c40986JaGA00.A01();
                        break;
                    }
                }
                break;
            case 2:
                A00((MessengerInAppBrowserLaunchParam) obj);
                break;
            case 3:
                MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam = (MessengerInAppBrowserLaunchParam) obj;
                C24750yX.A0G(messengerInAppBrowserLaunchParam, 0);
                A01(messengerInAppBrowserLaunchParam);
                break;
            default:
                if (obj != AnonymousClass001.A0K()) {
                    C31979Ewj.A07((View) this.A04, (InterfaceC881248q) this.A03, (C35465Gsm) this.A00, (MigColorScheme) this.A01);
                    break;
                } else {
                    C35465Gsm c35465Gsm = (C35465Gsm) this.A00;
                    BatchOperationState batchOperationState = BatchOperationState.NONE;
                    InterfaceC36404HRe interfaceC36404HRe = c35465Gsm.A03.A00;
                    G6B g6bB0n = interfaceC36404HRe.B0n();
                    g6bB0n.A08 = batchOperationState;
                    InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
                    c35465Gsm.AGJ();
                    break;
                }
        }
    }
}
