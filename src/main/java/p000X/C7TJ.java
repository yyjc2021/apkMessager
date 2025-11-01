package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;

/* renamed from: X.7TJ */
/* loaded from: classes4.dex */
public final class C7TJ {
    public Object A00;
    public List A01;

    public void A00(Object obj, String str) {
        this.A01.add(AbstractC10760Rg.A0k(str, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, String.valueOf(obj)));
    }

    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(100);
        sbA0l.append(AnonymousClass001.A0X(this.A00));
        sbA0l.append('{');
        List list = this.A01;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sbA0l.append(C18N.A0w(list, i));
            if (i < size - 1) {
                AnonymousClass001.A1G(sbA0l);
            }
        }
        return AnonymousClass001.A0f(sbA0l);
    }
}
