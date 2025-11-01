package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.EnumMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.7ra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167017ra implements InterfaceC165467o1 {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final InterfaceC21901AcL A02;
    public final InterfaceC22133AgJ A03;
    public final InterfaceC875945w A04;
    public final boolean A05;
    public final boolean A06;
    public final C167027rb A07;
    public final MigColorScheme A08;
    public final InterfaceC22033AeV A09;

    public C167017ra(FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, InterfaceC22033AeV interfaceC22033AeV, InterfaceC22133AgJ interfaceC22133AgJ, InterfaceC875945w interfaceC875945w, String str, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(interfaceC22033AeV, 6);
        C24750yX.A0G(interfaceC875945w, 9);
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A08 = migColorScheme;
        this.A06 = z;
        this.A05 = z2;
        this.A09 = interfaceC22033AeV;
        this.A03 = interfaceC22133AgJ;
        this.A04 = interfaceC875945w;
        this.A02 = EnumC149266xR.A07;
        this.A07 = new C167027rb(str, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    @Override // p000X.InterfaceC165467o1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        int i2;
        int i3;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        if (!this.A07.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        if (!this.A03.BWl(interfaceC164647mX)) {
            i2 = this.A06 ? 10 : 60;
        }
        Capabilities capabilities = c131016Ek.A01.A00;
        C1281061o c1281061o = (C1281061o) C272118f.A01(68537);
        final FbUserSession fbUserSession = this.A00;
        boolean zA02 = c1281061o.A02(fbUserSession, this.A01, capabilities);
        if (!this.A05) {
            i3 = zA02 ? 10 : 0;
        }
        EnumMap enumMap = new EnumMap(C9Y6.class);
        enumMap.put((EnumMap) C9Y6.A02, (C9Y6) true);
        ImmutableList immutableList = this.A09.AL3(interfaceC21908AcS, enumMap).A01;
        C24750yX.A0C(immutableList);
        final List listA0p = AbstractC12100Xa.A0p(immutableList, 4);
        String strA00 = AbstractC204059mQ.A00(interfaceC164647mX);
        String strA01 = C2J9.A01(interfaceC164647mX);
        C26u c26uA0W = AbstractC165607oQ.A0W(c1gb, c44101wk);
        C26u c26uA01 = C26D.A01(c44101wk, null, 0);
        final MigColorScheme migColorScheme = this.A08;
        final C21749AZk c21749AZk = new C21749AZk(c44101wk, c6ba, interfaceC21908AcS, this, strA00, strA01, 1);
        c26uA01.A2P(new C1H4(fbUserSession, migColorScheme, listA0p, c21749AZk) { // from class: X.9N1
            public final FbUserSession A00;
            public final MigColorScheme A01;
            public final List A02;
            public final Function1 A03;

            {
                C24750yX.A0G(listA0p, 2);
                this.A00 = fbUserSession;
                this.A02 = listA0p;
                this.A01 = migColorScheme;
                this.A03 = c21749AZk;
            }

            @Override // p000X.C1H4
            public C1GB render(C479229a c479229a) {
                C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
                for (C209489xe c209489xe : this.A02) {
                    MigColorScheme migColorScheme2 = this.A01;
                    Function1 function1 = this.A03;
                    C18Q.A0W(c209489xe, migColorScheme2, function1);
                    C9KJ c9kj = new C9KJ();
                    c9kj.A01 = c209489xe;
                    c9kj.A00 = migColorScheme2;
                    c9kj.A02 = function1;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(c9kj);
                }
                return C2H5.A0V(c41681s6A0I, c2h4A0V);
            }
        });
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c26uA01, C61682qx.A00(C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(i2)), C0RG.A0A, 0, Double.doubleToRawLongBits(i3)));
        return AbstractC165607oQ.A0X(c26uA0W, c26uA01.A00);
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A02;
    }
}
