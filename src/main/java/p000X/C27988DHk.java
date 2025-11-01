package p000X;

import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.DHk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27988DHk implements C48Y {
    public final /* synthetic */ C22A A00;
    public final /* synthetic */ C23226AzK A01;
    public final /* synthetic */ CLS A02;
    public final /* synthetic */ C22I A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C27988DHk(C22A c22a, C23226AzK c23226AzK, CLS cls, C22I c22i, String str, String str2, String str3) {
        this.A01 = c23226AzK;
        this.A00 = c22a;
        this.A06 = str;
        this.A03 = c22i;
        this.A05 = str2;
        this.A02 = cls;
        this.A04 = str3;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) throws Exception {
        CP8 cp8 = (CP8) obj;
        if (!(cp8 instanceof C93844aN)) {
            C23226AzK c23226AzK = this.A01;
            c23226AzK.A02.markerPoint(1021646192, c23226AzK.A01, "parse_recovery_code_failed");
            C22I.A01(this.A03, new WrongRecoveryCodeException());
            return;
        }
        C23226AzK c23226AzK2 = this.A01;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c23226AzK2.A02;
        int i = c23226AzK2.A01;
        lightweightQuickPerformanceLogger.markerPoint(1021646192, i, "parse_recovery_code_success");
        C26213CYu c26213CYu = (C26213CYu) ((C93844aN) cp8).A00;
        String str = c26213CYu.A01;
        String str2 = c26213CYu.A00;
        C24750yX.A0G(str, 0);
        lightweightQuickPerformanceLogger.markerAnnotate(1021646192, i, "add_device_parsed_virtual_device_id", str);
        lightweightQuickPerformanceLogger.markerPoint(1021646192, i, "fetch_vd_over_gql_start");
        C22A c22a = this.A00;
        C22E c22e = c22a.A01;
        String str3 = this.A06;
        C22I c22iA00 = C22I.A00();
        AnonymousClass229 anonymousClass229 = c22e.A03;
        C36251HLb c36251HLb = new C36251HLb(c22iA00, 0);
        L9C l9c = new L9C(c22iA00, 19);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "virtual_device_id");
        C06T.A00(c06tA0Q, str3, "request_uuid");
        try {
            Object objA0n = AbstractC93754aD.A0n(C27662CzX.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.encryptedbackups.statemanager.graphql.EBFetchVirtualDeviceInfoForDeviceAdditionV2Query.BuilderForInput");
            C28022DIt c28022DIt = (C28022DIt) objA0n;
            GraphQlQueryParamSet.A00(c06tA0Q, c28022DIt.A01, "input");
            InterfaceC89604Fx interfaceC89604FxACR = c28022DIt.ACR();
            int iA0A = (int) C18N.A0A(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(anonymousClass229.A03), 36597201598615273L);
            interfaceC89604FxACR.setEnsureCacheWrite(false);
            interfaceC89604FxACR.setRetryPolicy(anonymousClass229.A00);
            interfaceC89604FxACR.setNetworkTimeoutSeconds(iA0A);
            interfaceC89604FxACR.setRequestPurpose(2);
            interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
            anonymousClass229.A02.ASc(new C49368Nms(anonymousClass229, l9c, 0), new LF8(1, anonymousClass229, l9c, c36251HLb), interfaceC89604FxACR, anonymousClass229.A06);
            String str4 = this.A05;
            c22iA00.A04(new C27989DHl(c22a, c23226AzK2, this.A02, this.A03, str4, this.A04, str, str2));
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }
}
