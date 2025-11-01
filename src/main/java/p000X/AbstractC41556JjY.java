package p000X;

import android.content.Context;
import java.security.GeneralSecurityException;

/* renamed from: X.JjY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41556JjY {
    public static C46921MWk A00;
    public static final Object A01 = AnonymousClass001.A0S();

    public static final C46921MWk A00(Context context) {
        C46921MWk c46921MWkA00;
        synchronized (A01) {
            c46921MWkA00 = A00;
            if (c46921MWkA00 != null) {
                C39705ItX.A00.mo0d("MasterKeyProvider", "Returning cached MasterKey");
            } else {
                C39705ItX c39705ItX = C39705ItX.A00;
                c39705ItX.mo3i("MasterKeyProvider", "Creating new MasterKey for context");
                try {
                    C48387N1z c48387N1z = new C48387N1z(context);
                    c48387N1z.A01(C0RG.A00);
                    c46921MWkA00 = Ma0.A00(c48387N1z);
                    A00 = c46921MWkA00;
                    AbstractC42362K4q.A02(c39705ItX, c46921MWkA00, "Successfully created MasterKey: ", "MasterKeyProvider", AnonymousClass001.A0k());
                } catch (GeneralSecurityException e) {
                    c39705ItX.mo2e("MasterKeyProvider", "Failed to create MasterKey", e);
                    throw e;
                }
            }
        }
        return c46921MWkA00;
    }
}
