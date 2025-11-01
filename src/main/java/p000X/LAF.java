package p000X;

import android.text.TextUtils;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestParams;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsParams;
import com.facebook.payments.p2p.service.model.transactions.FetchMoreTransactionsParams;
import com.facebook.payments.p2p.service.model.transactions.FetchPaymentTransactionParams;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListParams;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.meta.common.appcontext.AppContext;
import java.io.IOException;
import java.io.StringWriter;

@Deprecated
/* loaded from: classes9.dex */
public abstract class LAF implements InterfaceC864040m {
    public static final String __redex_internal_original_name = "RawAbstractPersistedGraphQlApiMethod";
    public final C5R9 A00;

    public LAF(C5R9 c5r9) {
        if (c5r9 != null) {
            this.A00 = c5r9;
        } else {
            Preconditions.checkNotNull(c5r9);
            throw C0RU.createAndThrow();
        }
    }

    public static C5R9 A02() {
        return (C5R9) C272118f.A01(49440);
    }

    public static C64352vo A03(FetchMoreTransactionsParams fetchMoreTransactionsParams, int i) {
        C64352vo c64352vo = new C64352vo(i);
        c64352vo.A09("max_transactions", 50);
        c64352vo.A07("before_time", Long.valueOf(fetchMoreTransactionsParams.A00));
        return c64352vo;
    }

    public static void A04(GraphQlCallInput graphQlCallInput) {
        C06T.A00(graphQlCallInput.A00, AbstractC066106z.A00().toString(), "client_mutation_id");
    }

    public GraphQlQueryParamSet A08(Object obj) {
        GraphQlCallInput graphQlCallInput;
        if (this instanceof C45245Lab) {
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01((GraphQlCallInput) obj, "data");
            return graphQlQueryParamSetA0U;
        }
        if (this instanceof C45244Laa) {
            GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U2.A01((GraphQlCallInput) obj, "data");
            return graphQlQueryParamSetA0U2;
        }
        if (this instanceof LaZ) {
            GraphQlCallInput graphQlCallInput2 = (GraphQlCallInput) obj;
            A04(graphQlCallInput2);
            GraphQlQueryParamSet graphQlQueryParamSetA0U3 = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U3.A01(graphQlCallInput2, "data");
            return graphQlQueryParamSetA0U3;
        }
        if (this instanceof LaY) {
            GraphQlCallInput graphQlCallInput3 = (GraphQlCallInput) obj;
            if (graphQlCallInput3 == null) {
                return null;
            }
            A04(graphQlCallInput3);
            GraphQlQueryParamSet graphQlQueryParamSetA0U4 = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U4.A01(graphQlCallInput3, "input");
            return graphQlQueryParamSetA0U4;
        }
        if (this instanceof C45243LaX) {
            GraphQlCallInput graphQlCallInput4 = (GraphQlCallInput) obj;
            if (graphQlCallInput4 == null) {
                return null;
            }
            A04(graphQlCallInput4);
            GraphQlQueryParamSet graphQlQueryParamSetA0U5 = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U5.A01(graphQlCallInput4, "input");
            return graphQlQueryParamSetA0U5;
        }
        if (this instanceof C45242LaW) {
            GraphQlCallInput graphQlCallInput5 = (GraphQlCallInput) obj;
            if (graphQlCallInput5 == null) {
                return null;
            }
            A04(graphQlCallInput5);
            GraphQlQueryParamSet graphQlQueryParamSetA0U6 = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U6.A01(graphQlCallInput5, "input");
            return graphQlQueryParamSetA0U6;
        }
        if (!(this instanceof C45241LaV) || (graphQlCallInput = (GraphQlCallInput) obj) == null) {
            return null;
        }
        A04(graphQlCallInput);
        GraphQlQueryParamSet graphQlQueryParamSetA0U7 = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U7.A01(graphQlCallInput, "input");
        return graphQlQueryParamSetA0U7;
    }

    public C84783ws A09(Object obj) {
        int i;
        if (this instanceof C45247Lad) {
            AbstractC91064Mx abstractC91064Mx = (AbstractC91064Mx) obj;
            if (abstractC91064Mx == null) {
                throw AnonymousClass001.A0O();
            }
            C84783ws c84783ws = abstractC91064Mx.A0N;
            C24750yX.A0C(c84783ws);
            return c84783ws;
        }
        if (this instanceof C45250Lah) {
            C64352vo c64352voA00 = C64352vo.A00(109);
            c64352voA00.A08("transaction_id", ((FetchPaymentTransactionParams) obj).A01);
            return c64352voA00;
        }
        if (this instanceof C45251Lai) {
            FetchTransactionListParams fetchTransactionListParams = (FetchTransactionListParams) obj;
            MJ0 mj0 = fetchTransactionListParams.A01;
            int iOrdinal = mj0.ordinal();
            if (iOrdinal == 0) {
                i = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
            } else if (iOrdinal == 1) {
                i = 106;
            } else {
                if (iOrdinal != 2) {
                    throw AnonymousClass002.A05(mj0, "Unknown queryType seen ", AnonymousClass001.A0k());
                }
                i = MinidumpReader.MODULE_FULL_SIZE;
            }
            C64352vo c64352voA002 = C64352vo.A00(i);
            c64352voA002.A05(Integer.valueOf(fetchTransactionListParams.A00), "max_transactions");
            return c64352voA002;
        }
        if (this instanceof C46368Lxz) {
            return A03((FetchMoreTransactionsParams) obj, 107);
        }
        if (this instanceof C46367Lxy) {
            return A03((FetchMoreTransactionsParams) obj, 105);
        }
        if (this instanceof C46366Lxx) {
            return A03((FetchMoreTransactionsParams) obj, 103);
        }
        if (this instanceof C45253Lak) {
            C64352vo c64352voA003 = C64352vo.A00(102);
            c64352voA003.A07(AbstractC76793hO.A00(207), Double.valueOf(AbstractC36438HSt.A05(AppContext.A01())));
            return c64352voA003;
        }
        if (this instanceof C45249Laf) {
            return C64352vo.A00(((FetchPaymentRequestsParams) obj).A00 == MFS.INCOMING ? 99 : 100);
        }
        if (this instanceof C45248Lae) {
            C64352vo c64352voA004 = C64352vo.A00(101);
            c64352voA004.A08(TraceFieldType.RequestID, ((FetchPaymentRequestParams) obj).A00);
            return c64352voA004;
        }
        if (this instanceof C45245Lab) {
            A04((GraphQlCallInput) obj);
            return new C45422Ldf();
        }
        if (this instanceof C45244Laa) {
            A04((GraphQlCallInput) obj);
            return new C45421Lde();
        }
        if (this instanceof LaZ) {
            return new C45420Ldd();
        }
        if (this instanceof LaY) {
            return new C45418Ldb();
        }
        if (this instanceof C45243LaX) {
            return new C45417Lda();
        }
        if (this instanceof C45242LaW) {
            return new C45416LdZ();
        }
        if (this instanceof C45241LaV) {
            return new C45415LdY();
        }
        C45252Laj c45252Laj = (C45252Laj) this;
        String str = (String) obj;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C24750yX.A0G(str, 0);
        graphQlQueryParamSetA0U.A06("page_id", str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45513LfB.class, null, "FetchPageLoginDataQuery", null, "fbandroid", null, 1138841598, 0, 1016343336L, 1016343336L, false, true));
        ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) c45252Laj.A00.get()).Ax1();
        if (viewerContextAx1 != ViewerContext.A01 && viewerContextAx1.mIsPageContext) {
            viewerContextAx1 = (ViewerContext) c45252Laj.A02.get();
        }
        c84793wtA0F.A00 = viewerContextAx1;
        return c84793wtA0F.A0N;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    @Override // p000X.InterfaceC864040m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C864740u B5G(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        C84783ws c84783wsA09 = A09(obj);
        GraphQlQueryParamSet graphQlQueryParamSetA08 = A08(obj);
        if (graphQlQueryParamSetA08 == null) {
            graphQlQueryParamSetA08 = c84783wsA09.A00;
        }
        String str2 = c84783wsA09.A08;
        RequestPriority requestPriority = RequestPriority.INTERACTIVE;
        String string = Long.toString(C58482jf.A01(c84783wsA09.A07).getLegacyPersistIdForQueryNameHash(c84783wsA09.A0C));
        String strA01 = c84783wsA09.A01();
        String str3 = A09(obj).A01() != null ? "post" : "get";
        Integer num = C0RG.A01;
        C30261Mx c30261MxA00 = C1NK.A00(requestPriority, str2);
        boolean z4 = c84783wsA09.A0G;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C46962MYh c46962MYh = this instanceof Lag ? ((Lag) this).A00 : null;
        C02M.A07("%s.getParameterizedApiRequest", str2, 2001940997);
        if (strA01 != null) {
            try {
                z = strA01.isEmpty() ? false : true;
            } catch (Throwable th) {
                C02M.A00(2081000385);
                throw th;
            }
        }
        if (string != null) {
            z2 = string.equals(ConstantsKt.CAMERA_ID_FRONT) ? false : true;
        }
        if (!z) {
            z3 = z2;
        }
        C58472je c58472je = graphQlQueryParamSetA08.A00;
        C06T c06tA02 = c58472je.A01.A02();
        C06T c06t = c58472je.A00;
        if (c06t != null) {
            c06t.A0A(C06U.A00());
            c06tA02.A0I(c06t, !z3 ? "variables" : "query_params");
        }
        C06T.A00(c06tA02, str3, "method");
        if (z2) {
            C06T.A00(c06tA02, string, "query_id");
        } else if (z) {
            C06T.A00(c06tA02, strA01, "client_doc_id");
        }
        C06T.A00(c06tA02, str2, "query_name");
        Integer num2 = C0RG.A0C;
        if (z4) {
            C06T.A00(c06tA02, "true", "strip_defaults");
        }
        C06T.A00(c06tA02, "true", "strip_nulls");
        if (C18960nH.A01.BYv(3)) {
            String str4 = null;
            String str5 = null;
            C0n4 c0n4 = null;
            Object objA0E = null;
            Object objA0E2 = null;
            String str6 = null;
            for (int i = 0; i < c06tA02.A00; i++) {
                String strA0G = c06tA02.A0G(i);
                switch (strA0G.hashCode()) {
                    case -1166654478:
                        if (strA0G.equals("query_id")) {
                            objA0E = c06tA02.A0E(i);
                            str4 = strA0G;
                            continue;
                        }
                    case -82477705:
                        str = "variables";
                        break;
                    case 137592950:
                        if (strA0G.equals("client_doc_id")) {
                            objA0E2 = c06tA02.A0E(i);
                            str5 = strA0G;
                        } else {
                            continue;
                        }
                    case 1491856605:
                        str = "query_params";
                        break;
                    default:
                        continue;
                }
                if (strA0G.equals(str)) {
                    c0n4 = (C0n4) c06tA02.A0E(i);
                    str6 = strA0G;
                }
            }
            if (str4 != null && objA0E != null && str5 != null && objA0E2 != null && str6 != null && c0n4 != null) {
                try {
                    StringWriter stringWriter = new StringWriter();
                    c0n4.A0B(stringWriter);
                    stringWriter.toString();
                } catch (IOException e) {
                    AbstractC19000nL.A04("GraphQLProtocolHelper", "Failed to encode query parameters for GraphiQL link", e);
                }
            }
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, str2);
        c864640tA0G.A0F = "graphql";
        c864640tA0G.A01 = c06tA02;
        c864640tA0G.A05 = null;
        c864640tA0G.A06 = num2;
        c864640tA0G.A08 = num;
        c864640tA0G.A0I = immutableListM410of;
        c864640tA0G.A0Z = c30261MxA00;
        c864640tA0G.A04 = EnumC61472qa.A09;
        if (c46962MYh != null) {
            if (c46962MYh.A01) {
                c864640tA0G.A0P = true;
            }
            String str7 = c46962MYh.A00;
            if (!TextUtils.isEmpty(str7)) {
                c864640tA0G.A0F = AbstractC10760Rg.A0Z(str7, c864640tA0G.A0F);
            }
        }
        C864740u c864740uA01 = c864640tA0G.A01();
        C02M.A00(-1166729862);
        return c864740uA01;
    }

    @Override // p000X.InterfaceC93664a3
    public final C864740u BAG(Object obj) {
        return B5G(obj);
    }
}
