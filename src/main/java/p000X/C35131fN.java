package p000X;

import android.content.ComponentName;
import android.net.Uri;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.1fN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35131fN {
    public static final Uri A04 = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();
    public final ComponentName A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public C35131fN(ComponentName componentName) {
        this.A01 = null;
        this.A02 = null;
        this.A00 = componentName;
        this.A03 = false;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C35131fN) {
                C35131fN c35131fN = (C35131fN) obj;
                if (!AbstractC94814cG.A01(this.A01, c35131fN.A01) || !AbstractC94814cG.A01(this.A02, c35131fN.A02) || !AbstractC94814cG.A01(this.A00, c35131fN.A00) || this.A03 != c35131fN.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A02, this.A00, 4225, Boolean.valueOf(this.A03)});
    }

    @NeverInline
    public final String toString() {
        String str = this.A01;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.A00;
        C1ZW.A02(componentName);
        return componentName.flattenToString();
    }

    public C35131fN(String str, boolean z) {
        C1ZW.A04(str);
        this.A01 = str;
        C1ZW.A04(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE);
        this.A02 = SignInWithGoogleFetchHelper.PROVIDER_PACKAGE;
        this.A00 = null;
        this.A03 = z;
    }
}
