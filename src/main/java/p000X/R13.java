package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.fragment.NavHostFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public final class R13 implements C0RI {

    /* renamed from: $t */
    public final int f3157$t;
    public final Object A00;

    public R13(Object obj, int i) {
        this.f3157$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C0RI
    public Bundle saveState() {
        C03R[] c03rArr;
        Bundle bundle;
        switch (this.f3157$t) {
            case 0:
                Bundle bundleA0G = C18N.A0G();
                ((AppCompatActivity) this.A00).A2e();
                return bundleA0G;
            case 1:
                Map mapChA = ((UAR) this.A00).ChA();
                Bundle bundleA0G2 = C18N.A0G();
                Iterator itA12 = AnonymousClass001.A12(mapChA);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    List list = (List) entryA13.getValue();
                    bundleA0G2.putParcelableArrayList(strA0j, list instanceof ArrayList ? (ArrayList) list : AnonymousClass001.A0v(list));
                }
                return bundleA0G2;
            case 2:
                C53720QZb c53720QZb = (C53720QZb) this.A00;
                Iterator itA122 = AnonymousClass001.A12(C05A.A0A(c53720QZb.A02));
                while (itA122.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                    c53720QZb.A01(AnonymousClass001.A0j(entryA132), ((C0WC) entryA132.getValue()).getValue());
                }
                Iterator itA123 = AnonymousClass001.A12(C05A.A0A(c53720QZb.A03));
                while (itA123.hasNext()) {
                    Map.Entry entryA133 = AnonymousClass001.A13(itA123);
                    c53720QZb.A01(AnonymousClass001.A0j(entryA133), ((C0RI) entryA133.getValue()).saveState());
                }
                Map map = c53720QZb.A04;
                if (map.isEmpty()) {
                    c03rArr = new C03R[0];
                } else {
                    ArrayList arrayListA0u = AnonymousClass001.A0u(map.size());
                    Iterator itA124 = AnonymousClass001.A12(map);
                    while (itA124.hasNext()) {
                        Map.Entry entryA134 = AnonymousClass001.A13(itA124);
                        AbstractC22356AkH.A1V(entryA134.getKey(), entryA134.getValue(), arrayListA0u);
                    }
                    c03rArr = (C03R[]) arrayListA0u.toArray(new C03R[0]);
                }
                Bundle bundleA00 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(c03rArr, c03rArr.length));
                C24750yX.A0G(bundleA00, 0);
                return bundleA00;
            case 3:
                AbstractC52687Prf abstractC52687Prf = (AbstractC52687Prf) this.A00;
                C54076Qnv c54076Qnv = abstractC52687Prf.A04;
                ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
                Bundle bundleA002 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(new C03R[0], 0));
                C24750yX.A0G(bundleA002, 0);
                Iterator itA125 = AnonymousClass001.A12(C05A.A0A(c54076Qnv.A07.A00));
                while (itA125.hasNext()) {
                    Map.Entry entryA135 = AnonymousClass001.A13(itA125);
                    String strA0j2 = AnonymousClass001.A0j(entryA135);
                    AbstractC53762QaX abstractC53762QaX = (AbstractC53762QaX) entryA135.getValue();
                    if (abstractC53762QaX instanceof C51529Ouo) {
                        Set set = ((C51529Ouo) abstractC53762QaX).A05;
                        if (!set.isEmpty()) {
                            Bundle bundleA003 = AbstractC071909t.A00(C18N.A17("androidx-nav-fragment:navigator:savedIds", AnonymousClass001.A0v(set)));
                            arrayListA0t.add(strA0j2);
                            C24750yX.A0G(strA0j2, 1);
                            bundleA002.putBundle(strA0j2, bundleA003);
                        }
                    }
                }
                if (arrayListA0t.isEmpty()) {
                    bundle = null;
                } else {
                    Bundle bundleA0O = AbstractC50865Og0.A0O(0);
                    bundleA002.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayListA0t);
                    bundleA0O.putBundle("android-support-nav:controller:navigatorState", bundleA002);
                    bundle = bundleA0O;
                }
                C06E c06e = c54076Qnv.A0G;
                Bundle bundleA0O2 = bundle;
                Bundle bundle2 = bundle;
                if (!c06e.isEmpty()) {
                    if (bundle == null) {
                        bundleA0O2 = AbstractC50865Og0.A0O(0);
                    }
                    ArrayList<? extends Parcelable> arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator<E> it = c06e.iterator();
                    while (it.hasNext()) {
                        arrayListA0t2.add(new QZL(AbstractC50863Ofy.A0S(it)).A00());
                    }
                    bundleA0O2.putParcelableArrayList("android-support-nav:controller:backStack", arrayListA0t2);
                    bundle2 = bundleA0O2;
                }
                Map map2 = c54076Qnv.A0A;
                Bundle bundleA0O3 = bundle2;
                Bundle bundle3 = bundle2;
                if (!map2.isEmpty()) {
                    if (bundle2 == null) {
                        bundleA0O3 = AbstractC50865Og0.A0O(0);
                    }
                    int[] iArr = new int[map2.size()];
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    Iterator itA126 = AnonymousClass001.A12(map2);
                    int i = 0;
                    while (itA126.hasNext()) {
                        Map.Entry entryA136 = AnonymousClass001.A13(itA126);
                        int iA0G = AbstractC50864Ofz.A0G(entryA136);
                        Object value = entryA136.getValue();
                        int i2 = i + 1;
                        iArr[i] = iA0G;
                        if (value == null) {
                            value = "";
                        }
                        arrayListA0t3.add(value);
                        i = i2;
                    }
                    bundleA0O3.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                    bundleA0O3.putStringArrayList("android-support-nav:controller:backStackIds", arrayListA0t3);
                    bundle3 = bundleA0O3;
                }
                Map map3 = c54076Qnv.A0B;
                Bundle bundleA0O4 = bundle3;
                Bundle bundle4 = bundle3;
                if (!map3.isEmpty()) {
                    if (bundle3 == null) {
                        bundleA0O4 = AbstractC50865Og0.A0O(0);
                    }
                    ArrayList<String> arrayListA0t4 = AnonymousClass001.A0t();
                    Iterator itA127 = AnonymousClass001.A12(map3);
                    while (itA127.hasNext()) {
                        Map.Entry entryA137 = AnonymousClass001.A13(itA127);
                        String strA0j3 = AnonymousClass001.A0j(entryA137);
                        C0NM c0nm = (C0NM) entryA137.getValue();
                        arrayListA0t4.add(strA0j3);
                        ArrayList<? extends Parcelable> arrayListA0t5 = AnonymousClass001.A0t();
                        Iterator<E> it2 = c0nm.iterator();
                        while (it2.hasNext()) {
                            arrayListA0t5.add(((QZL) it2.next()).A00());
                        }
                        bundleA0O4.putParcelableArrayList(AbstractC50864Ofz.A16("android-support-nav:controller:backStackStates:", strA0j3), arrayListA0t5);
                    }
                    bundleA0O4.putStringArrayList("android-support-nav:controller:backStackStates", arrayListA0t4);
                    bundle4 = bundleA0O4;
                }
                Bundle bundleA0O5 = bundle4;
                Bundle bundle5 = bundle4;
                if (abstractC52687Prf.A06) {
                    if (bundle4 == null) {
                        bundleA0O5 = AbstractC50865Og0.A0O(0);
                    }
                    C24750yX.A0G(bundleA0O5, 0);
                    bundleA0O5.putBoolean("android-support-nav:controller:deepLinkHandled", abstractC52687Prf.A06);
                    bundle5 = bundleA0O5;
                }
                if (bundle5 != null) {
                    return bundle5;
                }
                Bundle bundle6 = Bundle.EMPTY;
                C24750yX.A0D(bundle6);
                return bundle6;
            default:
                int i3 = ((NavHostFragment) this.A00).A00;
                if (i3 != 0) {
                    return AbstractC071909t.A00(C18O.A0y("android-support-nav:fragment:graphId", i3));
                }
                Bundle bundle7 = Bundle.EMPTY;
                C24750yX.A0F(bundle7);
                return bundle7;
        }
    }
}
