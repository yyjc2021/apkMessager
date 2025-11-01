package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120745md extends C1H4 {
    public final EnumC44251wz A00;
    public final C120595mH A01;
    public final MigColorScheme A02;
    public final EnumC120715ma A03;
    public final E8T A04;
    public final List A05;
    public final boolean A06;
    public final int A07;
    public final C29X A08;
    public final boolean A09;
    public final boolean A0A;

    public C120745md(C29X c29x, EnumC44251wz enumC44251wz, C120595mH c120595mH, MigColorScheme migColorScheme, EnumC120715ma enumC120715ma, E8T e8t, List list, int i, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(list, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(enumC120715ma, 4);
        C24750yX.A0G(enumC44251wz, 6);
        this.A05 = list;
        this.A02 = migColorScheme;
        this.A07 = i;
        this.A03 = enumC120715ma;
        this.A06 = z;
        this.A00 = enumC44251wz;
        this.A04 = e8t;
        this.A08 = c29x;
        this.A01 = c120595mH;
        this.A09 = z2;
        this.A0A = z3;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = this.A05;
        int size = list.size();
        if (size <= 0) {
            throw AnonymousClass001.A0P("Must specify at least one tab!");
        }
        C41681s6 c41681s6 = c479229a.A06;
        C120755me c120755me = new C120755me(c41681s6, this.A02, this.A09, this.A0A);
        int i = this.A07;
        if (i == -1) {
            i = 0;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(AbstractC480329m.A00(c479229a), 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C120765mf(i));
        ImmutableList.Builder builder = ImmutableList.builder();
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            EAM eam = (EAM) list.get(i2);
            boolean z = false;
            if (i2 == i) {
                z = true;
            }
            builder.add((Object) eam.Cq5(fbUserSessionA06, c120755me, z));
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        C2JI.A00(c479229a, new C186688qS(9, c2jgA00, this), new Object[]{C0Es.A00});
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C186668qQ(1, c2jgA00, this));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = new C29X(null, new C61682qx(C0RG.A0C, 0, Double.doubleToRawLongBits(48.0d))).A00(this.A08);
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00(new C81573qV(null, new C120795mi(fbUserSessionA06, c2jgA00, this, c120755me, immutableListBuild, function1A01, i, size)));
        return C2H5.A0H(c41681s6, c2h4, c29xA00, null, null, null, enumC49622Gn, null, false);
    }
}
