package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.impl.messenger;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.SingleFilterFactory;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C52938Pw0;
import p000X.InterfaceC55630Rls;

/* loaded from: classes10.dex */
public final class MessengerFilterFactoryProvider implements InterfaceC55630Rls {
    public static final C52938Pw0 Companion = new C52938Pw0();
    public boolean isLibraryLoaded;

    public static final native SingleFilterFactory createFilterFactoryNative(String str);

    @Override // p000X.InterfaceC55630Rls
    public SingleFilterFactory createFilterFactory(String str) {
        C24750yX.A0G(str, 0);
        if (!this.isLibraryLoaded) {
            C20050pB.loadLibrary("mediapipeline-iglufilter-messenger");
            this.isLibraryLoaded = true;
        }
        return createFilterFactoryNative(str);
    }
}
