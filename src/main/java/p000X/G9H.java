package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes7.dex */
public final class G9H {
    public final C0M4 A01 = C271818c.A00(3);
    public final C0M4 A00 = AbstractC93744aC.A0G();

    /* JADX WARN: Removed duplicated region for block: B:34:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(Context context, Uri uri) {
        boolean z;
        String str;
        C0NH c0nhA0I;
        String str2;
        if (uri != null) {
            z = "extbrowser".equalsIgnoreCase(uri.getAuthority());
        }
        if (z) {
            C06D.A02(uri);
            String queryParameter = uri.getQueryParameter("url");
            AbstractC93744aC.A17(context);
            if (queryParameter != null && !TextUtils.isEmpty(queryParameter)) {
                try {
                    Uri uriA04 = C0C4.A04(queryParameter);
                    if (uriA04 != null && "https".equalsIgnoreCase(uriA04.getScheme())) {
                        try {
                            ECK.A1K(context, AbstractC93734aB.A0D(uriA04).addCategory("android.intent.category.BROWSABLE"), this.A01);
                            return true;
                        } catch (ActivityNotFoundException e) {
                            e = e;
                            str = "MessengerExtBrowserLauncher";
                            C18960nH.A0K("MessengerExtBrowserLauncher", "maybeOpenInExtBrowser: uri: %s", e, uri.toString());
                            c0nhA0I = C18N.A0I(this.A00);
                            str2 = "Failed to open uri in external browser";
                            c0nhA0I.softReport(str, str2, e);
                            return false;
                        }
                    }
                } catch (SecurityException e2) {
                    e = e2;
                    str = "MessengerExtBrowserLauncher";
                    C18960nH.A0K("MessengerExtBrowserLauncher", "tryParseUri: uri: %s", e, queryParameter);
                    c0nhA0I = C18N.A0I(this.A00);
                    str2 = "Failed to parse uri";
                }
            }
        }
        return false;
    }
}
