package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;

/* renamed from: X.A8x */
/* loaded from: classes5.dex */
public abstract class AbstractC21115A8x implements InterfaceC36417HRx {
    public void A00(final Object obj) {
        if (!(this instanceof C1737689l)) {
            if (this instanceof C8A0) {
                final C8A0 c8a0 = (C8A0) this;
                c8a0.A01.execute(new Runnable() { // from class: X.8A3
                    public static final String __redex_internal_original_name = "PostNullableTransactionListener$1";

                    @Override // java.lang.Runnable
                    public void run() {
                        c8a0.A00.A00(obj);
                    }
                });
                return;
            } else {
                C5OE c5oe = ((C1737489j) this).A00;
                c5oe.A01 = (LiveLocationSession) obj;
                C5OE.A00(c5oe);
                return;
            }
        }
        C1737689l c1737689l = (C1737689l) this;
        LiveLocationSession liveLocationSession = (LiveLocationSession) obj;
        c1737689l.A00.A00(liveLocationSession);
        if (liveLocationSession != null) {
            C89X c89x = c1737689l.A01;
            C142996mO c142996mO = c89x.A00;
            String str = ((EUE) c89x).A00;
            C24750yX.A0C(str);
            c142996mO.A01(str, c89x.A01, liveLocationSession.A01);
        }
    }

    @Override // p000X.InterfaceC36417HRx
    public final void onSuccess(Object obj) {
        A00(obj);
    }
}
