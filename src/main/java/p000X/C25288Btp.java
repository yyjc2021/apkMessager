package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.Btp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25288Btp extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A01;

    public C25288Btp() {
        super("MediaSyncGrootLiveStatusPluginComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 68132);
        C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 114754);
        C26u c26uA00 = C26D.A00(c41681s6);
        Context context = c41681s6.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66204);
        if (z && !((C40601pw) C273418w.A0D(c273418wA02)).A05() && !((JYG) C273418w.A0D(c273418wA022)).A07) {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2q(context.getResources().getString(2132022485));
            c2heA05.A2g(zA0Q ? 1 : 0);
            c2heA05.A2d();
            c2heA05.A2m(EnumC49722Gy.A03);
            c2heA05.A2U();
            c2heA05.A2p(migColorSchemeA0Z);
            AbstractC165607oQ.A1L(c26uA00, c2heA05);
            c26uA00.A16(C01903.facecast_live_indicator_bg);
            c26uA00.A10(7.0f);
            c26uA00.A11(3.5f);
            c26uA00.A1s(AnonymousClass277.ALL, 14.0f);
        }
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A01)};
    }
}
