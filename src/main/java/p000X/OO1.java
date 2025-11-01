package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class OO1 extends C0RQ implements Function0 {
    public static final OO1 A00 = new OO1();

    public OO1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        List listA0w = C18O.A0w(C18O.A0k(C1CO.A08(), 36883267880027564L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = listA0w.iterator();
        while (it.hasNext()) {
            Integer numA0e = AbstractC18180ln.A0e(AnonymousClass001.A0h(it));
            if (numA0e != null) {
                arrayListA0t.add(numA0e);
            }
        }
        return AbstractC12100Xa.A0x(arrayListA0t);
    }
}
