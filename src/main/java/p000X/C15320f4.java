package p000X;

import android.util.Log;
import java.io.File;

/* renamed from: X.0f4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15320f4 implements InterfaceC17550kb {
    @Override // p000X.InterfaceC17550kb
    public boolean Cld(UnsatisfiedLinkError unsatisfiedLinkError, C15G[] c15gArr) {
        for (C15G c15g : c15gArr) {
            if (c15g != null && (c15g instanceof AbstractC258612w)) {
                AnonymousClass144 anonymousClass144 = (AnonymousClass144) c15g;
                Log.e("SoLoader", AbstractC10760Rg.A0Z("Waiting on SoSource ", c15g.A06()));
                File file = anonymousClass144.A01;
                try {
                    AbstractC19130nY.A00(file, AnonymousClass001.A0F(file, "dso_lock")).close();
                } catch (Exception e) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Encountered exception during wait for unpacking trying to acquire file lock for ");
                    sbA0k.append(AnonymousClass001.A0Y(anonymousClass144));
                    sbA0k.append(" (");
                    sbA0k.append(file);
                    Log.e("fb-UnpackingSoSource", AnonymousClass001.A0e("): ", sbA0k), e);
                }
            }
        }
        return true;
    }
}
