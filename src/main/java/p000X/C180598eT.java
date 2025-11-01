package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8eT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C180598eT implements InterfaceC22169Agx {
    public C60P A00;
    public boolean A01;
    public C1E4 A02;
    public final FbUserSession A03;
    public final C273418w A04 = C273518x.A00(147528);
    public final InterfaceC22169Agx A05;
    public final Runnable A06;

    public C180598eT(Context context, InterfaceC22169Agx interfaceC22169Agx) {
        this.A05 = interfaceC22169Agx;
        C273418w c273418wA01 = C273318u.A01(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A03 = C1BN.A06((InterfaceC90234Iy) c273418wA01.A00.get());
        this.A06 = new Runnable() { // from class: X.8eU
            public static final String __redex_internal_original_name = "DelayedSubscribingSecondaryDataLoader$subscribeRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C180598eT c180598eT = this.A00;
                if (c180598eT.A01) {
                    throw AbstractC93744aC.A0V();
                }
                InterfaceC22169Agx interfaceC22169Agx2 = c180598eT.A05;
                interfaceC22169Agx2.DDz();
                C60P c60p = c180598eT.A00;
                if (c60p != null) {
                    interfaceC22169Agx2.CMQ(c60p);
                }
                c180598eT.A01 = true;
            }
        };
    }

    @Override // p000X.InterfaceC22169Agx
    public void CMQ(C60P c60p) {
        this.A00 = c60p;
        if (this.A01) {
            this.A05.CMQ(c60p);
        }
    }

    @Override // p000X.InterfaceC22169Agx
    public void DDz() {
        this.A02 = ((InterfaceC88614Az) this.A04.A00.get()).DDo(C0RG.A01, C0RG.A00, this.A06, "delay_threadview_secondary_data");
    }

    @Override // p000X.InterfaceC22169Agx
    public void DHE() {
        C1E4 c1e4 = this.A02;
        if (c1e4 != null) {
            c1e4.cancel(false);
        }
        if (this.A01) {
            this.A05.DHE();
            this.A01 = false;
        }
        this.A00 = null;
    }
}
