package p000X;

import android.content.res.Resources;
import android.graphics.drawable.LayerDrawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* renamed from: X.6hl */
/* loaded from: classes4.dex */
public final class C140506hl extends AbstractC63432tz {
    public static final int A04 = AbstractC81593qX.A02(32.0f);

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C83K A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C140506hl() {
        super("MigGlyphFavicon");
        this.A00 = A04;
    }

    public static C140516hm A05(C41681s6 c41681s6) {
        return new C140516hm(c41681s6, new C140506hl());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A01;
        C83K c83k = this.A02;
        MigColorScheme migColorScheme = this.A03;
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c83k, 2);
        C24750yX.A0G(migColorScheme, 3);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        Resources resources = c41681s6.A0C.getResources();
        C24750yX.A0C(resources);
        LayerDrawable layerDrawableA00 = C83M.A00(resources, c45761zk, c83k, migColorScheme);
        if (layerDrawableA00 == null) {
            return null;
        }
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A1J(i);
        c49312FhA05.A19(i);
        c49312FhA05.A2S(layerDrawableA00);
        c49312FhA05.A2T(ImageView.ScaleType.CENTER_INSIDE);
        return c49312FhA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A02, Integer.valueOf(this.A00)};
    }
}
