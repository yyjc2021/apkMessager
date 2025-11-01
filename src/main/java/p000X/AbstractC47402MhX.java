package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebookpay.logging.ClientSuppressionPolicy;
import com.facebookpay.logging.LoggingContext;
import com.facebookpay.logging.LoggingPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: X.MhX */
/* loaded from: classes9.dex */
public abstract class AbstractC47402MhX {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0Lv, X.LOD] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static final LOD A00(LoggingContext loggingContext) {
        ?? A07;
        LoggingPolicy loggingPolicy = loggingContext.A01;
        if (loggingPolicy == null) {
            return null;
        }
        ?? lod = new LOD();
        ArrayList arrayList = loggingPolicy.A01;
        if (arrayList != null) {
            A07 = AnonymousClass177.A1R(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ClientSuppressionPolicy clientSuppressionPolicy = (ClientSuppressionPolicy) it.next();
                LOC loc = new LOC();
                String strA00 = AbstractC47401MhW.A00(clientSuppressionPolicy.A01);
                Locale locale = Locale.US;
                C24750yX.A0D(locale);
                loc.A01(MKC.valueOf(AbstractC44810L6p.A0u(locale, strA00)), "suppression_mode");
                String str = clientSuppressionPolicy.A02;
                if (str != null) {
                    loc.A07(TraceFieldType.AdhocEventName, str);
                }
                EnumC46644MJa enumC46644MJa = clientSuppressionPolicy.A00;
                if (enumC46644MJa != null) {
                    loc.A01(MK8.valueOf(AbstractC44810L6p.A0u(locale, enumC46644MJa.name())), "payload_field");
                }
                A07.add(loc);
            }
        } else {
            LOC loc2 = new LOC();
            loc2.A01(MKC.EVENT, "suppression_mode");
            A07 = C24750yX.A07(loc2);
        }
        lod.A08("client_suppression_policy", A07);
        lod.A07("logging_policy_product", loggingPolicy.A00);
        return lod;
    }
}
