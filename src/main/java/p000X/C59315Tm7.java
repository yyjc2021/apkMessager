package p000X;

import com.facebook.location.platform.api.Location;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.HashMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tm7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59315Tm7 implements U8a {
    public TL6 A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) throws NumberFormatException {
        long j;
        String str;
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SOK) {
            SOK sok = (SOK) abstractC57240SjS;
            TL6 tl6 = this.A00;
            Integer num = sok.A00;
            C0M4 c0m4 = tl6.A01;
            long jGenerateNewFlowId = ((UserFlowLogger) c0m4.get()).generateNewFlowId(866986654);
            UserFlowLogger userFlowLogger = (UserFlowLogger) c0m4.get();
            switch (num.intValue()) {
                case 1:
                    str = "token";
                    break;
                case 2:
                    str = "zbd";
                    break;
                default:
                    str = "headers";
                    break;
            }
            long j2 = TL6.A03;
            UserFlowConfig userFlowConfig = new UserFlowConfig(str, false);
            userFlowConfig.mTtlMs = j2;
            userFlowLogger.flowStart(jGenerateNewFlowId, userFlowConfig);
            ((UserFlowLogger) c0m4.get()).flowMarkPoint(jGenerateNewFlowId, AbstractC10760Rg.A0Z(str, "_start"));
            Sfh sfh = new Sfh();
            sfh.A01 = str;
            sfh.A00 = jGenerateNewFlowId;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C56658SNp c56658SNp = new C56658SNp(sok);
            c56658SNp.A00 = sfh;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            u8u.AOu(c56658SNp);
            return;
        }
        if (!(abstractC57240SjS instanceof SNU)) {
            if (abstractC57240SjS instanceof SNV) {
                SNV snv = (SNV) abstractC57240SjS;
                boolean z = snv.A02;
                TL6 tl62 = this.A00;
                Sfh sfh2 = snv.A00;
                if (z) {
                    ((UserFlowLogger) tl62.A01.get()).flowEndSuccess(sfh2.A00);
                    return;
                } else {
                    ((UserFlowLogger) tl62.A01.get()).flowEndFail(sfh2.A00, snv.A01, null);
                    return;
                }
            }
            return;
        }
        SNU snu = (SNU) abstractC57240SjS;
        TL6 tl63 = this.A00;
        Sfh sfh3 = snu.A00;
        String str2 = snu.A02;
        C1O1 c1o1 = snu.A01;
        UserFlowLogger userFlowLogger2 = (UserFlowLogger) tl63.A01.get();
        long j3 = sfh3.A00;
        if (c1o1 != null) {
            PointEditor pointEditorMarkPointWithEditor = userFlowLogger2.markPointWithEditor(j3, str2);
            Iterator itA00 = C59351Tmn.A00(c1o1);
            while (itA00.hasNext()) {
                Sfj sfj = (Sfj) itA00.next();
                String str3 = (String) sfj.A00;
                Object obj2 = sfj.A01;
                if (str3 != null) {
                    pointEditorMarkPointWithEditor.addPointData(str3, obj2 != null ? obj2.toString() : "");
                }
            }
            pointEditorMarkPointWithEditor.markerEditingCompleted();
        } else {
            userFlowLogger2.flowMarkPoint(j3, str2);
        }
        String str4 = sfh3.A01;
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) tl63.A02.get(), C18M.A00(2256));
        if (c62112rgA0A.isSampled()) {
            if (c1o1 != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                Iterator itA002 = C59351Tmn.A00(c1o1);
                while (itA002.hasNext()) {
                    Sfj sfj2 = (Sfj) itA002.next();
                    Object obj3 = sfj2.A00;
                    Object obj4 = sfj2.A01;
                    mapA0w.put(obj3, obj4 != null ? obj4.toString() : null);
                }
                c62112rgA0A.A6Z(Location.EXTRAS, mapA0w);
            }
            C1BN.A0B();
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, str2);
            c62112rgA0A.A7f(AbstractC36434HSp.A00(102), str4);
            try {
                j = Long.parseLong(((C36881iW) tl63.A00.get()).A06());
            } catch (NumberFormatException unused) {
                j = 0;
            }
            c62112rgA0A.A6X("carrier_id", Long.valueOf(j));
            c62112rgA0A.Beo();
        }
    }
}
