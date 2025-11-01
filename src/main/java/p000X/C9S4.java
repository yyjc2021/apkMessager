package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9S4 */
/* loaded from: classes5.dex */
public final class C9S4 extends C94B {
    public C273418w A00;
    public C273418w A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0037  */
    /* JADX WARN: Type inference failed for: r19v0, types: [X.AjS, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.C94B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        HKD hkd;
        int intValue;
        ?? A1R;
        InterfaceC187048r6 interfaceC187048r62 = interfaceC187048r6;
        AbstractC93764aE.A13(fbUserSession, c181488gO, interfaceC22305AjS);
        C24750yX.A0G(c41681s6, 3);
        ThreadSummary threadSummary = c181488gO.A05;
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        String str = c181488gO.A03.A1f;
        HT4 ht4 = (HT4) interfaceC22305AjS;
        String strA0o = ht4.A0o();
        if (strA0o != null) {
            C273418w.A0G(this.A01);
            hkd = (threadSummary == null || !threadSummary.A0i.A17() || threadSummary.A2W) ? new HKD(fbUserSession, this, c41681s6, strA0o, str, 4) : null;
        }
        if (interfaceC187048r6 == null) {
            interfaceC187048r62 = (C866641o) C273418w.A0D(this.A00);
        }
        String strA0q = ht4.A0q();
        if (c118275hOAzx != null) {
            intValue = c118275hOAzx.getIntValue(139882362);
            String strA0t = c118275hOAzx.A0t(378574178);
            if (strA0t != null && strA0t.length() != 0) {
                List listA0w = C18O.A0w(strA0t, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                A1R = AnonymousClass177.A1R(listA0w);
                Iterator it = listA0w.iterator();
                while (it.hasNext()) {
                    AbstractC165637oT.A1T(A1R, it);
                }
            }
            C18O.A1P(interfaceC187048r62, 3, A1R);
            C9M0 c9m0 = new C9M0();
            c9m0.A01 = fbUserSession;
            c9m0.A03 = c181488gO;
            c9m0.A02 = interfaceC187048r62;
            c9m0.A04 = strA0q;
            c9m0.A06 = hkd;
            c9m0.A00 = intValue;
            c9m0.A05 = A1R;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c9m0;
        }
        intValue = 0;
        A1R = C17700kr.A00;
        C18O.A1P(interfaceC187048r62, 3, A1R);
        C9M0 c9m02 = new C9M0();
        c9m02.A01 = fbUserSession;
        c9m02.A03 = c181488gO;
        c9m02.A02 = interfaceC187048r62;
        c9m02.A04 = strA0q;
        c9m02.A06 = hkd;
        c9m02.A00 = intValue;
        c9m02.A05 = A1R;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9m02;
    }
}
