package com.facebook.messenger.plugins.mediasendstatenotifierplugin;

/* loaded from: classes9.dex */
public abstract class Sessionless {
    /* renamed from: MediaSendStateNotifierPlugin_MediaSendStateNotifierEventFailureJNI */
    private void m171xaac31809(int i, int i2, int i3, int i4) {
        MediaSendStateNotifierPlugin_MediaSendStateNotifierEventFailure(i, i2, i3, i4);
    }

    /* renamed from: MediaSendStateNotifierPlugin_MediaSendStateNotifierEventProgressJNI */
    private void m172x759a4daa(int i, int i2, int i3, int i4) {
        MediaSendStateNotifierPlugin_MediaSendStateNotifierEventProgress(i, i2, i3, i4);
    }

    private void MediaSendStateNotifierPlugin_MediaSendStateNotifierEventStartJNI(int i, int i2, int i3, int i4) {
        MediaSendStateNotifierPlugin_MediaSendStateNotifierEventStart(i, i2, i3, i4);
    }

    /* renamed from: MediaSendStateNotifierPlugin_MediaSendStateNotifierEventSuccessJNI */
    private void m173x413e4af0(int i, int i2, int i3, int i4) {
        MediaSendStateNotifierPlugin_MediaSendStateNotifierEventSuccess(i, i2, i3, i4);
    }

    public abstract void MediaSendStateNotifierPlugin_MediaSendStateNotifierEventFailure(int i, int i2, int i3, int i4);

    public abstract void MediaSendStateNotifierPlugin_MediaSendStateNotifierEventProgress(int i, int i2, int i3, int i4);

    public abstract void MediaSendStateNotifierPlugin_MediaSendStateNotifierEventStart(int i, int i2, int i3, int i4);

    public abstract void MediaSendStateNotifierPlugin_MediaSendStateNotifierEventSuccess(int i, int i2, int i3, int i4);
}
