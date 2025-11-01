package p000X;

import android.content.Context;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.fury.reliability.sapienz.SapienzStacktraceFlowCollector;
import com.facebook.fury.context.ReqContext;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: X.3CT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3CT {
    public Context A00;

    public synchronized void A00(String str) {
        String strA0Y;
        String str2;
        if (SapienzStacktraceFlowCollector.A08 && SapienzStacktraceFlowCollector.A09) {
            ReqContext reqContextA00 = C03H.A00();
            if (reqContextA00 != null) {
                long currentTid = reqContextA00.getCurrentTid();
                int currentSeqId = reqContextA00.getCurrentSeqId();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(currentTid);
                sbA0k.append(":");
                sbA0k.append(currentSeqId);
                strA0Y = AbstractC10760Rg.A0k(str, "_", sbA0k.toString());
            } else {
                strA0Y = AbstractC10760Rg.A0Y(str, System.currentTimeMillis(), "_");
            }
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            for (StackTraceElement stackTraceElement : stackTrace) {
                sbA0k2.append(stackTraceElement);
                sbA0k2.append(" ");
            }
            String strA0x = AbstractC10760Rg.A0x(strA0Y, "\n", sbA0k2.toString(), "\n\n");
            C1BN.A0G(AbstractC272018e.A08(this.A00, null, 65552));
            Context context = this.A00;
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(context.openFileOutput(AnonymousClass001.A0F(context.getFilesDir(), "graphql_stacktraces.txt").getName(), Constants.LOAD_RESULT_PGO));
                try {
                    C18960nH.A0E("RFTGraphQLStackTraceCollector", strA0x);
                    bufferedOutputStream.write(strA0x.getBytes());
                    bufferedOutputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e) {
                e = e;
                str2 = "graphql_stacktraces.txt file not found";
                C18960nH.A0H("RFTGraphQLStackTraceCollector", str2, e);
            } catch (IOException e2) {
                e = e2;
                str2 = "Can't write contents to graphql_stacktraces.txtfile";
                C18960nH.A0H("RFTGraphQLStackTraceCollector", str2, e);
            }
        }
    }
}
