package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.3EG, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3EG {
    public static final String A00(EnumC28011By enumC28011By) {
        if (enumC28011By == null) {
            return XplatRemoteAsset.UNKNOWN;
        }
        C3EF c3ef = C3EF.$redex_init_class;
        int iOrdinal = enumC28011By.ordinal();
        return iOrdinal != 2 ? iOrdinal == 3 ? "other" : XplatRemoteAsset.UNKNOWN : "pending";
    }
}
