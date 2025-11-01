package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.9uW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208199uW {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public Context A04;
    public C8I5 A05;
    public C9Y2 A06;
    public C9YA A07;
    public C273418w A08;
    public C273418w A09;
    public Long A0A;
    public String A0B;
    public boolean A0C;

    public static final void A00(FbUserSession fbUserSession, C208199uW c208199uW) {
        C40531pn c40531pn = (C40531pn) ((C49W) C1C7.A05(fbUserSession, 65713));
        if (c40531pn.A0N) {
            return;
        }
        C2R7 c2r7 = new C2R7("client_effect_query");
        c2r7.A0C("success", c208199uW.A0C ? 1 : 0);
        c2r7.A0A(c208199uW.A07, Property.SYMBOL_Z_ORDER_SOURCE);
        c2r7.A0A(c208199uW.A06, "product");
        c2r7.A0A(c208199uW.A05, AbstractC93724aA.A00(124));
        c2r7.A0D("latency", c208199uW.A02);
        c2r7.A0C("num_effects", c208199uW.A00);
        c2r7.A0E(AbstractC93724aA.A00(1129), c208199uW.A0B);
        c2r7.A0A(c208199uW.A0A, "time_since_graphql_query");
        String str = c40531pn.A0j;
        if (!C24750yX.areEqual(str, "")) {
            c2r7.A0E("rtc_call_id", str);
        }
        C35291fi c35291fi = (C35291fi) C273418w.A0D(c208199uW.A09);
        if (C9AZ.A00 == null) {
            synchronized (C9AZ.class) {
                if (C9AZ.A00 == null) {
                    C9AZ.A00 = new C9AZ(c35291fi);
                }
            }
        }
        C9AZ.A00.A03(c2r7);
        C2R7.A01(c2r7);
    }
}
