package p000X;

import android.content.Context;
import com.facebook.messaging.friending.plugins.jewel.actionhandler.FriendRequestJewelActionHandler;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;

/* renamed from: X.Cws */
/* loaded from: classes6.dex */
public final class C27536Cws {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FriendRequestJewelActionHandler A01;
    public final /* synthetic */ C5qI A02;
    public final /* synthetic */ C27620Cyl A03;

    public C27536Cws(Context context, FriendRequestJewelActionHandler friendRequestJewelActionHandler, C5qI c5qI, C27620Cyl c27620Cyl) {
        this.A00 = context;
        this.A03 = c27620Cyl;
        this.A02 = c5qI;
        this.A01 = friendRequestJewelActionHandler;
    }

    public void A00(Integer num) {
        String string;
        int i;
        C24750yX.A0G(num, 0);
        int iIntValue = num.intValue();
        Context context = this.A00;
        String strA0v = AbstractC22353AkE.A0v(context, iIntValue != 0 ? 2132022903 : 2132022895);
        C27620Cyl c27620Cyl = this.A03;
        c27620Cyl.A01(strA0v);
        String str = this.A02.A0A;
        if (iIntValue != 0) {
            string = context.getString(2132022903);
            i = 352;
        } else {
            string = context.getString(2132022895);
            i = 351;
        }
        String strA00 = AbstractC93724aA.A00(i);
        C24750yX.A0C(string);
        C55323RfW c55323RfW = new C55323RfW(strA00, string, 0);
        C24750yX.A0G(str, 0);
        JewelDataProvider jewelDataProvider = c27620Cyl.A00.A01;
        if (jewelDataProvider == null) {
            C24750yX.A0O("jewelDataProvider");
            throw C0RU.createAndThrow();
        }
        jewelDataProvider.A0A(str, c55323RfW);
    }
}
