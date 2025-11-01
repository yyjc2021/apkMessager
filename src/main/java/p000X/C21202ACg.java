package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ACg, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21202ACg implements InterfaceC162427ii {
    public static final C21202ACg A00 = new C21202ACg();

    @Override // p000X.InterfaceC162427ii
    public void Chz(Uri uri, FbUserSession fbUserSession, C6FQ c6fq, C113955Wf c113955Wf) {
        AbstractC93764aE.A13(fbUserSession, c113955Wf, c6fq);
        C82M c82m = (C82M) c113955Wf.B09(C1297168w.A00);
        if (c82m == null || c82m.A00 == null) {
            c6fq.A0D = "Spotify";
        } else {
            c6fq.A02 = new C186328po("Spotify", (Integer) null, 4);
        }
    }
}
