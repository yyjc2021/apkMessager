package p000X;

import android.util.Base64;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tiw */
/* loaded from: classes11.dex */
public final class C59135Tiw implements IVestaServerRestoreProvider {
    public int A00;
    public int A01;
    public C4JT A02;
    public Executor A03;
    public boolean A04;
    public boolean A05;

    public static final C57312SlA A00(String str, String str2) {
        C57312SlA c57312SlA = new C57312SlA();
        c57312SlA.A00 = false;
        c57312SlA.A01 = null;
        c57312SlA.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (str == null || str2 == null) {
            return c57312SlA;
        }
        byte[] bArrDecode = Base64.decode(str, 8);
        byte[] bArrDecode2 = Base64.decode(str2, 8);
        C57312SlA c57312SlA2 = new C57312SlA();
        c57312SlA2.A00 = true;
        c57312SlA2.A01 = bArrDecode;
        c57312SlA2.A02 = bArrDecode2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57312SlA2;
    }

    public static final C57324SlN A01(String str, String str2, String str3, String str4, String str5, String str6) {
        C57324SlN c57324SlN = new C57324SlN();
        c57324SlN.A00 = false;
        c57324SlN.A03 = null;
        c57324SlN.A04 = null;
        c57324SlN.A05 = null;
        c57324SlN.A06 = null;
        c57324SlN.A01 = null;
        c57324SlN.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (str == null || str2 == null || str3 == null || str4 == null || str5 == null || str6 == null) {
            return c57324SlN;
        }
        byte[] bArrDecode = Base64.decode(str, 8);
        byte[] bArrDecode2 = Base64.decode(str2, 8);
        byte[] bArrDecode3 = Base64.decode(str3, 8);
        byte[] bArrDecode4 = Base64.decode(str4, 8);
        byte[] bArrDecode5 = Base64.decode(str5, 8);
        byte[] bArrDecode6 = Base64.decode(str6, 8);
        C57324SlN c57324SlN2 = new C57324SlN();
        c57324SlN2.A00 = true;
        c57324SlN2.A03 = bArrDecode;
        c57324SlN2.A04 = bArrDecode2;
        c57324SlN2.A05 = bArrDecode3;
        c57324SlN2.A06 = bArrDecode4;
        c57324SlN2.A01 = bArrDecode5;
        c57324SlN2.A02 = bArrDecode6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57324SlN2;
    }

    public static final C49427Nnu A02() throws Exception {
        try {
            Object objA0n = AbstractC93754aD.A0n(C48442N5h.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.encryptedbackups.storagemanagers.vesta.loginclient.graphql.VestaServerLoginBeginMutation.BuilderForInput");
            return (C49427Nnu) objA0n;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw new RuntimeException(e);
            }
            throw e;
        }
    }

    public static void A03(C59135Tiw c59135Tiw, C4JT c4jt, InterfaceC89604Fx interfaceC89604Fx, Object obj, int i) {
        c4jt.ASc(new C58923Tf3(obj, i), new C58925Tf7(c59135Tiw, obj, i), interfaceC89604Fx, c59135Tiw.A03);
    }

    private final void A04(InterfaceC89604Fx interfaceC89604Fx) {
        try {
            if (this.A05) {
                interfaceC89604Fx.setRetryPolicy(1);
                interfaceC89604Fx.setNetworkTimeoutSeconds(this.A00);
            }
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider
    public void beginLogin(String str, String str2, byte[] bArr, IVestaServerRestoreProvider.BeginLoginCallback beginLoginCallback, String str3) throws Exception {
        C24750yX.A0G(str, 0);
        AbstractC22363AkO.A1U(str2, bArr, beginLoginCallback, str3);
        C06T c06tA0U = AbstractC56224RyX.A0U(str, str2);
        String strEncodeToString = Base64.encodeToString(bArr, 8);
        C24750yX.A0C(strEncodeToString);
        C06T.A00(c06tA0U, strEncodeToString, "base64url_encoded_opaque_l1");
        C06T.A00(c06tA0U, str3, "request_uuid");
        C49427Nnu c49427NnuA02 = A02();
        GraphQlQueryParamSet.A00(c06tA0U, c49427NnuA02.A01, "input");
        C99824lL c99824lLA00 = C49427Nnu.A00(c49427NnuA02);
        try {
            if (this.A04) {
                c99824lLA00.setRequestPurpose(2);
            }
        } catch (UnsupportedOperationException unused) {
        }
        A04(c99824lLA00);
        A03(this, this.A02, c99824lLA00, beginLoginCallback, 0);
    }

    @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider
    public void finishLogin(String str, String str2, byte[] bArr, IVestaServerRestoreProvider.FinishLoginCallback finishLoginCallback, String str3) throws Exception {
        C24750yX.A0G(str, 0);
        AbstractC22363AkO.A1U(str2, bArr, finishLoginCallback, str3);
        C06T c06tA0U = AbstractC56224RyX.A0U(str, str2);
        String strEncodeToString = Base64.encodeToString(bArr, 8);
        C24750yX.A0C(strEncodeToString);
        C06T.A00(c06tA0U, strEncodeToString, "base64url_encoded_opaque_l3");
        C06T.A00(c06tA0U, str3, "request_uuid");
        try {
            Object objA0n = AbstractC93754aD.A0n(C48443N5i.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.encryptedbackups.storagemanagers.vesta.loginclient.graphql.VestaServerLoginFinishMutation.BuilderForInput");
            C49428Nnv c49428Nnv = (C49428Nnv) objA0n;
            GraphQlQueryParamSet.A00(c06tA0U, c49428Nnv.A01, "input");
            C99824lL c99824lLA00 = C49428Nnv.A00(c49428Nnv);
            try {
                if (this.A04) {
                    c99824lLA00.setRequestPurpose(2);
                }
            } catch (UnsupportedOperationException unused) {
            }
            A04(c99824lLA00);
            A03(this, this.A02, c99824lLA00, finishLoginCallback, 1);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw new RuntimeException(e);
        }
    }

    @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider
    public void initAndBeginLogin(String str, String str2, byte[] bArr, IVestaServerRestoreProvider.BeginLoginCallback beginLoginCallback, String str3) throws Exception {
        C24750yX.A0G(str, 0);
        AbstractC22363AkO.A1U(str2, bArr, beginLoginCallback, str3);
        C06T c06tA0U = AbstractC56224RyX.A0U(str, str2);
        String strEncodeToString = Base64.encodeToString(bArr, 8);
        C24750yX.A0C(strEncodeToString);
        C06T.A00(c06tA0U, strEncodeToString, "base64url_encoded_opaque_l1");
        C06T.A00(c06tA0U, str3, "request_uuid");
        C49427Nnu c49427NnuA02 = A02();
        GraphQlQueryParamSet.A00(c06tA0U, c49427NnuA02.A01, "input");
        C99824lL c99824lLA00 = C49427Nnu.A00(c49427NnuA02);
        try {
            if (this.A04) {
                c99824lLA00.setRequestPurpose(2);
            }
        } catch (UnsupportedOperationException unused) {
        }
        A04(c99824lLA00);
        A03(this, this.A02, c99824lLA00, beginLoginCallback, 2);
    }

    @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider
    public void initLogin(String str, String str2, IVestaServerRestoreProvider.InitLoginCallback initLoginCallback, String str3) throws Exception {
        C24750yX.A0I(str, str2);
        int iA0A = AbstractC165627oS.A0A(initLoginCallback, str3, 2);
        C06T c06tA0U = AbstractC56224RyX.A0U(str, str2);
        C06T.A00(c06tA0U, Integer.valueOf(this.A01), "vesta_client_api_version");
        C06T.A00(c06tA0U, str3, "request_uuid");
        try {
            Object objA0n = AbstractC93754aD.A0n(C48444N5j.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.encryptedbackups.storagemanagers.vesta.loginclient.graphql.VestaServerLoginInitQuery.BuilderForRequest");
            NnQ nnQ = (NnQ) objA0n;
            GraphQlQueryParamSet.A00(c06tA0U, nnQ.A01, "request");
            InterfaceC89604Fx interfaceC89604FxACR = nnQ.ACR();
            try {
                if (this.A04) {
                    interfaceC89604FxACR.setRequestPurpose(2);
                }
            } catch (UnsupportedOperationException unused) {
            }
            A04(interfaceC89604FxACR);
            A03(this, this.A02, interfaceC89604FxACR, initLoginCallback, iA0A);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw new RuntimeException(e);
        }
    }
}
