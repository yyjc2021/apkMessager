package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.business.plugins.suggestedreply.settings.mesettings.SuggestedReplySettingsActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;

/* loaded from: classes8.dex */
public final class IU7 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JXV A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JVE A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ReplyEntry A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public IU7() {
        super("SuggestedReplyBottomSheetContent");
    }

    public static AnonymousClass271 A05(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, C41681s6 c41681s6, C89744Gn c89744Gn, MigColorScheme migColorScheme, String str, int i) {
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2P(migColorScheme.B7P());
        AbstractC165617oR.A16(c2ggA05, enumC34131dQ, c45761zk);
        c2ggA05.A1t(AnonymousClass277.END, 12.0f);
        c2ggA05.A0L();
        C1GB c1gbA0E = AbstractC22352AkD.A0E(c2ggA05);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0P();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        anonymousClass273A01.A1t(anonymousClass277, 8.0f);
        anonymousClass273A01.A1s(anonymousClass277, 8.0f);
        anonymousClass273A01.A2P(c1gbA0E);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2h(i);
        c2heA05.A2U();
        c2heA05.A2d();
        c26uA01.A2O(c2heA05);
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, str, 0);
        c2heA0h.A2V();
        c2heA0h.A2c();
        c26uA01.A2O(c2heA0h);
        anonymousClass273A01.A2O(c26uA01);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A1a(c89744Gn);
        anonymousClass273A01.A2A(c41681s6.A0C.getString(i));
        return anonymousClass273A01.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String str;
        switch (c89744Gn.A01) {
            case -1979093154:
                ((IU7) c89744Gn.A00.A01).A02.A00(true, C0RG.A01);
                return null;
            case -1162605816:
                IU7 iu7 = (IU7) c89744Gn.A00.A01;
                FbUserSession fbUserSession = iu7.A00;
                JVE jve = iu7.A02;
                JXV jxv = iu7.A01;
                jve.A00(true, C0RG.A00);
                jxv.A02(fbUserSession, "good_suggestion");
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 417264751:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                IU7 iu72 = (IU7) c4aq;
                FbUserSession fbUserSession2 = iu72.A00;
                JVE jve2 = iu72.A02;
                JXV jxv2 = iu72.A01;
                ReplyEntry replyEntry = iu72.A03;
                jve2.A00(false, C0RG.A0j);
                Context context = c41681s6.A0C;
                Intent intentA0E = C18N.A0E(context, SuggestedReplySettingsActivity.class);
                intentA0E.putExtra("settings_entrypoint", EnumC40056IzW.MINI_MENU);
                EnumC39794Iv1 enumC39794Iv1 = replyEntry.A01;
                C0OO.A00(enumC39794Iv1);
                int iOrdinal = enumC39794Iv1.ordinal();
                if (iOrdinal == 2 || iOrdinal == 3) {
                    str = "sayt";
                } else {
                    if (iOrdinal != 1 && iOrdinal != 0) {
                        throw AnonymousClass002.A05(enumC39794Iv1, "Unknown reply typle value: ", AnonymousClass001.A0k());
                    }
                    str = "suggested_reply";
                }
                intentA0E.putExtra(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, str);
                AbstractC10200Or.A09(context, intentA0E);
                C62112rg c62112rgA0A = C18O.A0A(jxv2.A01(), "biim_smart_suggestions_business_control_menu_mini_entry_button_click");
                if (c62112rgA0A.isSampled()) {
                    AbstractC36436HSr.A1I(c62112rgA0A);
                    AbstractC36439HSu.A1H(new C37686Huz(), c62112rgA0A, fbUserSession2);
                    JXV.A00(c62112rgA0A, jxv2);
                    return null;
                }
                return null;
            case 1542597488:
                IU7 iu73 = (IU7) c89744Gn.A00.A01;
                FbUserSession fbUserSession3 = iu73.A00;
                ReplyEntry replyEntry2 = iu73.A03;
                JVE jve3 = iu73.A02;
                JXV jxv3 = iu73.A01;
                C41736Jmh c41736Jmh = (C41736Jmh) AbstractC272018e.A05(115325);
                jve3.A00(true, C0RG.A0Y);
                JLU jlu = new JLU(c41736Jmh);
                JLW jlw = (JLW) AbstractC272018e.A05(115324);
                String str2 = ((FbUserSessionImpl) fbUserSession3).A00;
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "page_id");
                C06T.A00(c06tA0Q, 7, "snooze_duration_days");
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "SUGGESTED_REPLY", "suggestion_type");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C38109I7y.class, "SuggestedReplySnoozeConfigMutation", null, "input", "fbandroid", 2115778689, 384, 3440573954L, 3440573954L, false, true));
                C5LB c5lbA0b = AbstractC36439HSu.A0b(jlw.A00);
                C1OB c1obA02 = C1O9.A02(fbUserSession3);
                AbstractC93734aB.A1N(c99824lLA02, 367103207806489L);
                c5lbA0b.A04(new C37820Hy2(jlu, jlw, 5), AbstractC119455kA.A00(c1obA02.A04(c99824lLA02)), "snooze_suggested_reply_config_mutation");
                EnumC39794Iv1 enumC39794Iv12 = replyEntry2.A01;
                C62112rg c62112rgA0A2 = C18O.A0A(jxv3.A01(), "biim_smart_suggestions_suggested_replies_snooze");
                EnumC56828SXq enumC56828SXq = (enumC39794Iv12 == null || enumC39794Iv12 != EnumC39794Iv1.A02) ? jxv3 instanceof IYA ? EnumC56828SXq.SUGGESTED_REPLY : EnumC56828SXq.SUGGEST_AS_YOU_TYPE : EnumC56828SXq.BIIM_GENAI_SUGGESTED_REPLY;
                if (c62112rgA0A2.isSampled()) {
                    AbstractC36436HSr.A1I(c62112rgA0A2);
                    C37693Hv6 c37693Hv6 = new C37693Hv6();
                    c37693Hv6.A06("snooze_duration_days", 7L);
                    c62112rgA0A2.A7h(c37693Hv6, "event_data");
                    c62112rgA0A2.A6X("page_id", C18O.A0c(str2));
                    c62112rgA0A2.A5q(enumC56828SXq, "suggestion_type");
                    c62112rgA0A2.Beo();
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A04;
        ReplyEntry replyEntry = this.A03;
        C45761zk c45761zk = (C45761zk) AbstractC22354AkF.A0u();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0s(8.0f);
        if (replyEntry.A01 == EnumC39794Iv1.A02) {
            c26uA01.A2P(A05(EnumC34131dQ.A4F, c45761zk, c41681s6, c41681s6.A0E(IU7.class, "SuggestedReplyBottomSheetContent", -1162605816), migColorScheme, "", 2132033713));
            c26uA01.A2P(A05(EnumC34131dQ.A4E, c45761zk, c41681s6, c41681s6.A0E(IU7.class, "SuggestedReplyBottomSheetContent", -1979093154), migColorScheme, "", 2132033712));
        }
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A22;
        Context context = c41681s6.A0C;
        c26uA01.A2P(A05(enumC34131dQ, c45761zk, c41681s6, c41681s6.A0E(IU7.class, "SuggestedReplyBottomSheetContent", 1542597488), migColorScheme, C18O.A0f(context, String.valueOf(7), 2132033710), 2132033711));
        return AbstractC165607oQ.A0X(c26uA01, A05(EnumC34131dQ.A6h, c45761zk, c41681s6, c41681s6.A0E(IU7.class, "SuggestedReplyBottomSheetContent", 417264751), migColorScheme, context.getString(2132033708), 2132033709));
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A04, this.A03, this.A01};
    }
}
