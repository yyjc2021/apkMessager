package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DRw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28250DRw implements E8O {
    public final FbUserSession A00;
    public final /* synthetic */ SharedAlbumNuxFragment A01;

    public C28250DRw(FbUserSession fbUserSession, SharedAlbumNuxFragment sharedAlbumNuxFragment) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = sharedAlbumNuxFragment;
        this.A00 = fbUserSession;
    }

    @Override // p000X.E8O
    public C1GB AJi(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, migColorScheme);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0H();
        anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
        SharedAlbumNuxFragment sharedAlbumNuxFragment = this.A01;
        AbstractC22355AkG.A1H(anonymousClass273A01, new C22538AnI(38, sharedAlbumNuxFragment, this));
        C9YR c9yr = C9YR.A03;
        C49332Fj c49332FjA00 = C22540AnK.A00(sharedAlbumNuxFragment, 35);
        C29Y c29y = C29X.A02;
        return AbstractC22352AkD.A0S(new C9NO(c49332FjA00, AbstractC22362AkN.A0O(null, AbstractC22354AkF.A00(), 0), c9yr, migColorScheme, "", zA0Q), anonymousClass273A01);
    }
}
