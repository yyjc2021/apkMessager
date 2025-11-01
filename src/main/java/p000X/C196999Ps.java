package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Ps */
/* loaded from: classes5.dex */
public final class C196999Ps extends AbstractC63432tz {
    public static final Boolean A06 = C18N.A0g();
    public static final Boolean A07 = AnonymousClass001.A0K();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A05;

    public C196999Ps() {
        super("ProfileActionBarButtonComponent");
        this.A03 = A07;
        this.A04 = A06;
    }

    public static C195329Jf A05(C41681s6 c41681s6) {
        C196999Ps c196999Ps = new C196999Ps();
        C195329Jf c195329Jf = new C195329Jf(c196999Ps, c41681s6, 0, 0);
        c195329Jf.A03 = new String[]{"colorScheme", "fbUserSession", "icon", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c195329Jf.A02 = bitSetA1D;
        c195329Jf.A01 = c196999Ps;
        c195329Jf.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195329Jf;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A01;
        Drawable drawable = this.A00;
        String str = this.A05;
        MigColorScheme migColorScheme = this.A02;
        Boolean bool = this.A04;
        Boolean bool2 = this.A03;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0p(65.0f);
        c26uA01.A0u(6.0f);
        c26uA01.A2U();
        if (bool.booleanValue()) {
            C22736Aqj c22736AqjA06 = C22735Aqi.A06(c41681s6);
            c22736AqjA06.A2R(fbUserSession);
            C79083lw c79083lwA05 = C79073lv.A05(c41681s6);
            c79083lwA05.A2T(migColorScheme);
            c79083lwA05.A2S(drawable);
            float fA00 = C5CC.A00(C0RG.A0C);
            c79083lwA05.A2P(fA00);
            c79083lwA05.A2U(str);
            C22735Aqi c22735Aqi = c22736AqjA06.A01;
            c22735Aqi.A04 = c79083lwA05.A2N();
            c22736AqjA06.A02.set(2);
            c22736AqjA06.A2U(migColorScheme);
            c22735Aqi.A00 = migColorScheme.AeB();
            c22736AqjA06.A2T(new C42271tO(1, "RED_DOT_SMALL"));
            c22736AqjA06.A2Q(fA00);
            c22736AqjA06.A2P(1.0f);
            c22736AqjA06.A2M(bool2.booleanValue());
            c22736AqjA06.A0r(4.0f);
            c26uA01.A2P(c22736AqjA06.A2N());
        } else {
            C79083lw c79083lwA052 = C79073lv.A05(c41681s6);
            c79083lwA052.A2T(migColorScheme);
            c79083lwA052.A2S(drawable);
            AbstractC165617oR.A1O(c79083lwA052, C0RG.A0C);
            c79083lwA052.A2U(str);
            c79083lwA052.A2M(bool2.booleanValue());
            c79083lwA052.A0r(4.0f);
            c26uA01.A2O(c79083lwA052);
        }
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A2q(str);
        c2heA0o.A2Q();
        c2heA0o.A2g(2);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2W();
        c2heA0o.A2U();
        c26uA01.A2O(c2heA0o);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A00, this.A03, this.A04, this.A05};
    }
}
