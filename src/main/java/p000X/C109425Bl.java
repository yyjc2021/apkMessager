package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Bl */
/* loaded from: classes4.dex */
public final class C109425Bl implements InterfaceC163587kh {
    public static final CallerContext A00 = CallerContext.A0B("MusicPickerPlaybackButtonAccessoryLayoutCreator");

    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C109435Bm c109435Bm = (C109435Bm) interfaceC162277iT;
        C18P.A1I(c41681s6, c109435Bm);
        boolean z = false;
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2V();
        MigColorScheme migColorScheme = c109435Bm.A01;
        if (c109435Bm.A05 && !c109435Bm.A06) {
            z = true;
        }
        int i = c109435Bm.A00;
        String str = c109435Bm.A02;
        Function0 function0 = c109435Bm.A04;
        C18O.A1P(migColorScheme, 1, function0);
        C25256BtC c25256BtC = new C25256BtC();
        c25256BtC.A01 = migColorScheme;
        c25256BtC.A05 = z;
        c25256BtC.A04 = false;
        c25256BtC.A00 = i;
        c25256BtC.A02 = str;
        c25256BtC.A03 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA00.A2P(c25256BtC);
        if (c109435Bm.A06) {
            I15 i15 = new I15(c41681s6);
            i15.A03 = false;
            Integer num = C0RG.A0N;
            C24750yX.A0G(num, 0);
            i15.A02 = num;
            i15.A01 = EnumC39926Ix9.A02;
            i15.A0j(C2GD.ABSOLUTE);
            i15.A89(C28u.CENTER);
            c26uA00.A2P(i15.A0T(A00));
        }
        return c26uA00.A00;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C109435Bm.class;
    }
}
