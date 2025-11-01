package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.1Bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC27921Bn {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00() {
        String str;
        C08600Gd c08600Gd = C08600Gd.A00;
        String str2 = c08600Gd.A09;
        Boolean bool = c08600Gd.A08;
        String str3 = c08600Gd.A0C;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (contextA00 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1416694951:
                    str = "com.facebook.messenger.intents.SecureIntentHandlerActivity";
                    return !str2.equals(str);
                case -841495353:
                    if (str2.equals("com.facebook.push.fbnslite.FbPushSdkFbnsReceiverShim") && !c16390h0A01.A8k) {
                        return c16390h0A01.ABd ? "appIconTap".equals(str3) : C24750yX.areEqual(bool, true);
                    }
                    break;
                case 178492463:
                    if (str2.equals("com.google.firebase.iid.FirebaseInstanceIdReceiver")) {
                    }
                    break;
                case 1464523994:
                    str = "com.facebook.orca.threadview.ThreadViewBubblesActivity";
                    if (!str2.equals(str)) {
                    }
                    break;
                case 1745541195:
                    str = "com.facebook.orca.threadview.ThreadViewActivity";
                    if (!str2.equals(str)) {
                    }
                    break;
            }
        }
        return true;
    }
}
