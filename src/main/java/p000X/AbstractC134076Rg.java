package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6Rg */
/* loaded from: classes4.dex */
public abstract class AbstractC134076Rg {
    /* JADX WARN: Removed duplicated region for block: B:96:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        Class<?> cls;
        long j;
        boolean z;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(threadSummary, 1);
        C24750yX.A0G(fbUserSession, 2);
        C02M.A05("Companion.shouldShow", 1700947959);
        try {
            C134096Ri c134096Ri = ((C134086Rh) C1Y5.A00("com_facebook_messaging_threadwarning_plugins_interfaces_dialog_ThreadWarningDialogInterfaceSpec", "All", new Object[]{context, threadSummary, 8, fbUserSession})).A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c134096Ri.A08;
            c1ye.A05("messaging.threadwarning.dialog.ThreadWarningDialogInterfaceSpec", "getClassName");
            try {
                try {
                    try {
                        if (C134096Ri.A06(c134096Ri)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.selfremediation.threadwarning.warningcard.GroupThreadWarningCardImplementation", "getClassName");
                            cls = c134096Ri.A03.getClass();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            z = cls != null;
                        } else if (C134096Ri.A05(c134096Ri)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.enforcementfairness.takedown.thread.groupthread.GroupThreadLimitWarningDialogImplementation", "getClassName");
                            cls = c134096Ri.A02.getClass();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (cls != null) {
                            }
                        } else if (C134096Ri.A03(c134096Ri)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.enforcementfairness.takedown.thread.channel.BroadcastChannelTakeDownWarningDialogImplementation", "getClassName");
                            cls = c134096Ri.A00.getClass();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (cls != null) {
                            }
                        } else if (C134096Ri.A04(c134096Ri)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.enforcementfairness.takedown.thread.community.CommunityThreadTakeDownWarningDialogImplementation", "getClassName");
                            cls = c134096Ri.A01.getClass();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (cls != null) {
                            }
                        } else {
                            c1ye.A00();
                        }
                        C02M.A00(1721176261);
                        return z;
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th2) {
                c1ye.A00();
                throw th2;
            }
        } catch (Throwable th3) {
            C02M.A00(982305278);
            throw th3;
        }
    }
}
