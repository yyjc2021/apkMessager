package p000X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.7at, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C157947at {
    public static final C156297Up A01 = new C156297Up();
    public static volatile C157947at A02;
    public final Set A00 = new LinkedHashSet();

    public final synchronized void A00(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA06 = ((C7TU) it.next()).A06();
            Set set = this.A00;
            if (AbstractC12100Xa.A15(set, strA06)) {
                C07260Aa.A00(set).remove(strA06);
            }
        }
    }
}
