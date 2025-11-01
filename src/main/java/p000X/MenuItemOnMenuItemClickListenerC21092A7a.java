package p000X;

import android.content.Context;
import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.A7a, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class MenuItemOnMenuItemClickListenerC21092A7a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: $t */
    public final int f720$t;
    public final Object A00;

    public MenuItemOnMenuItemClickListenerC21092A7a(C208139uO c208139uO, int i) {
        this.f720$t = i;
        this.A00 = c208139uO;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int i = this.f720$t;
        C208139uO c208139uO = (C208139uO) this.A00;
        switch (i) {
            case 0:
                C6U6 c6u6 = c208139uO.A07;
                C6U6.A00(c208139uO.A01, c208139uO.A02, c208139uO.A04, c208139uO.A05, c208139uO.A06, c6u6, c208139uO.A00, c208139uO.A08);
                break;
            case 1:
                ((C181048fV) C273418w.A0D(c208139uO.A07.A0H)).A03(c208139uO.A02, c208139uO.A04, c208139uO.A05, c208139uO.A00, false);
                break;
            default:
                C6U6 c6u62 = c208139uO.A07;
                Context context = c208139uO.A01;
                Message message = c208139uO.A04;
                long j = c208139uO.A00;
                C0X0 c0x0 = c208139uO.A02;
                ThreadSummary threadSummary = c208139uO.A05;
                boolean z = c208139uO.A08;
                C181048fV c181048fV = (C181048fV) C273418w.A0D(c6u62.A0H);
                FbUserSession fbUserSession = c6u62.A02;
                c181048fV.A02 = c0x0;
                c181048fV.A04 = threadSummary;
                c181048fV.A01 = j;
                C181048fV.A01(c181048fV).A00 = threadSummary;
                C1925596a c1925596aA01 = C181048fV.A01(c181048fV);
                C273418w.A0G(c1925596aA01.A01);
                ThreadSummary threadSummary2 = c1925596aA01.A00;
                c181048fV.A00 = C143016mQ.A00(fbUserSession, threadSummary2 != null ? threadSummary2.A0i : null) ? 2132025756 : 2132025973;
                C181048fV.A01(c181048fV);
                C181068fX c181068fX = c181048fV.A0E;
                C24750yX.A0G(c181068fX, 3);
                c181068fX.A00.A02(context, fbUserSession, message, z, false);
                break;
        }
        return true;
    }
}
