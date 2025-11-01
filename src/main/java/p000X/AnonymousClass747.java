package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.747, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass747 implements InterfaceC163097jt {
    public static final AnonymousClass747 A01 = new AnonymousClass747(C17700kr.A00);
    public final List A00;

    public AnonymousClass747(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
    }

    @Override // p000X.InterfaceC163097jt
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C60X AGt(C60X c60x, C60X c60x2) {
        if (c60x == null) {
            return c60x2;
        }
        if (c60x2 == null || c60x2.equals(C60V.A00)) {
            return c60x;
        }
        C142566lf c142566lf = c60x2.A01;
        int i = c60x2.A00;
        C142576lg c142576lg = c60x2.A03;
        ImmutableList immutableList = c60x2.A04;
        HashSet hashSet = new HashSet(c60x2.A05);
        List list = this.A00;
        HeterogeneousMap heterogeneousMapA00 = c60x2.A00();
        C24750yX.A0C(heterogeneousMapA00);
        if (list.iterator().hasNext()) {
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            C35821gg c35821ggA01 = C35811gf.A01(heterogeneousMapA00);
            Iterator it = list.iterator();
            if (it.hasNext() && it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("getKey");
            }
            heterogeneousMapA00 = c35821ggA01.A00();
        }
        if (!hashSet.contains("metadata")) {
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet = hashSet2;
            hashSet2.add("metadata");
        }
        return new C60X(c142566lf, heterogeneousMapA00, c142576lg, immutableList, hashSet, i);
    }

    public AnonymousClass747() {
        this(C17700kr.A00);
    }
}
