package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.audio.playback.view.AudioPlayerWaveformBubbleView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.O4r */
/* loaded from: classes9.dex */
public final class C49932O4r implements C4LW {

    /* renamed from: $t */
    public final int f3000$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    public C49932O4r(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.f3000$t = i;
        this.A03 = obj4;
        this.A02 = obj2;
        this.A01 = obj;
        this.A04 = z;
        this.A00 = obj3;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        Object obj;
        switch (this.f3000$t) {
            case 0:
                C24750yX.A0G(th, 0);
                Activity activity = (Activity) this.A00;
                activity.setResult(0, AbstractC76803hP.A03().putExtra("result_type", "new_token").putExtra("error", th.getMessage()));
                if (this.A04) {
                    NN8.A01(activity, C0RG.A01);
                }
                activity.finish();
                NN8 nn8 = NN8.A00;
                InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) this.A02;
                Integer num = C0RG.A0j;
                Bundle bundle = (Bundle) this.A01;
                String message = th.getMessage();
                Class<?> cls = th.getClass();
                Map map = C08O.A03;
                C24750yX.A0G(cls, 1);
                nn8.A02(bundle, interfaceC12540aG, num, message, AbstractC069208n.A01(cls), AbstractC22810u3.A00(th));
                break;
            case 1:
                C34425GQr c34425GQr = (C34425GQr) this.A03;
                if (!C34425GQr.A02(c34425GQr)) {
                    DialogC37896Hzm dialogC37896Hzm = c34425GQr.A03;
                    if (dialogC37896Hzm != null) {
                        dialogC37896Hzm.dismiss();
                    }
                    C34425GQr.A00((MessengerAccountInfo) this.A00, c34425GQr);
                    break;
                }
                break;
            case 2:
                C24750yX.A0G(th, 0);
                Object obj2 = this.A01;
                C1924195i c1924195i = (C1924195i) this.A03;
                if (obj2 == c1924195i.A0B) {
                    InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl(AbstractC165597oP.A00(307), 794503196);
                    interfaceC09250JqACl.CxF(th);
                    Uri uri = (Uri) this.A02;
                    interfaceC09250JqACl.A8c("remoteURI", uri.toString());
                    interfaceC09250JqACl.report();
                    AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = c1924195i.A0P;
                    audioPlayerWaveformBubbleView.A0H((FbUserSession) this.A00, C0RG.A0j);
                    audioPlayerWaveformBubbleView.A0F(-1L);
                    boolean z = this.A04;
                    if (!z) {
                        c1924195i.A05 = LBS.A03;
                    }
                    ((C133736Py) C273418w.A0D(c1924195i.A0G)).A07(uri, th, TimeUnit.MILLISECONDS.toSeconds(c1924195i.A01), z);
                    break;
                }
                break;
            case 3:
                Object obj3 = this.A02;
                if (obj3 != null && (obj = this.A03) != null) {
                    NOl nOl = (NOl) this.A00;
                    Object obj4 = this.A01;
                    boolean z2 = this.A04;
                    C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(nOl.A00);
                    c37893HzjA0T.A03(2132018618);
                    c37893HzjA0T.A02(2132018617);
                    c37893HzjA0T.A05(new DialogInterfaceOnClickListenerC48742NQj(0, obj3, obj4, obj, nOl, z2), 2132018619);
                    c37893HzjA0T.A04(new DialogInterfaceOnClickListenerC42084JvD(0, obj3, obj, nOl, z2), R.string.cancel);
                    c37893HzjA0T.A0C(false);
                    AbstractC44810L6p.A1E(c37893HzjA0T);
                    C18N.A0I(nOl.A04).softReport("AppUpdateSettings", AbstractC10760Rg.A0Z("Failed to persist setting:", obj3.toString()), th);
                    break;
                }
                break;
            case 4:
                C47971MrM c47971MrM = (C47971MrM) this.A00;
                InterfaceC50565OYz interfaceC50565OYz = c47971MrM.A00.A0L;
                if (interfaceC50565OYz != null) {
                    interfaceC50565OYz.Cmi(c47971MrM.A01, "A network error has occurred", "NETWORK_FAILURE");
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:242:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x02a0  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Object obj2;
        String strA0t;
        int iIntValue;
        Object obj3;
        Object next;
        boolean z;
        String str;
        HT4 ht4;
        HT4 ht4A0J;
        Object obj4;
        C30769Ebg c30769Ebg;
        switch (this.f3000$t) {
            case 0:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                Integer numA0q = null;
                if (interfaceC50532OXf != null && (obj3 = (InterfaceC50643Obx) interfaceC50532OXf.BAr()) != null) {
                    obj2 = (InterfaceC50642Obw) ((HT4) obj3).A0L(1743336315, C45463LeL.class, -257222932);
                    if (obj2 != null) {
                        HT4 ht42 = (HT4) obj2;
                        strA0t = ht42.A0t(-1938933922);
                        numA0q = ECH.A0q(ht42, 476403289);
                    }
                    if (obj2 != null || strA0t == null || numA0q == null || (iIntValue = numA0q.intValue()) == 0) {
                        Activity activity = (Activity) this.A00;
                        activity.setResult(0, AbstractC44812L6r.A0A("result_type", "new_token").putExtra("error", "null access token or expiry time"));
                        NN8.A00.A02((Bundle) this.A01, (InterfaceC12540aG) this.A02, C0RG.A0j, "null access token or expiry time", null, null);
                        if (this.A04) {
                            NN8.A01(activity, C0RG.A01);
                        }
                        activity.finish();
                        return;
                    }
                    Intent intentPutExtra = AbstractC44812L6r.A0A("result_type", "new_token").putExtra("access_token", strA0t).putExtra("expiry_time", iIntValue);
                    Bundle bundle = (Bundle) this.A01;
                    String string = bundle.getString("iab_session_id");
                    if (string == null) {
                        string = "";
                    }
                    Intent intentPutExtra2 = intentPutExtra.putExtra("iab_session_id", string);
                    C24750yX.A0C(intentPutExtra2);
                    Activity activity2 = (Activity) this.A00;
                    activity2.setResult(-1, intentPutExtra2);
                    C47713Mmy c47713Mmy = (C47713Mmy) this.A03;
                    if (c47713Mmy != null && strA0t.length() > 0) {
                        if (iIntValue < 0) {
                            iIntValue = 0;
                        }
                        if (iIntValue > c47713Mmy.A00) {
                            c47713Mmy.A00 = iIntValue;
                        }
                    }
                    if (this.A04) {
                        NN8.A01(activity2, C0RG.A0C);
                    }
                    activity2.finish();
                    NN8.A00.A02(bundle, (InterfaceC12540aG) this.A02, C0RG.A0N, null, null, null);
                    return;
                }
                obj2 = null;
                strA0t = null;
                if (obj2 != null) {
                }
                Activity activity3 = (Activity) this.A00;
                activity3.setResult(0, AbstractC44812L6r.A0A("result_type", "new_token").putExtra("error", "null access token or expiry time"));
                NN8.A00.A02((Bundle) this.A01, (InterfaceC12540aG) this.A02, C0RG.A0j, "null access token or expiry time", null, null);
                if (this.A04) {
                }
                activity3.finish();
                return;
            case 1:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                C34425GQr c34425GQr = (C34425GQr) this.A03;
                if (C34425GQr.A02(c34425GQr)) {
                    return;
                }
                DialogC37896Hzm dialogC37896Hzm = c34425GQr.A03;
                if (dialogC37896Hzm != null) {
                    dialogC37896Hzm.dismiss();
                }
                boolean zIsEmpty = list.isEmpty();
                MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) this.A00;
                if (!zIsEmpty) {
                    String str2 = messengerAccountInfo.A0A;
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) next;
                            if (str2 == null || !str2.equals(firstPartySsoSessionInfo.A08) || (str = firstPartySsoSessionInfo.A05) == null || str.length() == 0) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    FirstPartySsoSessionInfo firstPartySsoSessionInfo2 = (FirstPartySsoSessionInfo) next;
                    if (firstPartySsoSessionInfo2 != null) {
                        if (!this.A04) {
                            NPK npkA0b = AbstractC44812L6r.A0b(c34425GQr.A07);
                            EnumC46611MHt enumC46611MHt = EnumC46611MHt.A3R;
                            String str3 = firstPartySsoSessionInfo2.A08;
                            npkA0b.A0H(enumC46611MHt, str3);
                            if (((C37931kS) C273418w.A0D(c34425GQr.A06)).A0D(str3)) {
                                z = true;
                                AbstractC44812L6r.A0b(c34425GQr.A07).A09(EnumC46611MHt.A0U);
                            } else {
                                z = false;
                            }
                        }
                        c34425GQr.A08(AbstractC47178Mdi.A00(firstPartySsoSessionInfo2, AbstractC165627oS.A0o(c34425GQr.A0H), messengerAccountInfo.A05, c34425GQr.A0k, z));
                        return;
                    }
                }
                C34425GQr.A00(messengerAccountInfo, c34425GQr);
                return;
            case 2:
                Uri uri = (Uri) obj;
                Object obj5 = this.A01;
                C1924195i c1924195i = (C1924195i) this.A03;
                if (obj5 == c1924195i.A0B) {
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    c1924195i.A02 = uri;
                    c1924195i.A0P.A0H(fbUserSession, C0RG.A0N);
                    c1924195i.A05 = LBS.A02;
                    c1924195i.A0E(fbUserSession);
                    if (C1924195i.A0B(c1924195i)) {
                        C1924195i.A08(c1924195i);
                    } else {
                        C1924195i.A06(c1924195i);
                    }
                    if (this.A04) {
                        return;
                    }
                    C1924195i.A02(fbUserSession, c1924195i);
                    return;
                }
                return;
            case 3:
                C4JC c4jc = (C4JC) this.A02;
                if (c4jc != null) {
                    c4jc.A01();
                    boolean z2 = this.A04;
                    NOl nOl = (NOl) this.A00;
                    String strA01 = c4jc.A01();
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(nOl.A06), "appmanager_firstparty_setting_changed");
                    if (nOl.A09 == null || !c62112rgA0A.isSampled()) {
                        return;
                    }
                    c62112rgA0A.A5N("newValue", Boolean.valueOf(z2));
                    c62112rgA0A.A7f("package_name", nOl.A09.A00);
                    c62112rgA0A.A7f(ECE.A00(685), strA01);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            case 4:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                MY8 my8 = (MY8) this.A03;
                FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                Context context = (Context) this.A01;
                boolean z3 = this.A04;
                if (context != null) {
                    LF7 lf7 = null;
                    if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C45770Ljp.class, 1919226592, 891200636)) != null) {
                        lf7 = (LF7) AbstractC165607oQ.A0H(ht4A0J, LF7.class, -2040325063, 523235254);
                    }
                    C273418w.A0G(my8.A03);
                    HXU.A00(context);
                    LAo lAoA00 = AbstractC44889LAi.A00(context, fbUserSession2);
                    JT1 jt1A00 = AbstractC36921HfV.A00(lf7, (C104284ub) C273418w.A0D(my8.A02));
                    if (jt1A00 == null) {
                        throw AnonymousClass001.A0L("Couldn't parse action fragment");
                    }
                    AbstractC36766Hcw.A02(context, jt1A00, lAoA00, C44871L9k.A01, C18O.A0x("is_landscape", Boolean.valueOf(z3)));
                }
                C47971MrM c47971MrM = (C47971MrM) this.A00;
                InterfaceC50565OYz interfaceC50565OYz = c47971MrM.A00.A0L;
                if (interfaceC50565OYz != null) {
                    interfaceC50565OYz.CsM(c47971MrM.A01, AnonymousClass001.A15());
                    return;
                }
                return;
            default:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (obj4 = abstractC1519679d2.A03) == null || (c30769Ebg = (C30769Ebg) ((HT4) obj4).A0L(-823602322, C30769Ebg.class, -1114354488)) == null) {
                    return;
                }
                InterfaceC44477KxJ interfaceC44477KxJ = (InterfaceC44477KxJ) this.A03;
                if (interfaceC44477KxJ != null) {
                    interfaceC44477KxJ.CCr(this.A04);
                }
                C18N.A0G().putBoolean(AbstractC36434HSp.A00(45), true);
                ((JXO) this.A00).A0C.A00((Context) this.A01, (FbUserSession) this.A02, c30769Ebg);
                return;
        }
    }
}
