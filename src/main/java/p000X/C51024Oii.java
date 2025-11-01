package p000X;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultiset;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.RegularImmutableMultiset;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.Oii */
/* loaded from: classes10.dex */
public final class C51024Oii implements Function {

    /* renamed from: $t */
    public final int f3075$t;

    public C51024Oii(int i) {
        this.f3075$t = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00fe A[LOOP:2: B:113:0x00f8->B:115:0x00fe, LOOP_END] */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        C1284763i c1284763i;
        switch (this.f3075$t) {
            case 0:
                C7ZW c7zw = (C7ZW) obj;
                C132756Mc c132756Mc = C132756Mc.A0g;
                return AbstractC10760Rg.A0k(c7zw.A00, ": ", c7zw.A01);
            case 1:
                C6MG c6mg = C6MG.A01;
                return Integer.valueOf(((C53730QZt) obj).A0C);
            case 2:
                return AnonymousClass001.A0X(((InterfaceC164687mb) obj).BLo());
            case 3:
                String str = (String) obj;
                if (C63T.A08.matchesAllOf(str) && !str.isEmpty()) {
                    return str;
                }
                int length = str.length();
                StringBuilder sbA0l = AnonymousClass001.A0l(length + 16);
                sbA0l.append('\"');
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                        sbA0l.append('\\');
                    }
                    sbA0l.append(cCharAt);
                }
                return AnonymousClass001.A0g(sbA0l, '\"');
            case 4:
                Iterable iterable = (Iterable) obj;
                if (iterable instanceof ImmutableMultiset) {
                    ImmutableCollection immutableCollection = (ImmutableCollection) iterable;
                    if (!immutableCollection.A0I()) {
                        return immutableCollection;
                    }
                }
                boolean z = iterable instanceof InterfaceC83833ut;
                C1284663h c1284663h = new C1284663h(z ? ((InterfaceC83833ut) iterable).AQI().size() : 11);
                c1284663h.A00.getClass();
                if (z) {
                    InterfaceC83833ut interfaceC83833ut = (InterfaceC83833ut) iterable;
                    if (interfaceC83833ut instanceof RegularImmutableMultiset) {
                        c1284763i = ((RegularImmutableMultiset) interfaceC83833ut).A01;
                    } else {
                        if (interfaceC83833ut instanceof AbstractMapBasedMultiset) {
                            c1284763i = ((AbstractMapBasedMultiset) interfaceC83833ut).A01;
                        }
                        Set setEntrySet = interfaceC83833ut.entrySet();
                        C1284763i c1284763i2 = c1284663h.A00;
                        c1284763i2.A08(Math.max(c1284763i2.A01, setEntrySet.size()));
                        for (QRh qRh : interfaceC83833ut.entrySet()) {
                            c1284663h.A01(qRh.A01(), qRh.A00());
                        }
                    }
                    if (c1284763i != null) {
                        C1284763i c1284763i3 = c1284663h.A00;
                        c1284763i3.A08(Math.max(c1284763i3.A01, c1284763i.A01));
                        for (int iA03 = c1284763i.A03(); iA03 >= 0; iA03 = c1284763i.A04(iA03)) {
                            Preconditions.checkElementIndex(iA03, c1284763i.A01);
                            Object obj2 = c1284763i.A05[iA03];
                            Preconditions.checkElementIndex(iA03, c1284763i.A01);
                            c1284663h.A01(obj2, c1284763i.A03[iA03]);
                        }
                    } else {
                        Set setEntrySet2 = interfaceC83833ut.entrySet();
                        C1284763i c1284763i22 = c1284663h.A00;
                        c1284763i22.A08(Math.max(c1284763i22.A01, setEntrySet2.size()));
                        while (r2.hasNext()) {
                        }
                    }
                } else {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        c1284663h.add(it.next());
                    }
                }
                return c1284663h.build();
            default:
                return null;
        }
    }
}
