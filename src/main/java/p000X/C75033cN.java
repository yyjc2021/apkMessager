package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3cN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C75033cN extends C0RQ implements Function1 {
    public static final C75033cN A00 = new C75033cN();

    public C75033cN() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map map = (Map) obj;
        C24750yX.A0G(map, 0);
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        int length = stackTrace.length;
        int iA02 = 0;
        for (int i = 0; i < length; i++) {
            String className = stackTrace[i].getClassName();
            Map map2 = C08O.A03;
            if (className.equals(AbstractC069208n.A00(C1H4.class))) {
                iA02 = AbstractC066207a.A02(i - 2, 0, length - 1);
            }
        }
        StackTraceElement stackTraceElement = (iA02 == 0 || iA02 == length + (-1)) ? null : stackTrace[iA02];
        String className2 = stackTraceElement != null ? stackTraceElement.getClassName() : null;
        if (className2 == null) {
            className2 = "nothing";
        }
        String strA0k = AbstractC10760Rg.A0k("<cls>", className2, "</cls>");
        map.put("isSpec", false);
        map.put("component", strA0k);
        StringBuilder sbA0n = AnonymousClass001.A0n(strA0k);
        sbA0n.append(':');
        map.put("location", AnonymousClass001.A0b(stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()) : "nothing", sbA0n));
        return C0Es.A00;
    }
}
