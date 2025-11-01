package p000X;

import android.content.res.Resources;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GqT */
/* loaded from: classes7.dex */
public final class C35346GqT implements HNZ {
    public static final HR5 A01 = new C35399GrO();
    public final C273418w A00 = AbstractC165607oQ.A0N();

    @Override // p000X.HNZ
    public ImmutableList DFf(G65 g65, ImmutableList immutableList) throws Resources.NotFoundException {
        ImmutableList immutableListBuild;
        ImmutableList immutableListA0c;
        String strA0k;
        EL0 el0;
        C24750yX.A0G(immutableList, 0);
        if (immutableList.isEmpty()) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                G4C g4c = (G4C) c4ggA0e.next();
                C24750yX.A0F(g4c);
                ImmutableList immutableList2 = g4c.A01;
                if (immutableList2.isEmpty()) {
                    immutableListA0c = C18N.A0c();
                } else {
                    EL0 el02 = g4c.A00;
                    AbstractC33235FmB abstractC33235FmB = AbstractC33235FmB.$redex_init_class;
                    int iOrdinal = el02.ordinal();
                    if (iOrdinal == 1) {
                        strA0k = g4c.A03;
                        if (strA0k == null) {
                            strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A06(this.A00), 2132033728);
                        }
                        el0 = EL0.A0l;
                    } else if (iOrdinal == 2) {
                        strA0k = AbstractC93744aC.A06(this.A00).getString(2132033728);
                        el0 = EL0.A0X;
                    } else if (iOrdinal == 4) {
                        strA0k = AbstractC93744aC.A06(this.A00).getString(2132032671);
                        el0 = EL0.A0a;
                    } else if (iOrdinal != 15) {
                        if (iOrdinal == 7) {
                            strA0k = AbstractC93744aC.A06(this.A00).getString(2132033650);
                            el0 = EL0.A0W;
                        }
                        immutableListA0c = C18N.A0c();
                    } else {
                        strA0k = AbstractC93744aC.A06(this.A00).getString(2132033728);
                        el0 = EL0.A0d;
                    }
                    if (immutableList2.isEmpty()) {
                        immutableListA0c = ImmutableList.m410of();
                    } else {
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        if (strA0k != null) {
                            builder2.add((Object) new F2r(el0, strA0k));
                        }
                        C4GG c4ggA0e2 = C18N.A0e(immutableList2);
                        while (c4ggA0e2.hasNext()) {
                            C30246EEu c30246EEu = (C30246EEu) c4ggA0e2.next();
                            Object objA07 = c30246EEu.A07(A01, c30246EEu);
                            if (objA07 != null) {
                                builder2.add(objA07);
                            }
                        }
                        immutableListA0c = builder2.build();
                    }
                    C24750yX.A0C(immutableListA0c);
                }
                builder.addAll(immutableListA0c);
            }
            immutableListBuild = builder.build();
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }
}
