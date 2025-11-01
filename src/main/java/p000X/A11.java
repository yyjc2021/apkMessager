package p000X;

import com.facebook.quicklog.reliability.UserFlowConfig;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* loaded from: classes5.dex */
public final class A11 {
    public boolean A00;
    public final long A01;
    public final UserFlowConfig A02;
    public final String A03;
    public final /* synthetic */ C207469sz A04;

    @NeverInline
    public A11(C207469sz c207469sz, UserFlowConfig userFlowConfig, String str, long j) {
        this.A04 = c207469sz;
        this.A03 = str;
        this.A01 = j;
        this.A02 = userFlowConfig;
    }

    public static final boolean A00(A11 a11) {
        boolean zEquals;
        C207469sz c207469sz = a11.A04;
        String str = a11.A03;
        Map map = c207469sz.A02;
        synchronized (map) {
            zEquals = a11.equals(map.get(str));
        }
        if (zEquals || !C18N.A1X(AbstractC165637oT.A0f(c207469sz.A00), 36317461773103645L)) {
            return true;
        }
        synchronized (map) {
            map.remove(str);
        }
        return false;
    }
}
