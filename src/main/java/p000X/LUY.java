package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.browser.lite.crossapp.BrowserMobileConfigFactory;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.iabadscontext.ShopsExtensionData;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class LUY extends NLh {
    public static C47661Mm7 A00;

    public LUY() {
        super("ACTION_OPEN_WITH");
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A00(Context context, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb) throws UnsupportedEncodingException {
        Map map;
        ShopsExtensionData shopsExtensionData;
        String str;
        Intent intent = interfaceC50561OYr.getIntent();
        Intent intentA03 = null;
        if (intent != null) {
            String stringExtra = interfaceC50550OYb.BYL() ? intent.getStringExtra("BrowserLiteIntent.OPEN_WITH_URL") : null;
            LVK lvkBKL = interfaceC50550OYb.BKL();
            if (lvkBKL != null) {
                C48706NLt c48706NLt = C48706NLt.A08;
                if (c48706NLt != null && c48706NLt.A03()) {
                    stringExtra = c48706NLt.A03.A02;
                } else if (stringExtra == null) {
                    stringExtra = lvkBKL.A0H();
                }
                if (lvkBKL.A0a) {
                    stringExtra = lvkBKL.A0P;
                }
                if (stringExtra != null) {
                    String stringExtra2 = intent.getStringExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID");
                    boolean booleanExtra = intent.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", false);
                    if (stringExtra2 != null) {
                        String stringExtra3 = intent.getStringExtra("BrowserLiteIntent.EXTRA_BROWSER_APP_SURFACE");
                        if (("BrowserLiteIntent.BrowserAppSurfaceExtras.FB4A".equals(stringExtra3) || ("BrowserLiteIntent.BrowserAppSurfaceExtras.IG4A".equals(stringExtra3) && !interfaceC50550OYb.BYL())) && booleanExtra) {
                            stringExtra = AbstractC22356AkH.A0A(AbstractC44811L6q.A03(stringExtra), "fbclid", stringExtra2).toString();
                        }
                    }
                    C48706NLt c48706NLt2 = C48706NLt.A08;
                    new BrowserMobileConfigFactory((interfaceC50561OYr.getIntent() == null || interfaceC50561OYr.getIntent().getExtras() == null) ? C18N.A0G() : interfaceC50561OYr.getIntent().getExtras());
                    A00 = new C47661Mm7();
                    if (c48706NLt2 != null) {
                        BTN btn = c48706NLt2.A02;
                        if (btn.A01 && stringExtra != null) {
                            stringExtra = AbstractC47078Mbw.A00((NDP) btn.A00, stringExtra, "", false);
                        }
                    }
                    IabCommonTrait iabCommonTraitA00 = AbstractC48728NNx.A00(intent);
                    if (iabCommonTraitA00 != null && (iabCommonTraitA00 instanceof IABAdsContext) && (shopsExtensionData = ((IABAdsContext) iabCommonTraitA00).A0B) != null && (str = shopsExtensionData.A04) != null) {
                        stringExtra = str;
                    }
                    if (stringExtra != null && iabCommonTraitA00 != null && (iabCommonTraitA00 instanceof IABAdsContext)) {
                        IABAdsContext iABAdsContext = (IABAdsContext) iabCommonTraitA00;
                        Set set = NQ1.A05;
                        C24750yX.A0G(iABAdsContext, 1);
                        boolean zEquals = false;
                        if (!AbstractC18130li.A0V(stringExtra, "whatsapp://send", false)) {
                            Uri uriA0F = AbstractC93734aB.A0F(stringExtra);
                            String host = uriA0F.getHost();
                            String path = uriA0F.getPath();
                            if (host != null && host.length() != 0) {
                                if (!host.equals("wa.me")) {
                                    zEquals = host.equals("api.whatsapp.com");
                                } else if (path == null || path.length() == 0 || !AbstractC18130li.A0V(path, "message", false)) {
                                    zEquals = true;
                                }
                            }
                            if (zEquals && (map = iABAdsContext.A0S) != null) {
                                Uri uriA0F2 = AbstractC93734aB.A0F(stringExtra);
                                String queryParameter = uriA0F2.getQueryParameter("phone");
                                if (C24750yX.areEqual(uriA0F2.getHost(), "wa.me")) {
                                    List<String> pathSegments = uriA0F2.getPathSegments();
                                    C24750yX.A0C(pathSegments);
                                    if (!pathSegments.isEmpty()) {
                                        queryParameter = AbstractC44811L6q.A0i(uriA0F2.getPathSegments(), 0);
                                    }
                                }
                                String strA01 = "";
                                if (queryParameter != null) {
                                    try {
                                        String strDecode = URLDecoder.decode(queryParameter, "UTF-8");
                                        C24750yX.A0F(strDecode);
                                        strA01 = AbstractC22352AkD.A0y("\\D+").A01(strDecode, "");
                                    } catch (Exception unused) {
                                    }
                                }
                                String strA0c = AnonymousClass001.A0c(strA01, map);
                                if (strA0c != null) {
                                    stringExtra = C24750yX.A03(AbstractC22356AkH.A0A(uriA0F2.buildUpon(), "token", strA0c));
                                }
                            }
                        }
                    }
                    intentA03 = AbstractC76803hP.A03();
                    intentA03.setAction("android.intent.action.VIEW");
                    intentA03.setData(AbstractC44812L6r.A0D(stringExtra));
                    intentA03.putExtra("click_id", stringExtra2);
                    intentA03.putExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID_STATUS", intent.getStringExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID_STATUS"));
                    intentA03.putExtra("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", booleanExtra);
                    Uri data = intentA03.getData();
                    if (data != null && data.getHost() != null && Pattern.matches(".*facebook\\.com", data.getHost()) && context != null && data.getHost() != null && data.getPath() != null) {
                        data.getPath();
                    }
                }
            }
        }
        return intentA03;
    }
}
