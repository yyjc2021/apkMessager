package p000X;

import com.google.android.gms.common.api.Status;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes9.dex */
public final class M82 extends C682739i {

    /* renamed from: a */
    public final Throwable f2791a;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public M82(int i, Throwable th) {
        String strA0x;
        Locale locale = Locale.ROOT;
        Integer numValueOf = Integer.valueOf(i);
        Map map = AbstractC47602Ml6.A00;
        if (map.containsKey(numValueOf)) {
            Map map2 = AbstractC47602Ml6.A01;
            strA0x = map2.containsKey(numValueOf) ? AbstractC10760Rg.A0x(AnonymousClass001.A0c(numValueOf, map), " (https://developer.android.com/google/play/integrity/reference/com/google/android/play/core/integrity/model/IntegrityErrorCode.html#", AnonymousClass001.A0c(numValueOf, map2), ")") : "";
        }
        super(new Status(i, String.format(locale, "Integrity API error (%d): %s.", numValueOf, strA0x)));
        if (i == 0) {
            throw AnonymousClass001.A0L("ErrorCode should not be 0.");
        }
        this.f2791a = th;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f2791a;
    }
}
