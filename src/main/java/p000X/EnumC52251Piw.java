package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.Piw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52251Piw implements AnonymousClass088 {
    BIIM("biim"),
    FACEBOOK("facebook"),
    MESSENGER("messenger"),
    INSTAGRAM("instagram"),
    INSTAGRAM_DIRECT("instagram_direct"),
    /* JADX INFO: Fake field, exist only in values array */
    INSTAGRAM_DIRECT_PRO("instagram_direct_pro"),
    /* JADX INFO: Fake field, exist only in values array */
    OFFSITE_EMAIL("offsite_email"),
    UNIFIED_THREADS("unified_threads"),
    UNIFIED_COMMENTS("unified_comments"),
    /* JADX INFO: Fake field, exist only in values array */
    WEC_MESSAGE("wec_message"),
    /* JADX INFO: Fake field, exist only in values array */
    WHATSAPP("whatsapp"),
    UNKNOWN(XplatRemoteAsset.UNKNOWN),
    /* JADX INFO: Fake field, exist only in values array */
    FIRST_PARTY_DATA("first_party_data");

    public final String mValue;

    EnumC52251Piw(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
