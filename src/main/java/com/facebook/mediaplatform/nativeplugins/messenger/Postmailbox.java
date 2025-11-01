package com.facebook.mediaplatform.nativeplugins.messenger;

import com.facebook.mediaplatform.nativeplugins.messenger.MessengerMediaPlatformHelpersPluginCallbacks;
import com.facebook.msys.mci.AccountSession;

/* loaded from: classes5.dex */
public abstract class Postmailbox {
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession) {
        this.mPluginContext = accountSession;
    }

    /* renamed from: MediaPlatformHelperPluginImpl_MediaPlatformHelperCompactVideoChunksIntoSingleFileJNI */
    private void m69x973b1a5(long j, String str, String str2, long j2, MessengerMediaPlatformHelpersPluginCallbacks.MediaPlatformHelpersCompactVideoChunksCompletion mediaPlatformHelpersCompactVideoChunksCompletion) {
        mo68x9543a1e0(j, str, str2, j2, mediaPlatformHelpersCompactVideoChunksCompletion);
    }

    /* renamed from: MediaPlatformHelperPluginImpl_MediaPlatformHelperCompactVideoChunksIntoSingleFile */
    public abstract void mo68x9543a1e0(long j, String str, String str2, long j2, MessengerMediaPlatformHelpersPluginCallbacks.MediaPlatformHelpersCompactVideoChunksCompletion mediaPlatformHelpersCompactVideoChunksCompletion);

    public void MessengerMediaPlatformHelpersPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }
}
