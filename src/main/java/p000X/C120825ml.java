package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.5ml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120825ml extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final MigColorScheme A03;
    public final List A04;
    public final Function1 A05;
    public final boolean A06;
    public final int A07;
    public final FbUserSession A08;
    public final InterfaceC44603KzN A09;
    public final C120755me A0A;
    public final List A0B;

    public C120825ml(FbUserSession fbUserSession, InterfaceC44603KzN interfaceC44603KzN, MigColorScheme migColorScheme, C120755me c120755me, List list, List list2, Function1 function1, int i, int i2, int i3, int i4, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(list, 4);
        C24750yX.A0G(list2, 5);
        C24750yX.A0G(c120755me, 6);
        C24750yX.A0G(migColorScheme, 10);
        C24750yX.A0G(function1, 12);
        this.A08 = fbUserSession;
        this.A07 = i;
        this.A00 = i2;
        this.A04 = list;
        this.A0B = list2;
        this.A0A = c120755me;
        this.A09 = interfaceC44603KzN;
        this.A02 = i3;
        this.A01 = i4;
        this.A03 = migColorScheme;
        this.A06 = z;
        this.A05 = function1;
    }

    public static final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, C120825ml c120825ml, C120865mp c120865mp, List list, Function1 function1, int i) {
        if (i >= list.size()) {
            return C2H5.A0R(interfaceC881248q.AgU());
        }
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A1G;
        C29X c29x = new C29X(new C29X(new C29X(new C29X(new C29X(new C29X(null, new C61682qx(C0RG.A0C, 0, Double.doubleToRawLongBits(48.0d))), new C61682qx(num, 0, c120865mp.A00 | 9221401712017801216L)), new C61682qx(C0RG.A02, 0, 9221401712017801216L | c120865mp.A01)), new C61692qy(C0RG.A08, AbstractC10760Rg.A0V("render-tab-", i), 2)), new C61672qw(C0RG.A01, 1.0f, 1)), new C61692qy(C0RG.A06, Boolean.valueOf(c120865mp.A04), 2));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        Context context = c41681s6AgU.A0C;
        C24750yX.A0C(context);
        C29X c29x2 = new C29X(new C29X(c29x, new C61692qy(C0RG.A0I, AbstractC114355Yz.A00(context, i + 1, c120825ml.A04.size()), 2)), new C61692qy(num, new C120965mz(function1, i), 2));
        C2H4 c2h4 = new C2H4(c41681s6AgU, new ArrayList());
        c2h4.A00((C1GB) list.get(i));
        return C2H5.A0g(c41681s6AgU, c2h4, c29x2, null, null, c28u, null, null, false);
    }

    public static final ImmutableList A06(MigColorScheme migColorScheme, List list, int i, int i2, int i3) {
        ImmutableList.Builder builder = ImmutableList.builder();
        int size = list.size();
        int i4 = i2 / 2;
        for (int i5 = 0; i5 < size; i5++) {
            boolean zA1O = AnonymousClass001.A1O(i5);
            boolean zA1P = AnonymousClass001.A1P(i5, size - 1);
            int i6 = i4;
            if (zA1O) {
                i6 = i3;
            }
            int i7 = i4;
            if (zA1P) {
                i7 = i3;
            }
            EAM eam = (EAM) list.get(i5);
            boolean zA1P2 = AnonymousClass001.A1P(i5, i);
            C18O.A1N(eam, 1, migColorScheme);
            C120865mp c120865mp = new C120865mp();
            c120865mp.A04 = zA1P2;
            c120865mp.A00 = i6;
            c120865mp.A01 = i7;
            c120865mp.A03 = eam;
            c120865mp.A02 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c120865mp);
        }
        return C1C4.A01(builder);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C120995n2 c120995n2;
        C24750yX.A0G(c479229a, 0);
        InterfaceC44603KzN interfaceC44603KzN = this.A09;
        C44241wy c44241wy = interfaceC44603KzN.B95().A02;
        boolean z = c44241wy.A0E;
        EnumC44251wz enumC44251wz = c44241wy.A07;
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C186608qJ(this, 6));
        ImmutableCollection immutableCollection = (ImmutableCollection) C2J4.A00(c479229a, new C186568qF(this, 18), new Object[0]);
        FbUserSession fbUserSession = this.A08;
        List list = this.A04;
        List list2 = this.A0B;
        C120755me c120755me = this.A0A;
        int i = this.A00;
        int i2 = this.A07;
        if (i != i2) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int size = list.size();
            int i3 = 0;
            while (i3 < size) {
                arrayListA0t.add(i3 == i2 ? ((EAM) list.get(i3)).Cq5(fbUserSession, c120755me, false) : i3 == i ? ((EAM) list.get(i3)).Cq5(fbUserSession, c120755me, true) : list2.get(i3));
                i3++;
            }
            list2 = arrayListA0t;
        }
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(new C29X(null, new C61682qx(C0RG.A0C, 0, Double.doubleToRawLongBits(48.0d))), new C61672qw(C0RG.A01, z ? 0.0f : 1.0f, 1));
        boolean z2 = this.A06;
        C29X c29xA00 = AbstractC120875mq.A00(new C29X(c29x, new C61692qy(C0RG.A0F, Boolean.valueOf(z2), 2)), z2 ? 1.0f : 0.34f);
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = z ? EnumC49622Gn.CENTER : null;
        C41681s6 c41681s6 = c479229a.A06;
        ArrayList arrayList = new ArrayList();
        int iB3a = interfaceC44603KzN.B3a();
        if (iB3a != 0) {
            if (iB3a == 1) {
                int size2 = list.size();
                C186688qS c186688qS = new C186688qS(10, c120855moA00, this);
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
                C4FK c4fk = C120885mr.A0S;
                AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z3 = anonymousClass050.A0Y;
                C120895ms c120895ms = new C120895ms(c41681s6);
                C120895ms.A03(c120895ms, AbstractC12100Xa.A11(immutableCollection), C120945mx.A00, null, null, new C22585Ao4(this, list2, function1A01));
                C41731sB c41731sB = c41681s6.A0E;
                C24750yX.A0C(c41731sB);
                c120995n2 = new C120995n2(c4fk, null, null, null, null, c29xA00, null, new C120985n1(c41681s6, c77983jn, null, null, null, 1, Integer.MIN_VALUE, C2H6.A00(c41731sB, jDoubleToRawLongBits), size2, false, z3), c120895ms.A01, c120855moA00, null, null, null, null, null, null, null, null, null, 2, null, null, null, null, c186688qS, null, null, true, true, true, true, true, false, false);
            }
            return new AnonymousClass271(null, c28u, enumC49622Gn, null, null, arrayList, false);
        }
        C22532AnB c22532AnB = new C22532AnB(18, c120855moA00, this);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(0.0d);
        C4FK c4fk2 = C120885mr.A0S;
        AnonymousClass050 anonymousClass0502 = c41681s6.A03.A01;
        C77983jn c77983jn2 = anonymousClass0502.A02;
        boolean z4 = anonymousClass0502.A0Y;
        AnonymousClass655 anonymousClass655 = new AnonymousClass655(c41681s6);
        AnonymousClass655.A02(anonymousClass655, AbstractC12100Xa.A11(immutableCollection), AnonymousClass656.A00, new C22608AoS(6, function1A01, this, list2));
        C41731sB c41731sB2 = c41681s6.A0E;
        C24750yX.A0C(c41731sB2);
        c120995n2 = new C120995n2(c4fk2, null, null, null, null, c29xA00, null, AnonymousClass657.A0A(c41681s6, c77983jn2, enumC44251wz, 0, C2H6.A00(c41731sB2, jDoubleToRawLongBits2), z, z4), anonymousClass655.A01, c120855moA00, null, null, null, null, null, null, null, null, null, 2, null, null, null, null, c22532AnB, null, null, true, true, true, true, true, false, false);
        arrayList.add(c120995n2);
        return new AnonymousClass271(null, c28u, enumC49622Gn, null, null, arrayList, false);
    }
}
