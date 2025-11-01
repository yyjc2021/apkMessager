package p000X;

import android.net.Uri;
import android.webkit.WebSettings;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class LV9 extends NH4 implements InterfaceC50583Oaz, InterfaceC50582Oay {
    public static Pattern A06;
    public static Pattern A07;
    public static Pattern A08;
    public OZQ A00;
    public C47661Mm7 A01;
    public C48408N3o A02;
    public HashMap A03;
    public Map A04;
    public boolean A05;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "android_chrome";
            case 1:
                return "android_firefox";
            case 2:
                return "android_samsung";
            default:
                return "remove_wv";
        }
    }

    public static final String A01(String str) {
        Pattern patternA0r = A06;
        if (patternA0r == null) {
            patternA0r = Pattern.compile("Chrome/(\\d+\\.\\d+\\.\\d+\\.\\d+)");
            A06 = patternA0r;
        }
        if (patternA0r == null) {
            patternA0r = AbstractC36436HSr.A0r("");
        }
        Matcher matcher = patternA0r.matcher(str);
        return matcher.find() ? matcher.group(1) : "130.0.6723.58";
    }

    private final void A02(String str) {
        C48408N3o c48408N3o;
        OZQ ozq = this.A00;
        if (ozq == null || (c48408N3o = this.A02) == null) {
            return;
        }
        ozq.Ber(c48408N3o.A02(MJR.A28, C0RG.A0C, str));
    }

    private final boolean A03(LVK lvk, String str) {
        WebSettings webSettingsA04;
        String strA01;
        StringBuilder sbA0k;
        String str2;
        String userAgentString = lvk.A04().getUserAgentString();
        C24750yX.A0C(userAgentString);
        Iterator itA12 = AnonymousClass001.A12(this.A04);
        while (true) {
            if (!itA12.hasNext()) {
                break;
            }
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            String[] strArr = (String[]) entryA13.getValue();
            HashMap map = this.A03;
            Object objA0r = map.get(strA0j);
            if (objA0r == null) {
                objA0r = AbstractC36436HSr.A0r(strA0j);
                map.put(strA0j, objA0r);
            }
            if (AbstractC44811L6q.A1Y(str, (Pattern) objA0r)) {
                C24750yX.A0G(strArr, 1);
                for (String str3 : strArr) {
                    if (C24750yX.areEqual(str3, A00(C0RG.A0N))) {
                        C24750yX.A0G(userAgentString, 0);
                        Pattern patternA0r = A08;
                        if (patternA0r == null) {
                            patternA0r = Pattern.compile("\\(Linux; Android .*?; wv\\)");
                            A08 = patternA0r;
                        }
                        if (patternA0r == null) {
                            patternA0r = AbstractC36436HSr.A0r("");
                        }
                        Matcher matcher = patternA0r.matcher(userAgentString);
                        if (matcher.find()) {
                            String strGroup = matcher.group();
                            C24750yX.A0F(strGroup);
                            userAgentString = AbstractC18140lj.A0Y(userAgentString, strGroup, AbstractC18140lj.A0Y(strGroup, "; wv", "; "));
                        }
                        A02("remove_wv");
                    } else {
                        if (C24750yX.areEqual(str3, A00(C0RG.A00))) {
                            C24750yX.A0G(userAgentString, 0);
                            strA01 = A01(userAgentString);
                            A02("android_chrome");
                            sbA0k = AnonymousClass001.A0k();
                            str2 = "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/";
                        } else if (C24750yX.areEqual(str3, A00(C0RG.A01))) {
                            A02("android_firefox");
                            userAgentString = "Mozilla/5.0 (Android 13; Mobile; rv:109.0) Gecko/114.0 Firefox/114.0";
                        } else if (C24750yX.areEqual(str3, A00(C0RG.A0C))) {
                            strA01 = A01(userAgentString);
                            A02("android_samsung");
                            sbA0k = AnonymousClass001.A0k();
                            str2 = "Mozilla/5.0 (Linux; Android 13; SAMSUNG SM-S918B) AppleWebKit/537.36 (KHTML, like Gecko) SamsungBrowser/21.0 Chrome/";
                        }
                        sbA0k.append(str2);
                        sbA0k.append(strA01);
                        userAgentString = AnonymousClass001.A0e(" Mobile Safari/537.36", sbA0k);
                    }
                }
            }
        }
        if (C24750yX.areEqual(userAgentString, lvk.A04().getUserAgentString())) {
            return false;
        }
        M1G m1g = ((LVJ) lvk).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        m1g.stopLoading();
        if (this.A05) {
            WebSettings webSettingsA042 = lvk.A04();
            C24750yX.A0K(webSettingsA042, "null cannot be cast to non-null type com.facebook.browser.lite.webview.BrowserLiteWebViewSettings");
            LJB ljb = (LJB) webSettingsA042;
            MYB myb = ljb.A01;
            AbstractC165627oS.A1R(myb, userAgentString, 1);
            myb.A06 = true;
            myb.A04 = userAgentString;
            userAgentString = myb.A00();
            C24750yX.A0G(userAgentString, 0);
            webSettingsA04 = ljb.A00;
        } else {
            webSettingsA04 = lvk.A04();
        }
        webSettingsA04.setUserAgentString(userAgentString);
        lvk.A0C(str);
        A02("user agent changed");
        return true;
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public boolean shouldInterceptLoadUrl(LVK lvk, String str) {
        C24750yX.A0I(lvk, str);
        return A03(lvk, str);
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public boolean shouldInterceptShouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
        boolean zA0V = C24750yX.A0V(lvk, str);
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36315314287552127L) && this.A02 != null) {
            Uri uriA0F = AbstractC93734aB.A0F(str);
            if (uriA0F.getHost() != null && C24750yX.areEqual(uriA0F.getHost(), "accounts.google.com")) {
                C48408N3o c48408N3o = this.A02;
                if (c48408N3o != null) {
                    String path = uriA0F.getPath();
                    if (path == null) {
                        path = "";
                    }
                    Pattern patternA0r = A07;
                    if (patternA0r == null) {
                        patternA0r = Pattern.compile("^/o/oauth2|^/signin/oauth");
                        A07 = patternA0r;
                    }
                    if (patternA0r == null) {
                        patternA0r = AbstractC36436HSr.A0r("");
                    }
                    if (AbstractC44811L6q.A1Y(path, patternA0r) && c48408N3o.A0g) {
                        c48408N3o.A0h = zA0V;
                    }
                }
                C48408N3o c48408N3o2 = this.A02;
                if (c48408N3o2 != null) {
                    if (C24750yX.A0W("https://accounts.google.com/signin/oauth/error", zA0V ? 1 : 0, C24750yX.A03(uriA0F)) && c48408N3o2.A0g) {
                        c48408N3o2.A0i = zA0V;
                    }
                }
            }
        }
        return A03(lvk, str);
    }
}
