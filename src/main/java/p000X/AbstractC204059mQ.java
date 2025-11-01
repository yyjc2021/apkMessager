package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204059mQ {
    @NeverInline
    public static final String A00(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        return interfaceC164647mX instanceof C5W2 ? "text" : interfaceC164647mX instanceof C5WZ ? "image" : interfaceC164647mX instanceof C113945We ? "video" : interfaceC164647mX instanceof C113955Wf ? "xma" : XplatRemoteAsset.UNKNOWN;
    }
}
