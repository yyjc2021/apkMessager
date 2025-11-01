package p000X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.text.TextUtils;
import com.spotify.sdk.android.auth.AuthorizationRequest;
import com.spotify.sdk.android.auth.PKCEInformation;
import redex.C$StoreFenceHelper;

/* renamed from: X.O5x, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49960O5x implements InterfaceC50546OXw {
    public NO3 A00;

    @Override // p000X.InterfaceC50546OXw
    public boolean BVW() {
        return false;
    }

    @Override // p000X.InterfaceC50546OXw
    public boolean DBh(Activity activity, AuthorizationRequest authorizationRequest) {
        C47875Mpk c47875Mpk = new C47875Mpk();
        NO3 no3 = new NO3();
        no3.A00 = activity;
        no3.A01 = authorizationRequest;
        no3.A02 = c47875Mpk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = no3;
        Intent intentA00 = NO3.A00(activity, c47875Mpk);
        if (intentA00 == null) {
            return false;
        }
        intentA00.putExtra("VERSION", 1);
        AuthorizationRequest authorizationRequest2 = no3.A01;
        intentA00.putExtra("CLIENT_ID", authorizationRequest2.A02);
        intentA00.putExtra("REDIRECT_URI", authorizationRequest2.A03);
        intentA00.putExtra("RESPONSE_TYPE", authorizationRequest2.A04);
        intentA00.putExtra("SCOPES", authorizationRequest2.A08);
        intentA00.putExtra("STATE", authorizationRequest2.A05);
        intentA00.putExtra("UTM_SOURCE", "spotify-sdk");
        String str = authorizationRequest2.A01;
        if (TextUtils.isEmpty(str)) {
            str = "android-sdk";
        }
        intentA00.putExtra("UTM_CAMPAIGN", str);
        intentA00.putExtra("UTM_MEDIUM", "android-sdk");
        PKCEInformation pKCEInformation = authorizationRequest2.A00;
        if (pKCEInformation != null) {
            intentA00.putExtra("CODE_CHALLENGE", pKCEInformation.A00);
            intentA00.putExtra("CODE_CHALLENGE_METHOD", pKCEInformation.A01);
        }
        try {
            activity.startActivityForResult(intentA00, 1138);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    @Override // p000X.InterfaceC50546OXw
    public void stop() {
        NO3 no3 = this.A00;
        if (no3 != null) {
            no3.A00.finishActivity(1138);
        }
    }
}
