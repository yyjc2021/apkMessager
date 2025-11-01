package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* loaded from: classes7.dex */
public final class GKQ {
    public C4GU A00;
    public final C273418w A08 = C273518x.A00(49616);
    public final C273418w A06 = C273518x.A00(98433);
    public final C273418w A07 = C273518x.A00(66068);
    public final C273418w A01 = C18N.A0L();
    public final C273418w A04 = C273318u.A00(99786);
    public final C273418w A05 = C273518x.A00(98432);
    public final C273418w A02 = C273318u.A00(147798);
    public final C273418w A03 = C273318u.A00(100085);

    private final boolean A00() {
        C0M4 c0m4 = this.A07.A00;
        c0m4.get();
        if (!C2AO.A03()) {
            return false;
        }
        long jB2j = ((InterfaceC36412HRm) C273418w.A0D(this.A05)).B2j();
        c0m4.get();
        C1BN.A09();
        return jB2j <= C18N.A0A(C1DO.A07, C1CO.A08(), 36592262374818450L);
    }

    public final GLA A01(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        boolean zA00 = A00();
        int iA01 = ((C56Z) C273418w.A0D(this.A06)).A01() + (((C2AO) C273418w.A0D(this.A07)).A09() ? ((C1080755n) C273418w.A0D(this.A08)).A02(fbUserSession) : 0);
        C273418w.A0G(this.A02);
        C273418w.A0G(this.A04);
        String strA0v = AbstractC22353AkE.A0v(context, A00() ? 2132025346 : 2132025345);
        EnumC34131dQ enumC34131dQ = A00() ? EnumC34131dQ.A3o : EnumC34131dQ.A03;
        C28051Cd c28051Cd = SwitchAccountActivity.A0G;
        Intent intentA0E = C18N.A0E(context, SwitchAccountActivity.class);
        intentA0E.putExtra("extra_account_switch_redirect_source", EEG.A0X.sourceName);
        GRY gry = new GRY(GPK.A00(intentA0E, enumC34131dQ, new Gv2(fbUserSession, this, 3), strA0v));
        if (!zA00 && iA01 > 0) {
            gry.A03 = AbstractC157487a7.A01(migColorScheme, AbstractC22360AkL.A0r(context.getResources(), iA01, R.plurals._name_removed__res_0x7f120064), iA01);
        }
        return new GLA(gry);
    }
}
