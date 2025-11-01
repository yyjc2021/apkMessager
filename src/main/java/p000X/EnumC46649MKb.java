package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.MKb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46649MKb implements AnonymousClass088 {
    EVENT("event"),
    GROUP("group"),
    PAGE("page"),
    /* JADX INFO: Fake field, exist only in values array */
    NEIGHBORHOOD("neighborhood"),
    UNDIRECTED("undirected"),
    UNKNOWN(XplatRemoteAsset.UNKNOWN),
    USER("user");

    public final String mValue;

    EnumC46649MKb(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
