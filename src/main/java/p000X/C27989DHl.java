package p000X;

import com.encryptedbackups.statemanager.model.FetchVirtualDeviceInfoGraphQLException;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.Map;

/* renamed from: X.DHl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27989DHl implements C48Y {
    public final /* synthetic */ C22A A00;
    public final /* synthetic */ C23226AzK A01;
    public final /* synthetic */ CLS A02;
    public final /* synthetic */ C22I A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public C27989DHl(C22A c22a, C23226AzK c23226AzK, CLS cls, C22I c22i, String str, String str2, String str3, String str4) {
        this.A01 = c23226AzK;
        this.A00 = c22a;
        this.A06 = str;
        this.A02 = cls;
        this.A05 = str2;
        this.A07 = str3;
        this.A04 = str4;
        this.A03 = c22i;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C22I c22i;
        Exception fetchVirtualDeviceInfoGraphQLException;
        CP8 cp8 = (CP8) obj;
        if (!(cp8 instanceof C93844aN)) {
            if (!(cp8 instanceof C23227AzL) || (fetchVirtualDeviceInfoGraphQLException = ((C23227AzL) cp8).A00) == null) {
                C23226AzK c23226AzK = this.A01;
                c23226AzK.A02.markerPoint(1021646192, c23226AzK.A01, "fetch_vd_over_gql_failed");
                c22i = this.A03;
                fetchVirtualDeviceInfoGraphQLException = new FetchVirtualDeviceInfoGraphQLException("unknown error");
            } else {
                C23226AzK c23226AzK2 = this.A01;
                c23226AzK2.A02.markerPoint(1021646192, c23226AzK2.A01, "fetch_vd_over_gql_failed");
                c22i = this.A03;
            }
            C22I.A01(c22i, fetchVirtualDeviceInfoGraphQLException);
            return;
        }
        C23226AzK c23226AzK3 = this.A01;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c23226AzK3.A02;
        int i = c23226AzK3.A01;
        lightweightQuickPerformanceLogger.markerPoint(1021646192, i, "fetch_vd_over_gql_success");
        CZG czg = (CZG) ((C93844aN) cp8).A00;
        C22B c22b = this.A00.A00;
        String str = this.A06;
        CLS cls = this.A02;
        String str2 = this.A05;
        String str3 = this.A07;
        String str4 = this.A04;
        C18P.A1J(cls, czg);
        C24750yX.A0G(str4, 5);
        C22I c22iA00 = C22I.A00();
        lightweightQuickPerformanceLogger.markerPoint(1021646192, i, C18M.A00(1238));
        C22C c22c = c22b.A04;
        Long lA0c = C18O.A0c(czg.A01);
        Long lA0c2 = C18O.A0c(czg.A02);
        Map map = czg.A03;
        Map map2 = czg.A05;
        byte[] bArr = czg.A06;
        Number number = cls.type;
        Integer numValueOf = Integer.valueOf(i);
        Map map3 = czg.A04;
        C22570Anp c22570Anp = new C22570Anp(0, c22iA00, c22b, c23226AzK3);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22570Anp);
        C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C59099TiC(c22c, mailboxFutureImplA06, lA0c, lA0c2, number, numValueOf, str, str2, str3, str4, map, map2, map3, bArr));
        C27991DHn.A00(c22iA00, this.A03, 2);
    }
}
