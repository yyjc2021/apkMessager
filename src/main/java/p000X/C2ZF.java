package p000X;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.2ZF */
/* loaded from: classes2.dex */
public final class C2ZF extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A05;

    public C2ZF() {
        super("ThreadSnippetTextComponent");
    }

    public static C2ZG A05(C41681s6 c41681s6) {
        return new C2ZG(c41681s6, new C2ZF());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A01;
        CharSequence charSequence = this.A05;
        U9Q u9q = this.A02;
        C29T c29t = this.A03;
        MigColorScheme migColorScheme = this.A04;
        Drawable drawable = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(charSequence, 2);
        C24750yX.A0G(u9q, 3);
        C24750yX.A0G(c29t, 4);
        C24750yX.A0G(migColorScheme, 5);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2R(C28u.BASELINE);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61692qy(C0RG.A08, "thread_last_msg", 2));
        C2H1 c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29x, null, EnumC49722Gy.A04, u9q, null, c29t, migColorScheme, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, 1, false, false, true, false, false, false, false);
        if (drawable != null) {
            C44301x5 c44301x5 = new C44301x5();
            c2h1.measure(c41681s6, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5);
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A0Z(0.0f);
            anonymousClass273A012.A19(c44301x5.A00);
            anonymousClass273A012.A1o(C28u.FLEX_START);
            anonymousClass273A012.A2R(C28u.CENTER);
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(drawable);
            anonymousClass273A012.A2O(c49312FhA05);
            anonymousClass273A01.A2P(anonymousClass273A012.A00);
        }
        anonymousClass273A01.A2P(c2h1);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A01, this.A00, this.A05, this.A02, this.A03};
    }
}
