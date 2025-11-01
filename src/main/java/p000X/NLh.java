package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.browser.lite.crossapp.BrowserMobileConfigFactory;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.iabeventlogging.model.IABCopyLinkEvent;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.iabeventlogging.model.IABRefreshEvent;
import java.io.File;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class NLh {
    public String A02;
    public String A03;
    public ArrayList A04;
    public int A00 = 0;
    public int A01 = 0;
    public boolean A05 = false;

    public NLh(String str) {
        this.A02 = str;
    }

    public static void A01(Bundle bundle, Object obj, Object obj2, AbstractMap abstractMap) {
        abstractMap.put(obj, obj2);
        NOT.A00().A07(bundle, abstractMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0408  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Context context, Bundle bundle, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb) throws Throwable {
        HashMap mapA0w;
        String strA00;
        String strA002;
        IABEvent iABEvent;
        IABEvent iABEventA04;
        NOT notA00;
        String str;
        C48706NLt c48706NLt;
        Intent intent;
        ActivityInfo activityInfo;
        Intent intent2;
        ActivityInfo activityInfo2;
        ActivityInfo activityInfo3;
        String dataString;
        LVK lvkBKL;
        String str2;
        LVK lvkBKL2;
        String stringExtra;
        if (this instanceof LUW) {
            if (interfaceC50550OYb == null || (lvkBKL2 = interfaceC50550OYb.BKL()) == null) {
                return;
            }
            HashMap mapA0w2 = AnonymousClass001.A0w();
            if (interfaceC50561OYr.getIntent() == null || (stringExtra = interfaceC50561OYr.getIntent().getStringExtra("session_id")) == null) {
                return;
            }
            mapA0w2.put("action", "SHARE_TIMELINE");
            mapA0w2.put("url", lvkBKL2.A0H());
            A01(bundle, "session_id", stringExtra, mapA0w2);
            LLK llk = (LLK) interfaceC50561OYr;
            C48408N3o c48408N3o = llk.A0f;
            if (c48408N3o != null) {
                NOT.A00().A04(bundle, c48408N3o.A04("SHARE_TIMELINE"), llk.A0g);
                return;
            }
            return;
        }
        if (this instanceof LUV) {
            if (interfaceC50550OYb == null || (lvkBKL = interfaceC50550OYb.BKL()) == null) {
                return;
            }
            if (lvkBKL.A04 == -1) {
                lvkBKL.A0V = true;
            }
            if ((lvkBKL.A0H() == null || lvkBKL.A0H().equals("about:blank")) && (str2 = ((LLK) interfaceC50550OYb).A0n) != null) {
                lvkBKL.A0C(str2);
            } else {
                lvkBKL.A08();
            }
            HashMap mapA0w3 = AnonymousClass001.A0w();
            mapA0w3.put("action", "REFRESH");
            A01(bundle, "url", lvkBKL.A0H(), mapA0w3);
            return;
        }
        if (this instanceof LUU) {
            LUU luu = (LUU) this;
            mapA0w = AnonymousClass001.A0w();
            mapA0w.put("action", "ACTION_REPORT");
            LLK llk2 = (LLK) interfaceC50550OYb;
            mapA0w.put("current_url", llk2.A0l);
            Uri uri = llk2.A09;
            if (uri != null) {
                AbstractC93744aC.A1M(uri, "url", mapA0w);
            }
            LLK llk3 = (LLK) interfaceC50561OYr;
            C48408N3o c48408N3o2 = llk3.A0f;
            if (llk2.A0l != null && c48408N3o2 != null) {
                NOT.A00().A04(bundle, c48408N3o2.A03(llk2.A0l), llk3.A0g);
            }
            LVK lvkBKL3 = interfaceC50550OYb.BKL();
            if (lvkBKL3 != null) {
                File fileA0F = lvkBKL3.A0F();
                if (fileA0F != null) {
                    mapA0w.put("screenshot_uri", fileA0F.getAbsolutePath());
                }
                lvkBKL3.A0P(new C49134NhH(bundle, luu, lvkBKL3, mapA0w));
                return;
            }
        } else {
            if (this instanceof LUY) {
                Intent intentA00 = LUY.A00(context, interfaceC50561OYr, interfaceC50550OYb);
                if (intentA00 != null) {
                    Intent intent3 = interfaceC50561OYr.getIntent();
                    if (intent3 != null && AbstractC44811L6q.A1Z("BrowserLiteIntent.EXTRA_ENABLE_DDV2_IAB_OPEN_EXTERNAL_BROWSER", intent3) && (dataString = intentA00.getDataString()) != null) {
                        intentA00.setData(AbstractC44812L6r.A0D(dataString));
                    }
                    List list = AbstractC48714NMp.A00;
                    ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intentA00, 65536);
                    String str3 = (resolveInfoResolveActivity == null || (activityInfo3 = resolveInfoResolveActivity.activityInfo) == null) ? null : ((PackageItemInfo) activityInfo3).packageName;
                    HashMap mapA0w4 = AnonymousClass001.A0w();
                    mapA0w4.put("action", "ACTION_OPEN_WITH");
                    if (str3 == null) {
                        str3 = XplatRemoteAsset.UNKNOWN;
                    }
                    mapA0w4.put("destination", str3);
                    if (intentA00.getStringExtra("click_id") != null) {
                        mapA0w4.put("click_id", intentA00.getStringExtra("click_id"));
                    }
                    mapA0w4.put("BrowserLiteIntent.EXTRA_IAB_CLICKID_STATUS", intentA00.getStringExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID_STATUS"));
                    if (intentA00.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", false)) {
                        mapA0w4.put("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", "YES");
                    }
                    IabCommonTrait iabCommonTraitA00 = AbstractC48728NNx.A00(intentA00);
                    if (iabCommonTraitA00 != null) {
                        bundle.putParcelable("EXTRA_IAB_CONTEXT", iabCommonTraitA00);
                    }
                    NOT.A00().A07(bundle, mapA0w4);
                    String strReplaceAll = this.A03.toLowerCase(Locale.US).replaceAll(" ", "_");
                    LLK llk4 = (LLK) interfaceC50561OYr;
                    C48408N3o c48408N3o3 = llk4.A0f;
                    if (c48408N3o3 != null) {
                        NOT.A00().A04(bundle, c48408N3o3.A05(strReplaceAll, intentA00.getDataString()), llk4.A0g);
                    }
                    C09a.A00().A09().A0B(context, intentA00);
                    return;
                }
                return;
            }
            if (this instanceof LUT) {
                if (interfaceC50561OYr == null || interfaceC50561OYr.getIntent() == null || (intent2 = (Intent) interfaceC50561OYr.getIntent().getParcelableExtra("extra_app_intent")) == null) {
                    return;
                }
                List list2 = AbstractC48714NMp.A00;
                ResolveInfo resolveInfoResolveActivity2 = context.getPackageManager().resolveActivity(intent2, 65536);
                String str4 = (resolveInfoResolveActivity2 == null || (activityInfo2 = resolveInfoResolveActivity2.activityInfo) == null) ? null : ((PackageItemInfo) activityInfo2).packageName;
                HashMap mapA0w5 = AnonymousClass001.A0w();
                mapA0w5.put("action", "ACTION_LAUNCH_APP");
                if (str4 == null) {
                    str4 = XplatRemoteAsset.UNKNOWN;
                }
                A01(bundle, "destination", str4, mapA0w5);
                AbstractC48714NMp.A02(context, intent2);
                return;
            }
            if (this instanceof LUX) {
                if (interfaceC50561OYr.getIntent() == null || (intent = (Intent) interfaceC50561OYr.getIntent().getParcelableExtra("extra_install_intent")) == null) {
                    return;
                }
                AbstractC44812L6r.A1F(context);
                List list3 = AbstractC48714NMp.A00;
                ResolveInfo resolveInfoResolveActivity3 = context.getPackageManager().resolveActivity(intent, 65536);
                String str5 = (resolveInfoResolveActivity3 == null || (activityInfo = resolveInfoResolveActivity3.activityInfo) == null) ? null : ((PackageItemInfo) activityInfo).packageName;
                HashMap mapA0w6 = AnonymousClass001.A0w();
                mapA0w6.put("action", "ACTION_INSTALL_APP");
                if (str5 == null) {
                    str5 = XplatRemoteAsset.UNKNOWN;
                }
                A01(bundle, "destination", str5, mapA0w6);
                AbstractC48714NMp.A02(context, intent);
                return;
            }
            if (this instanceof LUS) {
                A01(bundle, "action", "ACTION_GO_FORWARD", AnonymousClass001.A0w());
                if (interfaceC50550OYb != null) {
                    interfaceC50550OYb.C6j();
                    return;
                }
                return;
            }
            if (this instanceof LUR) {
                if (N01.A04) {
                    N01 n01 = N01.A03;
                    if (n01 == null) {
                        n01 = new N01();
                        N01.A03 = n01;
                    }
                    n01.A02.clear();
                    n01.A00.setText("");
                    return;
                }
                return;
            }
            if (this instanceof LUQ) {
                HashMap mapA0w7 = AnonymousClass001.A0w();
                mapA0w7.put("action", "bwp_more_options_menu_action");
                A01(bundle, "should_hide_report_website", "true", mapA0w7);
                return;
            }
            boolean z = this instanceof LUP;
            mapA0w = AnonymousClass001.A0w();
            if (z) {
                A01(bundle, "action", "ACTION_GO_BACK", mapA0w);
                if (interfaceC50561OYr != null) {
                    interfaceC50561OYr.C8B(false);
                    return;
                }
                return;
            }
            String str6 = this.A02;
            mapA0w.put("action", str6);
            LVK lvkBKL4 = interfaceC50550OYb.BKL();
            Intent intent4 = interfaceC50561OYr.getIntent();
            if (lvkBKL4 != null) {
                switch (str6.hashCode()) {
                    case -1757774683:
                        str = "ACTION_SHARE_VIA";
                        if (!str6.equals(str) || (c48706NLt = C48706NLt.A08) == null || !c48706NLt.A03()) {
                            strA00 = lvkBKL4.A0H();
                            break;
                        } else {
                            strA00 = c48706NLt.A03.A02;
                            break;
                        }
                    case 26614404:
                        str = "COPY_LINK";
                        if (!str6.equals(str)) {
                            strA00 = lvkBKL4.A0H();
                            break;
                        }
                    case 1796890997:
                        str = "ACTION_SEND_IN_DIRECT";
                        if (!str6.equals(str)) {
                        }
                        break;
                }
                C48706NLt c48706NLt2 = C48706NLt.A08;
                new BrowserMobileConfigFactory((intent4 == null || intent4.getExtras() == null) ? C18N.A0G() : intent4.getExtras());
                new C47661Mm7();
                if (c48706NLt2 != null && strA00 != null) {
                    BTN btn = c48706NLt2.A02;
                    if (btn.A01) {
                        strA00 = AbstractC47078Mbw.A00((NDP) btn.A00, strA00, "", false);
                    }
                }
                mapA0w.put("url", strA00);
            } else {
                strA00 = null;
            }
            LLK llk5 = (LLK) interfaceC50561OYr;
            C48408N3o c48408N3o4 = llk5.A0f;
            if (c48408N3o4 != null) {
                if (intent4 != null) {
                    switch (str6.hashCode()) {
                        case -2063737858:
                            strA002 = ECE.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS);
                            if (str6.equals(strA002)) {
                                notA00 = NOT.A00();
                                iABEventA04 = c48408N3o4.A04(str6);
                                notA00.A04(bundle, iABEventA04, llk5.A0g);
                                break;
                            }
                            break;
                        case -2060589887:
                            strA002 = "SHARE_TIMELINE";
                            if (str6.equals(strA002)) {
                            }
                            break;
                        case -1526215918:
                            if (str6.equals(ECE.A00(240)) && context != null) {
                                AbstractC10200Or.A0B(context, AbstractC93734aB.A0D(C0C4.A04(AbstractC22351AkC.A00(7))));
                                break;
                            }
                            break;
                        case -938231181:
                            strA002 = "SHARE_MESSENGER";
                            if (str6.equals(strA002)) {
                            }
                            break;
                        case 26614404:
                            if (str6.equals("COPY_LINK")) {
                                NOT notA002 = NOT.A00();
                                if (c48408N3o4.A0g) {
                                    long jA00 = C48408N3o.A00(c48408N3o4);
                                    String str7 = c48408N3o4.A0a;
                                    IabCommonTrait iabCommonTrait = c48408N3o4.A0P;
                                    List list4 = c48408N3o4.A0f;
                                    IABCopyLinkEvent iABCopyLinkEvent = new IABCopyLinkEvent(MJe.A08, str7, jA00, jA00);
                                    iABCopyLinkEvent.A01 = strA00;
                                    iABCopyLinkEvent.A00 = iabCommonTrait;
                                    iABCopyLinkEvent.A02 = list4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    iABEvent = iABCopyLinkEvent;
                                } else {
                                    iABEvent = IABEvent.A04;
                                }
                                notA002.A04(bundle, iABEvent, llk5.A0g);
                                mapA0w.put("BrowserLiteIntent.EXTRA_IAB_CLICKID_STATUS", intent4.getStringExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID_STATUS"));
                                String stringExtra2 = intent4.getStringExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID");
                                if (stringExtra2 != null) {
                                    mapA0w.put("click_id", stringExtra2);
                                }
                                if (intent4.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", false)) {
                                    mapA0w.put("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", "YES");
                                }
                                if (!interfaceC50550OYb.BYL()) {
                                    mapA0w.put("BrowserLiteIntent.InstagramExtras.EXTRA_PAGE_TYPE", "BrowserLiteIntent.InstagramExtras.EXTRA_FOLLOWING_PAGE");
                                    break;
                                }
                            }
                            break;
                        case 1803427515:
                            if (str6.equals("REFRESH")) {
                                NOT notA003 = NOT.A00();
                                if (c48408N3o4.A0g) {
                                    long jA002 = C48408N3o.A00(c48408N3o4);
                                    IABRefreshEvent iABRefreshEvent = new IABRefreshEvent(MJe.A0V, c48408N3o4.A0a, jA002, jA002);
                                    iABRefreshEvent.A00 = "overflow_menu";
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    notA00 = notA003;
                                    iABEventA04 = iABRefreshEvent;
                                } else {
                                    notA00 = notA003;
                                    iABEventA04 = IABEvent.A04;
                                }
                                notA00.A04(bundle, iABEventA04, llk5.A0g);
                                break;
                            }
                            break;
                    }
                    mapA0w.put("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID", intent4.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID"));
                }
            } else if (intent4 != null) {
                mapA0w.put("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID", intent4.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID"));
            }
        }
        NOT.A00().A07(bundle, mapA0w);
    }

    public void A03(NLh nLh) {
        ArrayList arrayListA0t = this.A04;
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
            this.A04 = arrayListA0t;
        }
        arrayListA0t.add(nLh);
    }

    public NLh() {
    }
}
