package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.connectfunnel.gen.ConnectFunnelProxy;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import java.util.Map;

/* renamed from: X.8OO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8OO extends ConnectFunnelProxy {
    public final C273418w A00;
    public final Handler A01;
    public final FbUserSession A02;

    public C8OO(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A02 = fbUserSession;
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 67478);
        this.A01 = new Handler(Looper.getMainLooper());
    }

    @Override // com.facebook.rsys.connectfunnel.gen.ConnectFunnelProxy
    public void annotateMultiple(final String str, Map map, final Map map2, final Map map3, final Map map4) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(map2, 2);
        C24750yX.A0G(map3, 3);
        C24750yX.A0G(map4, 4);
        this.A01.post(new Runnable(this) { // from class: X.8Pt
            public static final String __redex_internal_original_name = "OrcaRsysConnectFunnelProxy$annotateMultiple$1";
            public final /* synthetic */ C8OO A00;

            {
                this.A00 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                for (Map.Entry entry : map2.entrySet()) {
                    ((C191158zE) this.A00.A00.A00.get()).A05(str, ((Number) entry.getKey()).intValue(), (String) entry.getValue());
                }
                for (Map.Entry entry2 : map3.entrySet()) {
                    ((C191158zE) this.A00.A00.A00.get()).A06(str, ((Number) entry2.getKey()).intValue(), ((Boolean) entry2.getValue()).booleanValue());
                }
                for (Map.Entry entry3 : map4.entrySet()) {
                    int iIntValue = ((Number) entry3.getKey()).intValue();
                    long jLongValue = ((Number) entry3.getValue()).longValue();
                    C191158zE c191158zE = (C191158zE) this.A00.A00.A00.get();
                    String str2 = str;
                    if (C18P.A1Z(c191158zE.A09)) {
                        ConnectFunnel.CProxy.annotateMultipleTyped(str2, null, null, C03S.A01(new C03R(Integer.valueOf(iIntValue), Long.valueOf(jLongValue))));
                    }
                }
            }
        });
    }

    @Override // com.facebook.rsys.connectfunnel.gen.ConnectFunnelProxy
    public void associateCallIds(final String str, final String str2, final boolean z) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        this.A01.post(new Runnable() { // from class: X.8mm
            public static final String __redex_internal_original_name = "OrcaRsysConnectFunnelProxy$associateCallIds$1";

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A00.A00.get();
                String str3 = str;
                String str4 = str2;
                boolean z2 = z;
                C78333kU c78333kU = C78333kU.A00;
                StringBuilder sb = new StringBuilder();
                sb.append("Associating call ids: ");
                sb.append(str3);
                sb.append(", ");
                sb.append(str4);
                sb.append(", ");
                sb.append(z2);
                c78333kU.A04("OrcaConnectFunnelLogger", sb.toString(), null);
                ConnectFunnel.CProxy.associateCallIds(str3, str4, z2);
            }
        });
    }

    @Override // com.facebook.rsys.connectfunnel.gen.ConnectFunnelProxy
    public void markPoint(final String str, final int i) {
        C24750yX.A0G(str, 0);
        this.A01.post(new Runnable() { // from class: X.8nr
            public static final String __redex_internal_original_name = "OrcaRsysConnectFunnelProxy$markPoint$1";

            @Override // java.lang.Runnable
            public final void run() {
                ((C191158zE) this.A01.A00.A00.get()).A04(str, i);
            }
        });
    }

    @Override // com.facebook.rsys.connectfunnel.gen.ConnectFunnelProxy
    public void start(final String str, final int i, Map map) {
        C24750yX.A0G(str, 0);
        this.A01.post(new Runnable() { // from class: X.8Pq
            public static final String __redex_internal_original_name = "OrcaRsysConnectFunnelProxy$start$1";

            @Override // java.lang.Runnable
            public final void run() {
                C0M4 c0m4 = this.A01.A00.A00;
                C191158zE c191158zE = (C191158zE) c0m4.get();
                String str2 = str;
                c191158zE.A07(str2, "rsys_feature", i, false);
                ((C191158zE) c0m4.get()).A06(str2, 16, false);
            }
        });
    }

    @Override // com.facebook.rsys.connectfunnel.gen.ConnectFunnelProxy
    public void upload(final String str, final McfReference mcfReference) {
        C24750yX.A0G(str, 0);
        this.A01.post(new Runnable() { // from class: X.98T
            public static final String __redex_internal_original_name = "OrcaRsysConnectFunnelProxy$upload$1";

            @Override // java.lang.Runnable
            public final void run() {
                C191158zE c191158zE = (C191158zE) C273418w.A0D(this.A00);
                String str2 = str;
                McfReference mcfReference2 = mcfReference;
                if (C18P.A1Z(c191158zE.A09)) {
                    C78333kU.A00.A03("OrcaConnectFunnelLogger", AbstractC10760Rg.A0Z("Uploading funnel for ", str2));
                    ConnectFunnel.CProxy.succeed(str2, mcfReference2);
                }
            }
        });
    }
}
