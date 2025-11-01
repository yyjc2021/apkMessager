package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* loaded from: classes7.dex */
public final class GKJ {
    public static final BTP A06 = new BTP(EnumC46659MKl.A02, EEG.A0X, "settings");
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02 = C273318u.A00(101292);
    public final C273418w A03 = C273518x.A00(101230);
    public final C4FL A04 = new C35001Git(this, 0);
    public final InterfaceC36308HNj A05;

    public GKJ(FbUserSession fbUserSession, InterfaceC36308HNj interfaceC36308HNj) {
        this.A05 = interfaceC36308HNj;
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 101289);
    }

    public final GLA A00(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(fbUserSession, 2);
        C0M4 c0m4 = this.A01.A00;
        int i = ((C4C0) c0m4.get()).A00.A00;
        C2GA.A00(C2GJ.SETTINGS, C2GH.SWITCH_ACCOUNT, new C2GP(C2GN.COUNT, i), (C2GA) C273418w.A0D(((G01) C273418w.A0D(this.A03)).A00));
        GRY gryA00 = GRY.A00();
        GRY.A01(context, gryA00, 2132025345);
        gryA00.A00 = EnumC34131dQ.A03;
        int i2 = ((C4C0) c0m4.get()).A00.A00;
        gryA00.A03 = i2 > 0 ? AbstractC157487a7.A01(migColorScheme, AbstractC22360AkL.A0r(context.getResources(), i2, R.plurals._name_removed__res_0x7f120064), i2) : null;
        return GLA.A00(gryA00, new DRH(i, 0, context, fbUserSession, this));
    }
}
