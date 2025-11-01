package com.spotify.sdk.android.auth;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.orca.R$layout.C01932;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p000X.AbstractC47456MiQ;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C47875Mpk;
import p000X.C48361N0b;
import p000X.C48373N0q;
import p000X.C49960O5x;
import p000X.C49961O5y;
import p000X.InterfaceC50546OXw;
import p000X.NO3;
import p000X.OFF;
import p000X.OSX;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class LoginActivity extends Activity implements OSX {
    public final Handler A00;
    public final C48361N0b A01;
    public final ExecutorService A02;

    public LoginActivity() {
        C48361N0b c48361N0b = new C48361N0b();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        c48361N0b.A03 = arrayListA0t;
        c48361N0b.A00 = this;
        arrayListA0t.add(new C49960O5x());
        arrayListA0t.add(new C49961O5y());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c48361N0b;
        this.A02 = Executors.newSingleThreadExecutor();
        this.A00 = AnonymousClass001.A09();
    }

    private AuthorizationRequest A00() {
        Bundle bundleExtra = getIntent().getBundleExtra("EXTRA_AUTH_REQUEST");
        if (bundleExtra == null) {
            return null;
        }
        return (AuthorizationRequest) bundleExtra.getParcelable("request");
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Integer num;
        String stringExtra;
        super.onActivityResult(i, i2, intent);
        if (i == 1138) {
            C48373N0q c48373N0q = new C48373N0q();
            if (i2 != -2) {
                if (i2 == -1) {
                    BaseBundle baseBundle = (BaseBundle) intent.getParcelableExtra("REPLY");
                    if (baseBundle != null) {
                        String string = baseBundle.getString("RESPONSE_TYPE", XplatRemoteAsset.UNKNOWN);
                        c48373N0q.A06 = baseBundle.getString("STATE", null);
                        if (string.equals("code")) {
                            String string2 = baseBundle.getString("AUTHORIZATION_CODE");
                            AuthorizationRequest authorizationRequestA00 = A00();
                            if (authorizationRequestA00 != null && authorizationRequestA00.A04.equals(AbstractC47456MiQ.A00(C0RG.A01))) {
                                if (authorizationRequestA00.A00 == null) {
                                    throw AnonymousClass001.A0P("Exchanging the code for a token requires PKCE parameters");
                                }
                                this.A02.execute(new OFF(authorizationRequestA00, c48373N0q, this, string2));
                                return;
                            }
                            c48373N0q.A01 = C0RG.A00;
                            c48373N0q.A03 = string2;
                        } else if (string.equals("token")) {
                            String string3 = baseBundle.getString("ACCESS_TOKEN");
                            int i3 = baseBundle.getInt("EXPIRES_IN");
                            c48373N0q.A01 = C0RG.A01;
                            c48373N0q.A02 = string3;
                            c48373N0q.A00 = i3;
                        } else {
                            num = C0RG.A0Y;
                        }
                        C48361N0b c48361N0b = this.A01;
                        c48361N0b.A01 = this;
                        c48361N0b.A01(c48373N0q.A00());
                    }
                    c48373N0q.A01 = C0RG.A0C;
                    stringExtra = "Missing response data";
                } else {
                    num = C0RG.A0N;
                }
                c48373N0q.A01 = num;
                C48361N0b c48361N0b2 = this.A01;
                c48361N0b2.A01 = this;
                c48361N0b2.A01(c48373N0q.A00());
            }
            c48373N0q.A01 = C0RG.A0C;
            if (intent == null) {
                stringExtra = "Invalid message format";
            } else {
                stringExtra = intent.getStringExtra("ERROR");
                if (stringExtra == null) {
                    stringExtra = "Unknown error";
                }
            }
            c48373N0q.A04 = stringExtra;
            C48361N0b c48361N0b22 = this.A01;
            c48361N0b22.A01 = this;
            c48361N0b22.A01(c48373N0q.A00());
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws PackageManager.NameNotFoundException {
        int iA00 = C0DX.A00(-857946363);
        super.onCreate(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0126);
        AuthorizationRequest authorizationRequestA00 = A00();
        C48361N0b c48361N0b = this.A01;
        c48361N0b.A01 = this;
        if (getCallingActivity() == null) {
            Log.e("com.spotify.sdk.android.auth.LoginActivity", "Can't use LoginActivity with a null caller. Possible reasons: calling activity has a singleInstance mode or LoginActivity is in a singleInstance/singleTask mode");
        } else {
            if (authorizationRequestA00 != null) {
                if (bundle == null) {
                    authorizationRequestA00.A00().toString();
                    if (!c48361N0b.A04) {
                        c48361N0b.A04 = true;
                        boolean zEquals = AbstractC47456MiQ.A00(C0RG.A01).equals(authorizationRequestA00.A04);
                        PKCEInformation pKCEInformation = authorizationRequestA00.A00;
                        boolean zA1S = AnonymousClass001.A1S(pKCEInformation);
                        if (zEquals && zA1S) {
                            Activity activity = c48361N0b.A00;
                            boolean zA1S2 = AnonymousClass001.A1S(NO3.A00(activity, new C47875Mpk()));
                            boolean zA01 = NO3.A01(activity);
                            if (!zA1S2 || zA01) {
                                String str = authorizationRequestA00.A02;
                                Integer num = C0RG.A00;
                                String str2 = authorizationRequestA00.A03;
                                HashMap mapA0w = AnonymousClass001.A0w();
                                if (str == null) {
                                    throw AnonymousClass001.A0L("Client ID can't be null");
                                }
                                if (str2 == null || str2.length() == 0) {
                                    throw AnonymousClass001.A0L("Redirect URI can't be null or empty");
                                }
                                String str3 = authorizationRequestA00.A05;
                                String[] strArr = authorizationRequestA00.A08;
                                String str4 = authorizationRequestA00.A01;
                                if (TextUtils.isEmpty(str4)) {
                                    str4 = "android-sdk";
                                }
                                authorizationRequestA00 = new AuthorizationRequest(pKCEInformation, num, str, str2, str3, str4, mapA0w, strArr);
                            }
                        }
                        Iterator it = c48361N0b.A03.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            InterfaceC50546OXw interfaceC50546OXw = (InterfaceC50546OXw) it.next();
                            if (interfaceC50546OXw.DBh(c48361N0b.A00, authorizationRequestA00)) {
                                c48361N0b.A02 = interfaceC50546OXw;
                                break;
                            }
                            interfaceC50546OXw.stop();
                        }
                    }
                }
                C0DX.A07(1913658205, iA00);
            }
            Log.e("com.spotify.sdk.android.auth.LoginActivity", "No authorization request");
            setResult(0);
        }
        finish();
        C0DX.A07(1913658205, iA00);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(43982237);
        C48361N0b c48361N0b = this.A01;
        if (c48361N0b.A04) {
            c48361N0b.A04 = false;
            InterfaceC50546OXw interfaceC50546OXw = c48361N0b.A02;
            if (interfaceC50546OXw != null) {
                interfaceC50546OXw.stop();
            }
            Object obj = c48361N0b.A01;
            if (obj != null) {
                Log.w("com.spotify.sdk.android.auth.LoginActivity", "Spotify Auth cancelled due to LoginActivity being finished");
                ((Activity) obj).setResult(0);
                c48361N0b.A01 = null;
            }
        }
        c48361N0b.A01 = null;
        ExecutorService executorService = this.A02;
        if (executorService != null) {
            executorService.shutdown();
        }
        super.onDestroy();
        C0DX.A07(-1582391288, iA00);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) throws NumberFormatException {
        Integer num;
        AuthorizationResponse authorizationResponse;
        String str;
        Integer num2;
        C48361N0b c48361N0b;
        InterfaceC50546OXw interfaceC50546OXw;
        AuthorizationRequest authorizationRequestA00 = A00();
        super.onNewIntent(intent);
        Uri data = intent.getData();
        if (data != null && (interfaceC50546OXw = (c48361N0b = this.A01).A02) != null) {
            interfaceC50546OXw.stop();
            c48361N0b.A02 = null;
        }
        String strDecode = null;
        String str2 = null;
        int i = 0;
        String queryParameter = null;
        if (data == null) {
            num = C0RG.A0N;
        } else {
            String queryParameter2 = data.getQueryParameter("error");
            if (queryParameter2 != null) {
                queryParameter = data.getQueryParameter("state");
                str2 = queryParameter2;
                num = C0RG.A0C;
            } else {
                String queryParameter3 = data.getQueryParameter("code");
                if (queryParameter3 != null) {
                    queryParameter = data.getQueryParameter("state");
                    strDecode = queryParameter3;
                    num = C0RG.A00;
                } else {
                    String encodedFragment = data.getEncodedFragment();
                    if (encodedFragment != null && encodedFragment.length() > 0) {
                        String strDecode2 = null;
                        String strDecode3 = null;
                        for (String str3 : encodedFragment.split("&")) {
                            String[] strArrSplit = str3.split(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                            if (strArrSplit.length == 2) {
                                if (strArrSplit[0].startsWith("access_token")) {
                                    strDecode2 = Uri.decode(strArrSplit[1]);
                                }
                                if (strArrSplit[0].startsWith("state")) {
                                    strDecode3 = Uri.decode(strArrSplit[1]);
                                }
                                if (strArrSplit[0].startsWith("expires_in")) {
                                    strDecode = Uri.decode(strArrSplit[1]);
                                }
                            }
                        }
                        if (strDecode != null) {
                            try {
                                i = Integer.parseInt(strDecode);
                            } catch (NumberFormatException unused) {
                            }
                        }
                        authorizationResponse = new AuthorizationResponse(C0RG.A01, null, strDecode2, strDecode3, null, null, i);
                        if (authorizationResponse.A01 == C0RG.A00 && authorizationRequestA00 != null) {
                            str = authorizationRequestA00.A04;
                            num2 = C0RG.A01;
                            if (str.equals(AbstractC47456MiQ.A00(num2)) && authorizationRequestA00.A00 != null) {
                                C48373N0q c48373N0q = new C48373N0q();
                                c48373N0q.A01 = num2;
                                c48373N0q.A06 = authorizationResponse.A06;
                                this.A02.execute(new OFF(authorizationRequestA00, c48373N0q, this, authorizationResponse.A03));
                                return;
                            }
                        }
                        this.A01.A01(authorizationResponse);
                    }
                    num = C0RG.A0Y;
                }
            }
        }
        authorizationResponse = new AuthorizationResponse(num, strDecode, null, queryParameter, str2, null, 0);
        if (authorizationResponse.A01 == C0RG.A00) {
            str = authorizationRequestA00.A04;
            num2 = C0RG.A01;
            if (str.equals(AbstractC47456MiQ.A00(num2))) {
                C48373N0q c48373N0q2 = new C48373N0q();
                c48373N0q2.A01 = num2;
                c48373N0q2.A06 = authorizationResponse.A06;
                this.A02.execute(new OFF(authorizationRequestA00, c48373N0q2, this, authorizationResponse.A03));
                return;
            }
        }
        this.A01.A01(authorizationResponse);
    }

    @Override // android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1388797185);
        super.onResume();
        C48361N0b c48361N0b = this.A01;
        InterfaceC50546OXw interfaceC50546OXw = c48361N0b.A02;
        if (interfaceC50546OXw != null && interfaceC50546OXw.BVW()) {
            c48361N0b.A01(new AuthorizationResponse(C0RG.A0N, null, null, null, null, null, 0));
        }
        C0DX.A07(-1866030464, iA00);
    }
}
