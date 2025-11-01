package com.facebook.searchquery.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxSearchQueryJNI {
    static {
        C20050pB.loadLibrary("mailboxsearchqueryjni");
    }

    public static final native Object dispatchCqlOIIIOOZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZ(int i, int i2, int i3, int i4, Object obj, Object obj2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, boolean z30);

    public static final native List getHeaderFields();
}
