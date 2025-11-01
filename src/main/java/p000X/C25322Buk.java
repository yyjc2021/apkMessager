package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;

/* renamed from: X.Buk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25322Buk extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EBN A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public C25322Buk() {
        super("ProfileAboutUnitComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1339854505) {
            C4AQ c4aq = c89744Gn.A00.A01;
            ((C25322Buk) c4aq).A02.Bve((String) AbstractC22354AkF.A0v(c89744Gn));
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        HT4 ht4;
        C23851BOe c23851BOe;
        FbUserSession fbUserSession = this.A00;
        String str = this.A04;
        C58462jc c58462jc = this.A01;
        MigColorScheme migColorScheme = this.A03;
        if (C58462jc.A07(-747506849, c58462jc) && c58462jc != null && (ht4 = (HT4) c58462jc.A0V(C58462jc.class, -1432671459)) != null && (c23851BOe = (C23851BOe) ht4.A0K(-1352178632, C23851BOe.class, 985722815)) != null && c23851BOe.A0w() != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG it = AbstractC22353AkE.A0p(c23851BOe.A0w(), BIS.class, 457319684).iterator();
            while (it.hasNext()) {
                arrayListA0t.add(AbstractC165607oQ.A0H(AbstractC93734aB.A0V(it), C58462jc.class, 1673182742, 1207439779));
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
            if (immutableListCopyOf != null && !immutableListCopyOf.isEmpty()) {
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it2 = immutableListCopyOf.iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                    if (ht4A0V != null) {
                        HT4 ht42 = (HT4) ht4A0V.A0Q(B82.class, -1449990429);
                        builder.add((Object) new C27310CsQ(ht42 != null ? ht42.A0k() : "", null, AbstractC22361AkM.A0r(ht4A0V, C58462jc.class, 3226745, 287579922), 0, false));
                    }
                }
                C24065BZm c24065BZmA05 = C25415BwF.A05(c41681s6);
                c24065BZmA05.A2O(fbUserSession);
                c24065BZmA05.A01.A04 = StringLocaleUtil.A00(AbstractC165607oQ.A09(c41681s6).getString(2132020930), str);
                c24065BZmA05.A02.set(3);
                C24012BXl c24012BXlA05 = C25447Bwl.A05(c41681s6);
                c24012BXlA05.A01.A00 = fbUserSession;
                c24012BXlA05.A02.set(1);
                c24012BXlA05.A01.A03 = builder.build();
                c24012BXlA05.A02.set(2);
                C89744Gn c89744GnA0G = c41681s6.A0G(C25322Buk.class, "ProfileAboutUnitComponent", new Object[]{"context_items"}, 1339854505);
                C25447Bwl c25447Bwl = c24012BXlA05.A01;
                c25447Bwl.A01 = c89744GnA0G;
                c25447Bwl.A02 = migColorScheme;
                BitSet bitSet = c24012BXlA05.A02;
                bitSet.set(0);
                AbstractC88894Cm.A03(bitSet, c24012BXlA05.A03);
                c24012BXlA05.A0D();
                c24065BZmA05.A2P(c24012BXlA05.A01);
                c24065BZmA05.A2Q(migColorScheme);
                c24065BZmA05.A01.A02 = c41681s6.A0G(C25322Buk.class, "ProfileAboutUnitComponent", new Object[]{"context_items_title"}, 1339854505);
                return C24065BZm.A06(c24065BZmA05);
            }
        }
        return AbstractC22352AkD.A0P();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, this.A04, this.A00, this.A01, C18N.A0g()};
    }
}
