package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.ReL */
/* loaded from: classes10.dex */
public final class C55269ReL extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3247$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55269ReL(int i, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.f3247$t = i;
        this.A04 = obj;
        this.A03 = obj2;
        this.A00 = j;
        this.A01 = obj3;
        this.A02 = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f3247$t) {
            case 0:
                int iHashCode = AbstractC066106z.A00().hashCode();
                C51712Oyg c51712Oyg = (C51712Oyg) this.A04;
                c51712Oyg.A01().A02("saveSingleFeatureDataToStorage", iHashCode, false);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                C53578QPf c53578QPf = (C53578QPf) this.A03;
                sbA0k.append(AbstractC52966PwS.A00(c53578QPf.A01));
                QPS qps = c53578QPf.A00;
                sbA0k.append(qps != null ? qps.A02 : null);
                sbA0k.append('_');
                long j = this.A00;
                String strA0u = AbstractC50863Ofy.A0u(sbA0k, j);
                HashMap mapA03 = C05A.A03(C18N.A17(String.valueOf(j), this.A02));
                c51712Oyg.A01().A01("serialize_media_feature_data_start", iHashCode);
                HashMap mapA0w = AnonymousClass001.A0w();
                Iterator itA10 = AnonymousClass001.A10(mapA03);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    mapA0w.put(entryA13.getKey(), ((C47P) C273418w.A0D(c51712Oyg.A00)).A0T(entryA13.getValue()));
                }
                c51712Oyg.A01().A01("serialize_media_feature_data_end", iHashCode);
                String strA0j = AbstractC44811L6q.A0j(mapA0w);
                C24750yX.A0C(strA0j);
                C24750yX.A0G(strA0u, 1);
                C273418w.A07(((AbstractC53594QQj) c51712Oyg).A00).A00();
                C1BN.A0A();
                c51712Oyg.A01().A01("save_to_storage_internal_start", iHashCode);
                try {
                    C0K4 c0k4 = ((AbstractC53594QQj) c51712Oyg).A02;
                    ((C52232Tc) c0k4.getValue()).write(strA0u, AbstractC44812L6r.A1Z(strA0j));
                    ((C52232Tc) c0k4.getValue()).A00.A00.Cvs(Long.valueOf(System.currentTimeMillis() + 604800000), strA0u, AbstractC76793hO.A00(456));
                    c51712Oyg.A01().A01("save_to_storage_internal_end", iHashCode);
                } catch (Throwable th) {
                    AbstractC93754aD.A1H((C0NX) C273418w.A0D(c51712Oyg.A02), AbstractC10760Rg.A0Z("Error save data for ", strA0u), th, 970532449);
                    c51712Oyg.A01().A00(iHashCode, "error_save_data");
                }
                C273418w.A0C(c51712Oyg.A01().A00).markerEnd(970525681, iHashCode, (short) 2);
                break;
            case 1:
                DAS.A02((FbUserSession) this.A03, (DAS) this.A04, (Long) this.A01, (Long) this.A02, String.valueOf(this.A00), true);
                break;
            default:
                RGt rGt = (RGt) this.A04;
                C142236l4 c142236l4 = (C142236l4) this.A02;
                long j2 = this.A00;
                rGt.onFinishLogging(c142236l4, j2, null, false, null, (AbstractC56275RzR) this.A01);
                ((QuickPerformanceLogger) this.A03).markerEndForUserFlow(c142236l4.A08.A00, null, c142236l4.A06, (short) 2, j2, TimeUnit.MILLISECONDS);
                rGt.A06(EnumC142226l3.A04, c142236l4);
                break;
        }
        return C0Es.A00;
    }
}
