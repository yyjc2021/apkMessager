package p000X;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.090, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass090 extends AbstractC10790Rk {
    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Object A03(Intent intent, int i) {
        if (i == -1 && intent != null) {
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra != null && stringArrayExtra != null) {
                ArrayList arrayListA0u = AnonymousClass001.A0u(intArrayExtra.length);
                for (int i2 : intArrayExtra) {
                    arrayListA0u.add(Boolean.valueOf(AnonymousClass001.A1O(i2)));
                }
                return C05A.A08(AbstractC12100Xa.A0d(AbstractC061004r.A0C(stringArrayExtra), arrayListA0u));
            }
        }
        return C08540Fu.A00;
    }

    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ C10780Rj A01(Context context, Object obj) {
        Map linkedHashMap;
        String[] strArr = (String[]) obj;
        C24750yX.A0G(strArr, 1);
        int length = strArr.length;
        if (length != 0) {
            int i = 0;
            int i2 = 0;
            while (AbstractC08530Ft.A00(context, strArr[i2]) == 0) {
                i2++;
                if (i2 >= length) {
                    int iA00 = C03S.A00(length);
                    if (iA00 < 16) {
                        iA00 = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iA00);
                    do {
                        linkedHashMap.put(strArr[i], true);
                        i++;
                    } while (i < length);
                }
            }
            return null;
        }
        linkedHashMap = C08540Fu.A00;
        C10780Rj c10780Rj = new C10780Rj();
        c10780Rj.A00 = linkedHashMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c10780Rj;
    }

    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Intent A02(Context context, Object obj) {
        String[] strArr = (String[]) obj;
        C24750yX.A0G(strArr, 1);
        Intent intentPutExtra = AnonymousClass001.A08("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
        C24750yX.A0C(intentPutExtra);
        return intentPutExtra;
    }
}
