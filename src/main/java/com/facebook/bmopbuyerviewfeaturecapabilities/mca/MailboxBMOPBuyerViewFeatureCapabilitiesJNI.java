package com.facebook.bmopbuyerviewfeaturecapabilities.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxBMOPBuyerViewFeatureCapabilitiesJNI {
    static {
        C20050pB.loadLibrary("mailboxbmopbuyerviewfeaturecapabilitiesjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
