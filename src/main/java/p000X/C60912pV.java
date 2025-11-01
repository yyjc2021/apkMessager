package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.2pV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60912pV {
    public static int A0A;
    public static final C60922pW A0B = new C60922pW();
    public ArrayList A00;
    public final int A01;
    public final int A02;
    public final EnumC60882pR A03;
    public final String A04;
    public final String A05;
    public final List A06;
    public final Set A07;
    public final Set A08;
    public final Set A09;

    public C60912pV(EnumC60882pR enumC60882pR, String str, String str2, List list, Set set, Set set2, int i) {
        int i2;
        C24750yX.A0G(set, 2);
        C24750yX.A0G(set2, 3);
        this.A03 = enumC60882pR;
        this.A09 = set;
        this.A08 = set2;
        this.A06 = list;
        this.A04 = str;
        this.A05 = str2;
        this.A01 = i;
        synchronized (A0B) {
            i2 = A0A;
            A0A = i2 + 1;
        }
        this.A02 = i2;
        this.A07 = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C60902pU c60902pU = (C60902pU) it.next();
            Integer num = c60902pU.A00;
            if (num == C0RG.A00 || num == C0RG.A0C) {
                this.A07.addAll(c60902pU.A01);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.2pV) */
    public static final synchronized int A00(C60912pV c60912pV, String str) {
        int iIndexOf;
        synchronized (c60912pV) {
            ArrayList arrayList = c60912pV.A00;
            if (arrayList == null) {
                arrayList = new ArrayList(c60912pV.A08.size());
            }
            c60912pV.A00 = arrayList;
            iIndexOf = arrayList.indexOf(str);
            if (iIndexOf < 0) {
                arrayList.add(str);
                iIndexOf = arrayList.size() - 1;
            }
        }
        return iIndexOf;
    }
}
