package p000X;

import android.os.Build;
import com.facebook.common.hiddenapis2.ApiExemption;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class OO0 extends C0RQ implements Function0 {
    public static final OO0 A00 = new OO0();

    public OO0() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0025  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        if (Build.VERSION.SDK_INT < 29 || !ApiExemption.removeRestriction_DO_NOT_USE() || AbstractC47623MlS.A01.getValue() == null || AbstractC47623MlS.A02.getValue() == null) {
            z = false;
        } else {
            z = true;
            if (AbstractC47623MlS.A03.getValue() == null) {
            }
        }
        return Boolean.valueOf(z);
    }
}
