package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Crq */
/* loaded from: classes6.dex */
public final class C27277Crq {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0110  */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final BTP A00(C27277Crq c27277Crq, Object obj) {
        EnumC52235Pgy enumC52235Pgy;
        ?? A0y;
        HT4 ht4A0J;
        Object next;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        boolean z = obj instanceof BC3;
        String strA0t = null;
        if (!z || (ht4A0J3 = C18N.A0J((HT4) obj, BC2.class, -120528068, -141441028)) == null || (ht4A0J4 = C18N.A0J(ht4A0J3, BC0.class, 96784904, -294046016)) == null) {
            enumC52235Pgy = null;
            if (z) {
            }
            if (z || (ht4A0J = C18N.A0J((HT4) obj, BC2.class, -120528068, -141441028)) == null) {
                A0y = C17700kr.A00;
            } else {
                ImmutableList immutableListA0c = ht4A0J.A0c(-874822710, BC1.class, -792761270);
                A0y = AbstractC22356AkH.A0y(immutableListA0c);
                Iterator it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    try {
                        B83 b83 = (B83) AbstractC165607oQ.A0H(AbstractC93734aB.A0V(it), B83.class, -706587201, 314570322);
                        String strA0m = b83.A0m();
                        long j = strA0m != null ? Long.parseLong(strA0m) : -1L;
                        Iterator it2 = AbstractC165607oQ.A0x(b83, B83.class, -1838707556, 1677614347).iterator();
                        do {
                            next = null;
                            if (!it2.hasNext()) {
                                break;
                            }
                            next = it2.next();
                        } while (!C24750yX.areEqual(((B83) next).A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(58), -640756259), "DARK"));
                        B83 b832 = (B83) next;
                        ThreadThemeInfo threadThemeInfoA01 = AbstractC34239GEh.A01(b83, j);
                        if (b832 != null) {
                            ThreadThemeInfo threadThemeInfoA012 = AbstractC34239GEh.A01(b832, j);
                            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c27277Crq.A01);
                            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
                            c33291beA0Z.A01 = threadThemeInfoA01;
                            c33291beA0Z.A00 = threadThemeInfoA012;
                            Object objCsK = migColorSchemeA0o.CsK(c33291beA0Z.A00());
                            C24750yX.A0F(objCsK);
                            threadThemeInfoA01 = (ThreadThemeInfo) objCsK;
                        }
                        if (threadThemeInfoA01 != null) {
                            A0y.add(threadThemeInfoA01);
                        }
                    } catch (Exception e) {
                        C18960nH.A0H("GeneratedThemesFetcher", "Error parsing generated theme", e);
                    }
                }
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) A0y);
            C24750yX.A0F(immutableListCopyOf);
            return new BTP(enumC52235Pgy, immutableListCopyOf, strA0t, 6);
        }
        enumC52235Pgy = (EnumC52235Pgy) ht4A0J4.A0g(EnumC52235Pgy.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        HT4 ht4A0J5 = C18N.A0J((HT4) obj, BC2.class, -120528068, -141441028);
        if (ht4A0J5 != null && (ht4A0J2 = C18N.A0J(ht4A0J5, BC0.class, 96784904, -294046016)) != null) {
            strA0t = ht4A0J2.A0t(-2109951279);
        }
        if (z) {
            A0y = C17700kr.A00;
        }
        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) A0y);
        C24750yX.A0F(immutableListCopyOf2);
        return new BTP(enumC52235Pgy, immutableListCopyOf2, strA0t, 6);
    }
}
