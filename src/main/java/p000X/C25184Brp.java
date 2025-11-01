package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Brp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25184Brp extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;

    private final C51532Py A05(InterfaceC881248q interfaceC881248q) {
        C51542Pz c51542PzA05 = C51532Py.A05(interfaceC881248q.AgU());
        c51542PzA05.A2Q(this.A02.Aw9());
        c51542PzA05.A2R(0);
        c51542PzA05.A2P(1.0f);
        return c51542PzA05.A2N();
    }

    private final C24458Bg7 A06(EnumC34131dQ enumC34131dQ, InterfaceC881248q interfaceC881248q, Integer num, String str, Function0 function0) {
        C45761zk c45761zk = this.A01;
        MigColorScheme migColorScheme = this.A02;
        int iB7P = migColorScheme.B7P();
        C2GG c2ggA05 = C2GF.A05(interfaceC881248q.AgU());
        c2ggA05.A2T(c45761zk.A0A(enumC34131dQ, iB7P));
        c2ggA05.A2P(iB7P);
        c2ggA05.A0p(48.0f);
        c2ggA05.A0a(48.0f);
        c2ggA05.A0M();
        C2GF c2gfA0C = AbstractC165617oR.A0C(c2ggA05);
        C18P.A1K(num, function0);
        C24458Bg7 c24458Bg7 = new C24458Bg7();
        c24458Bg7.A03 = str;
        c24458Bg7.A00 = c2gfA0C;
        c24458Bg7.A01 = migColorScheme;
        c24458Bg7.A02 = num;
        c24458Bg7.A04 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24458Bg7;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        boolean z = this.A08;
        if (z) {
            c2h4A0V.A00(A06(EnumC34131dQ.A5V, c2h4A0V, C0RG.A00, AbstractC480029j.A08(c2h4A0V, 2132018473), this.A05));
            c2h4A0V.A00(A05(c2h4A0V));
        }
        c2h4A0V.A00(A06(EnumC34131dQ.A3y, c2h4A0V, z ? C0RG.A0C : C0RG.A00, AbstractC480029j.A08(c2h4A0V, 2132018471), this.A03));
        c2h4A0V.A00(A05(c2h4A0V));
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132018474);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A6j;
        boolean z2 = this.A07;
        c2h4A0V.A00(A06(enumC34131dQ, c2h4A0V, z2 ? C0RG.A0C : C0RG.A01, strA08, this.A06));
        if (z2) {
            c2h4A0V.A00(A05(c2h4A0V));
            c2h4A0V.A00(A06(EnumC34131dQ.A2I, c2h4A0V, C0RG.A01, AbstractC480029j.A08(c2h4A0V, 2132018472), this.A04));
        }
        return C2H5.A03(c41681s6A0I, c2h4A0V);
    }
}
