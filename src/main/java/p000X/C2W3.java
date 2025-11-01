package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;

/* renamed from: X.2W3 */
/* loaded from: classes2.dex */
public final class C2W3 {
    public C2W5 A01;
    public final FbUserSession A03;
    public final HashMap A02 = new HashMap();
    public boolean A00 = false;

    public C2W3(FbUserSession fbUserSession) {
        this.A03 = fbUserSession;
        this.A01 = new C2W5((C4GJ) C1C7.A04(fbUserSession, 16585));
    }
}
