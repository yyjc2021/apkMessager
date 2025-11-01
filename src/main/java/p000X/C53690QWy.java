package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.QWy */
/* loaded from: classes10.dex */
public final class C53690QWy {
    public final C273418w A00 = C273518x.A00(147555);
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;

    public C53690QWy() {
        Integer num = C0RG.A0C;
        this.A01 = AnonymousClass016.A00(num, new C50888OgQ(this, 35));
        this.A02 = AnonymousClass016.A00(num, new C50888OgQ(this, 36));
        this.A03 = AnonymousClass016.A00(num, new C50888OgQ(this, 37));
        this.A04 = AnonymousClass016.A00(num, new C50888OgQ(this, 38));
    }

    public static final List A00(String str) {
        List listA0w = C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = listA0w.iterator();
        while (it.hasNext()) {
            String strA0r = AbstractC93744aC.A0r(AnonymousClass001.A0h(it));
            if (!AbstractC18130li.A0Q(strA0r) && strA0r != null) {
                arrayListA0t.add(strA0r);
            }
        }
        return arrayListA0t;
    }
}
