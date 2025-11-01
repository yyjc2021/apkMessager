package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GIt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34337GIt {
    public static final C34337GIt A05 = new C34337GIt(new C34088G4e());
    public static final C34337GIt A06;
    public final long A00;
    public final FbUserSession A01;
    public final InterfaceC36402HRc A02;
    public final boolean A03;
    public final boolean A04;

    static {
        C34088G4e c34088G4e = new C34088G4e();
        c34088G4e.A04 = true;
        A06 = new C34337GIt(c34088G4e);
    }

    public C34337GIt(C34088G4e c34088G4e) {
        this.A03 = c34088G4e.A03;
        this.A00 = c34088G4e.A00;
        this.A04 = c34088G4e.A05;
        InterfaceC36402HRc interfaceC36402HRc = c34088G4e.A04 ? InterfaceC36402HRc.A02 : InterfaceC36402HRc.A01;
        this.A02 = c34088G4e.A02.isEmpty() ? interfaceC36402HRc : new C3RR(interfaceC36402HRc, c34088G4e.A02);
        this.A01 = c34088G4e.A01;
    }
}
