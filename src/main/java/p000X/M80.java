package p000X;

import com.google.android.gms.common.api.Status;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes9.dex */
public final class M80 extends C682739i {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public M80(int i) {
        String strA0x;
        Locale locale = Locale.getDefault();
        Integer numValueOf = Integer.valueOf(i);
        Map map = AbstractC47601Ml5.A00;
        if (map.containsKey(numValueOf)) {
            Map map2 = AbstractC47601Ml5.A01;
            strA0x = map2.containsKey(numValueOf) ? AbstractC10760Rg.A0x(AnonymousClass001.A0c(numValueOf, map), " (https://developer.android.com/reference/com/google/android/play/core/install/model/InstallErrorCode#", AnonymousClass001.A0c(numValueOf, map2), ")") : "";
        }
        super(new Status(i, String.format(locale, "Install Error(%d): %s", numValueOf, strA0x)));
        if (i == 0) {
            throw AnonymousClass001.A0L("errorCode should not be 0.");
        }
    }
}
