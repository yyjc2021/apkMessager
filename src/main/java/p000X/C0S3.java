package p000X;

import android.content.Context;
import android.content.Intent;
import redex.C$StoreFenceHelper;

/* renamed from: X.0S3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0S3 extends AbstractC10790Rk {
    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Intent A02(Context context, Object obj) {
        C24750yX.A0G(obj, 1);
        Intent intentPutExtra = AnonymousClass001.A08("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{(String) obj});
        C24750yX.A0C(intentPutExtra);
        return intentPutExtra;
    }

    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Object A03(Intent intent, int i) {
        int[] intArrayExtra;
        boolean z = false;
        if (intent != null && i == -1 && (intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS")) != null) {
            int length = intArrayExtra.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (intArrayExtra[i2] == 0) {
                    z = true;
                    break;
                }
                i2++;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ C10780Rj A01(Context context, Object obj) {
        String str = (String) obj;
        C24750yX.A0G(str, 1);
        if (AbstractC08530Ft.A00(context, str) != 0) {
            return null;
        }
        C10780Rj c10780Rj = new C10780Rj();
        c10780Rj.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c10780Rj;
    }
}
