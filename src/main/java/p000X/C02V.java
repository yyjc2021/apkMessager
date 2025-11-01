package p000X;

import android.os.StrictMode;
import android.os.strictmode.Violation;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.02V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02V {
    public static C56332fO A00(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "strict_mode_violations"), 213);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Fs] */
    public static final C08520Fs A01(final FbUserSession fbUserSession) {
        return new StrictMode.OnVmViolationListener() { // from class: X.0Fs
            @Override // android.os.StrictMode.OnVmViolationListener
            public final void onVmViolation(Violation violation) {
                if (violation != null) {
                    C02V c02v = StrictModeDI.Companion;
                    C02V.A03(violation);
                }
            }
        };
    }

    public static final void A03(Violation violation) {
        String strA05;
        Class<?> cls = violation.getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        String strValueOf = String.valueOf(AbstractC069208n.A00(cls));
        String str = StrictModeDI.empty;
        if (strValueOf == null) {
            strValueOf = StrictModeDI.empty;
        }
        StackTraceElement[] stackTrace = violation.getStackTrace();
        if (stackTrace == null || (strA05 = AbstractC061004r.A05("\n", "", "", null, stackTrace)) == null) {
            strA05 = StrictModeDI.empty;
        }
        String message = violation.getMessage();
        if (message != null) {
            str = message;
        }
        if (StrictModeDI.SANITISED_VIOLATION_TYPES.contains(strValueOf)) {
            List list = StrictModeDI.EXCLUDED_VIOLATIONS;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                if (AbstractC18130li.A0V(str, (String) obj, true)) {
                    arrayListA0t.add(obj);
                }
            }
            if (!arrayListA0t.isEmpty()) {
                return;
            }
        }
        C56332fO c56332fOA00 = A00(AbstractC187008qz.A00());
        if (C0JZ.A00(c56332fOA00)) {
            c56332fOA00.A0C("violation_type", strValueOf);
            c56332fOA00.A0C("error_message", str);
            c56332fOA00.A0C("stack_trace", strA05);
            c56332fOA00.Beo();
        }
    }
}
