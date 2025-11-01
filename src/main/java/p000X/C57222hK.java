package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.2hK */
/* loaded from: classes2.dex */
public final class C57222hK {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap(4, 0.75f, 4);

    public final C57232hL A00(EnumC28201Db enumC28201Db) {
        C24750yX.A0G(enumC28201Db, 0);
        ConcurrentHashMap concurrentHashMap = this.A00;
        Object objA00 = concurrentHashMap.get(enumC28201Db);
        if (objA00 == null) {
            C2X3 c2x3 = new C2X3();
            C17700kr c17700kr = C17700kr.A00;
            C18170lm c18170lm = C18170lm.A00;
            C24750yX.A0J(c17700kr, c18170lm);
            objA00 = C57232hL.A00(c2x3, c17700kr, c18170lm, Long.MAX_VALUE);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(enumC28201Db, objA00);
            if (objPutIfAbsent != null) {
                objA00 = objPutIfAbsent;
            }
        }
        return (C57232hL) objA00;
    }

    @NeverInline
    public final void A01(EnumC28201Db enumC28201Db, long j) {
        C24750yX.A0G(enumC28201Db, 0);
        C57232hL c57232hLA00 = A00(enumC28201Db);
        ConcurrentHashMap concurrentHashMap = this.A00;
        C2X3 c2x3 = c57232hLA00.A01;
        List list = c57232hLA00.A02;
        Set set = c57232hLA00.A03;
        C24750yX.A0G(c2x3, 0);
        C18P.A1I(list, set);
        concurrentHashMap.put(enumC28201Db, C57232hL.A00(c2x3, list, set, j));
    }

    @NeverInline
    public final void A02(EnumC28201Db enumC28201Db, List list, Set set) {
        C24750yX.A0G(enumC28201Db, 0);
        C57232hL c57232hLA00 = A00(enumC28201Db);
        ConcurrentHashMap concurrentHashMap = this.A00;
        C2X3 c2x3 = c57232hLA00.A01;
        long j = c57232hLA00.A00;
        C24750yX.A0H(c2x3, 0, set);
        concurrentHashMap.put(enumC28201Db, C57232hL.A00(c2x3, list, set, j));
    }
}
