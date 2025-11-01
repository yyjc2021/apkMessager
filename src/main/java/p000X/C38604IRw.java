package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.IRw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38604IRw extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A00;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A01;

    public C38604IRw() {
        super("MigGlyphFaviconPile");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        List<C83K> list = this.A01;
        MigColorScheme migColorScheme = this.A00;
        boolean zA0U = C24750yX.A0U(c41681s6, list);
        C24750yX.A0G(migColorScheme, 2);
        AbstractC272018e.A05(114826);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        Context context = c41681s6.A0C;
        int iA04 = AbstractC81593qX.A04(C18N.A0F(context), 32.0f);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, zA0U ? 1 : 0);
        c49312FhA05.A1J((int) (iA04 + ((iA04 / 2) * Math.max(0.0d, Math.min(3.0d, list.size()) - 1.0d))));
        c49312FhA05.A19(iA04);
        Context contextA08 = AbstractC22353AkE.A08(context);
        C24750yX.A0G(c45761zkA0O, 2);
        KE7 ke7 = new KE7();
        ke7.A01 = migColorScheme;
        ke7.A00 = c45761zkA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList.Builder builder = ImmutableList.builder();
        for (C83K c83k : list) {
            if (c83k.A00 != null) {
                builder.add((Object) c83k);
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        C24750yX.A0G(fbUserSessionA08, 1);
        C37119Hiq c37119Hiq = new C37119Hiq();
        c37119Hiq.A05 = fbUserSessionA08;
        c37119Hiq.A04 = contextA08;
        c37119Hiq.A06 = ke7;
        c37119Hiq.A01 = iA04;
        c37119Hiq.A03 = (-iA04) / 2;
        c37119Hiq.A02 = iA04 / 8;
        c37119Hiq.A00 = 3;
        c37119Hiq.A08 = ImmutableList.m410of();
        c37119Hiq.A07 = ImmutableList.m410of();
        c37119Hiq.A09 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37119Hiq.A02(immutableListA01);
        c49312FhA05.A2S(c37119Hiq);
        return c49312FhA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
