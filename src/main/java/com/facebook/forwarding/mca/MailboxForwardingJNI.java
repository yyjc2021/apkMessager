package com.facebook.forwarding.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxForwardingJNI {
    static {
        C20050pB.loadLibrary("mailboxforwardingjni");
    }

    public static final native void dispatchVIIIJJJOOOOOOOOOOOOOOZ(int i, int i2, int i3, int i4, long j, long j2, long j3, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, boolean z);

    public static final native void dispatchVJOOOOOOOOOOO(int i, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11);

    public static final native void dispatchVOOOOOOOOOO(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10);

    public static final native List getHeaderFields();
}
