package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.H8c, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35938H8c implements C4LW {
    public final /* synthetic */ EnumC32514FNq A00;
    public final /* synthetic */ InterfaceC36423HSd A01;
    public final /* synthetic */ C34655Gd8 A02;
    public final /* synthetic */ ImmutableMap A03;
    public final /* synthetic */ ImmutableMap A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C35938H8c(EnumC32514FNq enumC32514FNq, InterfaceC36423HSd interfaceC36423HSd, C34655Gd8 c34655Gd8, ImmutableMap immutableMap, ImmutableMap immutableMap2, String str, String str2) {
        this.A02 = c34655Gd8;
        this.A06 = str;
        this.A01 = interfaceC36423HSd;
        this.A03 = immutableMap;
        this.A04 = immutableMap2;
        this.A00 = enumC32514FNq;
        this.A05 = str2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C34655Gd8 c34655Gd8 = this.A02;
        c34655Gd8.A0F.setException(th);
        if (c34655Gd8.A0G) {
            GLP glpA0W = ECI.A0W(c34655Gd8);
            FbUserSession fbUserSession = c34655Gd8.A02;
            glpA0W.A01(this.A00, C34655Gd8.A0J, fbUserSession, th.getMessage(), 1, 0, ECJ.A03(c34655Gd8));
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ImmutableList immutableList = (ImmutableList) obj;
        C24750yX.A0G(immutableList, 0);
        C34655Gd8 c34655Gd8 = this.A02;
        boolean z = c34655Gd8.A0G;
        if (z) {
            ECI.A0W(c34655Gd8).A02(C34655Gd8.A0J);
        }
        c34655Gd8.A0F.set(((C32971FgN) C273418w.A0D(c34655Gd8.A07)).A01(C34655Gd8.A0I, this.A01, immutableList, this.A03, this.A04, this.A06, "null_state_redesign_suggested"));
        if (z) {
            GLP glpA0W = ECI.A0W(c34655Gd8);
            FbUserSession fbUserSession = c34655Gd8.A02;
            FO6 fo6 = C34655Gd8.A0J;
            glpA0W.A01(this.A00, fo6, fbUserSession, this.A05, 0, immutableList.size(), ECJ.A03(c34655Gd8));
        }
    }
}
