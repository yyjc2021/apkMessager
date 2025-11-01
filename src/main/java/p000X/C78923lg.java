package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel;
import com.facebook.messaging.tray.model.metadata.unreadreels.TrayListItemUnreadReelsMetadata;
import com.facebook.messaging.tray.plugins.loader.unreadreels.TrayUnreadReelsLoaderImpl;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.3lg */
/* loaded from: classes3.dex */
public final class C78923lg {
    public final /* synthetic */ C35881gm A00;
    public final /* synthetic */ TrayUnreadReelsLoaderImpl A01;

    public C78923lg(C35881gm c35881gm, TrayUnreadReelsLoaderImpl trayUnreadReelsLoaderImpl) {
        this.A01 = trayUnreadReelsLoaderImpl;
        this.A00 = c35881gm;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(UnreadReelsViewerModel unreadReelsViewerModel) {
        boolean z;
        TrayUnreadReelsLoaderImpl trayUnreadReelsLoaderImpl = this.A01;
        if (!trayUnreadReelsLoaderImpl.A00) {
            z = unreadReelsViewerModel.A00.isEmpty() ? false : true;
        }
        trayUnreadReelsLoaderImpl.A00 = z;
        if (z) {
            C35881gm c35881gm = this.A00;
            C1CP c1cp = new C1CP();
            c1cp.A04(((FbUserSessionImpl) trayUnreadReelsLoaderImpl.A01).A02);
            User user = new User(c1cp);
            C56452fc c56452fc = new C56452fc();
            c56452fc.A00 = user;
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            C35821gg c35821ggA00 = C35811gf.A00();
            AnonymousClass289 anonymousClass289 = TrayListItemUnreadReelsMetadata.A01;
            TrayListItemUnreadReelsMetadata trayListItemUnreadReelsMetadata = new TrayListItemUnreadReelsMetadata();
            trayListItemUnreadReelsMetadata.A00 = unreadReelsViewerModel;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35821ggA00.A01(anonymousClass289, trayListItemUnreadReelsMetadata);
            c56452fc.A01(c35821ggA00.A00());
            c35881gm.A00(C24750yX.A07(new C56462fd(c56452fc)), "UNREADREELS");
        }
    }
}
