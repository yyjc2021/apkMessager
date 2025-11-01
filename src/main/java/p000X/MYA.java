package p000X;

import android.content.Context;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class MYA {
    public static MYA A08;
    public Context A00;
    public QuickPerformanceLogger A01;
    public C0NX A02;
    public Map A03;
    public Map A04;
    public Map A05;
    public Map A06;
    public Map A07;

    public final void A00(OT9 ot9, String str) {
        Boolean bool = (Boolean) this.A03.get(str);
        if (bool == null || bool.booleanValue()) {
            ot9.ASU();
            return;
        }
        List listA0y = AbstractC44810L6p.A0y(str, this.A04);
        if (listA0y != null) {
            listA0y.add(ot9);
        }
    }
}
