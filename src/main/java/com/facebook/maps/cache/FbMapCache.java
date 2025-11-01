package com.facebook.maps.cache;

import com.facebook.jni.HybridData;
import com.facebook.stash.core.FileStash;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C19p;
import p000X.C20050pB;
import p000X.C209719yS;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2OY;
import p000X.C45O;
import p000X.C50722Lj;

/* loaded from: classes5.dex */
public final class FbMapCache {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(FbMapCache.class, "stashFactory", "getStashFactory()Lcom/facebook/stash/di/FBStashFactory;"), new C072509z(FbMapCache.class, "fbUserSessionManager", "getFbUserSessionManager()Lcom/facebook/auth/usersession/manager/FbUserSessionManager;")};
    public static final C209719yS Companion = new C209719yS();
    public final C273418w fbUserSessionManager$delegate;
    public final HybridData mHybridData;
    public final FileStash sharedStash;
    public final C273418w stashFactory$delegate;
    public final FileStash userStash;

    static {
        C20050pB.loadLibrary("fbmapscache");
    }

    public FbMapCache() {
        C273418w c273418wA00 = C273518x.A00(67578);
        this.stashFactory$delegate = c273418wA00;
        this.fbUserSessionManager$delegate = C273518x.A00(66011);
        C2OY c2oyA00 = C45O.A00((C45O) C273418w.A0D(c273418wA00), C45O.A04(null, 1363739027), 1363739027);
        this.sharedStash = c2oyA00;
        FileStash fileStashA09 = ((C50722Lj) C273418w.A0D(this.stashFactory$delegate)).A09(((C19p) C273418w.A0D(this.fbUserSessionManager$delegate)).A02(), 568363655);
        this.userStash = fileStashA09;
        this.mHybridData = initHybrid(c2oyA00, fileStashA09);
    }

    public static final native HybridData initHybrid(FileStash fileStash, FileStash fileStash2);
}
