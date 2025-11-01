package p000X;

import android.text.TextUtils;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* renamed from: X.AtI */
/* loaded from: classes6.dex */
public final class C22886AtI extends AbstractC63432tz {
    public static final TextUtils.TruncateAt A07 = TextUtils.TruncateAt.END;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A06;

    public C22886AtI() {
        super("MigConfigurableTitleBarTitle");
        this.A01 = A07;
        this.A00 = Integer.MAX_VALUE;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 466811311) {
            C27632Cyy c27632Cyy = (C27632Cyy) obj;
            View view = c27632Cyy.A00;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
            C0U5 c0u5 = c27632Cyy.A01;
            AbstractC93764aE.A0j(1, view, accessibilityNodeInfoCompat, c0u5);
            c0u5.A0Z(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.A02.setFocusable(true);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A05;
        CharSequence charSequence = this.A06;
        C29T c29t = this.A04;
        U9Q u9q = this.A03;
        TextUtils.TruncateAt truncateAt = this.A01;
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A0u(2, migColorScheme, c29t, u9q, truncateAt);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A2t(false);
        c2heA0n.A2g(i);
        c2heA0n.A2i(truncateAt);
        c2heA0n.A2q(charSequence);
        c2heA0n.A2o(c29t);
        c2heA0n.A2n(u9q);
        c2heA0n.A1h(c41681s6.A08(C22886AtI.class, "MigConfigurableTitleBarTitle"));
        c2heA0n.A2L(charSequence);
        c2heA0n.A01.A0X = false;
        c2heA0n.A2e(0.0f);
        c2heA0n.A2D(true);
        return c2heA0n.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A01, this.A02, Integer.valueOf(this.A00), this.A06, this.A03, this.A04};
    }
}
