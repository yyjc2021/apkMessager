package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.roomtypecalling.gen.CallingAppContextUtils;

/* renamed from: X.8Ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC175988Ji {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final CallContext A00(ThreadKey threadKey, String str, String str2, String str3, String str4, String str5, boolean z) {
        long j;
        int i;
        CallContext callContextCreateCallContext;
        String strValueOf = str2;
        C24750yX.A0G(str, 0);
        if (str4 != null) {
            if (threadKey == null) {
                callContextCreateCallContext = CallingAppContextUtils.CProxy.createCallContext(str, null, null, 0, null, str3, str4, null, null, null, null, null, false, null, null);
            }
            C24750yX.A0C(callContextCreateCallContext);
            return callContextCreateCallContext;
        }
        if (threadKey == null) {
            throw AnonymousClass001.A0P("ThreadKey must be non-null if linkUrl is not set");
        }
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 != null) {
            int iOrdinal = c2m9.ordinal();
            switch (iOrdinal) {
                case 0:
                case 21:
                case 25:
                    j = threadKey.A02;
                    strValueOf = String.valueOf(j);
                    switch (iOrdinal) {
                        case 0:
                        case 21:
                        case 25:
                            i = 1;
                            break;
                        case 1:
                        case 24:
                            i = 2;
                            break;
                        case 12:
                            i = 3;
                            break;
                        case 13:
                            i = 4;
                            break;
                        default:
                            throw AnonymousClass002.A05(c2m9, "Unexpected ThreadKey.Type ", AnonymousClass001.A0k());
                    }
                    callContextCreateCallContext = CallingAppContextUtils.CProxy.createCallContext(str, str5, strValueOf, i, null, str3, str4, null, null, null, null, null, z, null, null);
                    C24750yX.A0C(callContextCreateCallContext);
                    return callContextCreateCallContext;
                case 1:
                case 24:
                    j = threadKey.A04;
                    strValueOf = String.valueOf(j);
                    switch (iOrdinal) {
                        case 0:
                        case 21:
                        case 25:
                            break;
                        case 1:
                        case 24:
                            break;
                        case 12:
                            break;
                        case 13:
                            break;
                    }
                    callContextCreateCallContext = CallingAppContextUtils.CProxy.createCallContext(str, str5, strValueOf, i, null, str3, str4, null, null, null, null, null, z, null, null);
                    C24750yX.A0C(callContextCreateCallContext);
                    return callContextCreateCallContext;
                case 12:
                case 13:
                    if (str2 == null) {
                        throw AnonymousClass001.A0P("ThreadId not set for advanced crypto call, msys backed threads require threadId be passed down");
                    }
                    switch (iOrdinal) {
                        case 0:
                        case 21:
                        case 25:
                            break;
                        case 1:
                        case 24:
                            break;
                        case 12:
                            break;
                        case 13:
                            break;
                    }
                    callContextCreateCallContext = CallingAppContextUtils.CProxy.createCallContext(str, str5, strValueOf, i, null, str3, str4, null, null, null, null, null, z, null, null);
                    C24750yX.A0C(callContextCreateCallContext);
                    return callContextCreateCallContext;
            }
        }
        throw AnonymousClass002.A05(c2m9, "Unexpected ThreadKey.Type ", AnonymousClass001.A0k());
    }
}
