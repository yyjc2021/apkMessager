package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import java.util.Iterator;

/* renamed from: X.OAb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50037OAb implements Runnable {
    public static final String __redex_internal_original_name = "MoreInfoStore$MoreInfoCallbackHandler$onCallComplete$2";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ N14 A01;

    public RunnableC50037OAb(Bundle bundle, N14 n14) {
        this.A01 = n14;
        this.A00 = bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Resources.NotFoundException {
        N14 n14 = this.A01;
        Iterator itA0z = C18N.A0z(n14.A08);
        while (itA0z.hasNext()) {
            C47664MmA c47664MmA = (C47664MmA) C18N.A0o(itA0z);
            Bundle bundle = this.A00;
            C49086NgH c49086NgH = c47664MmA.A00;
            c49086NgH.A00 = bundle;
            c49086NgH.A04.Bex(MJR.A1d, C0RG.A0C);
            C45156LTw c45156LTw = c49086NgH.A05;
            if (c45156LTw != null) {
                Bundle bundle2 = c49086NgH.A00;
                NOT not = c49086NgH.A03;
                N14 n142 = c49086NgH.A07;
                if (n142.A00()) {
                    boolean z = n142.A0A ? false : true;
                    Bundle bundle3 = c49086NgH.A01;
                    c45156LTw.A02 = bundle2;
                    c45156LTw.A03 = bundle3;
                    c45156LTw.A04 = not;
                    c45156LTw.A0B = z;
                    C45156LTw.A05(c45156LTw);
                }
            }
            boolean zA00 = n14.A00();
            Iterator itA0z2 = C18N.A0z(c49086NgH.A09);
            while (itA0z2.hasNext()) {
                ((OTC) C18N.A0o(itA0z2)).D1U(zA00);
            }
        }
    }
}
