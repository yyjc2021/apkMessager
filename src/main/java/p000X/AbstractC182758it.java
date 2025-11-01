package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8it, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC182758it {
    public static final C51012Nm A00(FbUserSession fbUserSession, C50962Nh c50962Nh, Long l) {
        Object next;
        C24750yX.A0G(c50962Nh, 0);
        C24750yX.A0G(fbUserSession, 1);
        AbstractC272018e.A05(68547);
        C182778iv c182778iv = new C182778iv(fbUserSession);
        C182788iw c182788iw = (C182788iw) C272118f.A01(66542);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        Iterator it = ((List) c50962Nh.A00.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C51012Nm c51012Nm = (C51012Nm) next;
            if (c51012Nm.A05 == EnumC79923nS.A03) {
                long j = c51012Nm.A03;
                if (l != null && j == l.longValue() && c51012Nm.A00 * 1000 >= c182788iw.now()) {
                    if (!((InterfaceC056402f) c182778iv.A01.getValue()).contains(AbstractC10760Rg.A0k("safety_interventions_prefs_", Uri.encode(String.valueOf(c51012Nm.A01)), "_dismiss_counter"))) {
                        C21j c21j = c51012Nm.A04;
                        if (c21j == C21j.A0E && C18N.A1X(interfaceC90164IoA08, 36322250659547900L)) {
                            break;
                        }
                        if (c21j == C21j.A0G || c21j == C21j.A06 || c21j == C21j.A07 || c21j == C21j.A0J || c21j == C21j.A0I || c21j == C21j.A0F || c21j == C21j.A0M || c21j == C21j.A0H || c21j == C21j.A08 || c21j == C21j.A0L || c21j == C21j.A09 || c21j == C21j.A0A || c21j == C21j.A0C || c21j == C21j.A0B || c21j == C21j.A0D) {
                            if (C18N.A1X(interfaceC90164IoA08, 36322250659678974L)) {
                                break;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return (C51012Nm) next;
    }
}
