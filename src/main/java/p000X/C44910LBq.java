package p000X;

import com.google.common.collect.ImmutableSortedMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: X.LBq */
/* loaded from: classes9.dex */
public final class C44910LBq {
    public static final C44910LBq A02;
    public final Map A00;
    public final SortedMap A01;

    static {
        ImmutableSortedMap immutableSortedMap = ImmutableSortedMap.A03;
        C24750yX.A0C(immutableSortedMap);
        A02 = new C44910LBq(immutableSortedMap);
    }

    public C44910LBq(Map map) {
        this.A00 = AbstractC165607oQ.A0y(map);
        this.A01 = new TreeMap(new LAc(map, 3));
    }
}
