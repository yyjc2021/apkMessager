package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HfV */
/* loaded from: classes8.dex */
public abstract class AbstractC36921HfV {
    public static final JT1 A00(LF7 lf7, L00 l00) {
        HT4 ht4A0J;
        C36958Hg8 c36958Hg8;
        C36957Hg7 c36957Hg7A0w;
        C36959Hg9 c36959Hg9;
        if (lf7 == null || (ht4A0J = C18N.A0J(lf7, C36963HgD.class, -503080909, -1314594595)) == null || (c36958Hg8 = (C36958Hg8) AbstractC165607oQ.A0H(ht4A0J, C36958Hg8.class, -120901596, 2056265452)) == null || (c36957Hg7A0w = c36958Hg8.A0w()) == null || (c36959Hg9 = (C36959Hg9) AbstractC165607oQ.A0H(c36957Hg7A0w, C36959Hg9.class, -106082957, 117198276)) == null) {
            return null;
        }
        if (l00 != null) {
            return AbstractC36961HgB.A00(c36959Hg9, l00);
        }
        throw AnonymousClass001.A0O();
    }

    public static final JT1 A01(C58462jc c58462jc, L00 l00) {
        HT4 ht4A0J;
        LF7 lf7;
        if (c58462jc == null || (ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 1688779723, 1789380129)) == null || (lf7 = (LF7) ht4A0J.A0K(-2040325063, LF7.class, 523235254)) == null) {
            return null;
        }
        return A00(lf7, l00);
    }

    public static final List A02(Map map) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Map mapA0x = C18O.A0x("initial", entryA13.getValue());
            C36526HXd c36526HXd = new C36526HXd();
            c36526HXd.A00 = false;
            c36526HXd.A01 = strA0j;
            c36526HXd.A02 = "egql";
            c36526HXd.A03 = mapA0x;
            c36526HXd.A00 = false;
            arrayListA0t.add(c36526HXd);
        }
        return arrayListA0t;
    }

    public static final Map A03(C38014I4h c38014I4h) {
        Class cls;
        int i;
        ImmutableList immutableListA0c;
        switch (c38014I4h.mTypeTag) {
            case 231023504:
                cls = I8T.class;
                i = -527254796;
                immutableListA0c = c38014I4h.A0c(-822903238, cls, i);
                break;
            case 1077683988:
                cls = I8S.class;
                i = -2024299706;
                immutableListA0c = c38014I4h.A0c(-822903238, cls, i);
                break;
            case 1116705372:
                cls = I8N.class;
                i = 2044361682;
                immutableListA0c = c38014I4h.A0c(-822903238, cls, i);
                break;
            default:
                immutableListA0c = null;
                break;
        }
        return A04(immutableListA0c, C43813Kll.A00, C43814Klm.A00);
    }

    public static final Map A04(List list, Function1 function1, Function1 function12) {
        if (list == null) {
            return C05A.A0E();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            Object objInvoke = function1.invoke(obj);
            if (objInvoke != null) {
                AbstractC22356AkH.A1V(objInvoke, obj, arrayListA0t);
            } else {
                AbstractC36971HgL.A02("FbBloksGraphQLParser", AbstractC10760Rg.A0Z("Unsupported GQL attribute with type ", (String) function12.invoke(obj)));
            }
        }
        return C05A.A08(arrayListA0t);
    }
}
