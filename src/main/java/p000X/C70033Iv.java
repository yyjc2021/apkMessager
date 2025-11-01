package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionError;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70033Iv {
    /* JADX WARN: Removed duplicated region for block: B:22:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CloseConnectionError A00(Exception exc) {
        String strA0b;
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        C24750yX.A0C(stackTrace);
        StackTraceElement stackTraceElement2 = (StackTraceElement) AbstractC12100Xa.A0V(AbstractC061004r.A0E(stackTrace, 3));
        if (stackTraceElement2 != null) {
            String className = stackTraceElement2.getClassName();
            C24750yX.A0C(className);
            strA0b = AbstractC10760Rg.A0b(AbstractC18130li.A0G(className, className), stackTraceElement2.getMethodName(), '.');
            if (strA0b == null) {
                strA0b = XplatRemoteAsset.UNKNOWN;
            }
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        LinkedHashMap linkedHashMapA103 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0X = AnonymousClass001.A0X(exc);
        String strA0x = AbstractC10760Rg.A0x("close_connection_error_", strA0X, "_", strA0b);
        C24750yX.A0C(strA0x);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String message = exc.getMessage();
        if (message == null) {
            message = AnonymousClass000.A00(37);
        }
        sbA0k.append(AbstractC10760Rg.A0k(strA0X, ": ", message));
        StackTraceElement[] stackTrace2 = exc.getStackTrace();
        C24750yX.A0C(stackTrace2);
        if (stackTrace2.length != 0 && (stackTraceElement = stackTrace2[0]) != null) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append(" at ");
            sbA0k2.append(stackTraceElement.getClassName());
            sbA0k2.append('.');
            sbA0k2.append(stackTraceElement.getMethodName());
            sbA0k2.append(':');
            sbA0k2.append(stackTraceElement.getLineNumber());
            AnonymousClass001.A1H(sbA0k, sbA0k2);
        }
        Throwable cause = exc.getCause();
        if (cause != null) {
            String strA0X2 = AnonymousClass001.A0X(cause);
            String message2 = cause.getMessage();
            if (message2 == null) {
                message2 = ECE.A00(46);
            }
            sbA0k.append(AbstractC10760Rg.A0x(" | Caused by: ", strA0X2, ": ", message2));
        }
        String string = sbA0k.toString();
        C24750yX.A0G(string, 1);
        linkedHashMapA102.put(strA0x, string);
        CloseConnectionError closeConnectionError = new CloseConnectionError("inbox_tray/close_connection_error", "", linkedHashMapA10, linkedHashMapA102, linkedHashMapA103, AwakeTimeSinceBootClock.INSTANCE.now());
        closeConnectionError.A00 = exc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return closeConnectionError;
    }
}
