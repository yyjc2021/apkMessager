package p000X;

import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import redex.C$StoreFenceHelper;

/* renamed from: X.NBl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48595NBl {
    public static volatile O69 A01 = MBJ.A00;
    public static final Object A00 = AnonymousClass001.A0S();

    public static boolean A00(Context context, Uri uri) {
        String authority = uri.getAuthority();
        boolean z = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", String.valueOf(authority).concat(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."));
            return false;
        }
        if (A01 instanceof MBJ) {
            synchronized (A00) {
                if (!(A01 instanceof MBJ)) {
                    O69 o69 = A01;
                    if (o69 instanceof MBI) {
                        return AnonymousClass001.A1U(((MBI) o69).zza);
                    }
                    throw AnonymousClass001.A0P(AnonymousClass000.A00(35));
                }
                context.getPackageName();
                ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
                if (providerInfoResolveContentProvider != null && SignInWithGoogleFetchHelper.PROVIDER_PACKAGE.equals(((PackageItemInfo) providerInfoResolveContentProvider).packageName)) {
                    try {
                        if ((context.getPackageManager().getApplicationInfo(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 0).flags & 129) != 0) {
                            z = true;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                MBI mbi = new MBI();
                mbi.zza = boolValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A01 = mbi;
            }
        }
        O69 o692 = A01;
        if (o692 instanceof MBI) {
            return AnonymousClass001.A1U(((MBI) o692).zza);
        }
        throw AnonymousClass001.A0P(AnonymousClass000.A00(35));
    }
}
