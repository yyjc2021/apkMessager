package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.7wM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169677wM implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final InterfaceC22221Ahy A01;
    public final ThreadKey A02;
    public final InterfaceC22130AgG A03;
    public final InterfaceC44631Kzp A04;
    public final InterfaceC22133AgJ A05;
    public final InterfaceC22133AgJ A06;
    public final InterfaceC22133AgJ A07;
    public final InterfaceC22133AgJ A08;
    public final InterfaceC22050Aem A09;
    public final C169547w8 A0A;
    public final AnonymousClass730 A0B;
    public final InterfaceC22058Aeu A0C;
    public final InterfaceC22208Ahj A0D;
    public final InterfaceC22060Aew A0E;
    public final InterfaceC22184AhD A0F;
    public final AnonymousClass731 A0G;
    public final Function1 A0H;
    public final boolean A0I;
    public final boolean A0J;

    public C169677wM(ThreadKey threadKey, InterfaceC22130AgG interfaceC22130AgG, InterfaceC44631Kzp interfaceC44631Kzp, InterfaceC22133AgJ interfaceC22133AgJ, InterfaceC22133AgJ interfaceC22133AgJ2, InterfaceC22133AgJ interfaceC22133AgJ3, InterfaceC22133AgJ interfaceC22133AgJ4, InterfaceC22050Aem interfaceC22050Aem, C169547w8 c169547w8, AnonymousClass730 anonymousClass730, InterfaceC22058Aeu interfaceC22058Aeu, InterfaceC22221Ahy interfaceC22221Ahy, InterfaceC22208Ahj interfaceC22208Ahj, InterfaceC22060Aew interfaceC22060Aew, InterfaceC22184AhD interfaceC22184AhD, AnonymousClass731 anonymousClass731, Function1 function1, boolean z, boolean z2) {
        C24750yX.A0G(interfaceC22208Ahj, 1);
        C24750yX.A0G(interfaceC22221Ahy, 2);
        C24750yX.A0G(interfaceC22058Aeu, 3);
        C24750yX.A0G(interfaceC22184AhD, 5);
        C24750yX.A0G(interfaceC22133AgJ2, 9);
        C24750yX.A0G(anonymousClass730, 10);
        C24750yX.A0G(interfaceC22133AgJ3, 11);
        C24750yX.A0G(interfaceC22133AgJ4, 12);
        C24750yX.A0G(interfaceC22050Aem, 13);
        C24750yX.A0G(anonymousClass731, 14);
        this.A0D = interfaceC22208Ahj;
        this.A01 = interfaceC22221Ahy;
        this.A0C = interfaceC22058Aeu;
        this.A0E = interfaceC22060Aew;
        this.A0F = interfaceC22184AhD;
        this.A0I = z;
        this.A05 = interfaceC22133AgJ;
        this.A06 = interfaceC22133AgJ2;
        this.A0B = anonymousClass730;
        this.A07 = interfaceC22133AgJ3;
        this.A08 = interfaceC22133AgJ4;
        this.A09 = interfaceC22050Aem;
        this.A0G = anonymousClass731;
        this.A0A = c169547w8;
        this.A03 = interfaceC22130AgG;
        this.A04 = interfaceC44631Kzp;
        this.A0H = function1;
        this.A0J = z2;
        this.A02 = threadKey;
        this.A00 = EnumC149266xR.A0u;
    }

    private final C9MU A00(FbUserSession fbUserSession, C1GB c1gb, InterfaceC22059Aev interfaceC22059Aev, InterfaceC164647mX interfaceC164647mX, ImmutableMultimap immutableMultimap, int i) {
        InterfaceC22058Aeu interfaceC22058Aeu = this.A0C;
        InterfaceC22208Ahj interfaceC22208Ahj = this.A0D;
        InterfaceC22060Aew interfaceC22060Aew = this.A0E;
        C6EP c6ep = (C6EP) interfaceC164647mX.B09(C69P.A00);
        boolean zA1V = c6ep != null ? AbstractC165627oS.A1V(c6ep.A02 ? 1 : 0) : false;
        InterfaceC22221Ahy interfaceC22221Ahy = this.A01;
        String str = ((AbstractC187088rA) interfaceC164647mX).A08;
        InterfaceC22184AhD interfaceC22184AhD = this.A0F;
        Function1 function1 = this.A0H;
        C18O.A1N(fbUserSession, 1, str);
        C9MU c9mu = new C9MU();
        c9mu.A01 = fbUserSession;
        c9mu.A02 = c1gb;
        c9mu.A09 = immutableMultimap;
        c9mu.A0D = zA1V;
        c9mu.A0A = str;
        c9mu.A05 = interfaceC22221Ahy;
        c9mu.A06 = interfaceC22208Ahj;
        c9mu.A08 = interfaceC22184AhD;
        c9mu.A07 = interfaceC22060Aew;
        c9mu.A03 = interfaceC22058Aeu;
        c9mu.A04 = interfaceC22059Aev;
        c9mu.A00 = i;
        c9mu.A0C = function1;
        c9mu.A0B = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9mu;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(final C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        ImmutableMultimap immutableMultimapA00;
        ImmutableMultimap immutableMultimapA002;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        InterfaceC44631Kzp interfaceC44631Kzp = this.A04;
        if (interfaceC44631Kzp != null && !interfaceC44631Kzp.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        InterfaceC22050Aem interfaceC22050Aem = this.A09;
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        final int iCsF = interfaceC22050Aem.CsF(resources, fbUserSessionA06, interfaceC164647mX, null, list, i);
        InterfaceC22133AgJ interfaceC22133AgJ = this.A06;
        if (!interfaceC22133AgJ.BWl(interfaceC21908AcS) && this.A0G.A01(interfaceC164647mX, i)) {
            C6EP c6ep = (C6EP) interfaceC164647mX.B09(C69P.A00);
            if (c6ep == null || (immutableMultimapA002 = c6ep.A00) == null) {
                immutableMultimapA002 = ImmutableListMultimap.A00();
            }
            String str = ((AbstractC187088rA) interfaceC164647mX).A08;
            C169697wO c169697wO = new C169697wO(fbUserSessionA06, c1gb, this.A03, this.A0A, this.A0C, this.A0D, this.A0F, str, iCsF);
            return this.A0I ? A00(fbUserSessionA06, c169697wO, new ALM(this, interfaceC21908AcS), interfaceC164647mX, immutableMultimapA002, iCsF) : c169697wO;
        }
        C24750yX.A0G(interfaceC164647mX, 0);
        MessageReactionsCount messageReactionsCount = (MessageReactionsCount) interfaceC164647mX.B09(C6EO.A00);
        if (messageReactionsCount != null) {
            final long j = messageReactionsCount.A00;
            if (interfaceC22133AgJ.BWl(interfaceC21908AcS)) {
                return new C196499Ns(fbUserSessionA06, c1gb, this.A02, messageReactionsCount, this.A0C, this.A01, this.A0D, this.A0F, interfaceC21908AcS, ((AbstractC187088rA) interfaceC164647mX).A08, this.A07.BWl(interfaceC21908AcS), this.A08.BWl(interfaceC21908AcS), this.A0J);
            }
            final InterfaceC22058Aeu interfaceC22058Aeu = this.A0C;
            final InterfaceC22208Ahj interfaceC22208Ahj = this.A0D;
            final boolean z = messageReactionsCount.A02;
            final String str2 = ((AbstractC187088rA) interfaceC164647mX).A08;
            final InterfaceC22221Ahy interfaceC22221Ahy = this.A01;
            final ImmutableList immutableList = messageReactionsCount.A01;
            C24750yX.A0C(immutableList);
            final InterfaceC22184AhD interfaceC22184AhD = this.A0F;
            final ALM alm = new ALM(this, interfaceC21908AcS);
            return new C1H4(fbUserSessionA06, c1gb, interfaceC22058Aeu, alm, interfaceC22221Ahy, interfaceC22208Ahj, interfaceC22184AhD, immutableList, str2, j, z) { // from class: X.9Np
                public final long A00;
                public final FbUserSession A01;
                public final C1GB A02;
                public final InterfaceC22058Aeu A03;
                public final InterfaceC22059Aev A04;
                public final InterfaceC22221Ahy A05;
                public final InterfaceC22208Ahj A06;
                public final InterfaceC22184AhD A07;
                public final ImmutableList A08;
                public final String A09;
                public final boolean A0A;

                {
                    C18O.A1O(fbUserSessionA06, 1, str2);
                    this.A01 = fbUserSessionA06;
                    this.A02 = c1gb;
                    this.A08 = immutableList;
                    this.A00 = j;
                    this.A0A = z;
                    this.A09 = str2;
                    this.A05 = interfaceC22221Ahy;
                    this.A06 = interfaceC22208Ahj;
                    this.A07 = interfaceC22184AhD;
                    this.A03 = interfaceC22058Aeu;
                    this.A04 = alm;
                }

                /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
                @Override // p000X.C1H4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public C1GB render(C479229a c479229a) {
                    boolean z2;
                    C24750yX.A0G(c479229a, 0);
                    long j2 = this.A00;
                    if (j2 <= 0) {
                        z2 = this.A08.isEmpty() ? false : true;
                    }
                    boolean z3 = this.A0A;
                    C29Y c29y = C29X.A02;
                    Integer num = C0RG.A0C;
                    C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
                    C41681s6 c41681s6 = c479229a.A06;
                    C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                    C41681s6 c41681s62 = c2h4A0V.A00;
                    C2GO c2goA00 = C2GL.A00(c41681s62);
                    c2goA00.A2P(this.A02);
                    c2goA00.A20(AnonymousClass277.BOTTOM, !z2 ? 0 : AbstractC165617oR.A02(c2h4A0V, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190014)));
                    c2h4A0V.A00(c2goA00.A2N());
                    C29X c29xA002 = C61672qw.A00(null, num, 0.0f, 1);
                    C2GD c2gd = C2GD.ABSOLUTE;
                    Integer num2 = C0RG.A0Y;
                    C29X c29xA003 = C61682qx.A00(C61682qx.A00(C61692qy.A01(c29xA002, num2, c2gd, 1), num2, 1, AbstractC165617oR.A04()), C0RG.A0j, 1, AbstractC480029j.A05(c2h4A0V, 2132344911));
                    return AbstractC165607oQ.A0Y(AbstractC165607oQ.A0c(z2 ? new C196419Nk(this.A01, this.A03, this.A05, this.A06, this.A07, this.A08, this.A09, j2, z3) : null, c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA003), c41681s6, c2h4A0V, c29xA00);
                }
            };
        }
        C69P c69p = C69P.A00;
        C6EP c6ep2 = (C6EP) interfaceC164647mX.B09(c69p);
        if (c6ep2 == null || (immutableMultimapA00 = c6ep2.A00) == null) {
            immutableMultimapA00 = ImmutableListMultimap.A00();
        }
        if (this.A0I) {
            return A00(fbUserSessionA06, c1gb, new ALM(this, interfaceC21908AcS), interfaceC164647mX, immutableMultimapA00, iCsF);
        }
        final InterfaceC22058Aeu interfaceC22058Aeu2 = this.A0C;
        final InterfaceC22208Ahj interfaceC22208Ahj2 = this.A0D;
        final InterfaceC22060Aew interfaceC22060Aew = this.A0E;
        C6EP c6ep3 = (C6EP) interfaceC164647mX.B09(c69p);
        final boolean z2 = false;
        if (c6ep3 != null && c6ep3.A02) {
            z2 = true;
        }
        final InterfaceC22221Ahy interfaceC22221Ahy2 = this.A01;
        final String str3 = ((AbstractC187088rA) interfaceC164647mX).A08;
        final InterfaceC22184AhD interfaceC22184AhD2 = this.A0F;
        final boolean zBWl = this.A05.BWl(interfaceC164647mX);
        final Function1 function1 = this.A0H;
        final ImmutableMultimap immutableMultimap = immutableMultimapA00;
        return new C1H4(fbUserSessionA06, c1gb, interfaceC22058Aeu2, interfaceC22221Ahy2, interfaceC22208Ahj2, interfaceC22060Aew, interfaceC22184AhD2, immutableMultimap, str3, str3, function1, iCsF, z2, zBWl) { // from class: X.7xk
            public final int A00;
            public final FbUserSession A01;
            public final C1GB A02;
            public final InterfaceC22058Aeu A03;
            public final InterfaceC22221Ahy A04;
            public final InterfaceC22208Ahj A05;
            public final InterfaceC22060Aew A06;
            public final InterfaceC22184AhD A07;
            public final ImmutableMultimap A08;
            public final String A09;
            public final String A0A;
            public final Function1 A0B;
            public final boolean A0C;
            public final boolean A0D;

            {
                C24750yX.A0G(fbUserSessionA06, 1);
                C24750yX.A0G(immutableMultimap, 3);
                C24750yX.A0G(str3, 5);
                this.A01 = fbUserSessionA06;
                this.A02 = c1gb;
                this.A08 = immutableMultimap;
                this.A0D = z2;
                this.A09 = str3;
                this.A04 = interfaceC22221Ahy2;
                this.A05 = interfaceC22208Ahj2;
                this.A07 = interfaceC22184AhD2;
                this.A06 = interfaceC22060Aew;
                this.A03 = interfaceC22058Aeu2;
                this.A0C = zBWl;
                this.A00 = iCsF;
                this.A0B = function1;
                this.A0A = str3;
            }

            @Override // p000X.C1H4
            public C1GB render(C479229a c479229a) {
                int iA00;
                C24750yX.A0G(c479229a, 0);
                ImmutableMultimap immutableMultimap2 = this.A08;
                boolean zIsEmpty = immutableMultimap2.isEmpty();
                C29Y c29y = C29X.A02;
                C170777yA c170777yA = null;
                C29X c29x = new C29X(new C29X(null, new C61672qw(C0RG.A0C, 1.0f, 1)), new C61672qw(C0RG.A0N, 100.0f, 0));
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
                C2GO c2goA00 = C2GL.A00(c2h4.A00);
                c2goA00.A2P(this.A02);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
                if (zIsEmpty) {
                    iA00 = 0;
                } else {
                    iA00 = C2H6.A00(AbstractC480329m.A01(c2h4), AbstractC480029j.A05(c2h4, C01882._name_removed__res_0x7f190014));
                }
                c2goA00.A20(anonymousClass277, iA00);
                c2goA00.A2F(this.A0C);
                c2h4.A00(c2goA00.A2N());
                if (!zIsEmpty) {
                    FbUserSession fbUserSession2 = this.A01;
                    C2GD c2gd = C2GD.ABSOLUTE;
                    Integer num = C0RG.A0Y;
                    C29X c29x2 = new C29X(new C29X(new C29X(null, new C61692qy(num, c2gd, 1)), new C61682qx(num, 1, this.A00 | 9221401712017801216L)), new C61682qx(C0RG.A0j, 1, AbstractC480029j.A05(c2h4, 2132344911)));
                    boolean z3 = this.A0D;
                    String str4 = this.A09;
                    InterfaceC22221Ahy interfaceC22221Ahy3 = this.A04;
                    InterfaceC22208Ahj interfaceC22208Ahj3 = this.A05;
                    InterfaceC22184AhD interfaceC22184AhD3 = this.A07;
                    c170777yA = new C170777yA(fbUserSession2, c29x2, this.A03, interfaceC22221Ahy3, interfaceC22208Ahj3, this.A06, interfaceC22184AhD3, immutableMultimap2, str4, this.A0A, this.A0B, z3);
                }
                c2h4.A00(c170777yA);
                return C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
            }
        };
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
