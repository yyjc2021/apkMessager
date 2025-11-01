package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.6bN */
/* loaded from: classes4.dex */
public final class C136956bN {
    public static final IntentFilter A05 = new IntentFilter("com.facebook.orca.ACTION_PREPEND_AI_SUMMONING_COMMAND");
    public C136776b5 A00;
    public boolean A01;
    public final C273418w A02;
    public final Context A03;
    public final C136966bO A04;

    public C136956bN(Context context) {
        C24750yX.A0G(context, 1);
        this.A03 = context;
        this.A04 = new C0OQ() { // from class: X.6bO
            public C136966bO() {
                super(new InterfaceC09600Lq() { // from class: X.6bP
                    public C136976bP() {
                    }

                    @Override // p000X.InterfaceC09600Lq
                    public ArrayList Aty() {
                        return AbstractC16250gj.A1D(C136956bN.A05);
                    }

                    @Override // p000X.InterfaceC09600Lq
                    public void CO9(Context context2, Intent intent, C0NL c0nl) {
                        C136956bN c136956bN = c136956bN;
                        IntentFilter intentFilter = C136956bN.A05;
                        C136776b5 c136776b5 = c136956bN.A00;
                        if (c136776b5 != null) {
                            C136646ar c136646ar = c136776b5.A00;
                            String strA01 = AbstractC182408iA.A01(c136646ar.getContext());
                            if (strA01 != null) {
                                c136646ar.A1m(C2ON.A0n, Collections.singletonList(new BTO(C0RG.A0j, strA01)));
                            }
                        }
                    }
                });
            }
        };
        this.A02 = C273518x.A00(67762);
    }

    public final void A00() {
        if (((C34781ei) this.A02.A00.get()).A0w() && this.A01) {
            this.A01 = false;
            try {
                this.A03.unregisterReceiver(this.A04);
            } catch (IllegalArgumentException e) {
                C18960nH.A0R("AiBotThreadViewQPIntentHandler", e, "Failed to unregister receiver, likely already unregistered");
            }
        }
    }

    public final void A01() {
        if (!((C34781ei) this.A02.A00.get()).A0w() || this.A01) {
            return;
        }
        C09a.A00();
        C23940wd.A04(this.A03, this.A04);
        this.A01 = true;
    }
}
