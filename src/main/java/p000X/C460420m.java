package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.20m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C460420m extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC883249o A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34551e9 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public C460420m() {
        super("TabBar");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String str;
        C1GB c1gbA2N;
        C2H1 c2h1;
        Resources resources;
        int i;
        String quantityString;
        FbUserSession fbUserSession = this.A01;
        ImmutableList immutableList = this.A05;
        int i2 = this.A00;
        MigColorScheme migColorScheme = this.A04;
        C34551e9 c34551e9 = this.A03;
        boolean z = this.A06;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(immutableList, 2);
        C24750yX.A0G(migColorScheme, 4);
        boolean zBooleanValue = ((Boolean) C272118f.A01(98454)).booleanValue();
        C45621zW c45621zW = (C45621zW) C272118f.A01(67738);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        Iterator<E> it = immutableList.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                final ImmutableList immutableListBuild = builder.build();
                C24750yX.A0C(immutableListBuild);
                int i4 = 0;
                C2GO c2goA00 = C2GL.A00(c41681s6);
                c2goA00.A29("row");
                c2goA00.A2P(new C1H4(immutableListBuild) { // from class: X.2Gj
                    public static final long A01 = Double.doubleToRawLongBits(56.0d);
                    public final List A00;

                    {
                        this.A00 = immutableListBuild;
                    }

                    @Override // p000X.C1H4
                    public C1GB render(C479229a c479229a) {
                        C24750yX.A0G(c479229a, 0);
                        List<C1GB> list = this.A00;
                        float size = 100.0f / list.size();
                        C29Y c29y = C29X.A02;
                        C29X c29x = new C29X(null, new C61682qx(C0RG.A0C, 0, A01));
                        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
                        C28u c28u = C28u.CENTER;
                        C41681s6 c41681s62 = c479229a.A06;
                        C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
                        for (C1GB c1gb : list) {
                            C2GO c2goA002 = C2GL.A00(c2h4.A00);
                            c2goA002.A0q(size);
                            c2goA002.A2P(c1gb);
                            c2h4.A00(c2goA002.A2N());
                        }
                        return C2H5.A0g(c41681s62, c2h4, c29x, null, null, c28u, enumC49622Gn, null, false);
                    }
                });
                c26uA01.A2P(c2goA00.A2N());
                C2GO c2goA002 = C2GL.A00(c41681s6);
                ImmutableList.Builder builder2 = new ImmutableList.Builder();
                Iterator<E> it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i5 = i4 + 1;
                    if (i4 >= 0) {
                        C460720p c460720p = (C460720p) next;
                        boolean z2 = i4 == i2;
                        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                        c26uA012.A2R(C28u.CENTER);
                        c26uA012.A2S(EnumC49622Gn.CENTER);
                        if (c460720p == null) {
                            C24750yX.A08();
                        } else {
                            C45901zy c45901zy = c460720p.A00;
                            String strA0Z = AbstractC10760Rg.A0Z("tooltip_tab_", c460720p.A02.name());
                            if (c460720p.A05) {
                                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                                c49312FhA05.A2S(C2G7.A00(C41681s6.A00(c41681s6), c45901zy, c460720p.A01, migColorScheme));
                                c49312FhA05.A0z(3.2f);
                                str = c460720p.A04;
                                float f = str == null ? 56 : 32;
                                c49312FhA05.A0p(f);
                                c49312FhA05.A0a(f);
                                c1gbA2N = c49312FhA05.A2N();
                            } else {
                                C2GG c2ggA05 = C2GF.A05(c41681s6);
                                Context context = c41681s6.A0C;
                                C24750yX.A0C(context);
                                c2ggA05.A2T(C2G7.A00(context, c45901zy, c460720p.A01, migColorScheme));
                                c2ggA05.A2P(z2 ? migColorScheme.AWt() : migColorScheme.Aix());
                                c2ggA05.A2U(ImageView.ScaleType.CENTER_INSIDE);
                                str = c460720p.A04;
                                float f2 = str == null ? 56 : 32;
                                c2ggA05.A0p(f2);
                                c2ggA05.A0a(f2);
                                c2ggA05.A29(strA0Z);
                                c2ggA05.A2A(strA0Z);
                                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    c2ggA05.A0D();
                                }
                                c1gbA2N = c2ggA05.A00;
                            }
                            c26uA012.A2P(c1gbA2N);
                            if (str == null) {
                                c2h1 = null;
                            } else {
                                C29T c29t = C29T.A0A;
                                U9Q u9q = z2 ? EnumC45781zm.A02 : C29V.A0B;
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                C29Y c29y = C29X.A02;
                                c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, AbstractC43861wL.A03, null, new C29X(new C29X(null, new C61692qy(C0RG.A0j, Integer.valueOf(EnumC49692Gu.A04.asInt), 0)), new C61682qx(C0RG.A0A, 0, Double.doubleToRawLongBits(-4.0d))), null, EnumC49722Gy.A04, u9q, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
                            }
                            c26uA012.A2P(c2h1);
                            builder2.add((Object) c26uA012.A00);
                            i4 = i5;
                        }
                    }
                }
                final ImmutableList immutableListBuild2 = builder2.build();
                C24750yX.A0C(immutableListBuild2);
                C2GO c2goA003 = C2GL.A00(c41681s6);
                c2goA003.A29("row");
                c2goA003.A2P(new C1H4(immutableListBuild2) { // from class: X.2Gj
                    public static final long A01 = Double.doubleToRawLongBits(56.0d);
                    public final List A00;

                    {
                        this.A00 = immutableListBuild2;
                    }

                    @Override // p000X.C1H4
                    public C1GB render(C479229a c479229a) {
                        C24750yX.A0G(c479229a, 0);
                        List<C1GB> list = this.A00;
                        float size = 100.0f / list.size();
                        C29Y c29y2 = C29X.A02;
                        C29X c29x = new C29X(null, new C61682qx(C0RG.A0C, 0, A01));
                        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
                        C28u c28u = C28u.CENTER;
                        C41681s6 c41681s62 = c479229a.A06;
                        C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
                        for (C1GB c1gb : list) {
                            C2GO c2goA0022 = C2GL.A00(c2h4.A00);
                            c2goA0022.A0q(size);
                            c2goA0022.A2P(c1gb);
                            c2h4.A00(c2goA0022.A2N());
                        }
                        return C2H5.A0g(c41681s62, c2h4, c29x, null, null, c28u, enumC49622Gn, null, false);
                    }
                });
                c2goA002.A2P(c2goA003.A2N());
                c2goA002.A25(C2GD.ABSOLUTE);
                c2goA002.A1v(AnonymousClass277.ALL, 0.0f);
                c2goA002.A29("wrapper");
                c26uA01.A2P(c2goA002.A2N());
                c26uA01.A29("column");
                C26T c26t = c26uA01.A00;
                if (!z) {
                    return c26t;
                }
                C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                AbstractC57732iG.A01(c26uA013, 8);
                c26uA013.A2P(c26t);
                c26uA013.A29("shadow_container");
                return c26uA013.A00;
            }
            Object next2 = it.next();
            int i6 = i3 + 1;
            if (i3 < 0) {
                break;
            }
            C460720p c460720p2 = (C460720p) next2;
            EnumC34711eb enumC34711eb = (i2 < 0 || i2 >= immutableList.size()) ? null : ((C460720p) immutableList.get(i2)).A02;
            C42271tO c42271tO = c460720p2.A01;
            EnumC34711eb enumC34711eb2 = c460720p2.A02;
            ((C2GA) c45621zW.A00.A00.get()).A01(C45621zW.A00(enumC34711eb), C45621zW.A01(enumC34711eb2), c42271tO);
            boolean z3 = true;
            boolean z4 = zBooleanValue || (c34551e9 != null && c34551e9.A01(enumC34711eb2.tabFinderKey));
            C2GB c2gb = new C2GB(c41681s6, new C2G9());
            c2gb.A2R(fbUserSession);
            c2gb.A2S(Integer.valueOf(enumC34711eb2.hashCode()));
            c2gb.A2P(migColorScheme.BHB());
            c2gb.A2Q(migColorScheme.BCk());
            Context context2 = c41681s6.A0C;
            C24750yX.A0C(context2);
            String str2 = c460720p2.A03;
            int size = immutableList.size();
            int i7 = c42271tO.A00;
            if (i7 <= 0) {
                quantityString = "";
            } else {
                if (C24750yX.areEqual(c42271tO.A01, "ACTIVE_NOW")) {
                    resources = context2.getResources();
                    i = R.plurals._name_removed__res_0x7f120108;
                } else {
                    EnumC34711eb enumC34711eb3 = EnumC34711eb.A0A;
                    resources = context2.getResources();
                    i = R.plurals._name_removed__res_0x7f120109;
                    if (enumC34711eb2 == enumC34711eb3) {
                        i = R.plurals._name_removed__res_0x7f12010a;
                    }
                }
                quantityString = resources.getQuantityString(i, i7, Integer.valueOf(i7));
                C24750yX.A0C(quantityString);
            }
            String string = context2.getString(2132033855, Integer.valueOf(i3 + 1), Integer.valueOf(size));
            C24750yX.A0C(string);
            StringBuilder sb = new StringBuilder();
            AbstractC49542Gf.A08(str2, sb, true);
            AbstractC49542Gf.A08(quantityString, sb, true);
            AbstractC49542Gf.A08(string, sb, true);
            String string2 = sb.toString();
            C24750yX.A0C(string2);
            C2G9 c2g9 = c2gb.A01;
            c2g9.A06 = string2;
            c2g9.A07 = C0RG.A00;
            c2gb.A0a(56.0f);
            C1GE c1ge = C1GE.A03;
            c2gb.A1a(c41681s6.A06(c1ge, C460420m.class, "TabBar", new Object[]{c460720p2}, -1351902487));
            c2gb.A1g(z4 ? c41681s6.A06(c1ge, C460420m.class, "TabBar", new Object[]{enumC34711eb2}, 71235917) : null);
            if (i3 != i2) {
                z3 = false;
            }
            c2g9.A09 = z3;
            c2gb.A2A(AbstractC10760Rg.A0Z("tab_", enumC34711eb2.name()));
            builder.add((Object) c2gb.A2N());
            i3 = i6;
        }
        AbstractC16250gj.A1L();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A06), this.A04, Integer.valueOf(this.A00), this.A02, this.A01, this.A03, this.A05};
    }
}
