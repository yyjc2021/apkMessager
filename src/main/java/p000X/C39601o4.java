package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1o4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39601o4 implements InterfaceC90574Ko {
    public final FbUserSession A05;
    public final C273418w A01 = C273518x.A00(163937);
    public final C273418w A03 = C273518x.A00(67831);
    public final C273418w A00 = C273518x.A00(68127);
    public final C39611o5 A04 = new C39611o5();
    public final C273418w A02 = C273518x.A00(67227);

    public C39601o4(FbUserSession fbUserSession) {
        this.A05 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        C0M4 c0m4 = this.A03.A00;
        if (((Boolean) ((C40121p0) c0m4.get()).A01.getValue()).booleanValue()) {
            return ((C35701gQ) this.A01.A00.get()).A02(this.A05) || ((C16390h0) ((C40141p4) this.A00.A00.get()).A01.getValue()).A4W || ((Boolean) ((C40121p0) c0m4.get()).A02.getValue()).booleanValue();
        }
        return false;
    }
}
