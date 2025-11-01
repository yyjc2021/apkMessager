package com.facebook.animated.webp;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import p000X.AnonymousClass001;
import p000X.C0PS;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2C8;
import p000X.C2CF;
import p000X.C2D2;
import p000X.C4AY;
import p000X.C4FN;
import p000X.C4KU;
import p000X.C4LQ;
import p000X.InterfaceC75343ct;
import p000X.InterfaceC75693dT;
import p000X.InterfaceC76753fy;

/* loaded from: classes2.dex */
public final class WebPImageDecoder extends C4AY implements InterfaceC75693dT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebPImageDecoder(C4KU c4ku, boolean z, boolean z2, boolean z3) {
        super(c4ku, z2, z, z3);
        C24750yX.A0G(c4ku, 1);
    }

    @Override // p000X.InterfaceC75693dT
    public C4LQ AMc(C2C8 c2c8, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i) {
        WebPImage webPImageNativeCreateFromNativeMemory;
        C18O.A1L(c2cf, 0, c2c8);
        C2D2 c2d2A02 = C2D2.A02(c2cf.A0C);
        C24750yX.A0C(c2d2A02);
        try {
            InterfaceC76753fy interfaceC76753fy = (InterfaceC76753fy) c2d2A02.A09();
            ByteBuffer byteBuffer = interfaceC76753fy.getByteBuffer();
            if (byteBuffer != null) {
                webPImageNativeCreateFromNativeMemory = WebPImage.createFromByteBuffer(byteBuffer, c2c8);
            } else {
                long nativePtr = interfaceC76753fy.getNativePtr();
                int size = interfaceC76753fy.size();
                C0PS.A00();
                C18N.A1T(AnonymousClass001.A1N((nativePtr > 0L ? 1 : (nativePtr == 0L ? 0 : -1))));
                webPImageNativeCreateFromNativeMemory = WebPImage.nativeCreateFromNativeMemory(nativePtr, size);
                webPImageNativeCreateFromNativeMemory.mDecodeBitmapConfig = c2c8.A02;
            }
            String str = c2cf.A09;
            Bitmap.Config config = c2c8.A02;
            C24750yX.A0B(config);
            C4FN c4fnA02 = A02(config, webPImageNativeCreateFromNativeMemory, c2c8, str);
            c2d2A02.close();
            return c4fnA02;
        } finally {
        }
    }
}
