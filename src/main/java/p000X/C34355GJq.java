package p000X;

import com.facebook.graphql.error.GraphQLError;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableSet;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import org.apache.http.client.HttpResponseException;
import redex.C$StoreFenceHelper;

/* renamed from: X.GJq */
/* loaded from: classes7.dex */
public final class C34355GJq {
    public static final Set A01 = ImmutableSet.A07(ECG.A0m(), 23, 230, 368, 500, 501, 502, 503, 504, 505, 506, 507, 508, 509, 554);
    public final InterfaceC17960lN A00 = (InterfaceC17960lN) C272118f.A01(98315);

    /* JADX WARN: Removed duplicated region for block: B:130:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FQP A00(Message message, EnumC114265Ym enumC114265Ym, String str, Throwable th) {
        C5QL c5ql;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        if (th instanceof FQP) {
            return (FQP) th;
        }
        int iA00 = 0;
        String strA03 = null;
        String string = null;
        Preconditions.checkNotNull(message);
        String str2 = String.format("From %s", str);
        Iterator it = Throwables.getCausalChain(th).iterator();
        while (true) {
            if (!it.hasNext()) {
                Throwable rootCause = Throwables.getRootCause(th);
                c5ql = C5QL.OTHER;
                string = rootCause.toString();
                break;
            }
            Throwable th2 = (Throwable) it.next();
            if (th2 instanceof LGD) {
                GraphQLError graphQLError = ((LGD) th2).error;
                iA00 = graphQLError.apiErrorCode;
                int i = graphQLError.code;
                strA03 = graphQLError.A03();
                if (strA03 == null) {
                    strA03 = "";
                }
                if (A01.contains(Integer.valueOf(iA00)) || (message != null && (threadKey = message.A0V) != null && ThreadKey.A0p(threadKey) && (i == 1366051 || (i == 3809003 && C18N.A1X(C1CO.A08(), 36318136081331745L))))) {
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC272018e.A05(66216)).ACl("send failed, no retry", 794501913);
                    interfaceC09250JqACl.CxF(th2);
                    interfaceC09250JqACl.A8a("Error Code", iA00);
                    interfaceC09250JqACl.report();
                    c5ql = C5QL.PERMANENT_FAILURE;
                } else {
                    c5ql = C5QL.RETRYABLE_FAILURE;
                }
            } else if (th2 instanceof C79183m8) {
                ApiErrorResult apiErrorResultAnZ = ((C79183m8) th2).AnZ();
                if (apiErrorResultAnZ != null) {
                    if (!A01.contains(Integer.valueOf(apiErrorResultAnZ.A00()))) {
                        int i2 = apiErrorResultAnZ.mErrorSubCode;
                        if (message == null || (threadKey2 = message.A0V) == null || !ThreadKey.A0p(threadKey2) || !(i2 == 1366051 || (i2 == 3809003 && C18N.A1X(C1CO.A08(), 36318136081331745L)))) {
                            c5ql = C5QL.RETRYABLE_FAILURE;
                            iA00 = apiErrorResultAnZ.A00();
                            strA03 = apiErrorResultAnZ.A03();
                        } else {
                            strA03 = apiErrorResultAnZ.A03();
                            int iA002 = apiErrorResultAnZ.A00();
                            InterfaceC09250Jq interfaceC09250JqACl2 = ((C0NX) AbstractC272018e.A05(66216)).ACl("send failed, no retry", 794501913);
                            interfaceC09250JqACl2.CxF(th2);
                            interfaceC09250JqACl2.A8a("Error Code", iA002);
                            interfaceC09250JqACl2.report();
                            c5ql = C5QL.PERMANENT_FAILURE;
                            iA00 = apiErrorResultAnZ.A00();
                        }
                    }
                }
            } else if (th2 instanceof HttpResponseException) {
                int statusCode = ((HttpResponseException) th2).getStatusCode();
                if (statusCode >= 400) {
                    c5ql = statusCode < 500 ? C5QL.HTTP_4XX_ERROR : C5QL.HTTP_5XX_ERROR;
                }
            } else if (th2 instanceof IOException) {
                c5ql = C5QL.IO_EXCEPTION;
                break;
            }
        }
        Preconditions.checkNotNull(message, "original message is not set");
        C5QF c5qfA0k = ECF.A0k(message);
        C2A9 c2a9 = C2A9.A0A;
        c5qfA0k.A05(c2a9);
        c5qfA0k.A04(enumC114265Ym);
        int iA09 = AbstractC165647oU.A09(Integer.valueOf(iA00));
        long jNow = this.A00.now();
        if (Long.valueOf(jNow) == null) {
            jNow = -1;
        }
        c5qfA0k.A07(new SendError(c5ql, str2, (String) null, strA03, string, iA09, jNow));
        Message messageA0g = AbstractC93734aB.A0g(c5qfA0k);
        FQP fqp = new FQP(th);
        Preconditions.checkArgument(C18O.A1W(messageA0g.A04(), c2a9));
        fqp.failedMessage = messageA0g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fqp;
    }
}
