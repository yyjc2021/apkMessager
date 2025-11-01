package com.facebook.msys.mcp.loadgeneratorplugin;

/* loaded from: classes10.dex */
public abstract class Sessionless {
    /* renamed from: LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomDocumentPathCreateJNI */
    private String m298x7cd8c0b4(String str, int i) {
        return mo297x83348531(str, i);
    }

    /* renamed from: LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomGifPathCreateJNI */
    private String m299x47ab4675(int i, int i2) {
        return LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomGifPathCreate(i, i2);
    }

    /* renamed from: LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomImagePathCreateJNI */
    private String m300x539930fe(int i, int i2) {
        return LoadGeneratorPluginSessionless.generateRandomImage(i, i2);
    }

    /* renamed from: LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomVideoPathCreateJNI */
    private String m301xd002d9de(int i, int i2, int i3) {
        return LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomVideoPathCreate(i, i2, i3);
    }

    /* renamed from: LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomDocumentPathCreate */
    public abstract String mo297x83348531(String str, int i);

    public abstract String LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomGifPathCreate(int i, int i2);

    public abstract String LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomImagePathCreate(int i, int i2);

    public abstract String LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomVideoPathCreate(int i, int i2, int i3);
}
