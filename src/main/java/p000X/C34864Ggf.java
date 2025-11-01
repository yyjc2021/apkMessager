package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.publicchats.plugins.threadsettingsdata.loaders.fubssubscribe.ThreadSettingsFubsSubscribeSecondaryDataLoader;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ggf */
/* loaded from: classes7.dex */
public final class C34864Ggf implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f1833$t;
    public final Object A00;

    public C34864Ggf(Object obj, int i) {
        this.f1833$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [X.HPe] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0I;
        HT4 ht4A0P;
        TreeJNI treeJNIA0L;
        String strA0m;
        boolean booleanValue;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        TreeJNI treeJNIA0L2;
        ?? A1S;
        Object obj;
        C22571Anq c22571Anq;
        HT4 ht4A0J6;
        HT4 ht4;
        HT4 ht4A0N;
        String strA0t;
        HT4 ht4A0J7;
        HT4 ht4A0J8;
        HT4 ht4A0I2;
        HT4 ht4A0J9;
        HT4 ht4A0K;
        switch (this.f1833$t) {
            case 0:
                ECF.A1Z(this.A00, interfaceC50532OXf);
                break;
            case 1:
                HT4 ht4A0I3 = AbstractC22352AkD.A0I(interfaceC50532OXf);
                ((InterfaceC09350Kg) this.A00).resumeWith((ht4A0I3 == null || (ht4A0J = C18N.A0J(ht4A0I3, C30779Ebq.class, -1483580149, 1433823306)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C30778Ebp.class, -1354792126, 1370841031)) == null) ? null : ht4A0J2.A0t(999952521));
                break;
            case 2:
                ((C35958H8w) this.A00).A00(interfaceC50532OXf);
                break;
            case 3:
                C32148Ezo c32148Ezo = (C32148Ezo) this.A00;
                c32148Ezo.A00 = (interfaceC50532OXf == null || (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) == null || (ht4A0P = ECF.A0P(ht4A0I, C31242EjO.class, 1119646636)) == null || (treeJNIA0L = ht4A0P.A0L(-1234208220, C31241EjN.class, -659739802)) == null) ? 0 : treeJNIA0L.getIntValue(-926360837);
                c32148Ezo.A05.A01.clear();
                int size = c32148Ezo.A00 - c32148Ezo.A05.A01.size();
                c32148Ezo.A05(size > 0 ? new C42271tO(size, "RED_WITH_TEXT") : C42271tO.A02);
                break;
            case 4:
                ThreadSettingsFubsSubscribeSecondaryDataLoader threadSettingsFubsSubscribeSecondaryDataLoader = (ThreadSettingsFubsSubscribeSecondaryDataLoader) this.A00;
                C24750yX.A0F(interfaceC50532OXf);
                HT4 ht4A0I4 = AbstractC22352AkD.A0I(interfaceC50532OXf);
                if (ht4A0I4 != null && (ht4A0J3 = C18N.A0J(ht4A0I4, C31266Ejm.class, 1026442562, -1733927667)) != null && (ht4A0J4 = C18N.A0J(ht4A0J3, C31265Ejl.class, 323795845, 316221590)) != null && (ht4A0J5 = C18N.A0J(ht4A0J4, C31264Ejk.class, 1028554796, -712797483)) != null) {
                    strA0m = ht4A0J5.A0m();
                    HT4 ht4A0J10 = C18N.A0J(ht4A0J5, C31263Ejj.class, 987454816, -1758636049);
                    if (ht4A0J10 != null && (treeJNIA0L2 = ht4A0J10.A0L(-636984839, C31262Eji.class, -1893347356)) != null) {
                        booleanValue = treeJNIA0L2.getBooleanValue(-634286772);
                    }
                    C34131G8i c34131G8i = threadSettingsFubsSubscribeSecondaryDataLoader.A05;
                    C31748Ern c31748Ern = new C31748Ern();
                    c31748Ern.A01 = booleanValue;
                    c31748Ern.A00 = strA0m;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c34131G8i.A00(c31748Ern, null);
                    break;
                } else {
                    strA0m = null;
                }
                booleanValue = false;
                C34131G8i c34131G8i2 = threadSettingsFubsSubscribeSecondaryDataLoader.A05;
                C31748Ern c31748Ern2 = new C31748Ern();
                c31748Ern2.A01 = booleanValue;
                c31748Ern2.A00 = strA0m;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c34131G8i2.A00(c31748Ern2, null);
                break;
            case 5:
                if ((interfaceC50532OXf != null ? interfaceC50532OXf.Apw() : null) != EnumC94414bQ.A06) {
                    if ((interfaceC50532OXf != null ? interfaceC50532OXf.Apw() : null) != EnumC94414bQ.A05) {
                    }
                }
                HT4 ht4A0I5 = AbstractC22352AkD.A0I(interfaceC50532OXf);
                if (ht4A0I5 != null && (ht4A0J6 = C18N.A0J(ht4A0I5, C31359ElK.class, -1817168866, -532364000)) != null && (ht4 = (HT4) AbstractC12100Xa.A0W(AbstractC22354AkF.A0q(ht4A0J6, C31358ElJ.class, 928320815))) != null && (ht4A0N = AbstractC22353AkE.A0N(ht4, C31357ElI.class, -2025462583)) != null) {
                    HPL hpl = (HPL) this.A00;
                    EnumC32497FMp enumC32497FMp = EnumC32497FMp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                    Enum enumA0f = ht4A0N.A0f(enumC32497FMp);
                    C24750yX.A0K(enumA0f, "null cannot be cast to non-null type com.crossapp.graphql.facebook.enums.GraphQLXFBMessagingSearchMetaAISnippetStatus");
                    if (enumA0f != EnumC32497FMp.COMPLETE && enumA0f != EnumC32497FMp.FETCHING) {
                        if (enumA0f == EnumC32497FMp.SNIPPET_ERROR) {
                            hpl.CSD(FO9.ERROR_WITH_SNIPPET);
                            break;
                        }
                    } else {
                        EnumC32497FMp enumC32497FMp2 = (EnumC32497FMp) ht4A0N.A0f(enumC32497FMp);
                        C24750yX.A0K(enumC32497FMp2, "null cannot be cast to non-null type com.crossapp.graphql.facebook.enums.GraphQLXFBMessagingSearchMetaAISnippetStatus");
                        HT4 ht4A0J11 = C18N.A0J(ht4A0N, C31356ElH.class, 830445627, 430823630);
                        String strA0t2 = (ht4A0J11 == null || (ht4A0J8 = C18N.A0J(ht4A0J11, C31354ElF.class, -340323263, 893785031)) == null) ? null : ht4A0J8.A0t(951530617);
                        if (strA0t2 == null) {
                            strA0t2 = "";
                        }
                        HT4 ht4A0J12 = C18N.A0J(ht4A0N, C31356ElH.class, 830445627, 430823630);
                        if (ht4A0J12 == null || (ht4A0J7 = C18N.A0J(ht4A0J12, C31355ElG.class, 3658093, -1126197756)) == null || (strA0t = ht4A0J7.A0t(1847552473)) == null) {
                            strA0t = "";
                        }
                        hpl.DJG(new C31757Es4(enumC32497FMp2, null, null, null, "", strA0t2, strA0t, "", null, null, null, ht4A0N.A0t(148586372), null, C17700kr.A00, null, null, false, false));
                        break;
                    }
                }
                break;
            case 6:
                Object objBAr = interfaceC50532OXf.BAr();
                if (objBAr != null) {
                    HT4 ht42 = (HT4) objBAr;
                    if (ht42.A0U(C31229EjB.class, -2033581142) != null) {
                        F54 f54 = (F54) this.A00;
                        f54.A02 = ht42.A0U(C31229EjB.class, -2033581142).getBooleanValue(-389546216);
                        if (f54.A01 != null) {
                            f54.A01.A00.A03(f54.A02, false);
                            break;
                        }
                    }
                }
                break;
            case 7:
                H6M h6m = (H6M) this.A00;
                C24750yX.A0F(interfaceC50532OXf);
                if (interfaceC50532OXf != null && (ht4A0I2 = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null && (ht4A0J9 = C18N.A0J(ht4A0I2, C31393Els.class, -1822620687, -693729217)) != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0J9, C31396Elv.class, -112642303, 1034200123)) != null) {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0K, C31395Elu.class, -1484620566, 172419224);
                    if (!immutableListA0x.isEmpty()) {
                        C32871Fdj c32871Fdj = h6m.A05;
                        ED7 ed7 = new ED7(35, immutableListA0x, h6m);
                        C0CN c0cn = new C0CN();
                        Iterator it = immutableListA0x.iterator();
                        while (it.hasNext()) {
                            TreeJNI treeJNI = (TreeJNI) it.next();
                            if (treeJNI.hasFieldValue(-766126116)) {
                                c32871Fdj.A00(new C22667ApT(32, c0cn, immutableListA0x, ed7), treeJNI.getIntValue(-121883664), treeJNI.getBooleanValue(-766126116));
                            } else {
                                int i = c0cn.element + 1;
                                c0cn.element = i;
                                if (i == immutableListA0x.size()) {
                                    ed7.invoke(true);
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                if (interfaceC50532OXf == null || (obj = (HSU) interfaceC50532OXf.BAr()) == null) {
                    A1S = C17700kr.A00;
                } else {
                    ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x((HT4) obj, C31699Er0.class, 966576963, -1957806220);
                    A1S = AnonymousClass177.A1S(immutableListA0x2);
                    Iterator it2 = immutableListA0x2.iterator();
                    while (it2.hasNext()) {
                        HT4 ht43 = (HT4) ((HST) it2.next());
                        String strA0t3 = ht43.A0t(1753008747);
                        if (strA0t3 == null) {
                            strA0t3 = "";
                        }
                        String strA0r = AbstractC22356AkH.A0r(ht43, 756285279);
                        Object obj2 = (HSS) ht43.A0L(-1019793001, C31698Eqz.class, 1838235329);
                        if (obj2 != null) {
                            ImmutableList immutableListA0x3 = AbstractC165607oQ.A0x((HT4) obj2, C31697Eqy.class, -257111303, 864799873);
                            ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0x3);
                            Iterator it3 = immutableListA0x3.iterator();
                            while (it3.hasNext()) {
                                HT4 ht44 = (HT4) ((HSR) it3.next());
                                arrayListA1S.add(new BT1(AbstractC22356AkH.A0r(ht44, -768546338), AbstractC22356AkH.A0r(ht44, 960023506), 12));
                            }
                            c22571Anq = new C22571Anq((List) arrayListA1S, 21);
                        } else {
                            c22571Anq = null;
                        }
                        A1S.add(new BTO(c22571Anq, strA0t3, strA0r));
                    }
                }
                boolean zIsEmpty = A1S.isEmpty();
                ?? r1 = (InterfaceC36353HPe) this.A00;
                if (!zIsEmpty) {
                    r1.CYB(A1S);
                    break;
                } else {
                    r1.onFailure(ECF.A1I("Empty GraphQL results"));
                    break;
                }
            default:
                H91 h91 = (H91) this.A00;
                AbstractC93754aD.A1J(interfaceC50532OXf);
                InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) h91.A01;
                JGU jguA00 = AbstractC41827JoK.A00(interfaceC50532OXf, C43658Kj2.A00);
                if (interfaceC89104Dm != null && interfaceC89104Dm.BV1()) {
                    interfaceC89104Dm.resumeWith(jguA00);
                    break;
                }
                break;
        }
    }
}
