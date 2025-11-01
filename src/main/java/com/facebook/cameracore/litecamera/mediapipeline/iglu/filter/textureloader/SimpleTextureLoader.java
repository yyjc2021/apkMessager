package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.textureloader;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.IgluConfigHolder;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.TextureLoaderWeakPtr;
import com.facebook.jni.HybridData;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C52940Pw2;
import p000X.C55321RfK;

/* loaded from: classes10.dex */
public final class SimpleTextureLoader {
    public static final C52940Pw2 Companion = new C52940Pw2();
    public final C0K4 _textureLoaderWeakPtr$delegate = AnonymousClass016.A00(C0RG.A0C, new C55321RfK(this, 16));
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("mediapipeline-iglufilter-textureloader");
    }

    private final native void attachNative(IgluConfigHolder igluConfigHolder);

    public final native TextureLoaderWeakPtr createTextureLoaderNative();

    private final native void detachNative();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final TextureLoaderWeakPtr get_textureLoaderWeakPtr() {
        return (TextureLoaderWeakPtr) this._textureLoaderWeakPtr$delegate.getValue();
    }

    public static final native HybridData initHybrid();

    public void attach(IgluConfigHolder igluConfigHolder) {
        C24750yX.A0G(igluConfigHolder, 0);
        attachNative(igluConfigHolder);
    }

    public void detach() {
        detachNative();
    }

    public TextureLoaderWeakPtr getTextureLoaderWeakPtr() {
        return get_textureLoaderWeakPtr();
    }
}
