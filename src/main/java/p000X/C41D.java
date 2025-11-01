package p000X;

import android.os.Process;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.http.interfaces.RequestPriority;

/* renamed from: X.41D, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C41D {
    public static RequestPriority A00() {
        EnumC275419y enumC275419yA00 = AbstractC80363oB.A00(Process.getThreadPriority(Process.myTid()));
        switch (enumC275419yA00.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                return RequestPriority.INTERACTIVE;
            case 5:
                return RequestPriority.NON_INTERACTIVE;
            case 6:
                return RequestPriority.CAN_WAIT;
            default:
                throw AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("ThreadPriority %s is not supported in conversion to network priority.", enumC275419yA00));
        }
    }
}
