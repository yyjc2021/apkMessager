package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.universal.qpllatency.QPLSearchLatencyLoggingJni;
import com.facebook.messaging.analytics.search.universal.qplnullstatelatency.QPLSearchNullStateLatencyLoggingJni;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.5Td */
/* loaded from: classes4.dex */
public final class C113275Td implements InterfaceC36371HPw {
    public FbUserSession A01;
    public Long A02;
    public boolean A03;
    public boolean A04;
    public final C1070951h A08;
    public final C5TW A09;
    public final Context A0A;
    public final QPLSearchLatencyLoggingJni A0C;
    public final QPLSearchNullStateLatencyLoggingJni A0D;
    public final C0M4 A05 = new C271918d(131137);
    public final C0M4 A07 = new C271818c(65687);
    public final C0M4 A0B = new C271818c(16750);
    public long A00 = 0;
    public final C0M4 A06 = new C271918d(68349);

    public C113275Td(Context context, FbUserSession fbUserSession, C5TW c5tw, QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni, QPLSearchNullStateLatencyLoggingJni qPLSearchNullStateLatencyLoggingJni) {
        this.A0A = context;
        this.A09 = c5tw;
        this.A0C = qPLSearchLatencyLoggingJni;
        this.A0D = qPLSearchNullStateLatencyLoggingJni;
        this.A01 = fbUserSession;
        AbstractC272018e.A05(67325);
        this.A08 = new C1070951h(this.A01, C2B8.A0S);
    }

    @Override // p000X.InterfaceC36371HPw
    public void CSM(G65 g65, String str) {
        QPLSearchNullStateLatencyLoggingJni qPLSearchNullStateLatencyLoggingJni = this.A0D;
        if (qPLSearchNullStateLatencyLoggingJni != null && g65 != null && ((str == null || str.isEmpty()) && g65.A07.contains(StrictModeDI.empty))) {
            int i = g65.A00;
            Integer numValueOf = Integer.valueOf(qPLSearchNullStateLatencyLoggingJni.startFlow(0, "", 0, i != -1 ? AbstractC10760Rg.A0Z(AbstractC34258GFc.A00(i), "_null_state") : g65.A07, ((C27U) this.A0B.get()).A01().toString()));
            if (g65.A02 != null) {
                throw AnonymousClass001.A0T("QPL Instance ID can only be set once");
            }
            g65.A02 = numValueOf;
        }
        QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni = this.A0C;
        if (qPLSearchLatencyLoggingJni == null || g65 == null || str == null || str.isEmpty()) {
            return;
        }
        int length = str.length();
        int i2 = g65.A00;
        Integer numValueOf2 = Integer.valueOf(qPLSearchLatencyLoggingJni.startFlow(length, str, 0, i2 != -1 ? AbstractC34258GFc.A00(i2) : g65.A07, ((C27U) this.A0B.get()).A01().toString()));
        if (g65.A02 != null) {
            throw AnonymousClass001.A0T("QPL Instance ID can only be set once");
        }
        g65.A02 = numValueOf2;
    }

    @Override // p000X.InterfaceC36371HPw
    public void DBU(EnumC32530FOg enumC32530FOg, DataSourceIdentifier dataSourceIdentifier, G65 g65, String str, String str2, int i, boolean z) {
        QPLSearchNullStateLatencyLoggingJni qPLSearchNullStateLatencyLoggingJni = this.A0D;
        if (qPLSearchNullStateLatencyLoggingJni != null && g65 != null && g65.A02 != null && ((str == null || str.isEmpty()) && g65.A07.contains(StrictModeDI.empty))) {
            qPLSearchNullStateLatencyLoggingJni.cacheQueryEnd(g65.A02.intValue(), dataSourceIdentifier.AxF(), i);
        }
        QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni = this.A0C;
        if (qPLSearchLatencyLoggingJni == null || g65 == null || g65.A02 == null || str == null || str.isEmpty()) {
            return;
        }
        ClientDataSourceIdentifier clientDataSourceIdentifier = ClientDataSourceIdentifier.A0K;
        if (AbstractC34257GFb.A00(dataSourceIdentifier)) {
            qPLSearchLatencyLoggingJni.cacheQueryEnd(g65.A02.intValue(), dataSourceIdentifier.AxF(), i);
        } else if (AbstractC34257GFb.A01(dataSourceIdentifier)) {
            qPLSearchLatencyLoggingJni.networkQueryEnd(g65.A02.intValue(), dataSourceIdentifier.AxF(), i);
        }
    }

    @Override // p000X.InterfaceC36371HPw
    public void DBV(DataSourceIdentifier dataSourceIdentifier, G65 g65, String str) {
        QPLSearchNullStateLatencyLoggingJni qPLSearchNullStateLatencyLoggingJni = this.A0D;
        if (qPLSearchNullStateLatencyLoggingJni != null && g65 != null && g65.A02 != null && ((str == null || str.isEmpty()) && g65.A07.contains(StrictModeDI.empty))) {
            qPLSearchNullStateLatencyLoggingJni.cacheQueryStart(g65.A02.intValue(), dataSourceIdentifier.AxF());
        }
        QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni = this.A0C;
        if (qPLSearchLatencyLoggingJni == null || g65 == null || g65.A02 == null || str == null || str.isEmpty()) {
            return;
        }
        ClientDataSourceIdentifier clientDataSourceIdentifier = ClientDataSourceIdentifier.A0K;
        if (AbstractC34257GFb.A00(dataSourceIdentifier)) {
            qPLSearchLatencyLoggingJni.cacheQueryStart(g65.A02.intValue(), dataSourceIdentifier.AxF());
        } else if (AbstractC34257GFb.A01(dataSourceIdentifier)) {
            qPLSearchLatencyLoggingJni.networkQueryStart(g65.A02.intValue(), dataSourceIdentifier.AxF());
        }
    }
}
