package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.DTy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28304DTy implements InterfaceC30141EAb {
    public int A00;
    public FbUserSession A01;

    private final boolean A00() {
        return ((long) this.A00) >= C18N.A0A(C1DO.A0A, C1CO.A03(), 72624443821917828L);
    }

    @Override // p000X.InterfaceC30141EAb
    public long Atm() {
        if (A00()) {
            return C18N.A0B(C1CO.A03(), 72624443821852291L);
        }
        return 500L;
    }

    @Override // p000X.InterfaceC30141EAb
    public boolean BVt() {
        return A00() && C18N.A1X(C1CO.A03(), 72342968845084026L);
    }

    @Override // p000X.InterfaceC30141EAb
    public boolean BYQ() {
        return A00() && C18N.A1X(C1CO.A03(), 72342968845018489L);
    }

    @Override // p000X.InterfaceC30141EAb
    public boolean BZe() {
        return A00() && C18N.A1X(C1CO.A03(), 72342968844952952L);
    }
}
