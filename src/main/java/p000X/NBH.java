package p000X;

import android.content.Context;
import com.instagram.direct.modularsync.persistence.database.MDCoreDatabase;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NBH {
    public static final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public static final MDCoreDatabase A00(Context context, String str, String str2) {
        String strA0Z = AbstractC10760Rg.A0Z(str, AbstractC10760Rg.A0N(str2, ':'));
        ConcurrentHashMap concurrentHashMap = A00;
        Object objPutIfAbsent = concurrentHashMap.get(strA0Z);
        if (objPutIfAbsent == null) {
            int iHashCode = str.hashCode();
            ConcurrentHashMap concurrentHashMap2 = AbstractC47547MkD.A00;
            Integer numValueOf = Integer.valueOf(iHashCode);
            concurrentHashMap2.get(numValueOf);
            C7CD c7cd = new C7CD();
            AbstractC47548MkE.A00.get(numValueOf);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C102094pi c102094piA00 = AbstractC102074pg.A00(context, MDCoreDatabase.class, AbstractC10760Rg.A0n("mdcore_database_", str, str2, '_'));
            C79D[] c79dArr = (C79D[]) T9Q.A04.getValue();
            c102094piA00.A02((C79D[]) Arrays.copyOf(c79dArr, c79dArr.length));
            Integer num = C0RG.A0C;
            C24750yX.A0G(num, 0);
            c102094piA00.A01 = num;
            c102094piA00.A00 = new C48908Nd9();
            c102094piA00.A0B.add(c7cd);
            c102094piA00.A06 = false;
            c102094piA00.A05 = true;
            MDCoreDatabase mDCoreDatabase = (MDCoreDatabase) c102094piA00.A01();
            objPutIfAbsent = concurrentHashMap.putIfAbsent(strA0Z, mDCoreDatabase);
            if (objPutIfAbsent == null) {
                objPutIfAbsent = mDCoreDatabase;
            }
        }
        C24750yX.A0E(objPutIfAbsent);
        return (MDCoreDatabase) objPutIfAbsent;
    }
}
