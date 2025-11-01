package p000X;

import android.os.Bundle;

/* renamed from: X.0NL, reason: invalid class name */
/* loaded from: classes.dex */
public interface C0NL {
    void abortBroadcast();

    int getResultCode();

    String getResultData();

    Bundle getResultExtras(boolean z);

    boolean isInitialStickyBroadcast();

    boolean isOrderedBroadcast();

    void setResult(int i, String str, Bundle bundle);

    void setResultCode(int i);

    void setResultData(String str);

    void setResultExtras(Bundle bundle);
}
