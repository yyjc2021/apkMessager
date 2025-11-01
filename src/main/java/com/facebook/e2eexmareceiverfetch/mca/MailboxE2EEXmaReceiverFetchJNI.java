package com.facebook.e2eexmareceiverfetch.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxE2EEXmaReceiverFetchJNI {
    static {
        C20050pB.loadLibrary("mailboxe2eexmareceiverfetchjni");
    }

    public static final native Object dispatchCqlOIJOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOZ(int i, int i2, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20, Object obj21, Object obj22, Object obj23, Object obj24, Object obj25, Object obj26, Object obj27, Object obj28, Object obj29, Object obj30, Object obj31, Object obj32, Object obj33, Object obj34, Object obj35, Object obj36, Object obj37, Object obj38, Object obj39, Object obj40, Object obj41, Object obj42, boolean z);

    public static final native Object dispatchDasmOJOOO(int i, long j, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
