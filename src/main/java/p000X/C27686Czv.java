package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.Czv */
/* loaded from: classes6.dex */
public final class C27686Czv {
    public static final String A00(CL5 cl5) {
        int iOrdinal = cl5.ordinal();
        if (iOrdinal == 0) {
            return "everyone";
        }
        if (iOrdinal == 2) {
            return "only_me";
        }
        if (iOrdinal == 1) {
            return "friends";
        }
        if (iOrdinal == 3) {
            return XplatRemoteAsset.UNKNOWN;
        }
        throw C18N.A16();
    }
}
