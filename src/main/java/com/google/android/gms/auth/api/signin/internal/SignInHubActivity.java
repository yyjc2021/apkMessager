package com.google.android.gms.auth.api.signin.internal;

import android.accounts.Account;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.common.dextricks.DexStore;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Semaphore;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C09920Nk;
import p000X.C0DX;
import p000X.C0YQ;
import p000X.C0YU;
import p000X.C1ZW;
import p000X.C48902Ncy;
import p000X.L7H;
import p000X.LLu;
import p000X.NF5;
import p000X.NOG;
import p000X.OGZ;
import redex.C$StoreFenceHelper;

@KeepName
/* loaded from: classes9.dex */
public class SignInHubActivity extends FragmentActivity {
    public static boolean A05;
    public int A00;
    public Intent A01;
    public SignInConfiguration A02;
    public boolean A03 = false;
    public boolean A04;

    private final void A00() {
        C09920Nk c09920NkA00 = C09920Nk.A00(getViewModelStore());
        C48902Ncy c48902Ncy = new C48902Ncy(this);
        if (c09920NkA00.A07()) {
            throw AnonymousClass001.A0P("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw AnonymousClass001.A0P("initLoader must be called on the main thread");
        }
        C0YQ c0yqA01 = c09920NkA00.A01();
        if (c0yqA01 == null) {
            try {
                c09920NkA00.A04();
                SignInHubActivity signInHubActivity = c48902Ncy.A00;
                Set set = L7H.A00;
                synchronized (set) {
                    try {
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                LLu lLu = new LLu();
                lLu.A05 = false;
                ((C0YU) lLu).A02 = false;
                ((C0YU) lLu).A04 = true;
                ((C0YU) lLu).A03 = false;
                ((C0YU) lLu).A00 = signInHubActivity.getApplicationContext();
                lLu.A01 = new Semaphore(0);
                lLu.A00 = set;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Class<?> cls = lLu.getClass();
                if (cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
                    throw AnonymousClass002.A05(lLu, "Object returned from onCreateLoader must not be a non-static inner member class: ", AnonymousClass001.A0k());
                }
                c0yqA01 = new C0YQ(lLu);
                c09920NkA00.A05(c0yqA01);
            } finally {
                c09920NkA00.A02();
            }
        }
        c0yqA01.A02(this, c48902Ncy);
        A05 = false;
    }

    private final void A03(int i) {
        Status status = new Status(i, null);
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("googleSignInStatus", status);
        setResult(0, intentA03);
        finish();
        A05 = false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.A03) {
            return;
        }
        setResult(0);
        if (i == 40962) {
            int intExtra = 8;
            if (intent != null) {
                SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
                if (signInAccount != null && (googleSignInAccount = signInAccount.zbc) != null) {
                    NF5 nf5A00 = NF5.A00(this);
                    GoogleSignInOptions googleSignInOptions = this.A02.A00;
                    synchronized (nf5A00) {
                        NOG nog = nf5A00.A02;
                        C1ZW.A02(googleSignInOptions);
                        String str = googleSignInAccount.A08;
                        NOG.A03(nog, "defaultGoogleSignInAccount", str);
                        C1ZW.A02(googleSignInOptions);
                        String strA0k = AbstractC10760Rg.A0k("googleSignInAccount", ":", str);
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        try {
                            String str2 = googleSignInAccount.A03;
                            if (str2 != null) {
                                jSONObjectA15.put("id", str2);
                            }
                            String str3 = googleSignInAccount.A04;
                            if (str3 != null) {
                                jSONObjectA15.put("tokenId", str3);
                            }
                            String str4 = googleSignInAccount.A05;
                            if (str4 != null) {
                                jSONObjectA15.put("email", str4);
                            }
                            String str5 = googleSignInAccount.A06;
                            if (str5 != null) {
                                jSONObjectA15.put("displayName", str5);
                            }
                            String str6 = googleSignInAccount.A09;
                            if (str6 != null) {
                                jSONObjectA15.put("givenName", str6);
                            }
                            String str7 = googleSignInAccount.A0A;
                            if (str7 != null) {
                                jSONObjectA15.put("familyName", str7);
                            }
                            Uri uri = googleSignInAccount.A02;
                            if (uri != null) {
                                AbstractC44814L6t.A1R(uri, "photoUrl", jSONObjectA15);
                            }
                            String str8 = googleSignInAccount.A07;
                            if (str8 != null) {
                                jSONObjectA15.put("serverAuthCode", str8);
                            }
                            jSONObjectA15.put("expirationTime", googleSignInAccount.A01);
                            jSONObjectA15.put("obfuscatedIdentifier", googleSignInAccount.A08);
                            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                            List list = googleSignInAccount.A0B;
                            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
                            Arrays.sort(scopeArr, OGZ.A00);
                            for (Scope scope : scopeArr) {
                                jSONArrayA12.put(scope.A01);
                            }
                            jSONObjectA15.put("grantedScopes", jSONArrayA12);
                            jSONObjectA15.remove("serverAuthCode");
                            NOG.A03(nog, strA0k, jSONObjectA15.toString());
                            String strA0k2 = AbstractC10760Rg.A0k("googleSignInOptions", ":", str);
                            JSONObject jSONObjectA152 = AnonymousClass001.A15();
                            try {
                                JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
                                ArrayList arrayList = googleSignInOptions.A08;
                                Collections.sort(arrayList, GoogleSignInOptions.A0I);
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    jSONArrayA122.put(((Scope) it.next()).A01);
                                }
                                jSONObjectA152.put("scopes", jSONArrayA122);
                                Account account = googleSignInOptions.A00;
                                if (account != null) {
                                    jSONObjectA152.put("accountName", account.name);
                                }
                                jSONObjectA152.put("idTokenRequested", googleSignInOptions.A05);
                                jSONObjectA152.put("forceCodeForRefreshToken", googleSignInOptions.A0A);
                                jSONObjectA152.put("serverAuthRequested", googleSignInOptions.A09);
                                String str9 = googleSignInOptions.A01;
                                if (!TextUtils.isEmpty(str9)) {
                                    jSONObjectA152.put("serverClientId", str9);
                                }
                                String str10 = googleSignInOptions.A02;
                                if (!TextUtils.isEmpty(str10)) {
                                    jSONObjectA152.put("hostedDomain", str10);
                                }
                                NOG.A03(nog, strA0k2, jSONObjectA152.toString());
                                nf5A00.A00 = googleSignInAccount;
                                nf5A00.A01 = googleSignInOptions;
                            } catch (JSONException e) {
                                throw AnonymousClass001.A0U(e);
                            }
                        } catch (JSONException e2) {
                            throw AnonymousClass001.A0U(e2);
                        }
                    }
                    intent.removeExtra("signInAccount");
                    intent.putExtra("googleSignInAccount", googleSignInAccount);
                    this.A04 = true;
                    this.A00 = i2;
                    this.A01 = intent;
                    A00();
                    return;
                }
                if (intent.hasExtra("errorCode") && (intExtra = intent.getIntExtra("errorCode", 8)) == 13) {
                    intExtra = 12501;
                }
            }
            A03(intExtra);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        int iA00 = C0DX.A00(-1639906415);
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            A03(12500);
            i = -1030414423;
        } else if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            A03(12500);
            i = -677715940;
        } else {
            boolean zEquals = action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN");
            if (zEquals || action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
                Bundle bundleExtra = intent.getBundleExtra(DexStore.CONFIG_FILENAME);
                if (bundleExtra == null) {
                    Log.e("AuthSignInClient", "Activity started with no configuration.");
                    setResult(0);
                    finish();
                    i = -1680183990;
                } else {
                    SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable(DexStore.CONFIG_FILENAME);
                    if (signInConfiguration == null) {
                        Log.e("AuthSignInClient", "Activity started with invalid configuration.");
                        setResult(0);
                        finish();
                        i = -1174643578;
                    } else {
                        this.A02 = signInConfiguration;
                        if (bundle != null) {
                            boolean z = bundle.getBoolean("signingInGoogleApiClients");
                            this.A04 = z;
                            if (z) {
                                this.A00 = bundle.getInt("signInResultCode");
                                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                                if (intent2 == null) {
                                    Log.e("AuthSignInClient", "Sign in result data cannot be null");
                                    setResult(0);
                                    finish();
                                    i = -541711958;
                                } else {
                                    this.A01 = intent2;
                                    A00();
                                    i = -812549903;
                                }
                            } else {
                                i = -1067329039;
                            }
                        } else if (A05) {
                            setResult(0);
                            A03(12502);
                            i = -1314743039;
                        } else {
                            A05 = true;
                            Intent intentA08 = AnonymousClass001.A08(action);
                            intentA08.setPackage(zEquals ? SignInWithGoogleFetchHelper.PROVIDER_PACKAGE : getPackageName());
                            intentA08.putExtra(DexStore.CONFIG_FILENAME, this.A02);
                            try {
                                startActivityForResult(intentA08, 40962);
                            } catch (ActivityNotFoundException unused) {
                                this.A03 = true;
                                Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
                                A03(17);
                            }
                            i = 1417466859;
                        }
                    }
                }
            } else {
                Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
                finish();
                i = -417818207;
            }
        }
        C0DX.A07(i, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int iA00 = C0DX.A00(641151584);
        super.onDestroy();
        A05 = false;
        C0DX.A07(489646596, iA00);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.A04);
        if (this.A04) {
            bundle.putInt("signInResultCode", this.A00);
            bundle.putParcelable("signInResultData", this.A01);
        }
    }
}
