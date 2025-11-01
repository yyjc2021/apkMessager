package p000X;

import android.util.Base64;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.vesta.VestaClient;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import redex.C$StoreFenceHelper;

/* renamed from: X.TdK */
/* loaded from: classes11.dex */
public final class C58826TdK implements C48Y {
    public final /* synthetic */ THA A00;
    public final /* synthetic */ C57102Sdt A01;
    public final /* synthetic */ C57179Si1 A02;
    public final /* synthetic */ C22I A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public C58826TdK(THA tha, C57102Sdt c57102Sdt, C57179Si1 c57179Si1, C22I c22i, String str, boolean z, boolean z2) {
        this.A00 = tha;
        this.A02 = c57179Si1;
        this.A01 = c57102Sdt;
        this.A05 = z;
        this.A06 = z2;
        this.A04 = str;
        this.A03 = c22i;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) throws Exception {
        String message;
        CP8 cp8 = (CP8) obj;
        if (!(cp8 instanceof C93844aN)) {
            String str = "Failed to generate recovery code";
            C18960nH.A0E("VestaRegistrationClient", "Failed to generate recovery code");
            THA tha = this.A00;
            C24750yX.A0K(cp8, "null cannot be cast to non-null type com.encryptedbackups.statemanager.model.ApiResult.Error<com.encryptedbackups.statemanager.model.GenerateRecoveryCodeAndVirtualDeviceIdResponse>");
            Exception exc = ((C23227AzL) cp8).A00;
            if (exc != null && (message = exc.getMessage()) != null) {
                str = message;
            }
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = tha.A02;
            int i = tha.A00;
            int i2 = tha.A01;
            lightweightQuickPerformanceLogger.markerPoint(i, i2, "generate_rc_and_vdid_failed");
            lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "generate_rc_and_vdid_error", str);
            AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, str, i, i2);
            C22I c22i = this.A03;
            Boolean boolA0g = C18N.A0g();
            EnumC56750SUk enumC56750SUk = EnumC56750SUk.A06;
            SkN skN = new SkN();
            skN.A00 = enumC56750SUk;
            skN.A01 = boolA0g;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c22i.A05(skN);
            return;
        }
        C26212CYt c26212CYt = (C26212CYt) ((C93844aN) cp8).A00;
        String str2 = c26212CYt.A00;
        String str3 = c26212CYt.A01;
        THA tha2 = this.A00;
        tha2.A02.markerPoint(tha2.A00, tha2.A01, "generate_rc_and_vdid_success");
        String strA0i = C18P.A0i();
        C57179Si1 c57179Si1 = this.A02;
        C57102Sdt c57102Sdt = this.A01;
        boolean z = this.A05;
        boolean z2 = this.A06;
        C22I c22iA00 = C22I.A00();
        C58560TSl c58560TSl = c57179Si1.A02;
        Integer num = c57179Si1.A03;
        String str4 = c57102Sdt.A00;
        TMB tmb = new TMB(tha2, c22iA00);
        C24750yX.A0I(num, str4);
        C24750yX.A0G(str3, 2);
        C24750yX.A0G(str2, 5);
        tha2.A02.markerAnnotate(tha2.A00, tha2.A01, "request_uuid", strA0i);
        try {
            Charset charset = StandardCharsets.UTF_8;
            C24750yX.A0D(charset);
            byte[] bytes = str4.getBytes(charset);
            C24750yX.A0C(bytes);
            Sff sffBeginRegister = VestaClient.beginRegister(bytes);
            tha2.A02.markerPoint(tha2.A00, tha2.A01, "init_and_begin_register_vesta_client");
            tha2.A02.markerPoint(tha2.A00, tha2.A01, "init_and_begin_register_network_start");
            C57178Si0 c57178Si0 = c58560TSl.A00;
            String strA00 = AbstractC57442SnM.A00(num);
            byte[] bArr = sffBeginRegister.A01;
            C24750yX.A0B(bArr);
            TFI tfi = new TFI(tha2, c58560TSl, tmb, sffBeginRegister, num, str3, str2, strA0i, z, z2);
            C06T c06tA0U = AbstractC56224RyX.A0U(strA00, str3);
            String strEncodeToString = Base64.encodeToString(bArr, 8);
            C24750yX.A0C(strEncodeToString);
            C06T.A00(c06tA0U, strEncodeToString, "base64url_encoded_opaque_r1");
            C06T.A00(c06tA0U, Integer.valueOf(c57178Si0.A01), "vesta_client_api_version");
            C06T.A00(c06tA0U, strA0i, "request_uuid");
            try {
                Object objA0n = AbstractC93754aD.A0n(C48445N5k.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.encryptedbackups.storagemanagers.vesta.registrationclient.graphql.VestaServerRegisterBeginMutation.BuilderForInput");
                C49429Nnw c49429Nnw = (C49429Nnw) objA0n;
                GraphQlQueryParamSet.A00(c06tA0U, c49429Nnw.A01, "input");
                C99824lL c99824lLA00 = C49429Nnw.A00(c49429Nnw);
                try {
                    if (c57178Si0.A04) {
                        c99824lLA00.setRequestPurpose(2);
                    }
                } catch (UnsupportedOperationException unused) {
                }
                try {
                    if (c57178Si0.A05) {
                        c99824lLA00.setRetryPolicy(1);
                        c99824lLA00.setNetworkTimeoutSeconds(c57178Si0.A00);
                    }
                } catch (UnsupportedOperationException unused2) {
                }
                c57178Si0.A02.ASc(new C58923Tf3(tfi, 5), new C58925Tf7(c57178Si0, tfi, 5), c99824lLA00, c57178Si0.A03);
            } catch (Exception e) {
                if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                    throw e;
                }
                throw new RuntimeException(e);
            }
        } catch (C56852SYu e2) {
            C18960nH.A0H("VestaRegisterModule", AbstractC10760Rg.A0Z("Unexpected Vesta client exception on init and begin Register, error code: ", e2.error.name()), e2);
            C56852SYu.A02(tha2, e2);
            TMB.A00(null, SUR.A09, tmb, e2);
        }
        String str5 = this.A04;
        C22I c22iA002 = C22I.A00();
        C22A c22a = c57179Si1.A01;
        C22I c22iA003 = C22I.A00();
        C66082yx c66082yx = new C66082yx(c22a.A02, 1021647318, c22a.A03.getAndIncrement());
        c66082yx.A05(null);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c66082yx.A02;
        int i3 = c66082yx.A01;
        lightweightQuickPerformanceLogger2.markerAnnotate(1021647318, i3, C18M.A00(1441), ConstantsKt.CAMERA_ID_BACK);
        c66082yx.A02(strA0i);
        C22B c22b = c22a.A00;
        C22I c22iA004 = C22I.A00();
        if (c22b.A03.A00()) {
            lightweightQuickPerformanceLogger2.markerPoint(1021647318, i3, C18M.A00(1239));
            C22C c22c = c22b.A04;
            Integer numValueOf = Integer.valueOf(i3);
            C22570Anp c22570Anp = new C22570Anp(1, c22iA004, c22b, c66082yx);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c22c, 2);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22570Anp);
            C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new Th8(c22c, numValueOf, mailboxFutureImplA06, strA0i, str5, 2));
        } else {
            C22B.A04(c22iA004);
        }
        c22iA004.A04(new C27992DHo(c66082yx, c22iA003, 0));
        C58828TdM.A00(c22iA003, c22iA002, tha2, 11);
        C58828TdM.A00(c22iA00, c22iA002, this.A03, 12);
    }
}
