package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class Bu1 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public Bu1() {
        super("ProfileContextItemUnitComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        HT4 ht4;
        C58462jc c58462jcA0K;
        ImmutableList immutableListA1J;
        FbUserSession fbUserSession = this.A00;
        C58462jc c58462jc = this.A01;
        MigColorScheme migColorScheme = this.A02;
        if (!C58462jc.A07(-747506849, c58462jc) || c58462jc == null || (ht4 = (HT4) c58462jc.A0V(C58462jc.class, -1432671459)) == null || (c58462jcA0K = C18N.A0K(ht4, 419596123, -1270174586)) == null || (immutableListA1J = c58462jcA0K.A1J(1207439779)) == null || immutableListA1J.isEmpty()) {
            return AbstractC22352AkD.A0P();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableListA1J.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            if (ht4A0V != null) {
                HT4 ht42 = (HT4) ht4A0V.A0Q(B82.class, -1449990429);
                String strA0k = ht42 != null ? ht42.A0k() : "";
                HT4 ht4A0J = C18N.A0J(ht4A0V, C58462jc.class, 3226745, 287579922);
                builder.add((Object) new C27310CsQ(strA0k, null, ht4A0J != null ? ht4A0J.A0n() : null, 0, false));
            }
        }
        C24065BZm c24065BZmA05 = C25415BwF.A05(c41681s6);
        c24065BZmA05.A2O(fbUserSession);
        c24065BZmA05.A01.A04 = AbstractC22352AkD.A0p(c24065BZmA05, 2132020915);
        c24065BZmA05.A02.set(3);
        c24065BZmA05.A2Q(migColorScheme);
        C24012BXl c24012BXlA05 = C25447Bwl.A05(c41681s6);
        c24012BXlA05.A01.A00 = fbUserSession;
        c24012BXlA05.A02.set(1);
        ImmutableList immutableListBuild = builder.build();
        C25447Bwl c25447Bwl = c24012BXlA05.A01;
        c25447Bwl.A03 = immutableListBuild;
        BitSet bitSet = c24012BXlA05.A02;
        bitSet.set(2);
        c25447Bwl.A02 = migColorScheme;
        bitSet.set(0);
        AbstractC88894Cm.A03(bitSet, c24012BXlA05.A03);
        c24012BXlA05.A0D();
        c24065BZmA05.A2P(c24012BXlA05.A01);
        return C24065BZm.A06(c24065BZmA05);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
