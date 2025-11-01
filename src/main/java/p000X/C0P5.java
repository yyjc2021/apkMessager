package p000X;

import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.0P5 */
/* loaded from: classes.dex */
public final class C0P5 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C0P4 A01;

    public C0P5(FbUserSession fbUserSession, C0P4 c0p4) {
        this.A01 = c0p4;
        this.A00 = fbUserSession;
    }

    public String A00() throws PackageManager.NameNotFoundException {
        String strA00 = C0G4.A00(this.A01.A00.A00);
        if (strA00 == null || !C0G3.A00()) {
            return null;
        }
        return strA00;
    }
}
