package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.4Qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91824Qk extends AbstractC90724Lf implements HOt {
    public FbUserSession A00;
    public C4G7 A01;
    public volatile boolean A02;

    @Override // p000X.HOt
    public void AFI() {
        super.A00.AFI();
        if (this.A02) {
            return;
        }
        this.A02 = true;
        AbstractC059703u.A00(new Exception("supplier-clearAllData"));
    }
}
