package p000X;

import android.util.Log;
import com.facebook.soloader.SoLoaderDSONotFoundError;
import com.facebook.soloader.SoLoaderULError;

/* renamed from: X.0f6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15340f6 implements InterfaceC17550kb {
    @Override // p000X.InterfaceC17550kb
    public boolean Cld(UnsatisfiedLinkError unsatisfiedLinkError, C15G[] c15gArr) {
        if (!(unsatisfiedLinkError instanceof SoLoaderULError) || (unsatisfiedLinkError instanceof SoLoaderDSONotFoundError)) {
            return false;
        }
        String str = ((SoLoaderULError) unsatisfiedLinkError).mSoName;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Reunpacking NonApk UnpackingSoSources due to ");
        sbA0k.append(unsatisfiedLinkError);
        Log.e("SoLoader", AnonymousClass001.A0e(str == null ? "" : AbstractC10760Rg.A0Z(", retrying for specific library ", str), sbA0k));
        for (C15G c15g : c15gArr) {
            if (c15g != null && (c15g instanceof AbstractC258612w) && !(c15g instanceof C11V)) {
                try {
                    Log.e("SoLoader", AbstractC10760Rg.A0Z("Runpacking ", c15g.A06()));
                    c15g.A08(2);
                } catch (Exception e) {
                    Log.e("SoLoader", AbstractC10760Rg.A12("Encountered an exception while reunpacking ", c15g.A06(), " for library ", str, ": "), e);
                    return false;
                }
            }
        }
        return true;
    }
}
