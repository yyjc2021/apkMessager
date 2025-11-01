package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.3lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79053lt extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC34141dR A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2JK A02;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A03;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC79033lr A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4VK A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;
    public static final EnumC79033lr A0I = EnumC79033lr.A02;
    public static final U9Q A0H = EnumC45781zm.A0J;
    public static final U9Q A0G = EnumC44601xd.A09;
    public static final U9Q A0F = EnumC45781zm.A0G;

    public C79053lt() {
        super("MigIconButton");
        this.A0A = A0I;
        this.A0E = true;
        this.A09 = A0H;
    }

    public static C79063lu A05(C41681s6 c41681s6) {
        return new C79063lu(c41681s6, new C79053lt());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        float f;
        U9Q u9qA00;
        FbUserSession fbUserSession = this.A00;
        EnumC34141dR enumC34141dR = this.A01;
        C2JK c2jk = this.A02;
        MigColorScheme migColorScheme = this.A0C;
        boolean z = this.A0E;
        EnumC79033lr enumC79033lr = this.A0A;
        C4VK c4vk = this.A0B;
        C89744Gn c89744Gn = this.A03;
        C89744Gn c89744Gn2 = this.A04;
        U9Q u9q = this.A06;
        U9Q u9q2 = this.A05;
        U9Q u9q3 = this.A07;
        U9Q u9q4 = this.A09;
        CharSequence charSequence = this.A0D;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(enumC34141dR, 2);
        C24750yX.A0G(c2jk, 3);
        C24750yX.A0G(migColorScheme, 4);
        C24750yX.A0G(enumC79033lr, 6);
        C24750yX.A0G(u9q4, 13);
        if (enumC34141dR == EnumC34141dR.A1v) {
            throw C18N.A0k();
        }
        C79083lw c79083lwA05 = C79073lv.A05(c41681s6);
        c79083lwA05.A2T(migColorScheme);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        Drawable drawableA07 = ((C45761zk) C272118f.A01(16710)).A07(enumC34141dR, c2jk);
        if (AbstractC49292Ff.A00(context) && AbstractC94014af.A00(enumC34141dR)) {
            drawableA07 = HV4.A00(drawableA07);
        }
        c79083lwA05.A2S(drawableA07);
        switch (c2jk) {
            case SIZE_24:
                f = 24.0f;
                break;
            case SIZE_32:
                f = 32.0f;
                break;
            case SIZE_36:
                f = 36.0f;
                break;
            case SIZE_40:
                f = 40.0f;
                break;
            case SIZE_60:
                f = 60.0f;
                break;
            case SIZE_62:
                f = 62.0f;
                break;
            default:
                throw AnonymousClass002.A05(c2jk, "Unsupported icon size: ", AnonymousClass001.A0k());
        }
        c79083lwA05.A2P(f);
        c79083lwA05.A2M(z);
        if (u9q == null) {
            u9q = enumC79033lr == EnumC79033lr.A04 ? EnumC45781zm.A0K : EnumC45781zm.A0J;
        }
        C79073lv c79073lv = c79083lwA05.A01;
        c79073lv.A04 = u9q;
        if (u9q2 == null) {
            u9q2 = A0F;
        }
        c79073lv.A03 = u9q2;
        if (u9q3 == null) {
            if (enumC79033lr == EnumC79033lr.A04) {
                if (!z) {
                    throw C18N.A0k();
                }
                u9qA00 = EnumC84673wg.A0B;
            } else if (enumC79033lr == EnumC79033lr.A02) {
                u9q3 = A0G;
            } else {
                u9qA00 = AbstractC202129iR.A00(A0G);
            }
            u9q3 = u9qA00;
        }
        c79073lv.A05 = u9q3;
        c79083lwA05.A2U(String.valueOf(charSequence));
        c79083lwA05.A1x(AnonymousClass277.ALL, EnumC45451zD.A03.A00());
        c79083lwA05.A1a(c89744Gn);
        c79083lwA05.A1g(c89744Gn2);
        C79073lv c79073lvA2O = c79083lwA05.A2O();
        if (c4vk == null) {
            return c79073lvA2O;
        }
        if (!c4vk.A03) {
            C26u c26uA00 = C26D.A00(c41681s6);
            c26uA00.A2U();
            c26uA00.A2P(c79073lvA2O);
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2o(c4vk.A01);
            c2heA05.A2n(u9q4);
            c2heA05.A2Q();
            c2heA05.A2p(migColorScheme);
            c2heA05.A2q(c4vk.A02);
            c2heA05.A0p(60.0f);
            c2heA05.A0s(c4vk.A00);
            c26uA00.A2P(c2heA05.A2N());
            c26uA00.A1B(2);
            return c26uA00.A00;
        }
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2V();
        boolean z2 = c4vk.A04;
        anonymousClass273A00.A00.A05 = z2;
        anonymousClass273A00.A2U();
        anonymousClass273A00.A2P(c79073lvA2O);
        AnonymousClass277 anonymousClass277 = z2 ? AnonymousClass277.RIGHT : AnonymousClass277.LEFT;
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A2o(c4vk.A01);
        c2heA052.A2n(u9q4);
        c2heA052.A2Q();
        c2heA052.A2p(migColorScheme);
        c2heA052.A2q(c4vk.A02);
        c2heA052.A0p(60.0f);
        c2heA052.A1s(anonymousClass277, c4vk.A00);
        anonymousClass273A00.A2P(c2heA052.A2N());
        anonymousClass273A00.A1B(2);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0A, this.A0B, this.A03, this.A0C, this.A0D, Boolean.valueOf(this.A0E), this.A00, this.A05, this.A06, this.A07, this.A01, this.A02, this.A04, this.A08, this.A09};
    }
}
