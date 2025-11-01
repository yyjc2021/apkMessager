package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

@Deprecated
/* renamed from: X.Exm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32026Exm extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public G4G A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A07;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A08;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A09;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int[] A0D;
    public static final CallerContext A0G = CallerContext.A06(C34669GdN.class);
    public static final int A0E = EnumC45451zD.A06.A00();
    public static final int A0F = AbstractC22353AkE.A02();

    public C32026Exm() {
        super("LegacyMigSegmentedTabs");
        this.A0C = true;
        this.A02 = A0F;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            int iA01 = AnonymousClass001.A01(c89744Gn.A03[0]);
            C32026Exm c32026Exm = (C32026Exm) c4aq;
            G4G g4g = c32026Exm.A04;
            boolean z = c32026Exm.A0C;
            C18P.A1J(g4g, view);
            if (z) {
                JLD jld = g4g.A02;
                boolean z2 = g4g.A04;
                int left = view.getLeft();
                int width = view.getWidth();
                int i2 = g4g.A00;
                int i3 = 0;
                if (z2) {
                    int i4 = left + (width / 2);
                    int i5 = i2 / 2;
                    if (i4 > i5) {
                        i3 = i4 - i5;
                    }
                } else if (width + left >= i2) {
                    i3 = left - 64;
                }
                C37313HnJ c37313HnJ = jld.A00;
                if (c37313HnJ != null) {
                    c37313HnJ.smoothScrollTo(i3, 0);
                }
                C41681s6 c41681s6 = g4g.A01;
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC165627oS.A0W(Integer.valueOf(iA01), 0), "updateState:LegacyMigSegmentedControl.updateSelectedTabState");
                }
                HOG hog = g4g.A03;
                if (hog != null) {
                    hog.CZ9(iA01);
                    return null;
                }
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A03;
        List list = this.A0A;
        int i = this.A00;
        MigColorScheme migColorScheme = this.A05;
        boolean z = this.A0B;
        List list2 = this.A09;
        List list3 = this.A08;
        Integer num = this.A06;
        Integer num2 = this.A07;
        int i2 = this.A02;
        int[] iArr = this.A0D;
        int i3 = this.A01;
        AbstractC93764aE.A13(c41681s6, fbUserSession, list);
        C24750yX.A0G(migColorScheme, 4);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            builderA0x.add((Object) C34669GdN.A00(c41681s6, migColorScheme, (CharSequence) list.get(i4), num, num2, list2, list3, iArr != null ? iArr[i4] : 0, i2, i4, AnonymousClass001.A1P(i4, i), z));
        }
        C2GK c2gkA05 = C2GI.A05(c41681s6);
        c2gkA05.A2Q(builderA0x.build());
        c2gkA05.A2O(i3);
        c2gkA05.A10(A0E);
        c2gkA05.A0D();
        C2GI c2gi = c2gkA05.A01;
        C24750yX.A0C(c2gi);
        return c2gi;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, Boolean.valueOf(this.A0B), this.A03, this.A08, this.A06, this.A09, this.A07, Boolean.valueOf(this.A0C), this.A04, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A0D, Integer.valueOf(this.A02), this.A0A};
    }
}
