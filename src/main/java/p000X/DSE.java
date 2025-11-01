package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DSE implements S2B {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C27280Crt A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ MigColorScheme A04;
    public final /* synthetic */ C1CQ A05;
    public final /* synthetic */ EA0 A06;
    public final /* synthetic */ String A07;

    public DSE(Context context, FbUserSession fbUserSession, C27280Crt c27280Crt, ThreadKey threadKey, MigColorScheme migColorScheme, C1CQ c1cq, EA0 ea0, String str) {
        this.A05 = c1cq;
        this.A02 = c27280Crt;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = migColorScheme;
        this.A07 = str;
        this.A06 = ea0;
        this.A03 = threadKey;
    }

    @Override // p000X.S2B
    public final void onClick(View view) throws Resources.NotFoundException {
        C24750yX.A0G(view, 0);
        if (this.A05 == C1CQ.CAN_REQUEST) {
            C27280Crt c27280Crt = this.A02;
            if (C18N.A1X(AbstractC165617oR.A0Q(c27280Crt.A03), 72341706124762632L)) {
                Context context = this.A00;
                MigColorScheme migColorScheme = this.A04;
                String str = this.A07;
                if (str == null) {
                    str = "";
                }
                DBX dbx = new DBX(4, this.A06, this.A03, view);
                AbstractC272018e.A05(68401);
                C24750yX.A0I(context, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
                Context context2 = c27280Crt.A00;
                c23061AwO.A0P(AbstractC93744aC.A0l(context2.getResources(), str, 2132030383));
                c23061AwO.A0J(AbstractC93744aC.A0l(context2.getResources(), str, 2132030380));
                c23061AwO.A0G(dbx, context2.getResources().getString(2132030382));
                c23061AwO.A0E(DialogInterfaceOnClickListenerC27906DCu.A00, context2.getResources().getString(2132030381));
                c23061AwO.A03();
                return;
            }
        }
        this.A06.BsJ(view, AbstractC93744aC.A0n(this.A03), 40);
    }
}
