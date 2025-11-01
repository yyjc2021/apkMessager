package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplatcache.ARDFileCache;
import com.facebook.cameracore.ardelivery.xplatcache.stash.StashARDFileCache;
import com.facebook.stash.core.FileStash;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N2M {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public ARDFileCache A03;
    public ARDFileCache A04;

    private StashARDFileCache A00(int i, long j) {
        C50722Lj c50722Lj = (C50722Lj) this.A02.get();
        FbUserSession fbUserSession = this.A00;
        C50682Lf c50682LfA00 = AbstractC50672Le.A00();
        c50682LfA00.A09 = false;
        c50682LfA00.A01 = new C1S6(j, j, j, false, false);
        FileStash fileStashA0B = c50722Lj.A0B(fbUserSession, new C50712Li(c50682LfA00), i);
        StashARDFileCache stashARDFileCache = new StashARDFileCache();
        stashARDFileCache.stash = fileStashA0B;
        stashARDFileCache.mHybridData = StashARDFileCache.initHybrid(j, fileStashA0B);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return stashARDFileCache;
    }

    public ARDFileCache A01() {
        ARDFileCache aRDFileCache = this.A03;
        if (aRDFileCache != null) {
            return aRDFileCache;
        }
        this.A01.get();
        StashARDFileCache stashARDFileCacheA00 = A00(584232554, 50 << 20);
        this.A03 = stashARDFileCacheA00;
        return stashARDFileCacheA00;
    }

    public ARDFileCache A02() {
        ARDFileCache aRDFileCache = this.A04;
        if (aRDFileCache != null) {
            return aRDFileCache;
        }
        this.A01.get();
        StashARDFileCache stashARDFileCacheA00 = A00(206282182, 50 << 20);
        this.A04 = stashARDFileCacheA00;
        return stashARDFileCacheA00;
    }
}
