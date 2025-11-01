package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.common.dextricks.DexStore;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NKI {
    public static final C48358Mzw A00 = new C48358Mzw("GoogleSignInCommon", new String[0]);

    public static Intent A00(Context context, GoogleSignInOptions googleSignInOptions) {
        String packageName = context.getPackageName();
        SignInConfiguration signInConfiguration = new SignInConfiguration();
        C1ZW.A04(packageName);
        signInConfiguration.A01 = packageName;
        signInConfiguration.A00 = googleSignInOptions;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Intent intentA08 = AnonymousClass001.A08("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intentA08.setPackage(context.getPackageName());
        intentA08.setClass(context, SignInHubActivity.class);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(DexStore.CONFIG_FILENAME, signInConfiguration);
        intentA08.putExtra(DexStore.CONFIG_FILENAME, bundleA0G);
        return intentA08;
    }

    public static void A01(Context context) {
        NF5.A00(context).A02();
        Set<L7H> set = L7H.A00;
        synchronized (set) {
        }
        for (L7H l7h : set) {
            if (!(l7h instanceof M8F)) {
                throw AnonymousClass001.A0p();
            }
            InterfaceC50560OYp interfaceC50560OYp = ((M8F) l7h).A09;
            if (interfaceC50560OYp != null) {
                interfaceC50560OYp.DN8();
            }
        }
        C33631cM.A03();
    }
}
