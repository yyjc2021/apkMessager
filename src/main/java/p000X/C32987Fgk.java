package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseAttachmentModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseButtonModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fgk */
/* loaded from: classes7.dex */
public final class C32987Fgk {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public EDM A05;
    public String A06;
    public String A07;

    /* JADX WARN: Removed duplicated region for block: B:88:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AutomatedResponseCustomQuestionModel A00(C31228EjA c31228EjA, int i) {
        AutomatedResponseAttachmentModel automatedResponseAttachmentModel;
        boolean z;
        String strA0m;
        String strA0o;
        C24750yX.A0G(c31228EjA, 0);
        ImmutableList.m410of();
        HT4 ht4A0J = C18N.A0J(c31228EjA, C31227Ej9.class, -1709612900, -1827766910);
        if (ht4A0J == null || (strA0m = ht4A0J.A0m()) == null || strA0m.length() == 0 || (strA0o = ht4A0J.A0o()) == null || strA0o.length() == 0 || ht4A0J.A0u(GraphQLStringDefUtil.A00(), "GraphQLPageContentEditorAttachment") == null || ht4A0J.A0t(-290474766) == null) {
            automatedResponseAttachmentModel = null;
        } else {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strValueOf = String.valueOf(ht4A0J.A0u(GraphQLStringDefUtil.A00(), "GraphQLPageContentEditorAttachment"));
            C2N6.A07(strValueOf, "type");
            String strValueOf2 = String.valueOf(ht4A0J.A0o());
            C2N6.A07(strValueOf2, "url");
            String strValueOf3 = String.valueOf(ht4A0J.A0t(-290474766));
            HashSet hashSetA0m = ECJ.A0m(strValueOf3, "className", hashSetA0x, hashSetA0x);
            String strA0m2 = ht4A0J.A0m();
            automatedResponseAttachmentModel = new AutomatedResponseAttachmentModel();
            automatedResponseAttachmentModel.A00 = strValueOf3;
            automatedResponseAttachmentModel.A01 = strA0m2;
            C2N6.A07(strValueOf, "type");
            automatedResponseAttachmentModel.A02 = strValueOf;
            C2N6.A07(strValueOf2, "url");
            automatedResponseAttachmentModel.A03 = strValueOf2;
            automatedResponseAttachmentModel.A04 = Collections.unmodifiableSet(hashSetA0m);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c31228EjA, C31226Ej8.class, 1676273057, 1899667056);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableListA0x);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
            HashSet hashSetA0x2 = AnonymousClass001.A0x();
            String strA0t = ht4A0V.A0t(951530617);
            String str = "";
            if (strA0t == null) {
                strA0t = "";
            }
            C2N6.A07(strA0t, "content");
            EnumC32477FLv enumC32477FLv = EnumC32477FLv.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
            EnumC32477FLv enumC32477FLv2 = (EnumC32477FLv) ht4A0V.A0g(enumC32477FLv);
            if (enumC32477FLv2 == null) {
                enumC32477FLv2 = enumC32477FLv;
            }
            HashSet hashSetA0m2 = ECJ.A0m(enumC32477FLv2, "type", hashSetA0x2, hashSetA0x2);
            String strA0o2 = ht4A0V.A0o();
            if (strA0o2 != null) {
                str = strA0o2;
            }
            AutomatedResponseButtonModel automatedResponseButtonModel = new AutomatedResponseButtonModel();
            C2N6.A07(strA0t, "content");
            automatedResponseButtonModel.A01 = strA0t;
            automatedResponseButtonModel.A00 = enumC32477FLv2;
            automatedResponseButtonModel.A02 = str;
            automatedResponseButtonModel.A03 = Collections.unmodifiableSet(hashSetA0m2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) automatedResponseButtonModel);
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        String strA0t2 = c31228EjA.A0t(-303550220);
        if (strA0t2 == null) {
            strA0t2 = "";
        }
        C2N6.A07(strA0t2, "question");
        String strA0t3 = c31228EjA.A0t(2117091065);
        String str2 = strA0t3 != null ? strA0t3 : "";
        if (c31228EjA.hasFieldValue(-1083124733)) {
            z = c31228EjA.getBooleanValue(-1083124733);
        }
        return new AutomatedResponseCustomQuestionModel(automatedResponseAttachmentModel, immutableListA01, strA0t2, str2, i, z);
    }

    public final void A01(String str) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        String str2 = this.A07;
        C24750yX.A0G(str2, 0);
        graphQlQueryParamSetA0U.A06("page_id", str2);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31219Ej1.class, null, "BusinessInboxCustomFAQsQuery", null, "fbandroid", null, 1943526481, 0, 4174542395L, 4174542395L, false, true));
        C1OB c1obA02 = C1O9.A02(this.A01);
        AbstractC93734aB.A1N(c84793wtA0F, 367103207806489L);
        SettableFuture settableFutureA06 = c1obA02.A06(c84793wtA0F);
        this.A06 = "in_progress";
        C273418w.A0J(this.A02, new H8G(str, this, 3), settableFutureA06);
    }
}
