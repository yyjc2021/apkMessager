package p000X;

import com.facebook.attribution.AttributionStateSerializer;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.4yD */
/* loaded from: classes4.dex */
public final class C105834yD {
    public int A00;
    public final C0M4 A01 = C271818c.A00(99406);
    public final C0M4 A05 = C271818c.A00(65733);
    public final C0M4 A03 = AbstractC93744aC.A0H();
    public final C0M4 A04 = C271818c.A00(65570);
    public final C0M4 A06 = C271818c.A00(114698);
    public final C0M4 A02 = C271818c.A00(67654);

    public static void A00(C105834yD c105834yD, Exception exc, String str, int i) {
        if (A01(c105834yD, i)) {
            C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A03, AbstractC93754aD.A0K(), "ads_tracking_status");
            if (c62112rgA0K.isSampled()) {
                if (exc != null) {
                    str = AnonymousClass001.A0Z(exc, " ", AnonymousClass001.A0n(str));
                }
                c62112rgA0K.A69(TraceFieldType.ErrorCode, Integer.valueOf(i));
                c62112rgA0K.A7f("error", str);
                c62112rgA0K.Beo();
                AttributionStateSerializer attributionStateSerializer = (AttributionStateSerializer) c105834yD.A02.get();
                long jA0D = C18P.A0D(c105834yD.A03);
                C48c c48cA0V = C18P.A0V(attributionStateSerializer.A00);
                c48cA0V.CkB(AttributionStateSerializer.A00(AbstractC10760Rg.A0V("ErrorCode", i)), jA0D);
                c48cA0V.commit();
            }
        }
    }

    public static boolean A01(C105834yD c105834yD, int i) {
        long jAxM = C18N.A0Q(((AttributionStateSerializer) c105834yD.A02.get()).A00).AxM(AttributionStateSerializer.A00(AbstractC10760Rg.A0V("ErrorCode", i)), -1L);
        if (jAxM == -1 || Long.valueOf(jAxM) == null) {
            return true;
        }
        return C18P.A0D(c105834yD.A03) > jAxM + (((long) c105834yD.A00) * 3600000);
    }
}
