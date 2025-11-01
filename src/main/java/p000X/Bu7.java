package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class Bu7 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A01;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public Bu7() {
        super("ProfileFeaturedPhotosUnitComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        ImmutableList immutableListA0a;
        String strA0n;
        FbUserSession fbUserSession = this.A00;
        C58462jc c58462jc = this.A01;
        MigColorScheme migColorScheme = this.A03;
        C89744Gn c89744Gn = this.A02;
        if (!C58462jc.A07(-747506849, c58462jc) || c58462jc == null || (ht4 = (HT4) c58462jc.A0V(C58462jc.class, -1432671459)) == null || (ht4A0J = C18N.A0J(ht4, C58462jc.class, 1597983065, -489953237)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 347943346, 1431385736)) == null || (immutableListA0a = ht4A0J2.A0a(-1649811745, C58462jc.class)) == null || immutableListA0a.isEmpty()) {
            return AbstractC22352AkD.A0P();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableListA0a.iterator();
        while (it.hasNext()) {
            HT4 ht4A0J3 = C18N.A0J(AbstractC93734aB.A0V(it), C58462jc.class, 2047971013, 1227550924);
            if (ht4A0J3 != null && (strA0n = ht4A0J3.A0n()) != null) {
                builder.add((Object) strA0n);
            }
        }
        C24065BZm c24065BZmA05 = C25415BwF.A05(c41681s6);
        c24065BZmA05.A2O(fbUserSession);
        c24065BZmA05.A01.A04 = AbstractC22352AkD.A0p(c24065BZmA05, 2132020902);
        c24065BZmA05.A02.set(3);
        c24065BZmA05.A01.A02 = c89744Gn;
        c24065BZmA05.A2Q(migColorScheme);
        C25386Bvm c25386Bvm = new C25386Bvm();
        C24013BXm c24013BXm = new C24013BXm(c25386Bvm, c41681s6, 0, 0);
        c24013BXm.A03 = new String[]{"colorScheme", "featuredPhotosUris"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24013BXm.A02 = bitSetA1D;
        c24013BXm.A01 = c25386Bvm;
        c24013BXm.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableListBuild = builder.build();
        C25386Bvm c25386Bvm2 = c24013BXm.A01;
        c25386Bvm2.A02 = immutableListBuild;
        BitSet bitSet = c24013BXm.A02;
        bitSet.set(1);
        c25386Bvm2.A01 = migColorScheme;
        bitSet.set(0);
        c25386Bvm2.A00 = c89744Gn;
        AbstractC88894Cm.A05(bitSet, c24013BXm.A03, 2);
        c24013BXm.A0D();
        c24065BZmA05.A2P(c24013BXm.A01);
        return C24065BZm.A06(c24065BZmA05);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A00, this.A01};
    }
}
