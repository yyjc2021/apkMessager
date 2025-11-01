package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.extensions.ExtensionNotificationView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.User;
import com.facebook.user.tiles.UserTileView;

/* loaded from: classes7.dex */
public final class HEX implements Runnable {
    public static final String __redex_internal_original_name = "ExtensionNotificationController$maybeShowNotificationWithNewMessage$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ G50 A01;
    public final /* synthetic */ Message A02;
    public final /* synthetic */ User A03;

    public HEX(FbUserSession fbUserSession, G50 g50, Message message, User user) {
        this.A01 = g50;
        this.A00 = fbUserSession;
        this.A03 = user;
        this.A02 = message;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        C113475Ty c113475Ty;
        G50 g50 = this.A01;
        User user = this.A03;
        Message message = this.A02;
        C43961wV c43961wV = g50.A04;
        View viewA01 = c43961wV.A01();
        Runnable runnable = g50.A05;
        viewA01.removeCallbacks(runnable);
        c43961wV.A01().postDelayed(runnable, 3000L);
        g50.A03 = message;
        C43961wV c43961wV2 = g50.A04;
        c43961wV2.A04();
        ExtensionNotificationView extensionNotificationView = (ExtensionNotificationView) c43961wV2.A01();
        String strA13 = AbstractC93734aB.A13(message);
        FbTextView fbTextView = extensionNotificationView.A01;
        if (fbTextView != null) {
            fbTextView.setText(strA13);
            str = "userTileView";
            String str2 = "userTextView";
            FbTextView fbTextView2 = extensionNotificationView.A02;
            if (user != null) {
                if (fbTextView2 != null) {
                    fbTextView2.setText(user.A0a.A02());
                    FbTextView fbTextView3 = extensionNotificationView.A02;
                    if (fbTextView3 != null) {
                        fbTextView3.setVisibility(0);
                        UserTileView userTileView = extensionNotificationView.A04;
                        if (userTileView != null) {
                            userTileView.A03(C53512a1.A01(user, null));
                            c113475Ty = ((ExtensionNotificationView) c43961wV2.A01()).A03;
                            if (c113475Ty == null) {
                                c113475Ty.A04();
                                c43961wV2.A01().setOnClickListener(g50.A00);
                                return;
                            }
                            str2 = "hideShowSpring";
                        }
                    }
                }
                C24750yX.A0O(str2);
            } else {
                if (fbTextView2 != null) {
                    fbTextView2.setText("");
                    FbTextView fbTextView4 = extensionNotificationView.A02;
                    if (fbTextView4 != null) {
                        fbTextView4.setVisibility(8);
                        UserTileView userTileView2 = extensionNotificationView.A04;
                        if (userTileView2 != null) {
                            userTileView2.A03(null);
                            c113475Ty = ((ExtensionNotificationView) c43961wV2.A01()).A03;
                            if (c113475Ty == null) {
                            }
                        }
                    }
                }
                C24750yX.A0O(str2);
            }
            throw C0RU.createAndThrow();
        }
        str = "messageView";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
