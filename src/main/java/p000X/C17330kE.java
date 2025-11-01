package p000X;

import android.util.Log;
import com.facebook.soloader.SoLoaderULError;
import java.io.File;
import java.util.ArrayList;

/* renamed from: X.0kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17330kE implements InterfaceC17550kb {
    public C15V A00;

    @Override // p000X.InterfaceC17550kb
    public boolean Cld(UnsatisfiedLinkError unsatisfiedLinkError, C15G[] c15gArr) {
        int i;
        C15G c15g;
        if (!(unsatisfiedLinkError instanceof SoLoaderULError)) {
            return false;
        }
        Log.e("SoLoader", "Checking /data/app missing libraries.");
        File fileA0G = AnonymousClass001.A0G(this.A00.AVw().nativeLibraryDir);
        try {
            if (!fileA0G.exists()) {
                for (C15G c15g2 : c15gArr) {
                    if (c15g2 instanceof C11V) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Native library directory ");
                        sbA0k.append(fileA0G);
                        Log.e("SoLoader", AnonymousClass001.A0e(" does not exist, will unpack everything under /data/data.", sbA0k));
                        c15g = c15g2;
                        c15g.A08(0);
                        break;
                    }
                }
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (C15G c15g3 : c15gArr) {
                    if (c15g3 instanceof C11V) {
                        AbstractC258612w abstractC258612w = (AbstractC258612w) c15g3;
                        for (C24190xA c24190xA : abstractC258612w.A0D()) {
                            if (!AnonymousClass001.A1R(fileA0G, c24190xA.A01)) {
                                arrayListA0t.add(c24190xA.A01);
                            }
                        }
                        if (!arrayListA0t.isEmpty()) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Missing libraries from ");
                            sbA0k2.append(fileA0G);
                            sbA0k2.append(": ");
                            AnonymousClass001.A1H(sbA0k2, arrayListA0t);
                            Log.e("SoLoader", AnonymousClass001.A0e(", will run prepare on tbe backup so source", sbA0k2));
                            c15g = abstractC258612w;
                            c15g.A08(0);
                            break;
                        }
                        Log.e("SoLoader", AnonymousClass001.A0Z(fileA0G, "No libraries missing from ", AnonymousClass001.A0k()));
                        return false;
                    }
                }
            }
            for (int i2 = 0; i2 < i; i2++) {
                C15G c15g4 = c15gArr[i2];
                if ((c15g4 instanceof AnonymousClass144) && !(c15g4 instanceof C11V)) {
                    ((AnonymousClass144) c15g4).A00 |= 1;
                }
            }
            Log.e("SoLoader", "Successfully recovered from /data/app disk failure.");
            return true;
        } catch (Exception e) {
            Log.e("SoLoader", "Encountered an exception while recovering from /data/app failure ", e);
            return false;
        }
    }
}
