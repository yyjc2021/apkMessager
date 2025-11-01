package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.user.model.User;
import com.facebook.user.tiles.UserTileView;

/* renamed from: X.JlO */
/* loaded from: classes8.dex */
public final class C41665JlO {
    public final C0M4 A00 = AbstractC36436HSr.A0c();
    public final Context A01 = FbInjector.A00();

    public static final C41665JlO A00() {
        return new C41665JlO();
    }

    public UserTileView A01(Context context, User user, int i) {
        UserTileView userTileView = new UserTileView(context, true, C53612aB.A0C, C53472Zx.A0U, AbstractC22358AkJ.A0F(context.getDrawable(C01903.msgr_group_create_tile_foreground), ((C45801zo) this.A00.get()).A01(C01903.msgr_group_create_tile_check, -1)), false, 0.0f, 0, null);
        userTileView.A03(C53512a1.A01(user, null));
        AbstractC22356AkH.A15(userTileView, AbstractC36437HSs.A09(this.A01, i));
        return userTileView;
    }
}
