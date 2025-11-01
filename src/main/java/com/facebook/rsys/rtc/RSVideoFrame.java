package com.facebook.rsys.rtc;

import com.facebook.simplejni.NativeHolder;
import java.util.concurrent.atomic.AtomicInteger;
import org.webrtc.RefCounted;
import org.webrtc.VideoFrame;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public class RSVideoFrame implements RefCounted {
    public NativeHolder mNativeHolder;
    public AtomicInteger refCount = new AtomicInteger(1);

    public RSVideoFrame(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static native NativeHolder initNativeHolder(VideoFrame videoFrame, boolean z, int i, int i2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof RSVideoFrame)) {
            return false;
        }
        return getVideoFrame().buffer.equals(((RSVideoFrame) obj).getVideoFrame().buffer);
    }

    public native VideoFrame getVideoFrame();

    public native void onFrameReadyToRender();

    public native void onFrameRendered();

    public native void registerFrameRenderedCallback();

    @Override // org.webrtc.RefCounted
    public void release() {
        if (this.refCount.decrementAndGet() == 0) {
            NativeHolder nativeHolder = this.mNativeHolder;
            synchronized (nativeHolder) {
                nativeHolder.mDestructor.destruct();
            }
        }
    }

    @Override // org.webrtc.RefCounted
    public void retain() {
        this.refCount.incrementAndGet();
    }

    public RSVideoFrame(VideoFrame videoFrame, boolean z, int i) {
        this.mNativeHolder = initNativeHolder(videoFrame, z, i, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
