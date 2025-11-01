package p000X;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: X.0Ns */
/* loaded from: classes.dex */
public final class C0Ns {
    public static final C09990Nr A06 = C09990Nr.A00("ErrMsg");
    public static final Comparator A07;
    public static final Comparator A08;
    public String A00;
    public final Object A01 = AnonymousClass001.A0S();
    public final String A02;
    public final Map A03;
    public final Set A04;
    public final Set A05;

    public static void A00(C0Ns c0Ns) {
        c0Ns.A00 = null;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        synchronized (c0Ns.A01) {
            hashSetA0x.addAll(c0Ns.A05);
        }
        Iterator it = hashSetA0x.iterator();
        while (it.hasNext()) {
            A00((C0Ns) it.next());
        }
    }

    static {
        final int i = 0;
        A08 = new Comparator(i) { // from class: X.17o

            /* renamed from: $t */
            public final int f54$t;

            {
                this.f54$t = i;
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                String str;
                String str2;
                switch (this.f54$t) {
                    case 0:
                        str = (String) obj;
                        str2 = (String) obj2;
                        break;
                    case 1:
                        str = ((C0Ns) obj).A02;
                        str2 = ((C0Ns) obj2).A02;
                        break;
                    default:
                        return 0;
                }
                return str.compareTo(str2);
            }
        };
        final int i2 = 1;
        A07 = new Comparator(i2) { // from class: X.17o

            /* renamed from: $t */
            public final int f54$t;

            {
                this.f54$t = i2;
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                String str;
                String str2;
                switch (this.f54$t) {
                    case 0:
                        str = (String) obj;
                        str2 = (String) obj2;
                        break;
                    case 1:
                        str = ((C0Ns) obj).A02;
                        str2 = ((C0Ns) obj2).A02;
                        break;
                    default:
                        return 0;
                }
                return str.compareTo(str2);
            }
        };
    }

    public static void A01(C0Ns c0Ns, StringBuilder sb) {
        String str = c0Ns.A00;
        if (str != null) {
            sb.append(str);
            return;
        }
        TreeMap treeMap = new TreeMap(A08);
        TreeSet treeSet = new TreeSet(A07);
        synchronized (c0Ns.A01) {
            treeMap.putAll(c0Ns.A03);
            treeSet.addAll(c0Ns.A04);
        }
        sb.append('[');
        sb.append(c0Ns.A02);
        sb.append(": ");
        Iterator itA10 = AnonymousClass001.A10(treeMap);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            sb.append(AnonymousClass001.A0j(entryA13));
            sb.append(": ");
            sb.append(AnonymousClass001.A0i(entryA13));
            AnonymousClass001.A1G(sb);
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            A01((C0Ns) it.next(), sb);
        }
    }

    public String toString() {
        String string = this.A00;
        if (string == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            A01(this, sbA0k);
            string = sbA0k.toString();
            this.A00 = string;
        }
        return AbstractC10760Rg.A12("[ErrMsg - ", this.A02, ": ", string, "]");
    }

    public C0Ns(String str) {
        Comparator comparator = A07;
        this.A04 = new TreeSet(comparator);
        this.A05 = new TreeSet(comparator);
        this.A03 = new TreeMap(A08);
        AnonymousClass066.A00(str);
        this.A02 = str;
        this.A00 = null;
    }
}
