package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class NL5 {
    public static final NL5 A00 = new NL5();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    public static void A00(C47829Mow c47829Mow, Integer num, Throwable th, Map map) {
        ?? A0u;
        Throwable cause;
        C24750yX.A0G(num, 1);
        if ((th instanceof MLZ) && (cause = th.getCause()) != null) {
            th = cause;
        }
        String strA0Y = AnonymousClass001.A0Y(th);
        String message = th.getMessage();
        StackTraceElement[] stackTrace = th.getStackTrace();
        C24750yX.A0C(stackTrace);
        int length = stackTrace.length;
        if (4 < length) {
            int i = 0;
            A0u = AnonymousClass001.A0u(4);
            int i2 = 0;
            do {
                A0u.add(stackTrace[i]);
                i2++;
                if (i2 == 4) {
                    break;
                } else {
                    i++;
                }
            } while (i < length);
        } else {
            A0u = AbstractC061004r.A0D(stackTrace);
        }
        String strA0j = C18O.A0j("\n", A0u, C75143cY.A00);
        LinkedHashMap linkedHashMapA04 = C05A.A04(map);
        linkedHashMapA04.put(AnonymousClass000.A00(10), strA0j);
        linkedHashMapA04.put("error_thread", num.intValue() != 0 ? "INFRA" : "API");
        C24750yX.A0F(strA0Y);
        if (message == null) {
            message = StrictModeDI.empty;
        }
        if (C18N.A1X(C1CO.A0A(strA0Y), 36323839797449452L)) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c47829Mow.A00), "consent_experience_native_error");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("error_type", strA0Y);
                c62112rgA0A.A7f("error_message", message);
                c62112rgA0A.A7f(TraceFieldType.ErrorCode, null);
                c62112rgA0A.A6Z("extra_error_data", linkedHashMapA04);
                c62112rgA0A.Beo();
            }
        }
    }

    public final Object A01(C47829Mow c47829Mow, Integer num, Map map, Function0 function0) {
        boolean z;
        C47829Mow c47829Mow2 = null;
        C24750yX.A0G(num, 1);
        try {
            return function0.invoke();
        } catch (Throwable th) {
            if (c47829Mow != null) {
                C1BN.A0A();
                z = false;
                if (C18N.A1X(C1CO.A08(), 36323839797449452L)) {
                    z = true;
                    c47829Mow2 = c47829Mow;
                }
            } else {
                z = false;
            }
            if (z) {
                A00(c47829Mow2, num, th, map);
            }
            throw th;
        }
    }
}
