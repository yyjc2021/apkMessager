package p000X;

import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.CyA */
/* loaded from: classes6.dex */
public final class C27589CyA {
    public final C37991kY A02 = C37991kY.A00();
    public final C273418w A01 = C273518x.A00(82551);
    public final C273418w A00 = AbstractC93754aD.A0Q(100100);

    public final ImmutableList A00() {
        C1BN.A09();
        try {
            String strA0v = C18N.A0v(C22937Au9.A00(this.A01.A00), 36879050219914155L);
            Object objA0N = this.A02.A0N(new FGR(), strA0v);
            C24750yX.A0C(objA0N);
            AbstractCollection abstractCollection = (AbstractCollection) objA0N;
            abstractCollection.size();
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) abstractCollection);
            C24750yX.A0F(immutableListCopyOf);
            return immutableListCopyOf;
        } catch (IOException e) {
            C18960nH.A0H("ChannelImageViewData", "Failed to parse CM emoji presets", e);
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0F(immutableListM410of);
            return immutableListM410of;
        }
    }

    public final ImmutableList A01() {
        try {
            String strA0v = C18N.A0v(C22937Au9.A00(this.A01.A00), 36879050220045229L);
            Object objA0N = this.A02.A0N(new M35(), strA0v);
            C24750yX.A0C(objA0N);
            AbstractCollection abstractCollection = (AbstractCollection) objA0N;
            abstractCollection.size();
            ArrayList arrayListA1S = AnonymousClass177.A1S(abstractCollection);
            Iterator it = abstractCollection.iterator();
            while (it.hasNext()) {
                AbstractCollection abstractCollection2 = (AbstractCollection) it.next();
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(abstractCollection2);
                Iterator it2 = abstractCollection2.iterator();
                while (it2.hasNext()) {
                    String strA0r = AbstractC93744aC.A0r(AnonymousClass001.A0h(it2));
                    C24750yX.A0G(strA0r, 0);
                    C0SZ c0szA01 = AbstractC17850l8.A01(strA0r, 16);
                    if (c0szA01 == null) {
                        AbstractC18180ln.A0i(strA0r);
                        throw C0RU.createAndThrow();
                    }
                    AnonymousClass001.A1J(arrayListA1S2, c0szA01.A00);
                }
                arrayListA1S.add(ImmutableList.copyOf((Collection) arrayListA1S2));
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA1S);
            C24750yX.A0F(immutableListCopyOf);
            return immutableListCopyOf;
        } catch (IOException e) {
            C18960nH.A0H("ChannelImageViewData", "Failed to parse CM selectable gradients", e);
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0F(immutableListM410of);
            return immutableListM410of;
        }
    }
}
