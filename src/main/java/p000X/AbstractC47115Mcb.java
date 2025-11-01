package p000X;

import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;

/* renamed from: X.Mcb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47115Mcb {
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0005, code lost:
    
        if (r3 == com.facebook.cameracore.ardelivery.model.ARAssetType.EFFECT) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ARRequestAsset.CompressionMethod A00(MIJ mij, ARAssetType aRAssetType) {
        if (mij != null) {
            int iOrdinal = mij.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal != 0 && iOrdinal != 4) {
                    if (iOrdinal == 2) {
                        return ARRequestAsset.CompressionMethod.TAR_BROTLI;
                    }
                    throw AnonymousClass002.A05(mij, "Got unsupported response: ", AnonymousClass001.A0k());
                }
                return ARRequestAsset.CompressionMethod.ZIP;
            }
            return ARRequestAsset.CompressionMethod.NONE;
        }
    }
}
