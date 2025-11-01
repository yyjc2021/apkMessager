package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.CustomButton;
import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.model.FRXReportConfirmationPrompt;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.google.common.collect.ImmutableList;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EWo extends C45I {

    /* renamed from: $t */
    public final int f1711$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public EWo(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1711$t = i;
        this.A02 = obj3;
        this.A03 = obj2;
        this.A01 = obj;
        this.A00 = obj4;
    }

    public static FLF A00(HT4 ht4) {
        return AbstractC34387GLg.A01((SXZ) ht4.A0h(SXZ.A0N, -501377101));
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x049d  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        String str;
        String strA0m;
        String strA0v;
        HT4 ht4A0O;
        FRXEvidencePrompt fRXEvidencePromptA02;
        String strA0k;
        String str2;
        String strA0k2;
        String strA0k3;
        HT4 ht4A0J;
        String strA0i;
        String strA0q;
        FLF flfA00;
        String strA0q2;
        String strA0q3;
        boolean booleanValue;
        String strA0o;
        HT4 ht4;
        if (this.f1711$t != 0) {
            ((C34677GdV) this.A03).A01((Set) this.A02, (Future) this.A00);
            HPA hpa = (HPA) ((Reference) this.A01).get();
            if (hpa != null) {
                hpa.CYS(null);
                return;
            }
            return;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        GRW grw = (GRW) this.A02;
        if (grw != null) {
            synchronized (grw) {
                if (GRW.A02(grw)) {
                    GRW.A00(grw, C0RG.A0N);
                }
            }
        }
        HT4 ht4A0J2 = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) ? null : C18N.A0J(ht4, C31037Eg2.class, -809613479, -1614642750);
        if (ht4A0J2 == null) {
            str = "no response from server upon feedback submission";
        } else {
            HT4 ht4A0J3 = C18N.A0J(ht4A0J2, C31036Eg1.class, 947624312, 468605465);
            if (ht4A0J3 == null || (strA0m = ht4A0J3.A0m()) == null) {
                str = "no rapid reporting prompt from server upon feedback submission";
            } else {
                HT4 ht4A0J4 = C18N.A0J(ht4A0J2, C31020Efl.class, 844338350, 1242564500);
                if (ht4A0J4 != null) {
                    HT4 ht4A0N = ECF.A0N(ht4A0J4, C31019Efk.class, 1432808253);
                    HT4 ht4A0J5 = C18N.A0J(ht4A0J4, C31017Efi.class, -2060497896, -1306683740);
                    HT4 ht4A0J6 = C18N.A0J(ht4A0J4, C31016Efh.class, -627848285, -105848159);
                    HT4 ht4A0J7 = C18N.A0J(ht4A0J4, C31018Efj.class, 1006491572, 120929867);
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C4GG c4ggA0h = AbstractC93754aD.A0h(ht4A0J4, C31015Efg.class, 373310922, -915374671);
                    C24750yX.A0C(c4ggA0h);
                    while (c4ggA0h.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                        AbstractC93754aD.A1J(ht4A0V);
                        HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0V, C31007EfY.class, 20262857, 654926288, -517741238);
                        HT4 ht4A0O3 = AbstractC22353AkE.A0O(ht4A0V, C31008EfZ.class, 1581300815, 1607501974, 380872708);
                        HT4 ht4A0O4 = AbstractC22353AkE.A0O(ht4A0V, C31011Efc.class, -1754825787, 348698316, 1611699373);
                        HT4 ht4A0O5 = AbstractC22353AkE.A0O(ht4A0V, C31012Efd.class, -802902276, -1916590827, -270749563);
                        if (ht4A0O2 != null) {
                            flfA00 = A00(ht4A0O2);
                            strA0q2 = AbstractC22361AkM.A0q(ht4A0O2, C31006EfX.class, 1232361316, -1966292345);
                            strA0q3 = AbstractC22361AkM.A0q(ht4A0O2, C31005EfW.class, -294884468, -443243853);
                            booleanValue = ht4A0O2.getBooleanValue(-287239388);
                            strA0o = ht4A0O2.A0o();
                        } else {
                            booleanValue = false;
                            if (ht4A0O3 != null) {
                                flfA00 = A00(ht4A0O3);
                            } else if (ht4A0O4 != null) {
                                flfA00 = A00(ht4A0O4);
                                strA0q2 = AbstractC22361AkM.A0q(ht4A0O4, C31010Efb.class, 1232361316, -615211903);
                                strA0q3 = AbstractC22361AkM.A0q(ht4A0O4, C31009Efa.class, -294884468, 2132062416);
                                booleanValue = ht4A0O4.getBooleanValue(-287239388);
                                strA0o = ht4A0O4.A0o();
                            } else if (ht4A0O5 != null) {
                                flfA00 = A00(ht4A0O5);
                                booleanValue = ht4A0O5.getBooleanValue(-287239388);
                            }
                            strA0o = null;
                            strA0q2 = null;
                            strA0q3 = null;
                        }
                        if (flfA00 != FLF.A0M) {
                            String strA0i2 = ECJ.A0i(ht4A0V, C31014Eff.class, -1668268576);
                            String strA0q4 = AbstractC22361AkM.A0q(ht4A0V, C31013Efe.class, -2060497896, 639689685);
                            if (strA0i2 == null || strA0q2 == null) {
                                C18960nH.A0G("FRXModelTransformer", "title and completedTitle from submit feedback response cannot be null");
                            } else {
                                GL8 gl8 = new GL8();
                                gl8.A05 = strA0i2;
                                gl8.A04 = strA0q4;
                                gl8.A03 = strA0q2;
                                gl8.A02 = strA0q3;
                                gl8.A09 = !booleanValue;
                                gl8.A01(flfA00);
                                gl8.A00(AbstractC34387GLg.A00(flfA00));
                                gl8.A06 = strA0o;
                                builderA0x.add((Object) new AdditionalAction(gl8));
                            }
                        }
                    }
                    ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                    C4GG c4ggA0h2 = AbstractC93754aD.A0h(ht4A0J3, C31035Eg0.class, 1538702279, -1382702709);
                    C24750yX.A0C(c4ggA0h2);
                    FRXReportConfirmationPrompt fRXReportConfirmationPrompt = null;
                    while (c4ggA0h2.hasNext()) {
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0h2);
                        TreeJNI treeJNIA0W = ht4A0V2.A0W(C31034Efz.class, -2042319944, 1550459007, 2046493530);
                        HT4 ht4A0O6 = AbstractC22353AkE.A0O(ht4A0V2, C31029Efu.class, 238182625, -754267206, -1862020380);
                        HT4 ht42 = (HT4) ht4A0V2.A0W(C31034Efz.class, -2042319944, 1550459007, 2046493530);
                        if (treeJNIA0W != null) {
                            String strA0k4 = "";
                            if (ht4A0O6 != null) {
                                HT4 ht4A0N2 = ECF.A0N(ht4A0O6, C31028Eft.class, -16011273);
                                if (ht4A0N2 == null || (strA0k3 = ht4A0N2.A0k()) == null) {
                                    strA0k3 = "";
                                }
                                HT4 ht4A0J8 = C18N.A0J(ht4A0O6, C31027Efs.class, -2060497896, -698895373);
                                if (ht4A0J8 == null || (strA0k = ht4A0J8.A0k()) == null) {
                                    strA0k = "";
                                }
                                str2 = "";
                                strA0k2 = "";
                            } else if (ht42 != null) {
                                HT4 ht4A0N3 = ECF.A0N(ht42, C31033Efy.class, -2071390154);
                                if (ht4A0N3 == null || (strA0k3 = ht4A0N3.A0k()) == null) {
                                    strA0k3 = "";
                                }
                                HT4 ht4A0J9 = C18N.A0J(ht42, C31032Efx.class, -2060497896, 908379236);
                                if (ht4A0J9 == null || (strA0k = ht4A0J9.A0k()) == null) {
                                    strA0k = "";
                                }
                                C4GG c4ggA0h3 = AbstractC93754aD.A0h(ht42, C31031Efw.class, 241352577, -641025816);
                                C24750yX.A0C(c4ggA0h3);
                                strA0k2 = "";
                                while (c4ggA0h3.hasNext()) {
                                    HT4 ht4A0V3 = AbstractC93734aB.A0V(c4ggA0h3);
                                    if (ht4A0V3 != null) {
                                        GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
                                        String strA00 = AbstractC93724aA.A00(24);
                                        if (ht4A0V3.A0v(graphQLStringDefUtilA00, strA00, -1759391705) != null && ht4A0V3.A0L(102727412, C31030Efv.class, 978735333) != null) {
                                            if (ECG.A10(ht4A0V3, strA00, -1759391705) == "PRIMARY") {
                                                HT4 ht4A0J10 = C18N.A0J(ht4A0V3, C31030Efv.class, 102727412, 978735333);
                                                if (ht4A0J10 == null || (strA0k4 = ht4A0J10.A0k()) == null) {
                                                    strA0k4 = "";
                                                }
                                            } else if (ECG.A10(ht4A0V3, strA00, -1759391705) == "SECONDARY" && ((ht4A0J = C18N.A0J(ht4A0V3, C31030Efv.class, 102727412, 978735333)) == null || (strA0k2 = ht4A0J.A0k()) == null)) {
                                                strA0k2 = "";
                                            }
                                        }
                                    }
                                }
                                str2 = strA0k4;
                            } else {
                                strA0k = "";
                                str2 = "";
                                strA0k2 = "";
                                ECF.A1Y(strA0k4);
                                C2N6.A07(strA0k, "message");
                                C2N6.A07(str2, "primaryButtonLabel");
                                C2N6.A07(strA0k2, "secondaryButtonLabel");
                                fRXReportConfirmationPrompt = new FRXReportConfirmationPrompt();
                                C2N6.A07(strA0k, "message");
                                fRXReportConfirmationPrompt.A00 = strA0k;
                                C2N6.A07(str2, "primaryButtonLabel");
                                fRXReportConfirmationPrompt.A01 = str2;
                                C2N6.A07(strA0k2, "secondaryButtonLabel");
                                fRXReportConfirmationPrompt.A02 = strA0k2;
                                ECF.A1Y(strA0k4);
                                fRXReportConfirmationPrompt.A03 = strA0k4;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            strA0k4 = strA0k3;
                            ECF.A1Y(strA0k4);
                            C2N6.A07(strA0k, "message");
                            C2N6.A07(str2, "primaryButtonLabel");
                            C2N6.A07(strA0k2, "secondaryButtonLabel");
                            fRXReportConfirmationPrompt = new FRXReportConfirmationPrompt();
                            C2N6.A07(strA0k, "message");
                            fRXReportConfirmationPrompt.A00 = strA0k;
                            C2N6.A07(str2, "primaryButtonLabel");
                            fRXReportConfirmationPrompt.A01 = str2;
                            C2N6.A07(strA0k2, "secondaryButtonLabel");
                            fRXReportConfirmationPrompt.A02 = strA0k2;
                            ECF.A1Y(strA0k4);
                            fRXReportConfirmationPrompt.A03 = strA0k4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            if (ht4A0O6 != null) {
                                strA0i = ECJ.A0i(ht4A0O6, C31028Eft.class, -16011273);
                                strA0q = AbstractC22361AkM.A0q(ht4A0O6, C31027Efs.class, -2060497896, -698895373);
                            } else if (ht42 != null) {
                                HT4 ht4A0N4 = ECF.A0N(ht42, C31033Efy.class, -2071390154);
                                strA0i = ht4A0N4 != null ? ht4A0N4.A0k() : null;
                                HT4 ht4A0J11 = C18N.A0J(ht42, C31032Efx.class, -2060497896, 908379236);
                                strA0q = ht4A0J11 != null ? ht4A0J11.A0k() : null;
                            }
                            ECJ.A1B(builderA0x2, strA0i, strA0q);
                        }
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C4GG c4ggA0h4 = AbstractC93754aD.A0h(ht4A0J4, C31004EfV.class, 241352577, 528127051);
                    C24750yX.A0C(c4ggA0h4);
                    while (c4ggA0h4.hasNext()) {
                        HT4 ht4A0V4 = AbstractC93734aB.A0V(c4ggA0h4);
                        String strA0q5 = AbstractC22361AkM.A0q(ht4A0V4, C31003EfU.class, 102727412, 2095727369);
                        String strA0n = ht4A0V4.A0n();
                        if (strA0n != null && strA0q5 != null) {
                            CustomButton customButton = new CustomButton();
                            customButton.A00 = strA0q5;
                            customButton.A01 = strA0n;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(customButton);
                        }
                    }
                    ImmutableList.m410of();
                    ImmutableList.m410of();
                    C2N6.A07(strA0m, "promptTokenId");
                    String strA0k5 = ht4A0N != null ? ht4A0N.A0k() : null;
                    String strA0k6 = ht4A0J5 != null ? ht4A0J5.A0k() : null;
                    String strA0k7 = ht4A0J7 != null ? ht4A0J7.A0k() : null;
                    String strA0k8 = ht4A0J6 != null ? ht4A0J6.A0k() : null;
                    HT4 ht4A0J12 = C18N.A0J(ht4A0J2, C31026Efr.class, -737265588, -1585712266);
                    if (ht4A0J12 == null) {
                        fRXEvidencePromptA02 = null;
                    } else {
                        ImmutableList immutableListA01 = C1C4.A01(ImmutableList.builder());
                        if (ht4A0J12.A0W(C31021Efm.class, -991802390, -376394895, -514903836) != null) {
                            ht4A0O = AbstractC22353AkE.A0O(ht4A0J12, C31021Efm.class, -991802390, -376394895, -514903836);
                            if (ht4A0O == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                        } else if (ht4A0J12.A0W(C31022Efn.class, -374395940, 524743669, 67607533) != null) {
                            ht4A0O = AbstractC22353AkE.A0O(ht4A0J12, C31022Efn.class, -374395940, 524743669, 67607533);
                            if (ht4A0O == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                        } else if (ht4A0J12.A0W(C31023Efo.class, -727862430, 56875323, 278808698) != null) {
                            ht4A0O = AbstractC22353AkE.A0O(ht4A0J12, C31023Efo.class, -727862430, 56875323, 278808698);
                            if (ht4A0O == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                        } else {
                            strA0v = null;
                            String strA0i3 = ECJ.A0i(ht4A0J12, C31025Efq.class, 1473862465);
                            HT4 ht4A0J13 = C18N.A0J(ht4A0J12, C31024Efp.class, -42298471, 993905624);
                            fRXEvidencePromptA02 = AbstractC34387GLg.A02(immutableListA01, strA0i3, ht4A0J13 != null ? ht4A0J13.A0k() : null, strA0v);
                        }
                        strA0v = ht4A0O.A0v(GraphQLStringDefUtil.A00(), "GraphQLFRXEvidenceType", 1822820386);
                        immutableListA01 = ht4A0O.A0d(GraphQLStringDefUtil.A00(), "GraphQLFRXPersonSelectrEvidenceSourceType", 1330992883);
                        C24750yX.A0C(immutableListA01);
                        String strA0i32 = ECJ.A0i(ht4A0J12, C31025Efq.class, 1473862465);
                        HT4 ht4A0J132 = C18N.A0J(ht4A0J12, C31024Efp.class, -42298471, 993905624);
                        fRXEvidencePromptA02 = AbstractC34387GLg.A02(immutableListA01, strA0i32, ht4A0J132 != null ? ht4A0J132.A0k() : null, strA0v);
                    }
                    ImmutableList immutableListBuild = builderA0x.build();
                    C2N6.A07(immutableListBuild, "additionalActions");
                    ImmutableList immutableListBuild2 = builderA0x2.build();
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                    C2N6.A07(immutableListCopyOf, "customButtons");
                    ((C4LW) this.A00).onSuccess(new FeedbackSubmissionResult(fRXEvidencePromptA02, fRXReportConfirmationPrompt, immutableListBuild, immutableListCopyOf, immutableListBuild2, strA0k8, strA0m, null, strA0k6, strA0k7, strA0k5));
                    return;
                }
                str = "no confirmation, title or subtitle from server upon feedback submission";
            }
        }
        C18960nH.A0G("FeedbackReportMutator", str);
        A03(ECF.A1I("Invalid feedback tags response from server"));
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        if (this.f1711$t == 0) {
            C24750yX.A0G(th, 0);
            GRW grw = (GRW) this.A02;
            if (grw != null) {
                grw.A03();
            }
            ((C4LW) this.A00).onFailure(th);
            return;
        }
        C24750yX.A0G(th, 0);
        ((C34677GdV) this.A03).A01((Set) this.A02, (Future) this.A00);
        HPA hpa = (HPA) ((Reference) this.A01).get();
        if (hpa != null) {
            hpa.C4O(th);
        }
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        if (1 - this.f1711$t == 0) {
            ((C34677GdV) this.A03).A01((Set) this.A02, (Future) this.A00);
        }
    }
}
