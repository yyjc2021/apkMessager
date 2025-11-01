package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6y2 */
/* loaded from: classes4.dex */
public final class C149636y2 {
    public FbUserSession A01;
    public InterfaceC163027jm A05;
    public C149666y5 A06;
    public InterfaceC12750aj A0B;
    public InterfaceC163017jl A03 = AbstractC149646y3.A00;
    public boolean A0C = false;
    public C113775Vj A02 = null;
    public C22423AlN A04 = null;
    public String A0A = AbstractC149646y3.A01;
    public C142506lZ A09 = null;
    public InterfaceC36410HRk A08 = null;
    public C149686y7 A07 = null;
    public int A00 = 15;

    public final void A00(int i) {
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf != null) {
            this.A00 = numValueOf.intValue();
        } else {
            Preconditions.checkNotNull(numValueOf);
            throw C0RU.createAndThrow();
        }
    }

    public final void A01(FbUserSession fbUserSession) {
        if (fbUserSession != null) {
            this.A01 = fbUserSession;
        } else {
            Preconditions.checkNotNull(fbUserSession);
            throw C0RU.createAndThrow();
        }
    }

    public final void A02(InterfaceC163027jm interfaceC163027jm) {
        if (interfaceC163027jm != null) {
            this.A05 = interfaceC163027jm;
        } else {
            Preconditions.checkNotNull(interfaceC163027jm);
            throw C0RU.createAndThrow();
        }
    }

    @NeverInline
    public final void A03(C149666y5 c149666y5) {
        if (c149666y5 != null) {
            this.A06 = c149666y5;
        } else {
            Preconditions.checkNotNull(c149666y5);
            throw C0RU.createAndThrow();
        }
    }
}
