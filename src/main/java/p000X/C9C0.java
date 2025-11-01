package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9C0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9C0 extends A9L {
    public boolean A00;
    public final FbUserSession A01;
    public final boolean A02;
    public final /* synthetic */ C8CV A03;

    public C9C0(FbUserSession fbUserSession, C8CV c8cv, boolean z, boolean z2) {
        this.A03 = c8cv;
        this.A01 = fbUserSession;
        this.A02 = z;
        this.A00 = z2;
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        this.A03.A04(this.A01, th);
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        boolean z = this.A02;
        C8CV c8cv = this.A03;
        if (!z) {
            ((C175338Gh) C1C7.A04(this.A01, 66073)).A00(null);
            return;
        }
        FbUserSession fbUserSession = this.A01;
        InterfaceC22263Aij interfaceC22263AijA01 = c8cv.A01();
        c8cv.A07 = interfaceC22263AijA01;
        interfaceC22263AijA01.CfF(new C175038Fa(fbUserSession, c8cv, this.A00));
    }
}
