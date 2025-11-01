package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.location.model.NearbyPlace;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.Glx */
/* loaded from: classes7.dex */
public final class C35183Glx implements InterfaceC55678Rmf {
    @Override // p000X.InterfaceC55678Rmf
    public /* bridge */ /* synthetic */ ImmutableList DFX(C48673NGf c48673NGf, Object obj) {
        ImmutableList immutableListM410of;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        ImmutableList immutableListA0b;
        HT4 ht4A0N;
        HT4 ht4A0O;
        HT4 ht4 = (HT4) obj;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C58462jc.class, -1368650173, -193652451)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, -934427458, 132997295)) == null || (immutableListA0b = ht4A0J2.A0b(-448960895, C58462jc.class)) == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator<E> it = immutableListA0b.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                if (ht4A0V != null && (ht4A0N = AbstractC22353AkE.A0N(ht4A0V, C58462jc.class, -1970243952)) != null && ht4A0N.A0m() != null && ht4A0N.A0l() != null && (ht4A0O = ECF.A0O(ht4A0N, C58462jc.class, -1202186417)) != null && ht4A0O.A0n() != null && ht4A0N.A0L(1901043637, C58462jc.class, -1505274153) != null) {
                    HT4 ht4A0N2 = AbstractC22353AkE.A0N(ht4A0V, C58462jc.class, -1970243952);
                    if (ht4A0N2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA0m = ht4A0N2.A0m();
                    String strA0l = ht4A0N2.A0l();
                    HT4 ht4A0O2 = ECF.A0O(ht4A0N2, C58462jc.class, -1202186417);
                    if (ht4A0O2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA0n = ht4A0O2.A0n();
                    TreeJNI treeJNIA0L = ht4A0N2.A0L(1901043637, C58462jc.class, -1505274153);
                    if (treeJNIA0L == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Double dValueOf = Double.valueOf(treeJNIA0L.getDoubleValue(-1439978388));
                    Double dValueOf2 = Double.valueOf(treeJNIA0L.getDoubleValue(137365935));
                    String strA10 = ECI.A10(ht4A0V.A0t(2144428955), null);
                    HT4 ht4A0J3 = C18N.A0J(ht4A0N2, C58462jc.class, -1147692044, 15968635);
                    builder.add((Object) new NearbyPlace(null, dValueOf, dValueOf2, null, strA10, ht4A0J3 != null ? ECI.A10(ht4A0J3.A0t(21980740), null) : null, strA0m, strA0l, strA0n, false, false, false));
                }
            }
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
