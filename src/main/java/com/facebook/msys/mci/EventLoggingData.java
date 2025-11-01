package com.facebook.msys.mci;

import p000X.C0RU;
import p000X.C1RM;
import p000X.C1US;
import p000X.C2NA;

/* loaded from: classes2.dex */
public class EventLoggingData {
    public final long mEventId;
    public final String mEventName;
    public final boolean mLocal;
    public final int mLogMode;
    public final C2NA[] mParams;
    public final PrivacyContext mPrivacyContext;

    static {
        C1US.A00();
    }

    public EventLoggingData(PrivacyContext privacyContext, String str, long j, int i, boolean z, Object[] objArr) {
        int length = objArr.length;
        if (length % 4 != 0) {
            C1RM.A01(false);
            throw C0RU.createAndThrow();
        }
        int i2 = length / 4;
        this.mPrivacyContext = privacyContext;
        this.mEventName = str;
        this.mEventId = j;
        this.mLogMode = i;
        this.mLocal = z;
        C2NA[] c2naArr = new C2NA[i2];
        this.mParams = c2naArr;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * 4;
            int iIntValue = ((Number) objArr[i4]).intValue();
            long jLongValue = ((Number) objArr[i4 + 1]).longValue();
            c2naArr[i3] = new C2NA(objArr[i4 + 3], ((Number) objArr[i4 + 2]).byteValue(), iIntValue, jLongValue);
        }
    }
}
