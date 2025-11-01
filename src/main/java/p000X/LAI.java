package p000X;

import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.interfaces.TreeJsonSerializer;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.protocol.theme.Themeable;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsParams;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsResult;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListParams;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListResult;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class LAI extends LAF {
    public static final String __redex_internal_original_name = "GraphServicesApiMethod";
    public final C47P A00;
    public final boolean A01;

    public LAI(C5R9 c5r9, C47P c47p) {
        this(c5r9, c47p, false);
    }

    public static C79183m8 A05(String str) {
        C18960nH.A0G(C45252Laj.__redex_internal_original_name, str);
        return new C79183m8(new ApiErrorResult(EnumC125885wC.API_EC_DOMAIN, str, null, null, null, null, null, null, 1, 0, true));
    }

    public static void A06(AbstractC78133k5 abstractC78133k5, C47P c47p) throws IOException {
        ImmutableList immutableListM410of;
        String strA1q = abstractC78133k5.A1q();
        if ("error".equals(strA1q)) {
            immutableListM410of = ImmutableList.m411of(c47p.A0B(abstractC78133k5, GraphQLError.class));
        } else if ("errors".equals(strA1q)) {
            A07(abstractC78133k5, EnumC39391nP.A05);
            abstractC78133k5.A22();
            ImmutableList.Builder builder = ImmutableList.builder();
            while (abstractC78133k5.A19() != EnumC39391nP.A01) {
                builder.add(c47p.A0B(abstractC78133k5, GraphQLError.class));
                abstractC78133k5.A22();
            }
            immutableListM410of = builder.build();
        } else {
            immutableListM410of = ImmutableList.m410of();
        }
        if (!immutableListM410of.isEmpty()) {
            throw AbstractC47156MdK.A00((GraphQLError) C18N.A0p(immutableListM410of));
        }
    }

    public static void A07(AbstractC78133k5 abstractC78133k5, EnumC39391nP... enumC39391nPArr) throws IOException {
        boolean z = true;
        for (EnumC39391nP enumC39391nP : enumC39391nPArr) {
            if (abstractC78133k5.A19() == enumC39391nP) {
                z = false;
            }
        }
        if (z) {
            Joiner joinerM405on = Joiner.m405on(',');
            throw AnonymousClass001.A0H(AbstractC10760Rg.A0x("Expected token(s) ", new Joiner.C03991(joinerM405on, joinerM405on, StrictModeDI.empty).join(Arrays.asList(enumC39391nPArr)), " but found ", AbstractC53796QbS.A00(abstractC78133k5)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x017b A[PHI: r5
      0x017b: PHI (r5v12 X.Lac) = 
      (r5v9 X.Lac)
      (r5v9 X.Lac)
      (r5v9 X.Lac)
      (r5v11 X.Lac)
      (r5v11 X.Lac)
      (r5v11 X.Lac)
      (r5v15 X.Lac)
      (r5v15 X.Lac)
      (r5v15 X.Lac)
     binds: [B:246:0x014c, B:248:0x0161, B:250:0x016a, B:237:0x0114, B:239:0x0129, B:241:0x0132, B:226:0x00d8, B:228:0x00ed, B:230:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0A(Object obj, Object obj2) throws C79183m8 {
        HT4 ht4A0F;
        int i;
        int i2;
        AbstractC45246Lac abstractC45246Lac;
        C58462jc c58462jcA0K;
        TreeJNI treeJNIA0S;
        ImmutableList immutableListA1J;
        boolean booleanValue;
        C58462jc c58462jcA0K2;
        TreeJNI treeJNIA0S2;
        C58462jc c58462jcA0K3;
        TreeJNI treeJNIA0S3;
        FetchPaymentRequestsResult fetchPaymentRequestsResult;
        C58462jc c58462jcA0K4;
        TreeJNI treeJNIA0S4;
        ImmutableList immutableListM410of;
        Class<C58462jc> cls;
        int i3;
        if (!(this instanceof C45247Lad)) {
            if (this instanceof C45250Lah) {
                C45250Lah c45250Lah = (C45250Lah) this;
                C58462jc c58462jc = (C58462jc) obj2;
                if (c58462jc != null) {
                    return c45250Lah.A00.A00(c58462jc);
                }
                return null;
            }
            if (!(this instanceof C45251Lai)) {
                if (this instanceof C46368Lxz) {
                    abstractC45246Lac = (AbstractC45246Lac) this;
                    HT4 ht4 = (HT4) obj2;
                    if (ht4 == null || (c58462jcA0K3 = C18N.A0K(AbstractC165607oQ.A0F(ht4, C58462jc.class, -50854811), 178712204, 445103986)) == null || (treeJNIA0S3 = c58462jcA0K3.A0S(C58462jc.class, -33490459)) == null) {
                        immutableListA1J = null;
                        booleanValue = false;
                    } else {
                        immutableListA1J = c58462jcA0K3.A1J(1899957318);
                        booleanValue = treeJNIA0S3.getBooleanValue(-1575811850);
                    }
                } else if (this instanceof C46367Lxy) {
                    abstractC45246Lac = (AbstractC45246Lac) this;
                    HT4 ht42 = (HT4) obj2;
                    if (ht42 != null && (c58462jcA0K2 = C18N.A0K(AbstractC165607oQ.A0F(ht42, C58462jc.class, -1266852547), 709061522, 490557079)) != null && (treeJNIA0S2 = c58462jcA0K2.A0S(C58462jc.class, 237155367)) != null) {
                        immutableListA1J = c58462jcA0K2.A1J(1899957318);
                        booleanValue = treeJNIA0S2.getBooleanValue(-1575811850);
                    }
                } else if (this instanceof C46366Lxx) {
                    abstractC45246Lac = (AbstractC45246Lac) this;
                    HT4 ht43 = (HT4) obj2;
                    if (ht43 != null && (c58462jcA0K = C18N.A0K(AbstractC165607oQ.A0F(ht43, C58462jc.class, -944550653), 452086327, -1751950499)) != null && (treeJNIA0S = c58462jcA0K.A0S(C58462jc.class, -2130590609)) != null) {
                        immutableListA1J = c58462jcA0K.A1J(1899957318);
                        booleanValue = treeJNIA0S.getBooleanValue(-1575811850);
                    }
                } else if (this instanceof C45253Lak) {
                    C45253Lak c45253Lak = (C45253Lak) this;
                    HT4 ht44 = (HT4) obj2;
                    if (ht44 == null) {
                        return new Themeable();
                    }
                    C58462jc c58462jcA0K5 = C18N.A0K(ht44, 1432887287, 1165037182);
                    if (c58462jcA0K5 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C0M4 c0m4 = c45253Lak.A00.A00;
                    if (C18N.A1X(AbstractC44812L6r.A0e(((C182898j8) c0m4.get()).A00), 36312651412215170L)) {
                        C4GG c4ggA0T = AbstractC36440HSv.A0T(c58462jcA0K5, C58462jc.class, 1768835993, -1506330176);
                        C24750yX.A0C(c4ggA0T);
                        while (c4ggA0T.hasNext()) {
                            HT4 ht45 = (HT4) AbstractC93734aB.A0V(c4ggA0T).A0K(1487523771, C45679LiL.class, -729054228);
                            C24750yX.A0C(ht45);
                            TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("MessengerPayTheme", C64Z.class, -685673103);
                            treeBuilderJNI.setString("name", ht45.A0t(549057345));
                            if (ht45.A0t(-1673010266) != null && ht45.A0t(344100884) != null) {
                                ImmutableList immutableListM412of = ImmutableList.m412of((Object) C45253Lak.A00(AbstractC22351AkC.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), ht45.A0t(-1673010266)), (Object) C45253Lak.A00("SEND_VIEW", ht45.A0t(344100884)));
                                C24750yX.A0C(immutableListM412of);
                                TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("MessengerPayThemeToAssetsConnection", C64Z.class, -887331541);
                                treeBuilderJNI2.setTreeList("nodes", (Iterable) immutableListM412of);
                                treeBuilderJNI.setTree("assets", treeBuilderJNI2.getResult(C58462jc.class, -887331541));
                                arrayListA0t.add(treeBuilderJNI.getResult(C45908LmE.class, -685673103));
                            }
                        }
                    } else {
                        arrayListA0t.addAll(c58462jcA0K5.A0c(1560076328, C45908LmE.class, -685673103));
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    if (C18N.A1X(AbstractC44812L6r.A0e(((C182898j8) c0m4.get()).A00), 36312651413722504L)) {
                        C4GG c4ggA0e = C18N.A0e(c58462jcA0K5.A1K(681830889, 419583788));
                        while (c4ggA0e.hasNext()) {
                            arrayListA0t2.add(AbstractC93734aB.A0V(c4ggA0e).A0K(-911303064, LiK.class, -729949556));
                        }
                    }
                    ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
                    ImmutableList immutableListA0d2 = C18N.A0d(arrayListA0t2);
                    Themeable themeable = new Themeable();
                    themeable.A01 = immutableListA0d;
                    themeable.A00 = immutableListA0d2;
                    fetchPaymentRequestsResult = themeable;
                } else if (this instanceof C45249Laf) {
                    HT4 ht46 = (HT4) obj2;
                    if (((FetchPaymentRequestsParams) obj).A00 == MFS.INCOMING) {
                        ht4A0F = AbstractC165607oQ.A0F(ht46, C58462jc.class, -313609032);
                        i = 862486696;
                        i2 = -956314054;
                    } else {
                        ht4A0F = AbstractC165607oQ.A0F(ht46, C58462jc.class, -1854929840);
                        i = 1373179092;
                        i2 = -1808626944;
                    }
                    HT4 ht4A0J = C18N.A0J(ht4A0F, C58462jc.class, i2, i);
                    ImmutableList immutableListM410of2 = ht4A0J == null ? ImmutableList.m410of() : ht4A0J.A0a(-928754971, C45918LmQ.class);
                    ArrayList arrayListA0u = AnonymousClass001.A0u(immutableListM410of2.size());
                    C4GG it = immutableListM410of2.iterator();
                    while (it.hasNext()) {
                        AbstractC93734aB.A1a(arrayListA0u, it);
                    }
                    FetchPaymentRequestsResult fetchPaymentRequestsResult2 = new FetchPaymentRequestsResult();
                    fetchPaymentRequestsResult2.A00 = arrayListA0u;
                    fetchPaymentRequestsResult = fetchPaymentRequestsResult2;
                } else if (!(this instanceof C45248Lae) && !(this instanceof C45245Lab) && !(this instanceof C45244Laa) && !(this instanceof LaZ) && !(this instanceof LaY) && !(this instanceof C45243LaX) && !(this instanceof C45242LaW) && !(this instanceof C45241LaV)) {
                    C45252Laj c45252Laj = (C45252Laj) this;
                    String str = (String) obj;
                    HT4 ht47 = (HT4) obj2;
                    ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) c45252Laj.A00.get()).Ax1();
                    ViewerContext viewerContext = ViewerContext.A01;
                    if (viewerContextAx1 != viewerContext && viewerContextAx1.mIsPageContext) {
                        viewerContextAx1 = (ViewerContext) c45252Laj.A02.get();
                    }
                    if (viewerContextAx1 == viewerContext) {
                        throw A05("Invalid response: page admin viewer context is null.");
                    }
                    if (ht47 == null) {
                        throw A05("Invalid response: empty response.");
                    }
                    if (ht47.A0U(Lf9.class, -1207781380) == null || AbstractC36435HSq.A1J(ht47.A0U(Lf9.class, -1207781380)) == null || ((HT4) ht47.A0U(Lf9.class, -1207781380)).A0L(687788958, C45511Lf8.class, -2035790650) == null || C18N.A0J((HT4) ht47.A0U(Lf9.class, -1207781380), C45511Lf8.class, 687788958, -2035790650).A0t(-1938933922) == null) {
                        throw A05("Invalid response: page access token fetch failed.");
                    }
                    if (ht47.A0L(-2085467097, C45512LfA.class, 1915215) == null || C18N.A0J(ht47, C45512LfA.class, -2085467097, 1915215).A0t(601564825) == null) {
                        throw A05("Invalid response: user storage key fetch failed.");
                    }
                    return new AuthenticationResultImpl(new FacebookCredentials(str, C18N.A0J((HT4) ht47.A0U(Lf9.class, -1207781380), C45511Lf8.class, 687788958, -2035790650).A0t(-1938933922), viewerContextAx1.mUserId, viewerContextAx1.mAuthToken, C18N.A1X(C18N.A0N(c45252Laj.A01), 18298927209520154L) ? viewerContextAx1.mSessionCookiesString : null, null, null, null, viewerContextAx1.A00, false), TriState.UNSET, str, "", C18N.A0J(ht47, C45512LfA.class, -2085467097, 1915215).A0t(601564825), "");
                }
                return abstractC45246Lac.A0B(immutableListA1J, booleanValue);
            }
            C45251Lai c45251Lai = (C45251Lai) this;
            MJ0 mj0 = ((FetchTransactionListParams) obj).A01;
            int iOrdinal = mj0.ordinal();
            boolean z = true;
            if (iOrdinal == 0) {
                c58462jcA0K4 = C18N.A0K(AbstractC165607oQ.A0F((HT4) obj2, C58462jc.class, 303591974), 452086327, 1565098324);
                if (c58462jcA0K4 != null) {
                    treeJNIA0S4 = c58462jcA0K4.A0S(C58462jc.class, -1261893755);
                    if (treeJNIA0S4 != null) {
                    }
                }
                immutableListM410of = ImmutableList.m410of();
                FetchTransactionListResult fetchTransactionListResult = new FetchTransactionListResult();
                fetchTransactionListResult.A00 = immutableListM410of;
                fetchTransactionListResult.A01 = z;
                fetchPaymentRequestsResult = fetchTransactionListResult;
            } else if (iOrdinal == 1) {
                cls = C58462jc.class;
                c58462jcA0K4 = C18N.A0K(AbstractC165607oQ.A0F((HT4) obj2, cls, -1979301956), 709061522, 1510970252);
                if (c58462jcA0K4 != null) {
                    i3 = 756367778;
                    treeJNIA0S4 = c58462jcA0K4.A0S(cls, i3);
                    if (treeJNIA0S4 != null) {
                    }
                }
                immutableListM410of = ImmutableList.m410of();
                FetchTransactionListResult fetchTransactionListResult2 = new FetchTransactionListResult();
                fetchTransactionListResult2.A00 = immutableListM410of;
                fetchTransactionListResult2.A01 = z;
                fetchPaymentRequestsResult = fetchTransactionListResult2;
            } else {
                if (iOrdinal != 2) {
                    throw AnonymousClass002.A05(mj0, "Unknown queryType seen ", AnonymousClass001.A0k());
                }
                cls = C58462jc.class;
                c58462jcA0K4 = C18N.A0K(AbstractC165607oQ.A0F((HT4) obj2, cls, 702876128), 178712204, 2144708897);
                if (c58462jcA0K4 != null) {
                    i3 = 574857635;
                    treeJNIA0S4 = c58462jcA0K4.A0S(cls, i3);
                    if (treeJNIA0S4 != null) {
                        ImmutableList immutableListA1J2 = c58462jcA0K4.A1J(1899957318);
                        boolean booleanValue2 = treeJNIA0S4.getBooleanValue(-1575811850);
                        if (immutableListA1J2 != null) {
                            MXQ mxq = c45251Lai.A00;
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            C4GG it2 = immutableListA1J2.iterator();
                            while (it2.hasNext()) {
                                PaymentTransaction paymentTransactionA00 = mxq.A00(ECF.A0S(it2));
                                if (paymentTransactionA00 != null) {
                                    builderA0x.add((Object) paymentTransactionA00);
                                }
                            }
                            immutableListM410of = builderA0x.build();
                            z = !booleanValue2;
                        }
                        FetchTransactionListResult fetchTransactionListResult22 = new FetchTransactionListResult();
                        fetchTransactionListResult22.A00 = immutableListM410of;
                        fetchTransactionListResult22.A01 = z;
                        fetchPaymentRequestsResult = fetchTransactionListResult22;
                    }
                }
                immutableListM410of = ImmutableList.m410of();
                FetchTransactionListResult fetchTransactionListResult222 = new FetchTransactionListResult();
                fetchTransactionListResult222.A00 = immutableListM410of;
                fetchTransactionListResult222.A01 = z;
                fetchPaymentRequestsResult = fetchTransactionListResult222;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return fetchPaymentRequestsResult;
        }
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0016  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object BAm(C867842a c867842a, Object obj) throws IOException {
        boolean z;
        C84783ws c84783wsA09 = A09(obj);
        Class cls = c84783wsA09.A05;
        if (cls != null) {
            z = c84783wsA09.A03 != 0;
        }
        Preconditions.checkState(z);
        AbstractC78133k5 abstractC78133k5A00 = c867842a.A00();
        C47P c47p = this.A00;
        EnumC39391nP enumC39391nPA19 = abstractC78133k5A00.A19();
        EnumC39391nP enumC39391nP = EnumC39391nP.A03;
        if (enumC39391nPA19 != enumC39391nP) {
            if (enumC39391nPA19 == null) {
                abstractC78133k5A00.A22();
            }
            A07(abstractC78133k5A00, EnumC39391nP.A06);
            enumC39391nPA19 = abstractC78133k5A00.A22();
            A07(abstractC78133k5A00, enumC39391nP, EnumC39391nP.A02);
        }
        String strA1q = abstractC78133k5A00.A1q();
        if (enumC39391nPA19 == enumC39391nP) {
            abstractC78133k5A00.A22();
        }
        A06(abstractC78133k5A00, c47p);
        Preconditions.checkArgument("data".equals(strA1q), AbstractC10760Rg.A0Z("Unexpected field ", strA1q));
        EnumC39391nP enumC39391nPA192 = abstractC78133k5A00.A19();
        if (enumC39391nPA192 != EnumC39391nP.A09) {
            Preconditions.checkArgument(enumC39391nPA192 == EnumC39391nP.A06);
            String string = abstractC78133k5A00.A1B().toString();
            if (this.A01 && abstractC78133k5A00.A19() == null) {
                abstractC78133k5A00.A22();
                if (abstractC78133k5A00.A19() == enumC39391nP) {
                    A06(abstractC78133k5A00, c47p);
                }
            }
            boolean z2 = !(c84783wsA09 instanceof C84803wu);
            try {
                TreeJsonSerializer treeJsonSerializerA03 = C58482jf.A03(c84783wsA09.A07);
                String str = z2 ? "Query" : "Mutation";
                long j = c84783wsA09.A03;
                int i = c84783wsA09.A02;
                TreeJNI treeJNI = (TreeJNI) treeJsonSerializerA03.deserializeFromJson(str, j, cls, i, string);
                if (treeJNI != null) {
                    TreeJNI tree = treeJNI;
                    if (!c84783wsA09.A0A) {
                        String str2 = c84783wsA09.A06;
                        Tree.FieldType fieldType = treeJNI.getFieldType(str2);
                        int iOrdinal = fieldType.ordinal();
                        if (iOrdinal == 12) {
                            tree = treeJNI.getTree(str2, cls, i);
                        } else if (iOrdinal == 13) {
                            tree = treeJNI.getTreeList(str2, cls, i);
                        } else if (iOrdinal != 0) {
                            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(fieldType, "Unexpected query root type ", AnonymousClass001.A0k()));
                        }
                    }
                    return A0A(obj, tree);
                }
            } catch (IOException e) {
                throw new IOException(StringFormatUtil.formatStrLocaleSafe("Unable to deserialize response for query %s", c84783wsA09.A08), e);
            }
        }
        return null;
    }

    public LAI(C5R9 c5r9, C47P c47p, boolean z) {
        super(c5r9);
        this.A00 = c47p;
        this.A01 = z;
    }
}
