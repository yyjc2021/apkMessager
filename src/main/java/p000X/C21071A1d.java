package p000X;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.events.events.CallScreenOpenThread;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.A1d, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21071A1d {
    public static final C21071A1d A02 = new C21071A1d();
    public static final Context A00 = FbInjector.A00();
    public static final C273418w A01 = C273518x.A00(49307);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(FbUserSession fbUserSession, ThreadKey threadKey, AbstractC198779aH abstractC198779aH, int i, int i2) {
        ?? A0t;
        ActivityManager activityManager;
        String className;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36325617914108579L)) {
            try {
                activityManager = (ActivityManager) AnonymousClass016.A01(AYB.A00).getValue();
            } catch (RuntimeException unused) {
            }
            if (activityManager != null) {
                List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(Integer.MAX_VALUE);
                if (runningTasks != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator<ActivityManager.RunningTaskInfo> it = runningTasks.iterator();
                    while (it.hasNext()) {
                        ComponentName componentName = it.next().topActivity;
                        if (componentName != null && (className = componentName.getClassName()) != null) {
                            arrayListA0t.add(className);
                        }
                    }
                    A0t = AnonymousClass001.A0t();
                    for (Object obj : arrayListA0t) {
                        String str = (String) obj;
                        if (str == null || !AbstractC18130li.A0V(str, "InCallActivity", false)) {
                            A0t.add(obj);
                        }
                    }
                } else {
                    A0t = C17700kr.A00;
                }
            }
        } else {
            A0t = 0;
        }
        C122035or c122035or = (C122035or) C273418w.A0D(A01);
        EnumC28021Bz enumC28021Bz = EnumC28021Bz.A24;
        Intent intentA05 = c122035or.A05(threadKey, enumC28021Bz);
        Context context = A00;
        C24750yX.A0D(context);
        intentA05.setFlags(268435456);
        intentA05.putExtra("trigger", "voip_incall");
        intentA05.putExtra(C18M.A00(12), enumC28021Bz.toString());
        RtcCallStartParams rtcCallStartParams = ((C40531pn) ((C49W) C1C7.A02(null, fbUserSession, 65713))).A08;
        if (!AbstractC29281Ij.A0C(rtcCallStartParams != null ? rtcCallStartParams.A0H : "", "chat_head_button", "chat_video_button", "outgoing_missed_admin_message_chat_heads", "page_outgoing_missed_admin_message_chat_heads")) {
            intentA05.putExtra(AbstractC76793hO.A00(40), false);
        }
        C25W.A00(fbUserSession, context);
        CallScreenOpenThread callScreenOpenThread = new CallScreenOpenThread(C18O.A03(threadKey));
        callScreenOpenThread.A02 = threadKey;
        callScreenOpenThread.A01 = i;
        callScreenOpenThread.A00 = i2;
        callScreenOpenThread.A03 = A0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C25W.A01(null, callScreenOpenThread);
        mobileConfigUnsafeContext.Ac4(36325617914370724L);
        intentA05.putExtra(AbstractC76793hO.A00(543), abstractC198779aH instanceof C9UW);
        boolean z = abstractC198779aH instanceof C9UV;
        intentA05.putExtra(AbstractC76793hO.A00(646), z);
        intentA05.putExtra(AbstractC76793hO.A00(446), z ? ((C9UV) abstractC198779aH).A00 : null);
        intentA05.putExtra(AbstractC76793hO.A00(526), z ? ((C9UV) abstractC198779aH).A01 : false);
        intentA05.putExtra(AbstractC76793hO.A00(601), abstractC198779aH instanceof C25820CEi);
        AbstractC10200Or.A09(context, intentA05);
    }
}
