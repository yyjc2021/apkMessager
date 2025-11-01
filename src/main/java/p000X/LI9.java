package p000X;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.quicksilver.webviewcommon.api.WebViewToServiceMessageEnum;
import com.facebook.quicksilver.webviewprocess.QuicksilverSeparateProcessAdsLoader;
import com.facebook.quicksilver.webviewprocess.QuicksilverSeparateProcessWebView;
import com.facebook.quicksilver.webviewprocess.QuicksilverWebViewActivity;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import org.json.JSONArray;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LI9 extends Handler {
    public NzB A00;
    public QuicksilverWebViewActivity A01;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:236:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:364:? A[RETURN, SYNTHETIC] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        MJD mjd;
        String string;
        String string2;
        C46937MXb c46937MXb;
        String string3;
        String string4;
        String string5;
        String string6;
        QuicksilverSeparateProcessWebView quicksilverSeparateProcessWebView;
        QuicksilverWebViewActivity quicksilverWebViewActivity;
        String str;
        String str2;
        Object jSONArray;
        String string7;
        C24750yX.A0G(message, 0);
        NzB nzB = this.A00;
        if (nzB != null) {
            Object obj = message.obj;
            C24750yX.A0K(obj, "null cannot be cast to non-null type android.os.Bundle");
            Bundle bundle = (Bundle) obj;
            MJD mjd2 = (MJD) bundle.getSerializable("type");
            if (mjd2 != null) {
                Bundle bundle2 = (Bundle) bundle.getParcelable("content");
                String string8 = null;
                String string9 = null;
                String strA0Z = bundle2 != null ? AbstractC44813L6s.A0Z(bundle2) : null;
                switch (mjd2.ordinal()) {
                    case 0:
                    case 3:
                        if (bundle2 == null || (string7 = bundle2.getString("data")) == null) {
                            return;
                        }
                        try {
                            nzB.A0A(mjd2, C18N.A18(string7));
                            QuicksilverWebViewActivity quicksilverWebViewActivity2 = this.A01;
                            if (quicksilverWebViewActivity2 != null) {
                                quicksilverWebViewActivity2.A0C = true;
                                return;
                            }
                            return;
                        } catch (JSONException e) {
                            e = e;
                            str = "QuicksilverWebViewActivity";
                            str2 = "Exception in Game Start";
                            C18960nH.A0H(str, str2, e);
                            return;
                        }
                    case 1:
                        if (bundle2 != null) {
                            nzB.A0C(strA0Z, bundle2.getString("message"), (String) bundle2.getSerializable("code"));
                            return;
                        }
                        return;
                    case 2:
                        if (bundle2 != null) {
                            String string10 = bundle2.getString("data_type", "");
                            String string11 = bundle2.getString("data", "");
                            try {
                                if (C24750yX.areEqual(string10, "data_type_json_object")) {
                                    jSONArray = C18N.A18(string11);
                                } else {
                                    if (!C24750yX.areEqual(string10, "data_type_json_array")) {
                                        if (C24750yX.areEqual(string10, "data_type_string")) {
                                            nzB.A0B(strA0Z, string11);
                                            return;
                                        }
                                        return;
                                    }
                                    jSONArray = new JSONArray(string11);
                                }
                                nzB.A0B(strA0Z, jSONArray);
                                return;
                            } catch (JSONException e2) {
                                e = e2;
                                str = "QuicksilverWebViewActivity";
                                str2 = "Exception in resolve promise";
                                C18960nH.A0H(str, str2, e);
                                return;
                            }
                        }
                        return;
                    case 4:
                        QuicksilverWebViewActivity quicksilverWebViewActivity3 = this.A01;
                        if (quicksilverWebViewActivity3 != null) {
                            quicksilverWebViewActivity3.overridePendingTransition(0, R.anim._name_removed__res_0x7f01007a);
                            quicksilverWebViewActivity = this.A01;
                            if (quicksilverWebViewActivity == null) {
                                quicksilverWebViewActivity.finish();
                                return;
                            }
                            return;
                        }
                        return;
                    case 5:
                        QuicksilverWebViewActivity quicksilverWebViewActivity4 = this.A01;
                        if (quicksilverWebViewActivity4 == null || bundle2 == null) {
                            return;
                        }
                        quicksilverWebViewActivity4.A01(bundle2.containsKey("showtournamenticon") ? AbstractC22355AkG.A0m(bundle2, "showtournamenticon") : null, bundle2.containsKey("showscreenshoticon") ? AbstractC22355AkG.A0m(bundle2, "showscreenshoticon") : null);
                        return;
                    case 6:
                        QuicksilverWebViewActivity quicksilverWebViewActivity5 = this.A01;
                        if (quicksilverWebViewActivity5 == null || (quicksilverSeparateProcessWebView = quicksilverWebViewActivity5.A05) == null || quicksilverWebViewActivity5.A0E) {
                            return;
                        }
                        quicksilverSeparateProcessWebView.onPause();
                        NzB nzB2 = quicksilverWebViewActivity5.A06;
                        if (nzB2 != null) {
                            nzB2.A09(null, WebViewToServiceMessageEnum.A0z);
                        }
                        quicksilverWebViewActivity5.A0E = true;
                        return;
                    case 7:
                        mjd = MJD.A0K;
                        nzB.A0A(mjd, "");
                        return;
                    case 8:
                    case 28:
                        return;
                    case 9:
                        mjd = MJD.A05;
                        nzB.A0A(mjd, "");
                        return;
                    case 10:
                        if (bundle2 == null || (string3 = bundle2.getString("game_uri")) == null) {
                            InterfaceC50552OYe interfaceC50552OYe = nzB.A01;
                            if (interfaceC50552OYe != null) {
                                interfaceC50552OYe.CTc();
                                return;
                            }
                            return;
                        }
                        InterfaceC50552OYe interfaceC50552OYe2 = nzB.A01;
                        if (interfaceC50552OYe2 != null) {
                            interfaceC50552OYe2.CTd(string3);
                            return;
                        }
                        return;
                    case 11:
                    case 12:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 26:
                    default:
                        C18960nH.A0N("QuicksilverWebViewActivity", "QuicksilverWebViewService is passing a message to QuicksilverWebView that it does not understand: %s", mjd2);
                        return;
                    case 13:
                        if (bundle2 != null) {
                            string4 = bundle2.getString("playerID");
                            string5 = bundle2.getString("sessionID");
                            string6 = bundle2.getString("placementID");
                            string9 = bundle2.getString("bannerPosition");
                        } else {
                            string4 = null;
                            string5 = null;
                            string6 = null;
                        }
                        QuicksilverWebViewActivity quicksilverWebViewActivity6 = this.A01;
                        if (quicksilverWebViewActivity6 == null || string4 == null || string5 == null || string6 == null || strA0Z == null || string9 == null) {
                            return;
                        }
                        View viewFindViewById = quicksilverWebViewActivity6.findViewById(R.id._name_removed__res_0x7f0b1279);
                        C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
                        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
                        QuicksilverSeparateProcessAdsLoader.A00(quicksilverWebViewActivity6);
                        if (QuicksilverSeparateProcessAdsLoader.A01()) {
                            quicksilverWebViewActivity6.runOnUiThread(new RunnableC50190OFy(viewGroup, quicksilverWebViewActivity6, string6, string4, string5, string9, strA0Z));
                            return;
                        }
                        return;
                    case 14:
                        QuicksilverWebViewActivity quicksilverWebViewActivity7 = this.A01;
                        if (quicksilverWebViewActivity7 == null || strA0Z == null) {
                            return;
                        }
                        quicksilverWebViewActivity7.runOnUiThread(new RunnableC50023O8r(quicksilverWebViewActivity7));
                        NzB nzB3 = quicksilverWebViewActivity7.A06;
                        if (nzB3 != null) {
                            nzB3.A0B(strA0Z, AnonymousClass001.A15());
                            return;
                        }
                        return;
                    case 21:
                        QuicksilverWebViewActivity quicksilverWebViewActivity8 = this.A01;
                        if (quicksilverWebViewActivity8 == null || bundle2 == null) {
                            return;
                        }
                        String string12 = bundle2.getString("app_id");
                        AbstractC272018e.A05(148108);
                        if (string12 == null) {
                            string12 = ConstantsKt.CAMERA_ID_FRONT;
                        }
                        C46937MXb c46937MXb2 = new C46937MXb();
                        c46937MXb2.A00 = new N0K(MKO.SBX_NEW_GAME_LOADING, string12);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        quicksilverWebViewActivity8.A04 = c46937MXb2;
                        Nz3 nz3 = new Nz3(bundle2);
                        FbUserSession fbUserSession = quicksilverWebViewActivity8.A02;
                        if (fbUserSession == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        AbstractC41110JcJ.A00(quicksilverWebViewActivity8, fbUserSession, new C49345NmV(quicksilverWebViewActivity8, 3), new C49346NmW(quicksilverWebViewActivity8, 4), nz3, new RunnableC50024O8s(quicksilverWebViewActivity8));
                        return;
                    case 22:
                    case 23:
                    case 24:
                        QuicksilverWebViewActivity quicksilverWebViewActivity9 = this.A01;
                        if (quicksilverWebViewActivity9 == null || (c46937MXb = quicksilverWebViewActivity9.A04) == null) {
                            return;
                        }
                        if (mjd2 == MJD.A0A) {
                            if (c46937MXb.A03) {
                                return;
                            }
                            c46937MXb.A00.A00(EnumC46648MKa.NEW_GAME_TOAST, "impression");
                            c46937MXb.A03 = true;
                            return;
                        }
                        if (mjd2 != MJD.A08) {
                            if (mjd2 == MJD.A09) {
                                c46937MXb.A00();
                                return;
                            }
                            return;
                        } else {
                            if (c46937MXb.A01 || c46937MXb.A02) {
                                return;
                            }
                            c46937MXb.A00.A00(EnumC46648MKa.NEW_GAME_TOAST, "auto_dismiss");
                            c46937MXb.A01 = true;
                            return;
                        }
                    case 25:
                        quicksilverWebViewActivity = this.A01;
                        if (quicksilverWebViewActivity == null) {
                        }
                        break;
                    case 27:
                        if (bundle2 != null) {
                            string = bundle2.getString("genericActionMessageString");
                            string2 = bundle2.getString("genericActionType");
                            string8 = bundle2.getString("app_id");
                        } else {
                            string = null;
                            string2 = null;
                        }
                        QuicksilverWebViewActivity quicksilverWebViewActivity10 = this.A01;
                        if (quicksilverWebViewActivity10 == null || string8 == null || string2 == null || string == null) {
                            return;
                        }
                        AbstractC41110JcJ.A01(quicksilverWebViewActivity10, new OE7(quicksilverWebViewActivity10, string2, string8), string, bundle2.getString("genericActionCtaString"));
                        return;
                }
            }
        }
    }
}
