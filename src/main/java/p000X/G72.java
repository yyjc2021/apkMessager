package p000X;

import android.content.Intent;
import android.net.Uri;

/* loaded from: classes7.dex */
public final class G72 {
    /* JADX WARN: Removed duplicated region for block: B:68:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final BTH A00(Intent intent, C23951BSo c23951BSo) {
        String stringExtra;
        Long lA0c;
        Long lA0c2;
        String stringExtra2;
        String stringExtra3;
        long longExtra;
        Uri uriA04 = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("extra_launch_uri");
            if (stringExtra != null) {
                uriA04 = C0C4.A04(stringExtra);
            }
        } else {
            stringExtra = null;
        }
        if (intent == null || (lA0c = Long.valueOf((longExtra = intent.getLongExtra("app_id", -1L)))) == null || longExtra == -1) {
            String str = c23951BSo.A01;
            lA0c = null;
            if (str != null) {
                try {
                    lA0c = C18O.A0c(str);
                } catch (NumberFormatException unused) {
                }
            }
        }
        if (uriA04 != null) {
            String queryParameter = uriA04.getQueryParameter("dso_id");
            lA0c2 = null;
            if (queryParameter != null) {
                try {
                    lA0c2 = C18O.A0c(queryParameter);
                } catch (NumberFormatException unused2) {
                }
                if (lA0c2 == null) {
                    String str2 = c23951BSo.A00;
                    lA0c2 = null;
                    if (str2 != null) {
                        try {
                            lA0c2 = C18O.A0c(str2);
                        } catch (NumberFormatException unused3) {
                        }
                    }
                }
            }
        }
        if (intent == null || (stringExtra2 = intent.getStringExtra(AbstractC44809L6o.A00(12))) == null) {
            stringExtra2 = c23951BSo.A03;
        }
        if (intent == null || (stringExtra3 = intent.getStringExtra(AbstractC44809L6o.A00(496))) == null) {
            stringExtra3 = c23951BSo.A02;
        }
        return new BTH(lA0c2, lA0c, stringExtra2, stringExtra3, stringExtra);
    }
}
