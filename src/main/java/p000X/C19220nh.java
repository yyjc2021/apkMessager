package p000X;

import android.util.Base64;
import java.security.MessageDigest;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.0nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19220nh {
    public Set A00;

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0127, code lost:
    
        if (r5 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0129, code lost:
    
        r3 = p000X.AnonymousClass001.A0Z(r5, "Matches expected app fingerprint ", p000X.AnonymousClass001.A0k());
        r2 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C19100nV A00(C0H5 c0h5) {
        Set set = this.A00;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C19280no c19280no = (C19280no) next;
            String str = c19280no.A00;
            if (str == null || c0h5.A03.contains(str)) {
                Set set2 = c19280no.A02;
                if (set2 == null || AbstractC12100Xa.A15(set2, c0h5.A01)) {
                    List list = c19280no.A01;
                    int size = list.size();
                    List list2 = c0h5.A05;
                    boolean zA1P = AnonymousClass001.A1P(size, Collections.unmodifiableList(list2).size());
                    if (list.size() == Collections.unmodifiableList(list2).size()) {
                        int size2 = list.size();
                        int i = 0;
                        while (true) {
                            if (i < size2) {
                                byte[] bArr = ((C19330nt) list.get(i)).A01;
                                C061204t c061204t = (C061204t) Collections.unmodifiableList(list2).get(i);
                                if (!zA1P || !MessageDigest.isEqual(bArr, Base64.decode(c061204t.sha256Hash, 11))) {
                                    break;
                                }
                                zA1P = true;
                                i++;
                            } else if (zA1P) {
                            }
                        }
                    } else {
                        int size3 = list.size();
                        int size4 = Collections.unmodifiableList(list2).size();
                        int size5 = Collections.unmodifiableList(list2).size();
                        int i2 = 0;
                        if (size3 >= size4) {
                            while (true) {
                                if (i2 < size5) {
                                    byte[] bArr2 = ((C19330nt) list.get(i2)).A01;
                                    C061204t c061204t2 = (C061204t) Collections.unmodifiableList(list2).get(i2);
                                    if (!zA1P || !MessageDigest.isEqual(bArr2, Base64.decode(c061204t2.sha256Hash, 11))) {
                                        break;
                                    }
                                    zA1P = true;
                                    i2++;
                                } else if (zA1P) {
                                    List listA0o = AbstractC12100Xa.A0o(list, Collections.unmodifiableList(list2).size());
                                    if (!(listA0o instanceof Collection) || !listA0o.isEmpty()) {
                                        Iterator it2 = listA0o.iterator();
                                        while (it2.hasNext()) {
                                            if (!((C19330nt) it2.next()).A00) {
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            while (true) {
                                if (i2 < size5) {
                                    byte[] bArr3 = ((C19330nt) list.get(i2)).A01;
                                    C061204t c061204t3 = (C061204t) Collections.unmodifiableList(list2).get(i2);
                                    if (!zA1P || !MessageDigest.isEqual(bArr3, Base64.decode(c061204t3.sha256Hash, 11))) {
                                        break;
                                    }
                                    zA1P = true;
                                    i2++;
                                } else if (!zA1P || !c19280no.A04) {
                                }
                            }
                        }
                    }
                    C24750yX.A0G(strA0Z, 2);
                    C19100nV c19100nV = new C19100nV();
                    c19100nV.A01 = z;
                    c19100nV.A00 = strA0Z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c19100nV;
                }
            }
        }
        String strA0Z = AnonymousClass001.A0Z(set, "Does not match any expected app fingerprint in ", AnonymousClass001.A0k());
        boolean z = false;
        C24750yX.A0G(strA0Z, 2);
        C19100nV c19100nV2 = new C19100nV();
        c19100nV2.A01 = z;
        c19100nV2.A00 = strA0Z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c19100nV2;
    }
}
