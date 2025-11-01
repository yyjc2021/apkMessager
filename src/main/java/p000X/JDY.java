package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes8.dex */
public abstract class JDY {
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession, IFF iff, ImmutableList immutableList, List list, boolean z, boolean z2) {
        long jA0B;
        Object obj;
        Iterator it;
        AbstractC93764aE.A0k(0, fbUserSession, list, immutableList);
        C271918d c271918dA00 = C271918d.A00(67999);
        if (!z || iff.A00 <= 0) {
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayListA1R.add(AbstractC93734aB.A1B((Locale) iff.A01, AnonymousClass001.A0h(it2)));
            }
            if (!z2 && iff.A02 == EnumC39796Iv3.A03) {
                return false;
            }
            c271918dA00.get();
            if (!C18N.A1X(C1CO.A08(), 36316461044477072L) || iff.A02 != EnumC39796Iv3.A03) {
                c271918dA00.get();
                jA0B = C18N.A0B(C1CO.A08(), 36597936021311761L);
                if (jA0B <= 0 && iff.A02 == EnumC39796Iv3.A03 && iff.A03.length() < jA0B) {
                    return false;
                }
                obj = iff.A02;
                if ((obj == EnumC39796Iv3.A04 && !immutableList.contains(obj)) || ((arrayListA1R instanceof Collection) && arrayListA1R.isEmpty())) {
                    return false;
                }
                it = arrayListA1R.iterator();
                while (it.hasNext()) {
                    if (AbstractC18140lj.A0d(AnonymousClass001.A0h(it), iff.A03, false)) {
                        return true;
                    }
                }
            } else {
                if ((arrayListA1R instanceof Collection) && arrayListA1R.isEmpty()) {
                    return false;
                }
                Iterator it3 = arrayListA1R.iterator();
                while (it3.hasNext()) {
                    if (C24750yX.areEqual(it3.next(), iff.A03)) {
                        c271918dA00.get();
                        jA0B = C18N.A0B(C1CO.A08(), 36597936021311761L);
                        if (jA0B <= 0) {
                        }
                        obj = iff.A02;
                        if (obj == EnumC39796Iv3.A04) {
                            it = arrayListA1R.iterator();
                            while (it.hasNext()) {
                            }
                        } else {
                            it = arrayListA1R.iterator();
                            while (it.hasNext()) {
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
