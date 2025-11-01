package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A1a {
    public static final A1a A00 = new A1a();

    public final C194969Hl A00(FbUserSession fbUserSession, C7GA c7ga) throws NoSuchMethodException, SecurityException {
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 2342167471782319707L)) {
            ImmutableList immutableListA07 = c7ga.A07("rows", C9DU.class);
            ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA07);
            Iterator<E> it = immutableListA07.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i >= 0) {
                    C9DT c9dt = new C9DT(((AbstractC187648sH) next).A00);
                    ImmutableList immutableListA05 = c9dt.A05("cells");
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListA05);
                    Iterator<E> it2 = immutableListA05.iterator();
                    int i3 = 0;
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        int i4 = i3 + 1;
                        if (i3 >= 0) {
                            String str = (String) next2;
                            C24750yX.A0F(str);
                            boolean zA0C = c9dt.A0C("is_header");
                            C24750yX.A0G(str, 1);
                            JAJ jaj = new JAJ();
                            jaj.A02 = str;
                            jaj.A01 = i;
                            jaj.A00 = i3;
                            jaj.A03 = zA0C;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA1S2.add(jaj);
                            i3 = i4;
                        }
                    }
                    arrayListA1S.add(arrayListA1S2);
                    i = i2;
                }
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            if (arrayListA1S.size() >= 2) {
                boolean z = arrayListA1S instanceof Collection;
                if (!z || !arrayListA1S.isEmpty()) {
                    Iterator it3 = arrayListA1S.iterator();
                    while (it3.hasNext()) {
                        if (((List) it3.next()).isEmpty()) {
                        }
                    }
                }
                int size = ((List) arrayListA1S.get(0)).size();
                if (!z || !arrayListA1S.isEmpty()) {
                    Iterator it4 = arrayListA1S.iterator();
                    while (it4.hasNext()) {
                        if (((List) it4.next()).size() != size) {
                            return null;
                        }
                    }
                }
                ArrayList arrayListA1T = AnonymousClass177.A1T(arrayListA1S);
                int size2 = arrayListA1S.size();
                int size3 = ((List) arrayListA1S.get(0)).size();
                C24750yX.A0G(arrayListA1T, 1);
                KOR kor = new KOR();
                kor.A02 = arrayListA1T;
                kor.A01 = size2;
                kor.A00 = size3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new C194969Hl(kor, 5);
            }
        }
        return null;
    }
}
