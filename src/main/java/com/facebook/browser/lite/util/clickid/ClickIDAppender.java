package com.facebook.browser.lite.util.clickid;

import com.facebook.jni.HybridData;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47080Mby;

/* loaded from: classes9.dex */
public final class ClickIDAppender {
    public static final C47080Mby Companion = new C47080Mby();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("clickid");
    }

    public ClickIDAppender(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public static final native HybridData initHybrid0(List list, List list2);

    public static final native String linkshim(String str, boolean z);

    public final native String appendFbclid(String str, String str2);

    public final native String appendParams(String str, Map map);

    public final native String extractDestDomain(String str);

    public final native String extractDestUri(String str);

    public final native String getFbclid(String str);

    public final native Map getParams(String str, Set set);

    public final native String injectFbclidClickTimestamp(String str, long j);

    public final native String injectFbclidClickTimestampWithSetFourCC(String str, long j);

    public final native String injectFbclidClickTimestampWithSource(String str, long j, String str2);

    public final native String injectFourCCValue(String str, Set set, String str2, int i);

    public final native String injectUserClickLandingInfoWithSetFourCC(String str, int i);

    public final native String removeParams(String str, Set set);

    public final native String setClickTimestamp(String str, long j);

    public final native String setClickTimestampWithSource(String str, long j, String str2);

    public final native String setFourCCValue(String str, Set set, String str2, int i);

    public final native String toNewFbcFourCC(String str);
}
