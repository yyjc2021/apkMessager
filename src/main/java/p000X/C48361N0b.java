package p000X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.spotify.sdk.android.auth.AuthorizationRequest;
import com.spotify.sdk.android.auth.AuthorizationResponse;
import com.spotify.sdk.android.auth.LoginActivity;
import com.spotify.sdk.android.auth.PKCEInformation;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.N0b, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48361N0b {
    public Activity A00;
    public OSX A01;
    public InterfaceC50546OXw A02;
    public List A03;
    public boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Activity activity, AuthorizationRequest authorizationRequest) {
        boolean z;
        AuthorizationRequest authorizationRequest2 = authorizationRequest;
        Integer num = C0RG.A01;
        boolean zEquals = AbstractC47456MiQ.A00(num).equals(authorizationRequest2.A04);
        boolean zA1S = AnonymousClass001.A1S(NO3.A00(activity, new C47875Mpk()));
        boolean zA01 = NO3.A01(activity);
        if (zA1S) {
            z = zA01 ? false : true;
        }
        if (zEquals && !z) {
            try {
                SecureRandom secureRandom = new SecureRandom();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                int i = 0;
                do {
                    sbA0k.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-._~".charAt(secureRandom.nextInt(66)));
                    i++;
                } while (i < 128);
                String string = sbA0k.toString();
                try {
                    String strA0m = AbstractC44811L6q.A0m(MessageDigest.getInstance("SHA-256").digest(string.getBytes("US-ASCII")));
                    PKCEInformation pKCEInformation = new PKCEInformation();
                    pKCEInformation.A02 = string;
                    pKCEInformation.A00 = strA0m;
                    pKCEInformation.A01 = "S256";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String str = authorizationRequest2.A02;
                    String str2 = authorizationRequest2.A03;
                    HashMap mapA0w = AnonymousClass001.A0w();
                    if (str == null) {
                        throw AnonymousClass001.A0L("Client ID can't be null");
                    }
                    if (str2 == null || str2.length() == 0) {
                        throw AnonymousClass001.A0L("Redirect URI can't be null or empty");
                    }
                    String str3 = authorizationRequest2.A05;
                    String[] strArr = authorizationRequest2.A08;
                    String str4 = authorizationRequest2.A01;
                    if (TextUtils.isEmpty(str4)) {
                        str4 = "android-sdk";
                    }
                    authorizationRequest2 = new AuthorizationRequest(pKCEInformation, num, str, str2, str3, str4, mapA0w, strArr);
                } catch (UnsupportedEncodingException e) {
                    throw C18N.A0r("US-ASCII encoding not supported", e);
                }
            } catch (NoSuchAlgorithmException e2) {
                throw C18N.A0r(AbstractC10760Rg.A1C("Failed to generate PKCE information: ", e2), e2);
            }
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("request", authorizationRequest2);
        Intent intentA0E = C18N.A0E(activity, LoginActivity.class);
        intentA0E.putExtra("EXTRA_AUTH_REQUEST", bundleA0G);
        intentA0E.addFlags(67108864);
        activity.startActivityForResult(intentA0E, 530245);
    }

    public void A01(AuthorizationResponse authorizationResponse) {
        InterfaceC50546OXw interfaceC50546OXw = this.A02;
        this.A04 = false;
        if (interfaceC50546OXw != null) {
            interfaceC50546OXw.stop();
        }
        Object obj = this.A01;
        if (obj == null) {
            Log.w("Spotify Auth Client", "Can't deliver the Spotify Auth response. The listener is null");
            return;
        }
        Activity activity = (Activity) obj;
        Intent intentA03 = AbstractC76803hP.A03();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("response", authorizationResponse);
        intentA03.putExtra("EXTRA_AUTH_RESPONSE", bundleA0G);
        activity.setResult(-1, intentA03);
        activity.finish();
        this.A01 = null;
    }
}
