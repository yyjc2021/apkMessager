package p000X;

import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mgp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47360Mgp {
    public static N2X A00(C45781Lk0 c45781Lk0) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String strA0n = c45781Lk0.A0L(255132363, C45774Ljt.class, -827956716) == null ? null : C18N.A0J(c45781Lk0, C45774Ljt.class, 255132363, -827956716).A0n();
        String strA0t = c45781Lk0.A0t(1116746523);
        String strA0m = c45781Lk0.A0m();
        String strA0t2 = c45781Lk0.A0t(-1687995983);
        String strA0m2 = c45781Lk0.A0L(1554253136, C45773Ljs.class, -2054106846) != null ? C18N.A0J(c45781Lk0, C45773Ljs.class, 1554253136, -2054106846).A0m() : null;
        int intValue = c45781Lk0.getIntValue(1116903569);
        String strA0t3 = c45781Lk0.A0t(176257872);
        HT4 ht4A0J = C18N.A0J(c45781Lk0, C45780Ljz.class, -163912672, 242321406);
        C46975MYu c46975MYu = null;
        if (ht4A0J != null) {
            String strA0k = ht4A0J.A0L(-1126520037, C45776Ljv.class, -1050730616) != null ? C18N.A0J(ht4A0J, C45776Ljv.class, -1126520037, -1050730616).A0k() : null;
            String strA0k2 = ht4A0J.A0L(-1285454255, C45777Ljw.class, -450054108) != null ? C18N.A0J(ht4A0J, C45777Ljw.class, -1285454255, -450054108).A0k() : null;
            String strA0k3 = ht4A0J.A0L(507156368, C45778Ljx.class, -555604543) != null ? C18N.A0J(ht4A0J, C45778Ljx.class, 507156368, -555604543).A0k() : null;
            String strA0k4 = ht4A0J.A0L(240288685, C45779Ljy.class, -614789982) != null ? C18N.A0J(ht4A0J, C45779Ljy.class, 240288685, -614789982).A0k() : null;
            C46975MYu c46975MYu2 = new C46975MYu();
            c46975MYu2.A00 = strA0k;
            c46975MYu2.A01 = strA0k2;
            c46975MYu2.A02 = strA0k3;
            c46975MYu2.A03 = strA0k4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c46975MYu = c46975MYu2;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0h = AbstractC93754aD.A0h(c45781Lk0, C45775Lju.class, 1185095728, -1574113846);
        while (c4ggA0h.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
            if (ht4A0V != null && !Platform.stringIsNullOrEmpty(ht4A0V.A0m())) {
                builderA0x.add((Object) ht4A0V.A0m());
            }
        }
        N00 n00 = new N00();
        n00.A01 = c45781Lk0.A0t(1666478383);
        n00.A00((MJ1) c45781Lk0.A0h(MJ1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1116948426));
        N36 n36 = new N36(n00);
        ImmutableList immutableListBuild = builderA0x.build();
        C2TI c2ti = (C2TI) c45781Lk0.A0h(C2TI.A0W, -266166380);
        c2ti.getClass();
        HashSet hashSetA0e = AbstractC93764aE.A0e("threadType", hashSetA0x, hashSetA0x);
        N2X n2x = new N2X();
        n2x.A05 = strA0m2;
        n2x.A06 = strA0t3;
        n2x.A00 = intValue;
        n2x.A07 = strA0t2;
        n2x.A08 = strA0m;
        n2x.A09 = strA0n;
        n2x.A02 = c46975MYu;
        n2x.A04 = immutableListBuild;
        n2x.A03 = n36;
        n2x.A0A = strA0t;
        n2x.A01 = c2ti;
        n2x.A0B = Collections.unmodifiableSet(hashSetA0e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n2x;
    }
}
