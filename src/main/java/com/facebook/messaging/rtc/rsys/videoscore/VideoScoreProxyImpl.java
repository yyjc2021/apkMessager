package com.facebook.messaging.rtc.rsys.videoscore;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.rsys.videoscore.gen.VideoScoreProxy;
import p000X.AbstractC114915ar;
import p000X.AbstractC44812L6r;
import p000X.C0K8;
import p000X.C18N;
import p000X.C20050pB;
import p000X.C273418w;

/* loaded from: classes9.dex */
public final class VideoScoreProxyImpl extends VideoScoreProxy {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = AbstractC44812L6r.A1b(VideoScoreProxyImpl.class, "fbSharedPreferences", "getFbSharedPreferences()Lcom/facebook/prefs/shared/FbSharedPreferences;");
    public final C273418w fbSharedPreferences$delegate = C18N.A0L();

    private final FbSharedPreferences getFbSharedPreferences() {
        return C273418w.A0B(this.fbSharedPreferences$delegate);
    }

    @Override // com.facebook.rsys.videoscore.gen.VideoScoreProxy
    public String getModelPath() {
        try {
            C20050pB.loadLibrary("aten_vulkan", 16);
        } catch (UnsatisfiedLinkError unused) {
        }
        String strBGH = C273418w.A0B(this.fbSharedPreferences$delegate).BGH(AbstractC114915ar.A08);
        return strBGH == null ? "" : strBGH;
    }
}
