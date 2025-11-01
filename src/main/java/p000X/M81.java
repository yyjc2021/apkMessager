package p000X;

import com.google.android.gms.common.api.Status;
import java.util.Map;

/* loaded from: classes9.dex */
public final class M81 extends C682739i {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public M81(int i) {
        String strA0x;
        Integer numValueOf = Integer.valueOf(i);
        Map map = AbstractC47614MlJ.A00;
        if (map.containsKey(numValueOf)) {
            Map map2 = AbstractC47614MlJ.A01;
            strA0x = map2.containsKey(numValueOf) ? AbstractC10760Rg.A0x(AnonymousClass001.A0c(numValueOf, map), " (https://developer.android.com/reference/com/google/android/play/core/splitinstall/model/SplitInstallErrorCode.html#", AnonymousClass001.A0c(numValueOf, map2), ")") : "";
        }
        super(new Status(i, String.format("Split Install Error(%d): %s", numValueOf, strA0x)));
        if (i == 0) {
            throw AnonymousClass001.A0L("errorCode should not be 0.");
        }
    }
}
