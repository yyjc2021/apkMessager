package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class DN3 implements InterfaceC30144EAe {
    public final /* synthetic */ C27809D5j A00;
    public final /* synthetic */ B60 A01;

    public DN3(C27809D5j c27809D5j, B60 b60) {
        this.A01 = b60;
        this.A00 = c27809D5j;
    }

    @Override // p000X.InterfaceC30144EAe
    public /* synthetic */ void Bzq(C122265pH c122265pH, MigColorScheme migColorScheme) {
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0052  */
    @Override // p000X.InterfaceC30144EAe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CAO(C122265pH c122265pH) {
        String str;
        C24750yX.A0G(c122265pH, 0);
        B60 b60 = this.A01;
        C477828k c477828k = b60.A04;
        if (c477828k == null) {
            str = "friendRequestsRepository";
        } else {
            ImmutableList immutableListA02 = c477828k.A02();
            C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(b60.A0L);
            str = "fbUserSession";
            if (b60.A02 != null) {
                String str2 = c122265pH.A06;
                c22833AsRA0R.A01(Long.parseLong(str2), immutableListA02.indexOf(c122265pH));
                if (b60.mView != null) {
                    C37601jo c37601joA0W = AbstractC22357AkI.A0W(b60.A0K);
                    if (b60.A02 != null) {
                        if (AbstractC22364AkP.A1G(c37601joA0W)) {
                            C27809D5j c27809D5j = this.A00;
                            EnumC131656Hr enumC131656Hr = EnumC131656Hr.A07;
                            FbUserSession fbUserSession = b60.A02;
                            if (fbUserSession != null) {
                                c27809D5j.A02(enumC131656Hr, fbUserSession, str2);
                                return;
                            }
                        } else {
                            C27809D5j c27809D5j2 = this.A00;
                            FbUserSession fbUserSession2 = b60.A02;
                            if (fbUserSession2 != null) {
                                c27809D5j2.A05(fbUserSession2, str2);
                                return;
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30144EAe
    public /* synthetic */ void CEx(C122265pH c122265pH) {
    }

    @Override // p000X.InterfaceC30144EAe
    public void CQ1(View view, C122265pH c122265pH, MigColorScheme migColorScheme) throws NumberFormatException {
        String str;
        C24750yX.A0I(c122265pH, migColorScheme);
        B60 b60 = this.A01;
        C477828k c477828k = b60.A04;
        if (c477828k == null) {
            str = "friendRequestsRepository";
        } else {
            ImmutableList immutableListA02 = c477828k.A02();
            C0M4 c0m4 = b60.A0L.A00;
            C22833AsR c22833AsR = (C22833AsR) c0m4.get();
            str = "fbUserSession";
            if (b60.A02 != null) {
                long j = Long.parseLong(c122265pH.A06);
                long jIndexOf = immutableListA02.indexOf(c122265pH);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c22833AsR.A00), "friend_request_respond_click");
                if (c62112rgA0A.isSampled()) {
                    AbstractC22364AkP.A0v(c62112rgA0A, j, jIndexOf);
                    c62112rgA0A.A5q(Pj2.A02, "request_location");
                    c62112rgA0A.A5q(Pj5.A07, "request_channel");
                    c62112rgA0A.Beo();
                }
                ((C22833AsR) c0m4.get()).A05(EnumC81693qi.A1X, b60.A01, C2KN.A07, C2KO.A0i);
                CV3 cv3 = b60.A03;
                if (cv3 == null) {
                    str = "friendRequestActionHandler";
                } else {
                    FbUserSession fbUserSession = b60.A02;
                    if (fbUserSession != null) {
                        EnumC131656Hr enumC131656Hr = b60.A01;
                        C24750yX.A0G(enumC131656Hr, 4);
                        C28214DQm c28214DQm = new C28214DQm(view, enumC131656Hr, fbUserSession, cv3, c122265pH, migColorScheme);
                        C0X0 c0x0 = cv3.A01;
                        C32799FcA c32799FcAA00 = AbstractC26520Cet.A00(c0x0);
                        c32799FcAA00.A04 = migColorScheme;
                        Context context = cv3.A00;
                        ImmutableList immutableListM412of = ImmutableList.m412of((Object) new DQZ(EnumC34131dQ.A3i, C18N.A0t(context, 2132022912), 61), (Object) new DQZ(EnumC34131dQ.A3j, C18N.A0t(context, 2132022914), 62));
                        C24750yX.A0C(immutableListM412of);
                        D5Q d5qA00 = D5Q.A00(c32799FcAA00, c28214DQm, immutableListM412of);
                        cv3.A05 = d5qA00;
                        d5qA00.A03();
                        c0x0.A0s();
                        D5Q d5q = cv3.A05;
                        if (d5q != null) {
                            d5q.A02();
                            return;
                        }
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30144EAe
    public /* synthetic */ void CdI(C122265pH c122265pH) {
    }
}
