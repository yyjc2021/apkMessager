package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes10.dex */
public enum Pip implements AnonymousClass088 {
    FEED("feed"),
    NOTES("notes"),
    /* JADX INFO: Fake field, exist only in values array */
    PROFILE("profile"),
    REELS("reels"),
    STORIES("stories"),
    UNKNOWN(XplatRemoteAsset.UNKNOWN);

    public final String mValue;

    Pip(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
