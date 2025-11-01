package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25453Bwr extends AbstractC63432tz {
    public static final C51982Sb A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52082Sn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30117E9d A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A05;

    static {
        C2SW c2sw = new C2SW();
        c2sw.A01 = 0;
        c2sw.A02 = -1;
        A06 = c2sw.ACS();
    }

    public C25453Bwr() {
        super("HorizontalUsersRowLayout");
    }

    public static C24008BXh A05(C41681s6 c41681s6) {
        C25453Bwr c25453Bwr = new C25453Bwr();
        C24008BXh c24008BXh = new C24008BXh(c25453Bwr, c41681s6, 0, 0);
        c24008BXh.A03 = new String[]{"colorScheme", "fbUserSession", "listener", "scrollController", "selectedUsers"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c24008BXh.A02 = bitSetA1D;
        c24008BXh.A01 = c25453Bwr;
        c24008BXh.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24008BXh;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A05;
        C52082Sn c52082Sn = this.A01;
        MigColorScheme migColorScheme = this.A03;
        ImmutableList immutableList2 = this.A04;
        InterfaceC30117E9d interfaceC30117E9d = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, immutableList, c52082Sn, migColorScheme);
        C24750yX.A0G(interfaceC30117E9d, 6);
        C26u c26uA00 = C26D.A00(c41681s6);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2Y(A06);
        AbstractC22352AkD.A1I(c41681s6);
        C25607BzL c25607BzL = new C25607BzL();
        c25607BzL.A00 = fbUserSession;
        c25607BzL.A04 = immutableList;
        c25607BzL.A03 = immutableList2;
        c25607BzL.A02 = migColorScheme;
        c25607BzL.A01 = interfaceC30117E9d;
        AbstractC22358AkJ.A1K(c25607BzL, c2SdA05, 0);
        c2SdA05.A2X(c52082Sn);
        c2SdA05.A2a(true);
        c2SdA05.A0K();
        c26uA00.A2P(c2SdA05.A2N());
        c26uA00.A0a(107.0f);
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A02, this.A01, this.A04, this.A05};
    }
}
