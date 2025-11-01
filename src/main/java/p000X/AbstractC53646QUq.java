package p000X;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.QUq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53646QUq {
    public static final QAA A00 = new QAA();

    public static void A00(C52658Pr6 primitiveSet) throws GeneralSecurityException {
        C53527QMs c53527QMs;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA0u = C18O.A0u(primitiveSet.A04);
        while (itA0u.hasNext()) {
            Iterator itA10 = AbstractC22353AkE.A10(itA0u.next());
            while (itA10.hasNext()) {
                C52684Prc c52684Prc = (C52684Prc) itA10.next();
                int iOrdinal = c52684Prc.A02.ordinal();
                if (iOrdinal == 1) {
                    c53527QMs = C53527QMs.A03;
                } else if (iOrdinal == 2) {
                    c53527QMs = C53527QMs.A02;
                } else {
                    if (iOrdinal != 3) {
                        throw AnonymousClass001.A0P("Unknown key status");
                    }
                    c53527QMs = C53527QMs.A01;
                }
                int i = c52684Prc.A00;
                String strSubstring = c52684Prc.A06;
                if (strSubstring.startsWith("type.googleapis.com/google.crypto.")) {
                    strSubstring = strSubstring.substring(34);
                }
                String strName = c52684Prc.A03.name();
                C52867Pun c52867Pun = new C52867Pun();
                c52867Pun.A01 = c53527QMs;
                c52867Pun.A00 = i;
                c52867Pun.A03 = strSubstring;
                c52867Pun.A02 = strName;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c52867Pun);
            }
        }
        C52684Prc c52684Prc2 = primitiveSet.A00;
        if (c52684Prc2 != null) {
            int i2 = c52684Prc2.A00;
            if (Integer.valueOf(i2) != null) {
                try {
                    Iterator it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                        if (((C52867Pun) it.next()).A00 == i2) {
                        }
                    }
                    throw AbstractC44810L6p.A0w("primary key ID is not present in entries");
                } catch (GeneralSecurityException e) {
                    throw new IllegalStateException(e);
                }
            }
        }
        Collections.unmodifiableList(arrayListA0t);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
