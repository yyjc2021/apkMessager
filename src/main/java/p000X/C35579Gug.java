package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* renamed from: X.Gug */
/* loaded from: classes7.dex */
public final class C35579Gug implements UBW {

    /* renamed from: $t */
    public final int f1921$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C35579Gug(int i, Object obj, Object obj2, boolean z) {
        this.f1921$t = i;
        this.A00 = obj;
        this.A02 = z;
        this.A01 = obj2;
    }

    @Override // p000X.UBW
    public void onClick(View view) {
        List list;
        DAX dax;
        DAX dax2;
        AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel;
        C2AH c2ahA00;
        C5LB c5lbA0d;
        C4AW c30616EWi;
        String str;
        String str2;
        G3H g3h;
        Set setA0w;
        String str3;
        AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel2;
        switch (this.f1921$t) {
            case 0:
                C33774FvV c33774FvV = (C33774FvV) this.A01;
                boolean z = !this.A02;
                EWI ewi = c33774FvV.A00;
                ThreadSummary threadSummary = ewi.A0C;
                if (threadSummary != null) {
                    if (C2TH.A08(threadSummary) && ewi.A0D != null) {
                        Long lA0t = ECI.A0t(threadSummary.A0i);
                        FbUserSession fbUserSession = ewi.A01;
                        AnonymousClass066.A00(fbUserSession);
                        C24750yX.A0G(fbUserSession, 0);
                        C30185ECc.A05(fbUserSession, lA0t, z ? 54 : 53, 33, 12);
                    }
                    if (ewi.A0B.A17() && (dax = ewi.A06) != null && ewi.A0C != null) {
                        FbUserSession fbUserSession2 = ewi.A01;
                        AnonymousClass066.A00(fbUserSession2);
                        dax.A05(fbUserSession2, ewi.A0C, z);
                    }
                    C140426hd c140426hd = ewi.A0F;
                    boolean z2 = (c140426hd != null && C18N.A04(c140426hd) > 0) || !((list = ewi.A0H) == null || list.isEmpty());
                    if (z || !z2) {
                        EWI.A0B(ewi, z);
                        return;
                    } else {
                        EWI.A0A(ewi, true);
                        return;
                    }
                }
                return;
            case 1:
                C33774FvV c33774FvV2 = (C33774FvV) this.A01;
                boolean z3 = !this.A02;
                EWI ewi2 = c33774FvV2.A00;
                if (ewi2.A0C != null) {
                    if (ewi2.A0B.A17() && (dax2 = ewi2.A06) != null) {
                        FbUserSession fbUserSession3 = ewi2.A01;
                        AnonymousClass066.A00(fbUserSession3);
                        dax2.A06(fbUserSession3, ewi2.A0C, z3);
                    }
                    FbUserSession fbUserSession4 = ewi2.A01;
                    AnonymousClass066.A00(fbUserSession4);
                    Preconditions.checkNotNull(fbUserSession4);
                    new C52742Wq((C4GJ) C1C7.A04(fbUserSession4, 16585)).A0M(Integer.valueOf((z3 ? MessengerJoinRequestApprovalSetting.A03 : MessengerJoinRequestApprovalSetting.A02).value), ewi2.A0B.A04);
                    return;
                }
                return;
            case 2:
                C2JG c2jg = (C2JG) this.A00;
                boolean z4 = !this.A02;
                Boolean boolValueOf = Boolean.valueOf(z4);
                c2jg.A03(boolValueOf);
                C34204GCh c34204GCh = ((C31972Ewc) this.A01).A01;
                F4J f4j = c34204GCh.A02;
                GE2 ge2 = f4j.A01;
                if (ge2 == null) {
                    str3 = "faqLogger";
                } else {
                    String str4 = f4j.A03;
                    if (str4 == null) {
                        str3 = "entryPoint";
                    } else {
                        FbUserSession fbUserSession5 = ge2.A00;
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1655));
                        if (c62112rgA0A.isSampled()) {
                            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
                            C30538ERr c30538ERr = new C30538ERr();
                            c30538ERr.A03("is_faq_turned_on", boolValueOf);
                            c30538ERr.A07("entrypoint", GE2.A00(str4));
                            C62112rg.A03(c30538ERr, c62112rgA0A, fbUserSession5);
                        }
                        AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel3 = c34204GCh.A01.A01;
                        if (automatedResponseCustomQuestionSettingModel3 != null) {
                            if (z4) {
                                ImmutableList immutableList = automatedResponseCustomQuestionSettingModel3.A00;
                                C24750yX.A0C(immutableList);
                                setA0w = AbstractC12100Xa.A0w(immutableList);
                                FML fml = FML.MESSENGER;
                                setA0w.remove(fml.toString());
                                setA0w.add(C24750yX.A03(fml));
                                g3h = new G3H();
                                g3h.A01 = automatedResponseCustomQuestionSettingModel3.A01;
                                g3h.A02 = true;
                            } else {
                                g3h = new G3H();
                                g3h.A01 = automatedResponseCustomQuestionSettingModel3.A01;
                                g3h.A02 = true;
                                ImmutableList immutableList2 = automatedResponseCustomQuestionSettingModel3.A00;
                                C24750yX.A0C(immutableList2);
                                setA0w = AbstractC12100Xa.A0w(immutableList2);
                                setA0w.remove(FML.MESSENGER.toString());
                            }
                            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) setA0w);
                            g3h.A00 = immutableListCopyOf;
                            C2N6.A07(immutableListCopyOf, "faqPlatforms");
                            automatedResponseCustomQuestionSettingModel = new AutomatedResponseCustomQuestionSettingModel(g3h);
                        } else {
                            automatedResponseCustomQuestionSettingModel = null;
                        }
                        C179398by c179398by = f4j.A02;
                        if (c179398by != null) {
                            C24750yX.A0C(c34204GCh.A00.A0C);
                            C35221Gng c35221Gng = f4j.A06;
                            C24750yX.A0G(c35221Gng, 2);
                            C32749Fam c32749Fam = (C32749Fam) AbstractC29061Hl.A06(c179398by.A00, 100675);
                            if (automatedResponseCustomQuestionSettingModel == null || (str2 = automatedResponseCustomQuestionSettingModel.A01) == null || str2.length() == 0) {
                                EZI ezi = new EZI(49);
                                FbUserSession fbUserSession6 = c32749Fam.A00;
                                ezi.A0A("page_id", ((FbUserSessionImpl) fbUserSession6).A00);
                                ezi.A0A(AbstractC165597oP.A00(42), "CUSTOM_QUESTIONS");
                                ezi.A0B("platforms", C24750yX.A07(FML.MESSENGER.toString()));
                                ezi.A0A("text", "");
                                ezi.A0A("trigger_wait_time", ConstantsKt.CAMERA_ID_FRONT);
                                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                graphQlQueryParamSetA0U.A01(ezi, "input");
                                c2ahA00 = AbstractC119455kA.A00(AbstractC22359AkK.A0t(fbUserSession6, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31210Eis.class, "BusinessInboxAutomationSettingCreateMutation", null, "input", "fbandroid", 299088774, 384, 1706992606L, 1706992606L, false, true))));
                                c5lbA0d = ECH.A0d(c32749Fam.A04);
                                c30616EWi = new C30616EWi(c32749Fam, c35221Gng, 11);
                                str = "biim_automation_setting_creation_key";
                            } else {
                                EZI ezi2 = new EZI(50);
                                ezi2.A0A("id", str2);
                                ezi2.A0B("platforms", automatedResponseCustomQuestionSettingModel.A00);
                                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                                graphQlQueryParamSetA0U2.A01(ezi2, "input");
                                c2ahA00 = AbstractC119455kA.A00(AbstractC22359AkK.A0t(c32749Fam.A00, C99824lL.A02(graphQlQueryParamSetA0U2, new C84803wu(C31213Eiv.class, "BusinessInboxAutomationSettingUpdateMutation", null, "input", "fbandroid", -1022068974, 384, 3948118788L, 3948118788L, false, true))));
                                c5lbA0d = ECH.A0d(c32749Fam.A04);
                                c30616EWi = new C30616EWi(c32749Fam, c35221Gng, 13);
                                str = "biim_automation_setting_updating_key";
                            }
                            c5lbA0d.A04(c30616EWi, c2ahA00, str);
                            return;
                        }
                        str3 = "faqDetailsStorageHandler";
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            default:
                C2JG c2jg2 = (C2JG) this.A00;
                boolean z5 = !this.A02;
                c2jg2.A03(Boolean.valueOf(z5));
                C34204GCh c34204GCh2 = ((C31972Ewc) this.A01).A01;
                AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel4 = c34204GCh2.A01.A01;
                if (automatedResponseCustomQuestionSettingModel4 != null) {
                    G3H g3h2 = new G3H();
                    g3h2.A01 = automatedResponseCustomQuestionSettingModel4.A01;
                    g3h2.A02 = automatedResponseCustomQuestionSettingModel4.A02;
                    ImmutableList immutableList3 = automatedResponseCustomQuestionSettingModel4.A00;
                    g3h2.A00 = immutableList3;
                    C2N6.A07(immutableList3, "faqPlatforms");
                    g3h2.A03 = z5;
                    automatedResponseCustomQuestionSettingModel2 = new AutomatedResponseCustomQuestionSettingModel(g3h2);
                } else {
                    automatedResponseCustomQuestionSettingModel2 = null;
                }
                F4J f4j2 = c34204GCh2.A02;
                C179398by c179398by2 = f4j2.A02;
                if (c179398by2 != null) {
                    C24750yX.A0C(c34204GCh2.A00.A0C);
                    C35221Gng c35221Gng2 = f4j2.A06;
                    C24750yX.A0G(c35221Gng2, 2);
                    C32749Fam c32749Fam2 = (C32749Fam) AbstractC29061Hl.A06(c179398by2.A00, 100675);
                    String str5 = (automatedResponseCustomQuestionSettingModel2 == null || !automatedResponseCustomQuestionSettingModel2.A03) ? "EXACT" : "FUZZY_EMBEDDING";
                    boolean zEquals = str5.equals("FUZZY_EMBEDDING");
                    AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                    FbUserSession fbUserSession7 = c32749Fam2.A00;
                    C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, ((FbUserSessionImpl) fbUserSession7).A00, "page_id");
                    GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str5, "match_level");
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                    c2ahA00 = AbstractC119455kA.A00(AbstractC22359AkK.A0t(fbUserSession7, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31224Ej6.class, "BusinessInboxFuzzyMatchSettingUpdateMutation", null, null, "fbandroid", 1752649881, 0, 4124504700L, 4124504700L, false, true))));
                    c5lbA0d = ECH.A0d(c32749Fam2.A04);
                    c30616EWi = new C30618EWk(2, c35221Gng2, c32749Fam2, zEquals);
                    str = "biim_fuzzy_match_setting_updating_key";
                    c5lbA0d.A04(c30616EWi, c2ahA00, str);
                    return;
                }
                str3 = "faqDetailsStorageHandler";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
        }
    }
}
