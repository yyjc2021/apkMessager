package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.google.common.base.Preconditions;
import java.util.concurrent.CancellationException;

/* renamed from: X.NOf */
/* loaded from: classes9.dex */
public abstract class AbstractC48732NOf {
    public static final InterfaceC50515OWh A00 = new LxV();

    public static final void A00(Context context, FbUserSession fbUserSession, ServiceException serviceException, InterfaceC50515OWh interfaceC50515OWh) {
        AbstractC93754aD.A1K(fbUserSession, serviceException);
        if (serviceException.errorCode == EnumC37701k2.CONNECTION_FAILURE) {
            A02(context, interfaceC50515OWh);
            return;
        }
        C24750yX.A0F(context);
        C24750yX.A0G(context, 1);
        AbstractC44810L6p.A1E(N6D.A00(context, interfaceC50515OWh, 2132030274));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Context context, FbUserSession fbUserSession, InterfaceC50515OWh interfaceC50515OWh, Throwable th) {
        OKQ okq;
        String str;
        String str2;
        AbstractC93764aE.A13(fbUserSession, context, th);
        if (AbstractC059703u.A01(CancellationException.class, th) == null) {
            if (th instanceof OKQ) {
                okq = (OKQ) th;
            } else {
                ServiceException serviceExceptionA00 = ServiceException.A00(th);
                if (serviceExceptionA00.result.errorCode != EnumC37701k2.API_ERROR) {
                    A00(context, fbUserSession, serviceExceptionA00, interfaceC50515OWh);
                    return;
                }
                okq = new OKQ(context.getResources(), null, null, th);
            }
            C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(context);
            C4YK c4yk = okq.mPaymentsApiException;
            if (c4yk != null) {
                Throwable thA01 = AbstractC059703u.A01(C79183m8.class, c4yk);
                Preconditions.checkNotNull(thA01);
                GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(thA01);
                if (graphQLErrorFromException != null) {
                    str2 = graphQLErrorFromException.summary;
                } else {
                    Throwable thA012 = AbstractC059703u.A01(C79183m8.class, c4yk);
                    Preconditions.checkNotNull(thA012);
                    str2 = ((C79183m8) thA012).result.mErrorUserTitle;
                }
                if (str2 != null) {
                    C4YK c4yk2 = okq.mPaymentsApiException;
                    Throwable thA013 = AbstractC059703u.A01(C79183m8.class, c4yk2);
                    Preconditions.checkNotNull(thA013);
                    GraphQLError graphQLErrorFromException2 = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(thA013);
                    if (graphQLErrorFromException2 != null) {
                        str = graphQLErrorFromException2.summary;
                    } else {
                        Throwable thA014 = AbstractC059703u.A01(C79183m8.class, c4yk2);
                        Preconditions.checkNotNull(thA014);
                        str = ((C79183m8) thA014).result.mErrorUserTitle;
                    }
                } else {
                    str = okq.mDefaultErrorTitle;
                }
            }
            c37893HzjA0T.A0B(str);
            c37893HzjA0T.A0A(okq.A00());
            c37893HzjA0T.A0C(false);
            N6D.A01(context, c37893HzjA0T, interfaceC50515OWh);
            AbstractC44810L6p.A1E(c37893HzjA0T);
        }
    }

    public static final void A02(Context context, InterfaceC50515OWh interfaceC50515OWh) {
        C24750yX.A0F(context);
        C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(context);
        c37893HzjA0T.A03(2132029134);
        c37893HzjA0T.A02(2132024375);
        c37893HzjA0T.A0C(true);
        N6D.A01(context, c37893HzjA0T, interfaceC50515OWh);
        AbstractC44810L6p.A1E(c37893HzjA0T);
    }

    public static final void A03(FbUserSession fbUserSession, Context context) {
        C24750yX.A0I(fbUserSession, context);
        AbstractC44810L6p.A1E(N6D.A00(context, A00, 2132030274));
    }

    public static final void A04(FbUserSession fbUserSession, ServiceException serviceException, Context context) {
        AbstractC93764aE.A13(fbUserSession, context, serviceException);
        A00(context, fbUserSession, serviceException, A00);
    }
}
