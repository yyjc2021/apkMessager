package p000X;

import android.net.Uri;
import android.os.Bundle;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LKR extends LKS {
    public final Uri A00;

    public LKR(Uri uri, String str, String str2, String str3, String str4, String str5, String str6) {
        C18P.A1I(str, str2);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID", str);
        bundleA0G.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN", str2);
        bundleA0G.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME", str3);
        bundleA0G.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME", str4);
        bundleA0G.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME", str5);
        bundleA0G.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER", str6);
        bundleA0G.putParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", uri);
        this.A01 = "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL";
        super.A00 = bundleA0G;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if ("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL".length() <= 0) {
            throw AnonymousClass001.A0L("type should not be empty");
        }
        this.A00 = uri;
        if (str.length() <= 0) {
            throw AnonymousClass001.A0L("id should not be empty");
        }
        if (str2.length() <= 0) {
            throw AnonymousClass001.A0L("idToken should not be empty");
        }
    }
}
