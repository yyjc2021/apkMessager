package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.activity.ReachabilitySettingsActivity;

/* renamed from: X.3N9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3N9 implements View.OnClickListener {

    /* renamed from: $t */
    public final int f301$t;
    public final Object A00;
    public final Object A01;

    public C3N9(Object obj, Object obj2, int i) {
        this.f301$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f301$t) {
            case 0:
                iA05 = C0DX.A05(2108517238);
                Context context = (Context) this.A00;
                Intent intentA0E = C18N.A0E(context, ReachabilitySettingsActivity.class);
                intentA0E.putExtra("entry_point", C9ZN.INBOX_NULL_STATE_UPSELL);
                AbstractC10200Or.A09(context, intentA0E);
                AbstractC272018e.A05(82825);
                C34433GRo.A00(4);
                i = 591974452;
                break;
            case 1:
                iA05 = C0DX.A05(-146948587);
                C40281pO c40281pO = (C40281pO) this.A01;
                AbstractC30199ECs abstractC30199ECs = (AbstractC30199ECs) C273418w.A0D(c40281pO.A07);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                abstractC30199ECs.A06(fbUserSession);
                ((C40331pT) C273418w.A0D(c40281pO.A0C)).A01();
                C273418w.A0G(c40281pO.A09);
                ((C4HN) C273418w.A0D(c40281pO.A08)).DGh();
                C40281pO.A00(fbUserSession, c40281pO);
                i = -1936990201;
                break;
            default:
                iA05 = C0DX.A05(-154498821);
                C40281pO c40281pO2 = (C40281pO) this.A01;
                AbstractC30199ECs abstractC30199ECs2 = (AbstractC30199ECs) C273418w.A0D(c40281pO2.A07);
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                abstractC30199ECs2.A06(fbUserSession2);
                ((C40331pT) C273418w.A0D(c40281pO2.A0C)).A01();
                C273418w.A0G(c40281pO2.A09);
                ((C4HN) C273418w.A0D(c40281pO2.A08)).DGh();
                C40281pO.A00(fbUserSession2, c40281pO2);
                i = 828083314;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
