package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.5pi */
/* loaded from: classes4.dex */
public final class C122505pi {
    public FbUserSession A00;
    public C273418w A01;
    public C93804aI A02;
    public C122515pj A03;

    public static final ImmutableList A00(ImmutableList immutableList) {
        String strA0t;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            EnumC198259Yg enumC198259Yg = (EnumC198259Yg) ht4A0V.A0h(EnumC198259Yg.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1662702951);
            if (enumC198259Yg != null && (strA0t = ht4A0V.A0t(-1785530256)) != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("operation", Integer.valueOf(A02(ht4A0V, enumC198259Yg, mapA0w)));
                AbstractC93764aE.A1B(strA0t, mapA0w);
                builderA0x.add((Object) mapA0w);
            }
        }
        return C1C4.A01(builderA0x);
    }

    public static final ImmutableList A01(ImmutableList immutableList) {
        String strA0t;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            EnumC198259Yg enumC198259Yg = (EnumC198259Yg) ht4A0V.A0h(EnumC198259Yg.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1662702951);
            if (enumC198259Yg != null && (strA0t = ht4A0V.A0t(-1785530256)) != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("operation", Integer.valueOf(A02(ht4A0V, enumC198259Yg, mapA0w)));
                AbstractC93764aE.A1B(strA0t, mapA0w);
                builderA0x.add((Object) mapA0w);
            }
        }
        return C1C4.A01(builderA0x);
    }

    public static short A02(TreeJNI treeJNI, Enum r2, AbstractMap abstractMap) {
        abstractMap.put("argument", Integer.valueOf(treeJNI.getIntValue(-1589682499)));
        int iOrdinal = r2.ordinal();
        if (iOrdinal == 3) {
            return (short) 0;
        }
        if (iOrdinal == 1) {
            return (short) 1;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 4 ? (short) -1 : (short) 3;
        }
        return (short) 2;
    }

    public static final void A03(C122505pi c122505pi, String str, int i, int i2) {
        C93804aI c93804aI = c122505pi.A02;
        c93804aI.A03("ruleset_id", str);
        c93804aI.A02("ruleset_version", i);
        c93804aI.A02("ruleset_rules_count", i2);
    }

    public static final boolean A04(String str, int i) {
        if (str != null && str.length() != 0 && i >= 0) {
            return true;
        }
        IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("validateRulesetData: RulesetId is required");
        InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("AdvancedSafeBrowsingDbHandler", 970334098);
        interfaceC09250JqACl.CxF(illegalStateExceptionA0P);
        interfaceC09250JqACl.report();
        return false;
    }
}
