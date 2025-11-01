package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import java.util.List;

/* renamed from: X.019, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass019 extends C0KB {
    public Context A00;

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(Buffer buffer) {
        String string;
        try {
            ActivityManager activityManager = (ActivityManager) this.A00.getSystemService("activity");
            if (activityManager != null) {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    StringBuilder sb = new StringBuilder();
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                        if (runningAppProcessInfo.uid == Process.myUid()) {
                            sb.append(AbstractC10760Rg.A0G(runningAppProcessInfo.pid, runningAppProcessInfo.processName, "(", "),"));
                        }
                    }
                    if (sb.length() != 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    string = sb.toString();
                    if (string == null || string.isEmpty()) {
                        string = "PROCESS_METADATA_PROVIDER_FAILED_TO_GET_PROCESS_LIST";
                    }
                }
                BufferLogger.writeBytesEntry(buffer, 0, 57, BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 76, 0L, 0, 0, 0, 0L), "processes"), string);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // p000X.C0KB
    public void A02(TraceContext traceContext) {
        A00(traceContext.A09);
    }

    @Override // p000X.C0KB
    public void logOnTraceEnd(TraceContext traceContext, C0MU c0mu) {
        A00(traceContext.A09);
    }
}
