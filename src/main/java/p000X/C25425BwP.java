package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BwP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25425BwP extends AbstractC63432tz {
    public static final U9Q A0D;
    public static final U9Q A0E;
    public static final U9Q A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC34141dR A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2JK A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A04;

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
    public C4VK A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    static {
        EnumC45781zm enumC45781zm = EnumC45781zm.A0H;
        A0D = enumC45781zm;
        A0E = EnumC45781zm.A0J;
        A0F = enumC45781zm;
    }

    public C25425BwP() {
        super("BloksMigIconButton");
        this.A03 = A0D;
        this.A0C = true;
        this.A06 = A0F;
        this.A07 = A0E;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1755229903) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            S2B s2b = ((C25425BwP) c4aq).A09;
            C24750yX.A0G(view, 2);
            if (s2b != null) {
                s2b.onClick(view);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        EnumC34141dR enumC34141dR = this.A01;
        C2JK c2jk = this.A02;
        MigColorScheme migColorScheme = this.A0A;
        boolean z = this.A0C;
        String str = this.A0B;
        S2B s2b = this.A09;
        C4VK c4vk = this.A08;
        U9Q u9q = this.A04;
        U9Q u9q2 = this.A03;
        U9Q u9q3 = this.A05;
        U9Q u9q4 = this.A07;
        U9Q u9q5 = this.A06;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, enumC34141dR, c2jk, migColorScheme);
        AbstractC165617oR.A1W(u9q2, 10, u9q4);
        C24750yX.A0G(u9q5, 13);
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s6);
        c79063luA0f.A2S(enumC34141dR);
        c79063luA0f.A2L(str);
        c79063luA0f.A2T(c2jk);
        c79063luA0f.A2M(z);
        c79063luA0f.A2Y(migColorScheme);
        c79063luA0f.A1a(s2b != null ? c41681s6.A0E(C25425BwP.class, "BloksMigIconButton", -1755229903) : null);
        C79053lt c79053lt = c79063luA0f.A01;
        c79053lt.A0B = c4vk;
        c79063luA0f.A2V(u9q);
        c79053lt.A05 = u9q2;
        c79063luA0f.A2W(u9q3);
        c79053lt.A09 = u9q4;
        c79053lt.A08 = u9q5;
        return c79063luA0f.A2O();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0B, this.A08, this.A0A, this.A00, this.A03, this.A04, this.A05, this.A01, this.A02, Boolean.valueOf(this.A0C), this.A09, this.A06, this.A07};
    }
}
