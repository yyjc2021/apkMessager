package p000X;

import android.util.Log;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.tigon.tigonhuc.HucClient;
import com.spotify.sdk.android.auth.AuthorizationRequest;
import com.spotify.sdk.android.auth.LoginActivity;
import com.spotify.sdk.android.auth.PKCEInformation;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OFF implements Runnable {
    public static final String __redex_internal_original_name = "LoginActivity$1";
    public final /* synthetic */ AuthorizationRequest A00;
    public final /* synthetic */ C48373N0q A01;
    public final /* synthetic */ LoginActivity A02;
    public final /* synthetic */ String A03;

    public OFF(AuthorizationRequest authorizationRequest, C48373N0q c48373N0q, LoginActivity loginActivity, String str) {
        this.A02 = loginActivity;
        this.A00 = authorizationRequest;
        this.A03 = str;
        this.A01 = c48373N0q;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x01b0: IF  (r3 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:106:?, block:B:74:0x01b0 */
    @Override // java.lang.Runnable
    public void run() {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        C48166Mv8 c48166Mv8A00;
        String strA0e;
        C0FB c0fbA01;
        try {
            AuthorizationRequest authorizationRequest = this.A00;
            PKCEInformation pKCEInformation = authorizationRequest.A00;
            String str = authorizationRequest.A02;
            String str2 = this.A03;
            String str3 = authorizationRequest.A03;
            String str4 = pKCEInformation.A02;
            if (str == null || str.isEmpty()) {
                throw AnonymousClass001.A0L("Client ID cannot be null or empty");
            }
            if (str2 == null || str2.isEmpty()) {
                throw AnonymousClass001.A0L("Authorization code cannot be null or empty");
            }
            if (str3 == null || str3.isEmpty()) {
                throw AnonymousClass001.A0L("Redirect URI cannot be null or empty");
            }
            if (str4 == null || str4.isEmpty()) {
                throw AnonymousClass001.A0L("Code verifier cannot be null or empty");
            }
            try {
                try {
                    httpURLConnection = (HttpURLConnection) AbstractC44812L6r.A17("https://accounts.spotify.com/api/token");
                } catch (IOException e) {
                    e = e;
                    httpURLConnection = null;
                } catch (Throwable th) {
                    throw th;
                }
                try {
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", AbstractC76793hO.A00(5));
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setConnectTimeout(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                    httpURLConnection.setReadTimeout(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                    try {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("grant_type=");
                        sbA0k.append(URLEncoder.encode("authorization_code", "UTF-8"));
                        sbA0k.append("&client_id=");
                        sbA0k.append(URLEncoder.encode(str, "UTF-8"));
                        sbA0k.append("&code=");
                        sbA0k.append(URLEncoder.encode(str2, "UTF-8"));
                        sbA0k.append("&redirect_uri=");
                        sbA0k.append(URLEncoder.encode(str3, "UTF-8"));
                        sbA0k.append("&code_verifier=");
                        strA0e = AnonymousClass001.A0e(URLEncoder.encode(str4, "UTF-8"), sbA0k);
                        c0fbA01 = C0F9.A01(httpURLConnection, 819386171);
                    } catch (Exception e2) {
                        throw C18N.A0r("Failed to encode request parameters", e2);
                    }
                } catch (IOException e3) {
                    e = e3;
                    c48166Mv8A00 = C48166Mv8.A00(AbstractC36434HSp.A00(124), AbstractC10760Rg.A1C("Network error: ", e));
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    this.A02.A00.post(new RunnableC50100OCm(this, c48166Mv8A00));
                }
                try {
                    try {
                        c0fbA01.write(strA0e.getBytes("UTF-8"));
                        c0fbA01.flush();
                        c0fbA01.close();
                        int responseCode = httpURLConnection.getResponseCode();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(responseCode >= 400 ? httpURLConnection.getErrorStream() : C0F9.A00(httpURLConnection, 1701041012), "UTF-8"));
                        try {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                } else {
                                    sbA0k2.append(line);
                                }
                            }
                            String string = sbA0k2.toString();
                            bufferedReader.close();
                            String strA00 = ECE.A00(549);
                            if (string == null || string.trim().isEmpty()) {
                                c48166Mv8A00 = C48166Mv8.A00(strA00, "Empty response body");
                            } else {
                                try {
                                    JSONObject jSONObjectA18 = C18N.A18(string);
                                    if (responseCode == 200) {
                                        String strOptString = jSONObjectA18.optString("access_token", null);
                                        jSONObjectA18.optString("token_type", null);
                                        int iOptInt = jSONObjectA18.optInt("expires_in", 0);
                                        jSONObjectA18.optString("scope", null);
                                        String strOptString2 = jSONObjectA18.optString("refresh_token", null);
                                        if (strOptString == null || strOptString.isEmpty()) {
                                            c48166Mv8A00 = C48166Mv8.A00(strA00, "Missing access_token in response");
                                        } else {
                                            c48166Mv8A00 = new C48166Mv8();
                                            c48166Mv8A00.A05 = true;
                                            c48166Mv8A00.A01 = strOptString;
                                            c48166Mv8A00.A00 = iOptInt;
                                            c48166Mv8A00.A04 = strOptString2;
                                            c48166Mv8A00.A02 = null;
                                            c48166Mv8A00.A03 = null;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        }
                                    } else {
                                        c48166Mv8A00 = C48166Mv8.A00(jSONObjectA18.optString("error", AbstractC22351AkC.A00(8)), jSONObjectA18.optString(TraceFieldType.Error, null));
                                    }
                                } catch (JSONException e4) {
                                    c48166Mv8A00 = C48166Mv8.A00(strA00, AbstractC10760Rg.A1C("Invalid JSON response: ", e4));
                                }
                            }
                            httpURLConnection.disconnect();
                            this.A02.A00.post(new RunnableC50100OCm(this, c48166Mv8A00));
                        } catch (Throwable th2) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th3) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                throw th2;
                            }
                        }
                    } catch (UnsupportedEncodingException e5) {
                        throw C18N.A0r("UTF-8 encoding not supported", e5);
                    }
                } catch (Throwable th4) {
                    try {
                        c0fbA01.close();
                    } catch (Throwable th5) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th4, th5);
                    }
                }
            } catch (Throwable th6) {
                if (httpURLConnection2 == null) {
                    throw th6;
                }
                httpURLConnection2.disconnect();
            }
        } catch (Exception e6) {
            Log.e("com.spotify.sdk.android.auth.LoginActivity", "PKCE token exchange error", e6);
            this.A02.A00.post(new RunnableC50101OCn(this, e6));
        }
    }
}
