package p000X;

import android.content.Context;
import android.text.Html;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class Gw4 implements S2B {
    public final /* synthetic */ LobbyRootView A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public Gw4(LobbyRootView lobbyRootView, String str, String str2) {
        this.A00 = lobbyRootView;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        LobbyRootView lobbyRootView = this.A00;
        C32784Fbi c32784Fbi = (C32784Fbi) C273418w.A0D(lobbyRootView.A0M);
        Context context = lobbyRootView.A03;
        FbUserSession fbUserSession = lobbyRootView.A06;
        String str = this.A02;
        String str2 = this.A01;
        C18O.A1K(context, 0, fbUserSession);
        Context contextA00 = AnonymousClass039.A00(context, FragmentActivity.class);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C273418w.A0G(c32784Fbi.A05);
        AnonymousClass001.A1J(arrayListA0t, 0);
        InterfaceC76673fl interfaceC76673fl = c32784Fbi.A01.A00.A00;
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSession, 66479);
        if (arrayListA0t.isEmpty() || contextA00 == null || ((C40611px) c29931Lm.get()).A01 == null) {
            C78343kV.A03.A09("ReportRoomDialogHelper", "Failed to display Rooms lobby report menu", new Object[0]);
            return;
        }
        String[] strArr = new String[arrayListA0t.size()];
        int size = arrayListA0t.size();
        for (int i = 0; i < size; i++) {
            Number number = (Number) arrayListA0t.get(i);
            if (number == null || number.intValue() != 0) {
                throw AnonymousClass001.A0P("Option not found");
            }
            strArr[i] = AbstractC93744aC.A0k(AbstractC93744aC.A06(((FxT) C273418w.A0D(c32784Fbi.A05)).A00), 2132032267);
        }
        String str3 = str;
        CharSequence charSequenceFromHtml = str;
        if (((C40611px) c29931Lm.get()).A0G()) {
            if (str == null) {
                str3 = "";
            }
            charSequenceFromHtml = Html.fromHtml(str3);
        }
        CharSequence charSequenceA0b = charSequenceFromHtml;
        if (str2 != null) {
            StringBuilder sbA0n = AnonymousClass001.A0n(str2);
            sbA0n.append(' ');
            charSequenceA0b = AnonymousClass001.A0b(charSequenceA0b, sbA0n);
        }
        C273418w.A0G(c32784Fbi.A02);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context, c32784Fbi.A04);
        c23061AwOA0U.A0P(charSequenceA0b);
        c23061AwOA0U.A0N(new GTZ(7, context, c32784Fbi, arrayListA0t), strArr);
        c32784Fbi.A00 = c23061AwOA0U.A03();
    }
}
