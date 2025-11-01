package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.IXw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38759IXw extends KAT {
    public FbUserSession A00;
    public final C273418w A01 = C273318u.A00(100932);

    @Override // p000X.InterfaceC44611KzV
    public C119495kE AKu() {
        C35180Glu c35180Glu = (C35180Glu) C273418w.A0D(this.A01);
        if (this.A00 != null) {
            return c35180Glu.ALp();
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44611KzV
    public AbstractC32131EzV AKv(String str) {
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            return ((C32979Fga) C1C7.A05(fbUserSession, 100931)).A00(str);
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44611KzV
    public AbstractC32132EzW AKw(String str) {
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            return ((C32979Fga) C1C7.A05(fbUserSession, 100931)).A01(str);
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44211Kst AKz() {
        InterfaceC44211Kst interfaceC44211Kst = (InterfaceC44211Kst) AbstractC36440HSv.A0e();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            return new C42333K3m(interfaceC44211Kst, new C42334K3n(fbUserSession));
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }
}
