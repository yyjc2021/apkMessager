package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.IzG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40040IzG implements AnonymousClass088 {
    UNKNOWN(XplatRemoteAsset.UNKNOWN),
    /* JADX INFO: Fake field, exist only in values array */
    M_THREAD("m_thread"),
    /* JADX INFO: Fake field, exist only in values array */
    M_ARMADILLO_THREAD("m_armadillo_thread"),
    /* JADX INFO: Fake field, exist only in values array */
    MARKETPLACE("marketplace"),
    /* JADX INFO: Fake field, exist only in values array */
    DATING("dating");

    public final String mValue;

    EnumC40040IzG(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
