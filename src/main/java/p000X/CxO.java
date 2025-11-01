package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class CxO {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public ThreadKey A03;
    public D5Q A04;
    public C27596CyH A05;
    public MigColorScheme A06;
    public ThreadThemeInfo A07;
    public boolean A08;
    public boolean A09;

    public static final void A00(CxO cxO) {
        C27596CyH c27596CyH = cxO.A05;
        if (c27596CyH != null) {
            C56772gW c56772gW = new C56772gW();
            C56762gV c56762gV = InterfaceC56752gU.A00;
            MigColorScheme migColorScheme = cxO.A06;
            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
            c33291beA0Z.A01 = C18N.A0g();
            boolean zA1Z = AbstractC22362AkN.A1Z(c33291beA0Z, migColorScheme);
            ThreadThemeInfo threadThemeInfo = C56762gV.A00;
            c56772gW.A0T = zA1Z ? 1311083613590042L : 1445431836365195L;
            c56772gW.A0S = 1445431836365195L;
            c27596CyH.A01(new ThreadThemeInfo(c56772gW), "chat_theme_picker", cxO.A09, cxO.A08);
        }
    }

    public final void A01(FbUserSession fbUserSession, boolean z) {
        C28211DQj c28211DQj = new C28211DQj(0, fbUserSession, this, z);
        C32799FcA c32799FcAA00 = AbstractC26520Cet.A00(this.A01);
        MigColorScheme migColorScheme = this.A06;
        C24750yX.A0G(migColorScheme, 0);
        c32799FcAA00.A04 = migColorScheme;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (!z) {
            builder.add((Object) new C28203DQb(EnumC34131dQ.A30, this, C18N.A0t(this.A00, 2132023175), R.id._name_removed__res_0x7f0b094f));
        }
        Context context = this.A00;
        builder.add((Object) new C28203DQb(EnumC34131dQ.A1h, this, C18N.A0t(context, 2132023177), R.id._name_removed__res_0x7f0b0951));
        if (z) {
            builder.add((Object) new C28203DQb(EnumC34131dQ.A16, this, C18N.A0t(context, 2132023176), R.id._name_removed__res_0x7f0b0950));
        }
        D5Q d5qA00 = D5Q.A00(c32799FcAA00, c28211DQj, C1C4.A01(builder));
        this.A04 = d5qA00;
        d5qA00.A03();
    }
}
