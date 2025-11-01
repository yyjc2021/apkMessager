package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EY3 extends FFw {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public EY2 A05;
    public EY6 A06;
    public Function A07;
    public Predicate A08;

    @Override // p000X.FFw, p000X.InterfaceC36424HSe
    public void BTM(HMO hmo) {
        super.BTM(hmo);
        this.A06.BTM(null);
        this.A05.BTM(null);
    }

    @Override // p000X.AbstractC35871H5j, p000X.InterfaceC36424HSe
    public void BUY() {
        ((AbstractC35871H5j) this).A00 = -1;
        this.A06.BUY();
        this.A05.BUY();
    }

    @Override // p000X.FFw, p000X.InterfaceC36424HSe
    public void Cw2(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        super.Cw2(immutableList);
        this.A06.Cw2(immutableList);
        this.A05.Cw2(immutableList);
    }
}
