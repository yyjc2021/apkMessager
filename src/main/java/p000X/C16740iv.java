package p000X;

import android.util.Log;
import com.facebook.soloader.SoLoaderULError;

/* renamed from: X.0iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16740iv implements InterfaceC17550kb {
    @Override // p000X.InterfaceC17550kb
    public boolean Cld(UnsatisfiedLinkError unsatisfiedLinkError, C15G[] c15gArr) {
        if (unsatisfiedLinkError instanceof SoLoaderULError) {
            Log.e("SoLoader", "Checking /data/data missing libraries.");
            boolean z = false;
            for (C15G c15g : c15gArr) {
                if ((c15g instanceof AbstractC258612w) && !(c15g instanceof C11V)) {
                    AbstractC258612w abstractC258612w = (AbstractC258612w) c15g;
                    try {
                        C24190xA[] c24190xAArrA0D = abstractC258612w.A0D();
                        int length = c24190xAArrA0D.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                C24190xA c24190xA = c24190xAArrA0D[i];
                                if (abstractC258612w.A09(c24190xA.A01) == null) {
                                    Log.e("SoLoader", AbstractC10760Rg.A12("Missing ", c24190xA.A01, " from ", abstractC258612w.A06(), ", will force prepare."));
                                    abstractC258612w.A08(2);
                                    z = true;
                                    break;
                                }
                                i++;
                            }
                        }
                    } catch (Exception e) {
                        Log.e("SoLoader", "Encountered an exception while recovering from /data/data failure ", e);
                        return false;
                    }
                }
            }
            if (z) {
                Log.e("SoLoader", "Successfully recovered from /data/data disk failure.");
                return true;
            }
            Log.e("SoLoader", "No libraries missing from unpacking so paths while recovering /data/data failure");
        }
        return false;
    }
}
