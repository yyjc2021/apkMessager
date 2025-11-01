package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bsg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25229Bsg extends C1H4 {
    public Uri A00;
    public C2ON A01;
    public FbUserSession A02;
    public C45761zk A03;
    public MigColorScheme A04;
    public String A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function0 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    public static final C2GF A05(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, InterfaceC881248q interfaceC881248q, int i) {
        C24750yX.A0G(c45761zk, 1);
        C2GG c2ggA05 = C2GF.A05(interfaceC881248q.AgU());
        c2ggA05.A2T(c45761zk.A0A(enumC34131dQ, i));
        c2ggA05.A2P(i);
        c2ggA05.A0p(48.0f);
        c2ggA05.A0a(48.0f);
        c2ggA05.A0M();
        return AbstractC165617oR.A0C(c2ggA05);
    }

    private final C25015Bp6 A06(InterfaceC881248q interfaceC881248q, Integer num, boolean z) {
        if (!this.A0L || !A07(z)) {
            return null;
        }
        String strA0C = AbstractC480329m.A01(interfaceC881248q).A0C(2132023745);
        C45761zk c45761zk = this.A03;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A31;
        MigColorScheme migColorScheme = this.A04;
        return new C25015Bp6(A05(enumC34131dQ, c45761zk, interfaceC881248q, migColorScheme.B7S()), migColorScheme, num, strA0C, this.A0A, this.A0J);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A07(boolean z) {
        C4A5 c4a5A03;
        long j;
        C271818c c271818cA00 = C271818c.A00(67762);
        c271818cA00.get();
        C4A5 c4a5A0o = AbstractC93734aB.A0o(this.A02, 0);
        boolean z2 = !z ? !C18N.A1X(c4a5A0o, 72340211486102049L) : !C18N.A1X(c4a5A0o, 72340211486298658L);
        C2ON c2on = this.A01;
        if (c2on != null) {
            int iOrdinal = c2on.ordinal();
            if (iOrdinal != 29) {
                if (iOrdinal != 115) {
                    if (iOrdinal == 116 && z2) {
                        c271818cA00.get();
                        c4a5A03 = C1CO.A03();
                        j = 72340211486954025L;
                        if (C18N.A1X(c4a5A03, j)) {
                            return true;
                        }
                    }
                } else if (z2) {
                    c271818cA00.get();
                    c4a5A03 = C1CO.A03();
                    j = 72340211486888488L;
                    if (C18N.A1X(c4a5A03, j)) {
                    }
                }
            } else if (z2) {
                c271818cA00.get();
                c4a5A03 = C1CO.A03();
                j = 72340211487019562L;
                if (C18N.A1X(c4a5A03, j)) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C45761zk c45761zk;
        boolean z2;
        C25015Bp6 c25015Bp6;
        Uri uri;
        Function0 function0;
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A04;
        int iB7S = migColorScheme.B7S();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!this.A0K || !(z = this.A0L) || this.A0M) {
            boolean z3 = this.A0L;
            z = z3;
            if ((z3 || this.A0G) && !this.A0M) {
                c2h4A0V.A00(new C25015Bp6(A05(EnumC34131dQ.A6j, this.A03, c2h4A0V, iB7S), migColorScheme, C0RG.A00, AbstractC480329m.A01(c2h4A0V).A0C(2132023748), this.A0D, this.A0J));
            }
            if (z3 && !this.A0I && (uri = this.A00) != null) {
                String strA0C = AbstractC480329m.A01(c2h4A0V).A0C(2132023750);
                C53482Zy c53482ZyA05 = C53462Zw.A05(c2h4A0V.A00, 0);
                c53482ZyA05.A2P(C53512a1.A00(uri));
                int iA01 = AbstractC480329m.A01(c2h4A0V).A01(48.0f);
                C53462Zw c53462Zw = c53482ZyA05.A01;
                c53462Zw.A05 = iA01;
                c53462Zw.A0F = true;
                c2h4A0V.A00(new C25015Bp6(c53482ZyA05.A2N(), migColorScheme, C0RG.A0C, strA0C, this.A08, this.A0J));
            }
            Integer num = C0RG.A0C;
            c2h4A0V.A00(A06(c2h4A0V, num, false));
            String strA0C2 = AbstractC480329m.A01(c2h4A0V).A0C(2132023747);
            c45761zk = this.A03;
            C2GF c2gfA05 = A05(EnumC34131dQ.A1h, c45761zk, c2h4A0V, iB7S);
            Integer num2 = (this.A0H || (z3 && this.A0I)) ? num : C0RG.A01;
            z2 = this.A0J;
            c2h4A0V.A00(new C25015Bp6(c2gfA05, migColorScheme, num2, strA0C2, this.A0C, z2));
            if (z3 && this.A0I) {
                c2h4A0V.A00(new C25015Bp6(A05(EnumC34131dQ.A5V, c45761zk, c2h4A0V, iB7S), migColorScheme, num, AbstractC480329m.A01(c2h4A0V).A0C(2132023744), this.A09, z2));
                if (C18N.A1X(AbstractC22359AkK.A0k(AbstractC22359AkK.A0U(), this.A02), 72340890082220151L) && C18N.A1X(C1CO.A03(), 72340890082678910L)) {
                    String strA0C3 = AbstractC480329m.A01(c2h4A0V).A0C(2132023751);
                    C45761zk c45761zk2 = this.A03;
                    EnumC34131dQ enumC34131dQ = EnumC34131dQ.A10;
                    MigColorScheme migColorScheme2 = this.A04;
                    C2GF c2gfA052 = A05(enumC34131dQ, c45761zk2, c2h4A0V, migColorScheme2.B7S());
                    if (!this.A0H) {
                        num = C0RG.A01;
                    }
                    c25015Bp6 = new C25015Bp6(c2gfA052, migColorScheme2, num, strA0C3, this.A0E, this.A0J);
                } else {
                    c25015Bp6 = null;
                }
            }
            if (z && !this.A0M && (function0 = this.A07) != null) {
                c2h4A0V.A00(new C25015Bp6(A05(EnumC34131dQ.A47, c45761zk, c2h4A0V, iB7S), migColorScheme, C0RG.A01, AbstractC480329m.A01(c2h4A0V).A0C(2132023743), function0, z2));
            }
            if (this.A0H) {
                String str = this.A05;
                D8F d8f = (D8F) AbstractC272018e.A05(82352);
                long jA0A = AbstractC22360AkL.A0A(str);
                C56332fO c56332fOA01 = D8F.A01(d8f);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22362AkN.A1E(c56332fOA01, "thread_context_menu_remix_button_shown", jA0A);
                }
                String strA0C4 = AbstractC480329m.A01(c2h4A0V).A0C(2132023746);
                C45761zk c45761zk3 = this.A03;
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A6G;
                MigColorScheme migColorScheme3 = this.A04;
                c2h4A0V.A00(new C25015Bp6(A05(enumC34131dQ2, c45761zk3, c2h4A0V, migColorScheme3.B7S()), migColorScheme3, C0RG.A01, strA0C4, this.A0B, this.A0J));
            }
            if (this.A0F) {
                String strA0C5 = AbstractC480329m.A01(c2h4A0V).A0C(2132023749);
                C45761zk c45761zk4 = this.A03;
                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A0J;
                MigColorScheme migColorScheme4 = this.A04;
                c2h4A0V.A00(new C25015Bp6(A05(enumC34131dQ3, c45761zk4, c2h4A0V, migColorScheme4.B7S()), migColorScheme4, C0RG.A01, strA0C5, this.A06, this.A0J));
            }
            return C2H5.A03(c41681s6, c2h4A0V);
        }
        c2h4A0V.A00(A06(c2h4A0V, C0RG.A00, true));
        String strA0C6 = AbstractC480329m.A01(c2h4A0V).A0C(2132023748);
        c45761zk = this.A03;
        C2GF c2gfA053 = A05(EnumC34131dQ.A6j, c45761zk, c2h4A0V, iB7S);
        Integer num3 = A07(true) ? C0RG.A01 : C0RG.A0N;
        z2 = this.A0J;
        c25015Bp6 = new C25015Bp6(c2gfA053, migColorScheme, num3, strA0C6, this.A0D, z2);
        c2h4A0V.A00(c25015Bp6);
        if (z) {
            c2h4A0V.A00(new C25015Bp6(A05(EnumC34131dQ.A47, c45761zk, c2h4A0V, iB7S), migColorScheme, C0RG.A01, AbstractC480329m.A01(c2h4A0V).A0C(2132023743), function0, z2));
        }
        if (this.A0H) {
        }
        if (this.A0F) {
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
