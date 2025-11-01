package p000X;

import com.facebook.messaging.integrity.frx.model.FeedbackTag;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.GIm */
/* loaded from: classes7.dex */
public final class C34330GIm {
    public static final long A04 = TimeUnit.HOURS.toSeconds(12);
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public static final C32981Fge A00(C38022I4p c38022I4p) {
        String strA0m;
        HT4 ht4A0J;
        String strA0k;
        String strA0k2;
        if (c38022I4p == null || (strA0m = c38022I4p.A0m()) == null) {
            return null;
        }
        HT4 ht4A0N = ECF.A0N(c38022I4p, C58462jc.class, 289520086);
        HT4 ht4A0J2 = C18N.A0J(c38022I4p, C58462jc.class, -2060497896, 177872488);
        HT4 ht4A0J3 = C18N.A0J(c38022I4p, C58462jc.class, -660740796, -105032229);
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c38022I4p, C58462jc.class, -246564796, 2010689673);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableListA0x);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
            C24750yX.A0F(ht4A0V);
            String strA0t = ht4A0V.A0t(-763807553);
            if (strA0t == null) {
                C18960nH.A0G("FRXModelTransformer", "tags type is null");
            } else {
                HT4 ht4A0N2 = ECF.A0N(ht4A0V, C58462jc.class, -774249549);
                if (ht4A0N2 == null || (strA0k = ht4A0N2.A0k()) == null) {
                    C18960nH.A0P("FRXModelTransformer", "tags title for type %s is null", strA0t);
                } else {
                    HT4 ht4A0J4 = C18N.A0J(ht4A0V, C58462jc.class, -1035029999, 879902191);
                    String strA0k3 = ht4A0J4 != null ? ht4A0J4.A0k() : null;
                    ImmutableList.m410of();
                    boolean booleanValue = ht4A0V.getBooleanValue(-1916279311);
                    ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                    C4GG c4ggA0l = ECI.A0l(ht4A0V, C58462jc.class, -2079582536, -2130358826);
                    while (c4ggA0l.hasNext()) {
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0l);
                        C24750yX.A0F(ht4A0V2);
                        String strA0t2 = ht4A0V2.A0t(-763807553);
                        if (strA0t2 == null) {
                            C18960nH.A0G("FRXModelTransformer", "subtag type is null");
                        } else {
                            HT4 ht4A0N3 = ECF.A0N(ht4A0V2, C58462jc.class, 1766308393);
                            if (ht4A0N3 == null || (strA0k2 = ht4A0N3.A0k()) == null) {
                                C18960nH.A0P("FRXModelTransformer", "subtag title for type %s is null", strA0t2);
                            } else {
                                builderA0x2.add((Object) new FeedbackTag(ImmutableList.m410of(), null, strA0t2, strA0k2, true, false, ht4A0V2.getBooleanValue(-1916279311)));
                            }
                        }
                    }
                    ImmutableList immutableListBuild = builderA0x2.build();
                    C2N6.A07(immutableListBuild, "children");
                    builderA0x.add((Object) new FeedbackTag(immutableListBuild, strA0k3, strA0t, strA0k, false, false, booleanValue));
                }
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        String strA0k4 = null;
        ImmutableList immutableListA0c = c38022I4p.A0c(1538702279, C58462jc.class, 333818760);
        if (immutableListA0c != null) {
            C4GG c4ggA0e2 = C18N.A0e(immutableListA0c);
            while (true) {
                if (!c4ggA0e2.hasNext()) {
                    break;
                }
                HT4 ht4A0V3 = AbstractC93734aB.A0V(c4ggA0e2);
                if (ht4A0V3 != null && (ht4A0J = C18N.A0J(ht4A0V3, C58462jc.class, 954925063, -628149864)) != null) {
                    strA0k4 = ht4A0J.A0k();
                    break;
                }
            }
        }
        ImmutableList.m410of();
        String strA0k5 = ht4A0N != null ? ht4A0N.A0k() : null;
        String strA0k6 = ht4A0J2 != null ? ht4A0J2.A0k() : null;
        String strA0k7 = ht4A0J3 != null ? ht4A0J3.A0k() : null;
        C32981Fge c32981Fge = new C32981Fge();
        c32981Fge.A01 = strA0k4;
        C2N6.A07(immutableListA01, "feedbackTags");
        c32981Fge.A00 = immutableListA01;
        c32981Fge.A02 = strA0m;
        c32981Fge.A03 = strA0k7;
        c32981Fge.A04 = strA0k6;
        c32981Fge.A05 = strA0k5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32981Fge;
    }
}
