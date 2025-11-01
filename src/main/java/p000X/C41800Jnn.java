package p000X;

import android.app.Dialog;
import android.content.Context;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.rapidreporting.model.DialogConfig;
import com.facebook.rapidreporting.model.DialogStateData;
import com.facebook.rapidreporting.model.Tag;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jnn */
/* loaded from: classes8.dex */
public final class C41800Jnn {
    public Context A00;
    public FbUserSession A01;
    public C4FJ A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public InterfaceC76673fl A09;
    public DialogStateData A0A;
    public J5G A0B;
    public DialogInterfaceOnDismissListenerC42099JvS A0C;
    public InterfaceC12750aj A0D;

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:337:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x09ca  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0a01  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:521:0x0a3f -> B:510:0x09c8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00() {
        /*
            Method dump skipped, instructions count: 3106
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C41800Jnn.A00():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(Context context, FbUserSession fbUserSession, EnumC39839Ivk enumC39839Ivk, C41800Jnn c41800Jnn) {
        C5LB c5lbA0b;
        EnumC39825IvW enumC39825IvW;
        ListenableFuture listenableFutureA03;
        Object hxi;
        String str;
        HashMap mapA0w;
        String str2;
        String str3;
        SettableFuture settableFutureA00;
        int i;
        String str4;
        InterfaceC44460Kx2 interfaceC44460Kx2;
        DialogStateData dialogStateData = c41800Jnn.A0A;
        if (dialogStateData == null) {
            C18N.A0I(c41800Jnn.A03).DBI("RapidReportingDialogController", "mDialogStateData is null in setupViewState in BottomSheetController");
        }
        c41800Jnn.A00 = context;
        EnumC39839Ivk enumC39839Ivk2 = dialogStateData.A04;
        DialogInterfaceOnDismissListenerC42099JvS dialogInterfaceOnDismissListenerC42099JvS = c41800Jnn.A0C;
        Dialog dialog = dialogInterfaceOnDismissListenerC42099JvS.A00;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            dialogInterfaceOnDismissListenerC42099JvS.A00.dismiss();
            dialogInterfaceOnDismissListenerC42099JvS.A00 = null;
        }
        C0M4 c0m4 = c41800Jnn.A05;
        if (((C40826JUd) c0m4.get()).A09 != null) {
            C40826JUd c40826JUd = (C40826JUd) c0m4.get();
            C40826JUd.A00(c40826JUd, C0RG.A0C);
            c40826JUd.A09 = null;
        }
        DialogStateData dialogStateData2 = c41800Jnn.A0A;
        dialogStateData2.A04 = enumC39839Ivk;
        if (enumC39839Ivk == EnumC39839Ivk.CONFIRMATION) {
            dialogStateData2.A0C = true;
        }
        C0M4 c0m42 = c41800Jnn.A06;
        AbstractC36439HSu.A0b(((JX0) c0m42.get()).A02).A02();
        C0M4 c0m43 = c41800Jnn.A04;
        c0m43.get();
        Iterator<E> it = ImmutableSet.A08(c41800Jnn.A0A.A0K).iterator();
        while (it.hasNext()) {
            it.next();
        }
        switch (enumC39839Ivk.ordinal()) {
            case 0:
                c0m43.get();
                AbstractC36440HSv.A1A("metadata_loading_screen");
                c41800Jnn.A00();
                if (c41800Jnn.A00 != null) {
                    JX0 jx0 = (JX0) c0m42.get();
                    Context context2 = c41800Jnn.A00;
                    DialogStateData dialogStateData3 = c41800Jnn.A0A;
                    DialogConfig dialogConfig = dialogStateData3.A0I;
                    String str5 = dialogConfig.A02;
                    if (("REPORT_AD_BUTTON".equals(str5) || "HIDE_AD_BUTTON".equals(str5)) && !"instant_article_webview_ad".equals(dialogConfig.A03)) {
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        try {
                            jSONObjectA15.put("client_token", dialogStateData3.A0I.A04);
                        } catch (JSONException unused) {
                            C18N.A0I(jx0.A00).DBI("RapidReportingDialogController", AbstractC93724aA.A00(698));
                            c41800Jnn.A07(C0RG.A0C);
                        }
                        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                        String strEncodeToString = Base64.encodeToString(jSONObjectA15.toString().getBytes(), 0);
                        DialogConfig dialogConfig2 = dialogStateData3.A0I;
                        String str6 = dialogConfig2.A02;
                        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, "REPORT_AD_BUTTON".equals(str6) ? "REPORT_AD" : "HIDE_AD", "type");
                        C06T.A00(c06tA0Q, strEncodeToString, "payload");
                        C06T c06tA02 = anonymousClass067.A02();
                        c06tA02.A0I(c06tA0Q, "reportable_ent_details");
                        String str7 = dialogConfig2.A03;
                        if (str7 != null) {
                            C06T.A00(c06tA02, str7, "negative_feedback_location");
                        }
                        if (str6 != null) {
                            C06T.A00(c06tA02, str6, ECE.A00(67));
                        }
                        String strA0A = ((C55592e6) C1C7.A03(jx0.A04, fbUserSession, 65831)).A0A();
                        I2L i2l = new I2L();
                        GraphQlQueryParamSet.A00(c06tA02, ((C84783ws) i2l).A00, "input");
                        i2l.A08("attribution_id_v2", strA0A);
                        i2l.A02(jx0.A05.A00(), "nt_context");
                        C99824lL c99824lL = new C99824lL(i2l);
                        c99824lL.A00 = C1CL.A02(fbUserSession);
                        c5lbA0b = AbstractC36439HSu.A0b(jx0.A02);
                        enumC39825IvW = EnumC39825IvW.FETCH_METADATA;
                        jx0.A01.get();
                        C1OB c1obA02 = C1O9.A02(fbUserSession);
                        AbstractC93734aB.A1N(c99824lL, 767124943859008L);
                        listenableFutureA03 = c1obA02.A04(c99824lL);
                        hxi = new AOX(1, context2, fbUserSession, dialogStateData3, c41800Jnn, jx0);
                        c5lbA0b.A04(new C188778v3(hxi, 0), listenableFutureA03, enumC39825IvW);
                        break;
                    } else {
                        if (dialogConfig.A04 != null) {
                            C64352vo c64352voA00 = C64352vo.A00(115);
                            DialogConfig dialogConfig3 = dialogStateData3.A0I;
                            c64352voA00.A0A(dialogConfig3.A04, "object_id");
                            String str8 = dialogConfig3.A03;
                            if (str8 != null) {
                                c64352voA00.A08("location", str8);
                            }
                            String str9 = dialogConfig3.A02;
                            if (str9 != null) {
                                c64352voA00.A08(ECE.A00(67), str9);
                            }
                            String str10 = dialogConfig3.A05;
                            if (str10 != null) {
                                c64352voA00.A08("selected_tag", str10);
                            }
                            c64352voA00.A02(jx0.A05.A00(), "nt_context");
                            c64352voA00.A08("attribution_id_v2", ((C55592e6) C1C7.A03(jx0.A04, fbUserSession, 65831)).A0A());
                            settableFutureA00 = JX0.A00(fbUserSession, C84793wt.A00(c64352voA00), jx0);
                            i = 2;
                        } else {
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            String str11 = dialogConfig.A03;
                            C24750yX.A0G(str11, 0);
                            graphQlQueryParamSetA0U.A06(AbstractC165597oP.A00(28), str11);
                            String str12 = dialogConfig.A02;
                            C24750yX.A0G(str12, 0);
                            graphQlQueryParamSetA0U.A06("entry_point", str12);
                            AbstractC36437HSs.A1P(graphQlQueryParamSetA0U, jx0.A05);
                            graphQlQueryParamSetA0U.A06("attribution_id_v2", ((C55592e6) C1C7.A03(jx0.A04, fbUserSession, 65831)).A0A());
                            C84783ws c84783ws = new C84783ws(C31545EoW.class, null, ECE.A00(305), null, "fbandroid", null, 1431162245, 0, 146660880L, 146660880L, false, true);
                            AbstractC36441HSw.A0b(graphQlQueryParamSetA0U, c84783ws);
                            settableFutureA00 = JX0.A00(fbUserSession, AbstractC22354AkF.A07(c84783ws), jx0);
                            i = 3;
                        }
                        C1E6.A0C(jx0.A03, new AOX(i, context2, fbUserSession, dialogStateData3, c41800Jnn, jx0), settableFutureA00);
                        break;
                    }
                }
                break;
            case 1:
                c0m43.get();
                AbstractC36440HSv.A1A("frx_tag_selection_screen");
                C38022I4p c38022I4p = c41800Jnn.A0A.A02;
                if (c38022I4p != null && c38022I4p.A0L(-801074910, C124755u4.class, 369377121) != null && c41800Jnn.A00 != null) {
                    C40826JUd c40826JUd2 = (C40826JUd) c0m4.get();
                    Context context3 = c41800Jnn.A00;
                    DialogStateData dialogStateData4 = c41800Jnn.A0A;
                    C38022I4p c38022I4p2 = dialogStateData4.A02;
                    C124755u4 c124755u4A0r = c38022I4p2 == null ? null : AbstractC36435HSq.A0r(c38022I4p2, -801074910);
                    DialogConfig dialogConfig4 = dialogStateData4.A0I;
                    InterfaceC44460Kx2 interfaceC44460Kx22 = dialogConfig4.A00;
                    String str13 = dialogConfig4.A02;
                    String str14 = dialogConfig4.A03;
                    J63 j63 = new J63();
                    j63.A06 = false;
                    j63.A05 = AnonymousClass001.A0t();
                    j63.A00 = c124755u4A0r;
                    j63.A01 = interfaceC44460Kx22;
                    j63.A02 = str13;
                    j63.A03 = str14;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c40826JUd2.A00 = context3;
                    c40826JUd2.A01 = fbUserSession;
                    c40826JUd2.A09 = j63;
                    C40826JUd.A00(c40826JUd2, C0RG.A01);
                    ((AbstractC62972t5) c40826JUd2.A0C.get()).A03(c40826JUd2.A02, c40826JUd2.A0B);
                    break;
                }
                c41800Jnn.A00();
                break;
            case 2:
                c0m43.get();
                AbstractC36440HSv.A1A("send_tags_loading_screen");
                c41800Jnn.A00();
                JX0 jx02 = (JX0) c0m42.get();
                DialogStateData dialogStateData5 = c41800Jnn.A0A;
                C30654EZp c30654EZp = new C30654EZp();
                GraphQlCallInput ezi = new EZI(60);
                ezi.A0A("actor_id", ((FbUserSessionImpl) fbUserSession).A02);
                C38022I4p c38022I4p3 = dialogStateData5.A02;
                ezi.A0A(ECE.A00(80), c38022I4p3 == null ? null : c38022I4p3.A0m());
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                List<Tag> list = dialogStateData5.A0J;
                for (Tag tag : list) {
                    if (tag.A0B) {
                        arrayListA0t.add(tag.A07);
                    }
                }
                ezi.A0B("report_tags", arrayListA0t);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    C4GG c4ggA0p = AbstractC36437HSs.A0p(((Tag) it2.next()).A08);
                    while (c4ggA0p.hasNext()) {
                        Tag tag2 = (Tag) c4ggA0p.next();
                        if (tag2.A0B) {
                            arrayListA0t2.add(tag2.A07);
                        }
                    }
                }
                ezi.A0B("report_sub_tags", arrayListA0t2);
                ezi.A07("should_perform_mutation", AbstractC22353AkE.A0q(dialogStateData5.A0C));
                Iterator it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Tag tag3 = (Tag) it3.next();
                        if (!tag3.A07.equals("profile_impersonation_friend") || !tag3.A0B || (str3 = tag3.A04) == null) {
                            C4GG c4ggA0p2 = AbstractC36437HSs.A0p(tag3.A08);
                            while (c4ggA0p2.hasNext()) {
                                Tag tag4 = (Tag) c4ggA0p2.next();
                                if (!tag4.A07.equals("profile_impersonation_friend") || !tag4.A0B || (str3 = tag4.A04) == null) {
                                }
                            }
                        }
                    } else {
                        str3 = null;
                    }
                }
                ezi.A0A(ECE.A00(543), str3);
                ezi.A0A("raw_text", dialogStateData5.A08);
                c30654EZp.A02(ezi, "input");
                c5lbA0b = AbstractC36439HSu.A0b(jx02.A02);
                enumC39825IvW = EnumC39825IvW.METADATA_REPORT;
                jx02.A01.get();
                C1OB c1obA022 = C1O9.A02(fbUserSession);
                C99824lL c99824lL2 = new C99824lL(c30654EZp);
                AbstractC93734aB.A1N(c99824lL2, 767124943859008L);
                listenableFutureA03 = c1obA022.A04(c99824lL2);
                hxi = new KJP(5, dialogStateData5, jx02, fbUserSession, c41800Jnn);
                c5lbA0b.A04(new C188778v3(hxi, 0), listenableFutureA03, enumC39825IvW);
                break;
            case 3:
                c0m43.get();
                str = "frx_confirmation_screen";
                mapA0w = AnonymousClass001.A0w();
                str2 = "screen";
                mapA0w.put(str2, str);
                c41800Jnn.A00();
                break;
            case 4:
                c0m43.get();
                AbstractC36440HSv.A1A("report_confirmation_loading_screen");
                c41800Jnn.A00();
                JX0 jx03 = (JX0) c0m42.get();
                DialogStateData dialogStateData6 = c41800Jnn.A0A;
                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U2.A01(jx03.A05.A00(), "nt_context");
                c5lbA0b = AbstractC36439HSu.A0b(jx03.A02);
                enumC39825IvW = EnumC39825IvW.FETCH_REPORT_CONFIRMATION_PROMPT;
                jx03.A01.get();
                C1OB c1obA023 = C1O9.A02(fbUserSession);
                C84783ws c84783ws2 = new C84783ws(I87.class, null, "ReportConfirmationPromptQuery", null, "fbandroid", null, 619141964, 0, 1731379248L, 1731379248L, false, true);
                c84783ws2.A00 = graphQlQueryParamSetA0U2;
                C1F6 c1f6 = new C1F6();
                ECG.A1R(c1f6, 1735518709);
                ECG.A1R(c1f6, 109250890);
                ECG.A1R(c1f6, -338181066);
                c1f6.build();
                C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws2);
                AbstractC93734aB.A1N(c84793wtA07, 767124943859008L);
                listenableFutureA03 = c1obA023.A03(c84793wtA07);
                hxi = new HXI(8, dialogStateData6, c41800Jnn, jx03);
                c5lbA0b.A04(new C188778v3(hxi, 0), listenableFutureA03, enumC39825IvW);
                break;
            case 5:
                c0m43.get();
                str = "report_confirmation_screen";
                mapA0w = AnonymousClass001.A0w();
                str2 = "screen";
                mapA0w.put(str2, str);
                c41800Jnn.A00();
                break;
            case 6:
                if (c41800Jnn.A0A.A07 != null) {
                    c0m43.get();
                    AbstractC36439HSu.A1U("frx_nt_loading_screen", c41800Jnn.A0A.A07);
                    JX0 jx04 = (JX0) c0m42.get();
                    DialogStateData dialogStateData7 = c41800Jnn.A0A;
                    String str15 = dialogStateData7.A07;
                    C64352vo c64352voA002 = C64352vo.A00(113);
                    C84883x4 c84883x4 = jx04.A05;
                    C58472je c58472jeA00 = c84883x4.A00();
                    C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str15, "nfx_action");
                    AbstractC36436HSr.A1J(c06tA0Q2, c58472jeA00, "nt_context");
                    C38022I4p c38022I4p4 = dialogStateData7.A02;
                    C06T.A00(c06tA0Q2, c38022I4p4 == null ? null : c38022I4p4.A0m(), ECE.A00(80));
                    c64352voA002.A02(c84883x4.A00(), "nt_context");
                    GraphQlQueryParamSet.A00(c06tA0Q2, c64352voA002.A00, "frx_nt_prompt_call_input");
                    C5LB c5lbA0b2 = AbstractC36439HSu.A0b(jx04.A02);
                    EnumC39825IvW enumC39825IvW2 = EnumC39825IvW.FETCH_FRX_NT_PROMPT;
                    jx04.A01.get();
                    C1OB c1obA024 = C1O9.A02(fbUserSession);
                    C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA002);
                    c84793wtA0e.A0F(false);
                    AbstractC93734aB.A1N(c84793wtA0e, 767124943859008L);
                    c5lbA0b2.A04(new C188778v3(new HXI(9, dialogStateData7, c41800Jnn, jx04), 0), c1obA024.A03(c84793wtA0e), enumC39825IvW2);
                }
                c41800Jnn.A00();
                break;
            case 7:
                InterfaceC12750aj interfaceC12750aj = c41800Jnn.A0D;
                AbstractC62972t5 abstractC62972t5 = (AbstractC62972t5) interfaceC12750aj.get();
                C4FJ c4fj = c41800Jnn.A02;
                abstractC62972t5.A00("frx_flow_back", c4fj);
                ((AbstractC62972t5) interfaceC12750aj.get()).A00("frx_flow_close", c4fj);
                ((AbstractC62972t5) interfaceC12750aj.get()).A00("frx_android_reload_confirmation_screen_deprecated", c4fj);
                if (c41800Jnn.A0A.A07 != null) {
                    c0m43.get();
                    str = c41800Jnn.A0A.A07;
                    mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("screen", "frx_nt_screen");
                    str2 = "action";
                    mapA0w.put(str2, str);
                }
                c41800Jnn.A00();
                break;
            case 8:
                InterfaceC12750aj interfaceC12750aj2 = c41800Jnn.A0D;
                AbstractC62972t5 abstractC62972t52 = (AbstractC62972t5) interfaceC12750aj2.get();
                C4FJ c4fj2 = c41800Jnn.A02;
                abstractC62972t52.A01("frx_flow_back", c4fj2);
                ((AbstractC62972t5) interfaceC12750aj2.get()).A01("frx_flow_close", c4fj2);
                ((AbstractC62972t5) interfaceC12750aj2.get()).A00("frx_android_reload_confirmation_screen_deprecated", c4fj2);
                switch (enumC39839Ivk2.ordinal()) {
                    case 0:
                        str4 = "metadata_loading_screen";
                        break;
                    case 1:
                        str4 = "frx_tag_selection_screen";
                        break;
                    case 2:
                        str4 = "send_tags_loading_screen";
                        break;
                    case 3:
                        str4 = "frx_confirmation_screen";
                        break;
                    case 4:
                        str4 = "report_confirmation_loading_screen";
                        break;
                    case 5:
                        str4 = "report_confirmation_screen";
                        break;
                    default:
                        DialogStateData dialogStateData8 = c41800Jnn.A0A;
                        boolean z = dialogStateData8.A0C;
                        interfaceC44460Kx2 = dialogStateData8.A0I.A00;
                        if (interfaceC44460Kx2 == null) {
                            if (z) {
                                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                for (Tag tag5 : dialogStateData8.A0J) {
                                    if (tag5.A0B) {
                                        arrayListA0t3.add(tag5.A07);
                                    }
                                }
                                interfaceC44460Kx2.CYB(arrayListA0t3);
                                break;
                            } else {
                                interfaceC44460Kx2.onCancel();
                                break;
                            }
                        }
                        break;
                }
                c0m43.get();
                AbstractC36439HSu.A1U(str4, c41800Jnn.A0A.A05);
                DialogStateData dialogStateData82 = c41800Jnn.A0A;
                boolean z2 = dialogStateData82.A0C;
                interfaceC44460Kx2 = dialogStateData82.A0I.A00;
                if (interfaceC44460Kx2 == null) {
                }
                break;
        }
    }

    public void A02() {
        FbUserSession fbUserSession;
        DialogStateData dialogStateData = this.A0A;
        if (dialogStateData == null || (fbUserSession = this.A01) == null) {
            return;
        }
        Context context = this.A00;
        EnumC39839Ivk enumC39839Ivk = dialogStateData.A04;
        Map map = AbstractC40571JJm.A01;
        A01(context, fbUserSession, map.containsKey(enumC39839Ivk) ? (EnumC39839Ivk) map.get(enumC39839Ivk) : EnumC39839Ivk.DISMISSED, this);
    }

    public void A03() {
        if (this.A0A != null) {
            FbUserSession fbUserSession = this.A01;
            AnonymousClass066.A00(fbUserSession);
            Context context = this.A00;
            EnumC39839Ivk enumC39839Ivk = this.A0A.A04;
            Map map = AbstractC40571JJm.A00;
            A01(context, fbUserSession, map.containsKey(enumC39839Ivk) ? (EnumC39839Ivk) map.get(enumC39839Ivk) : EnumC39839Ivk.DISMISSED, this);
        }
    }

    public void A04() {
        DialogStateData dialogStateData = this.A0A;
        if (dialogStateData != null) {
            if (dialogStateData.A04 == EnumC39839Ivk.REPORT_CONFIRMATION_PROMPT) {
                dialogStateData.A0D = true;
            }
            FbUserSession fbUserSession = this.A01;
            AnonymousClass066.A00(fbUserSession);
            Context context = this.A00;
            EnumC39839Ivk enumC39839Ivk = this.A0A.A04;
            Map map = AbstractC40571JJm.A01;
            A01(context, fbUserSession, map.containsKey(enumC39839Ivk) ? (EnumC39839Ivk) map.get(enumC39839Ivk) : EnumC39839Ivk.DISMISSED, this);
        }
    }

    public void A05(Context context, FbUserSession fbUserSession, DialogStateData dialogStateData) {
        C38022I4p c38022I4p;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A0B.A00 = context;
        this.A0A = dialogStateData;
        C0M4 c0m4 = this.A04;
        c0m4.get();
        DialogConfig dialogConfig = dialogStateData.A0I;
        String str = dialogConfig.A03;
        String str2 = dialogConfig.A02;
        String str3 = dialogConfig.A04;
        if (str2 != null) {
            C41017Jao.A00("entry_point", str2);
        }
        if (str != null) {
            C41017Jao.A00("surface", str);
        }
        if (str3 != null) {
            C41017Jao.A00("object_id", str3);
        }
        String str4 = dialogConfig.A05;
        if (str4 != null) {
            c0m4.get();
            C41017Jao.A00("is_frx", AnonymousClass001.A0K());
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("screen", null);
            mapA0w.put("preselected_tag", str4);
        }
        DialogStateData dialogStateData2 = this.A0A;
        if (dialogStateData2 != null && (c38022I4p = dialogStateData2.A02) != null && c38022I4p.A0m() != null && dialogStateData2.A06 == null) {
            JX0 jx0 = (JX0) this.A06.get();
            C38022I4p c38022I4p2 = this.A0A.A02;
            jx0.A01(fbUserSession, c38022I4p2 == null ? null : c38022I4p2.A0m());
        }
        A01(this.A00, fbUserSession, EnumC39839Ivk.FEEDBACK, this);
    }

    public void A06(EnumC39839Ivk enumC39839Ivk) {
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        A01(this.A00, fbUserSession, enumC39839Ivk, this);
    }

    public void A07(Integer num) {
        FbUserSession fbUserSession;
        C41885Jr6 c41885Jr6 = (C41885Jr6) this.A07.get();
        JV6 jv6 = (JV6) this.A08.get();
        Integer num2 = C0RG.A00;
        c41885Jr6.A01(jv6.A00(num == num2 ? 2132033582 : 2132033583));
        DialogStateData dialogStateData = this.A0A;
        if (dialogStateData == null || (fbUserSession = this.A01) == null) {
            return;
        }
        dialogStateData.A05 = num == num2 ? "network_error" : C18M.A00(2110);
        Context context = this.A00;
        EnumC39839Ivk enumC39839Ivk = dialogStateData.A04;
        Map map = AbstractC40571JJm.A00;
        A01(context, fbUserSession, map.containsKey(enumC39839Ivk) ? (EnumC39839Ivk) map.get(enumC39839Ivk) : EnumC39839Ivk.DISMISSED, this);
    }
}
