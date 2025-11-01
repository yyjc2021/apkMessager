package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes9.dex */
public enum MKS implements AnonymousClass088 {
    FACEBOOK("facebook"),
    INSTAGRAM("instagram"),
    /* JADX INFO: Fake field, exist only in values array */
    WHATSAPP("whatsapp"),
    /* JADX INFO: Fake field, exist only in values array */
    OCULUS("oculus"),
    /* JADX INFO: Fake field, exist only in values array */
    MESSENGER("messenger"),
    MANAGED_META_ACCOUNT("mma"),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(XplatRemoteAsset.UNKNOWN),
    /* JADX INFO: Fake field, exist only in values array */
    ANONYMOUS("anonymous");

    public final String mValue;

    MKS(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
