package p000X;

import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.OsZ */
/* loaded from: classes10.dex */
public final class C51402OsZ extends AbstractC52804Ptf {
    public final /* synthetic */ C52762Psx A00;

    public C51402OsZ(C52762Psx c52762Psx) {
        this.A00 = c52762Psx;
    }

    public static Set A00() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    @Override // p000X.AbstractC52804Ptf
    public void A02(C52573Ppg c52573Ppg) {
        C52762Psx c52762Psx = this.A00;
        c52762Psx.A02 = c52573Ppg;
        C52573Ppg c52573Ppg2 = c52762Psx.A02;
        C53770Qaj c53770Qaj = c52762Psx.A00;
        InterfaceC55507RjY interfaceC55507RjY = c53770Qaj.A04;
        InterfaceC55506RjX interfaceC55506RjX = c53770Qaj.A02;
        Set<int[]> setA00 = Build.VERSION.SDK_INT >= 34 ? AbstractC52897PvL.A00() : A00();
        C53972Qk9 c53972Qk9 = new C53972Qk9();
        c53972Qk9.A01 = interfaceC55507RjY;
        c53972Qk9.A02 = c52573Ppg2;
        c53972Qk9.A00 = interfaceC55506RjX;
        if (!setA00.isEmpty()) {
            for (int[] iArr : setA00) {
                String str = new String(iArr, 0, iArr.length);
                C54186Qxs c54186Qxs = new C54186Qxs();
                c54186Qxs.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C53972Qk9.A00(c54186Qxs, c53972Qk9, str, 0, str.length(), 1, true);
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c52762Psx.A01 = c53972Qk9;
        Set set = c53770Qaj.A05;
        ArrayList arrayListA0u = AnonymousClass001.A0u(set.size());
        ReadWriteLock readWriteLock = c53770Qaj.A06;
        readWriteLock.writeLock().lock();
        try {
            c53770Qaj.A07 = 1;
            arrayListA0u.addAll(set);
            set.clear();
            AbstractC50865Og0.A1X(readWriteLock);
            for (int i = 0; i < arrayListA0u.size(); i++) {
                C52421Pn2 c52421Pn2 = (C52421Pn2) arrayListA0u.get(i);
                c52421Pn2.A01.execute(new RLB(c52421Pn2));
            }
        } catch (Throwable th) {
            AbstractC50865Og0.A1X(readWriteLock);
            throw th;
        }
    }
}
