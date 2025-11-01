package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9S6 */
/* loaded from: classes5.dex */
public final class C9S6 extends C94B {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    @Override // p000X.C94B
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        Integer num;
        C201709hf c201709hfA01 = ((C184378lp) this.A00.get()).A01(c41681s6.A0C, interfaceC22305AjS.BHs());
        if (c201709hfA01 == null) {
            return C26D.A01(c41681s6, null, 0).A00;
        }
        if (c201709hfA01.A04 == SY0.A0L && !c201709hfA01.A0N && (num = c201709hfA01.A0A) != null) {
            C0M4 c0m4 = this.A01;
            A53 a53 = (A53) c0m4.get();
            EnumC39891Iwa enumC39891Iwa = EnumC39891Iwa.MCOM_CHECKOUT_FUNNEL;
            String str = c201709hfA01.A0H;
            String strA00 = AbstractC44809L6o.A00(513);
            C0M4 c0m42 = a53.A01;
            long jGenerateFlowId = ((UserFlowLogger) c0m42.get()).generateFlowId(enumC39891Iwa.f2271id, num.intValue());
            Long lValueOf = Long.valueOf(jGenerateFlowId);
            UserFlowLogger userFlowLogger = (UserFlowLogger) c0m42.get();
            UserFlowConfig userFlowConfig = new UserFlowConfig("XMA_RENDER", false);
            userFlowConfig.mTtlMs = LocationComponentOptions.STALE_STATE_DELAY_MS;
            userFlowLogger.flowStartIfNotOngoing(jGenerateFlowId, userFlowConfig);
            if (str != null) {
                ((UserFlowLogger) c0m42.get()).flowAnnotate(jGenerateFlowId, strA00, str);
            }
            a53.A00 = lValueOf;
            a53.A03.put(num, lValueOf);
            PointEditor pointEditorA02 = ((A53) c0m4.get()).A02(num, "xma_render");
            if (pointEditorA02 != null) {
                pointEditorA02.addPointData("num_photos", AnonymousClass001.A1S(c201709hfA01.A0I) ? 1 : 0).addPointData("show_payment_method_icons", !c201709hfA01.A07.isEmpty()).markerEditingCompleted();
            }
        }
        C197019Pu c197019Pu = new C197019Pu();
        C9JA c9ja = new C9JA(c197019Pu, c41681s6, 0, 0);
        c9ja.A03 = new String[]{"colorScheme", "fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c9ja.A02 = bitSetA1D;
        c9ja.A01 = c197019Pu;
        c9ja.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c197019Pu.A00 = fbUserSession;
        bitSetA1D.set(1);
        MigColorScheme migColorSchemeB0P = interfaceC187048r6 != null ? interfaceC187048r6.B0P() : LightColorScheme.A00();
        C197019Pu c197019Pu2 = c9ja.A01;
        c197019Pu2.A01 = migColorSchemeB0P;
        BitSet bitSet = c9ja.A02;
        bitSet.set(0);
        c197019Pu2.A02 = c201709hfA01;
        AbstractC88894Cm.A00(bitSet, c9ja.A03);
        c9ja.A0D();
        return c9ja.A01;
    }
}
