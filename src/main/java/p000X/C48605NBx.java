package p000X;

import android.net.Uri;
import redex.C$StoreFenceHelper;

/* renamed from: X.NBx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48605NBx {
    public static final LFu A00;
    public static final LFu A01;
    public static final LFu A02;

    static {
        Uri uri;
        synchronized (AbstractC47532Mjv.class) {
            C06A c06a = AbstractC47532Mjv.A00;
            uri = (Uri) c06a.get("com.google.android.gms.auth_account");
            if (uri == null) {
                uri = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
                c06a.put("com.google.android.gms.auth_account", uri);
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!"".isEmpty()) {
            throw AnonymousClass001.A0P("Cannot set GServices prefix and skip GServices");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MX5 mx5 = new MX5();
        mx5.A00 = uri;
        mx5.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (uri == null) {
            throw AnonymousClass001.A0L("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        mx5.A00("getTokenRefactor__account_data_service_tokenAPI_usable", true);
        PMH pmh = new PMH();
        pmh.A03 = -1;
        if (mx5.A00 == null) {
            throw AnonymousClass001.A0L("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        pmh.A00 = mx5;
        pmh.A02 = "getTokenRefactor__blocked_packages";
        pmh.A01 = "ChNjb20uYW5kcm9pZC52ZW5kaW5nCiBjb20uZ29vZ2xlLmFuZHJvaWQuYXBwcy5tZWV0aW5ncwohY29tLmdvb2dsZS5hbmRyb2lkLmFwcHMubWVzc2FnaW5n";
        pmh.A04 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = pmh;
        mx5.A00("getTokenRefactor__chimera_get_token_evolved", true);
        A01 = mx5.A00("getTokenRefactor__gaul_accounts_api_evolved", false);
        A02 = mx5.A00("getTokenRefactor__gaul_token_api_evolved", false);
        mx5.A00("getTokenRefactor__gms_account_authenticator_evolved", true);
    }
}
