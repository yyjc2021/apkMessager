package com.facebook.msys.mcp.analyticsplugin;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.analytics.analytics2.Analytics2Analytics;
import java.util.List;
import java.util.Map;
import p000X.C62952t3;

/* loaded from: classes2.dex */
public class MsysAnalyticsPluginPremailbox extends Premailbox {
    public Analytics2Analytics analytics2Analytics;

    private Analytics2Analytics getAnalytics() {
        if (this.analytics2Analytics == null) {
            synchronized (MsysAnalyticsPluginPremailbox.class) {
                if (this.analytics2Analytics == null) {
                    this.analytics2Analytics = new Analytics2Analytics(new C62952t3(this, 13));
                }
            }
        }
        return this.analytics2Analytics;
    }

    @Override // com.facebook.msys.mcp.analyticsplugin.Premailbox
    public void MsysAnalyticsImpl_MsysAnalyticsLog(PrivacyContext privacyContext, int i, int i2, boolean z, int i3, String str, String str2, long j, Map map, Map map2, List list) {
        Analytics2Analytics analytics = this.analytics2Analytics;
        if (analytics == null) {
            analytics = getAnalytics();
        }
        analytics.log(i, i2, z, str, str2, j, map, map2, list);
    }
}
