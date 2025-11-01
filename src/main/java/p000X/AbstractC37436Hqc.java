package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.litho.LithoView;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.PromptSheetAIViewModel;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hqc */
/* loaded from: classes8.dex */
public abstract class AbstractC37436Hqc extends Fragment {
    public static final String __redex_internal_original_name = "MetaAiBaseContentFragment";
    public final C0K4 A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;

    public AbstractC37436Hqc() {
        C43762Kkk c43762KkkA01 = C43762Kkk.A01(this, 12);
        Integer num = C0RG.A0C;
        this.A02 = AnonymousClass016.A00(num, C43762Kkk.A01(c43762KkkA01, 19));
        this.A01 = C43762Kkk.A00(num, this, 11);
        this.A04 = C43762Kkk.A00(num, this, 10);
        this.A00 = C43762Kkk.A00(num, this, 9);
        this.A03 = C43762Kkk.A00(num, this, 14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:286:0x063d  */
    /* JADX WARN: Type inference failed for: r14v10, types: [X.1H4, X.IMn] */
    /* JADX WARN: Type inference failed for: r14v11, types: [X.1H4, X.IOq] */
    /* JADX WARN: Type inference failed for: r14v12, types: [X.1H4, X.ILj] */
    /* JADX WARN: Type inference failed for: r14v13, types: [X.1H4, X.IKt] */
    /* JADX WARN: Type inference failed for: r14v14, types: [X.1H4, X.IKu] */
    /* JADX WARN: Type inference failed for: r14v15, types: [X.1H4, X.IKv] */
    /* JADX WARN: Type inference failed for: r14v16, types: [X.1H4, X.IKx] */
    /* JADX WARN: Type inference failed for: r14v17, types: [X.1H4, X.IOr] */
    /* JADX WARN: Type inference failed for: r14v18, types: [X.1H4, X.IL0] */
    /* JADX WARN: Type inference failed for: r14v19, types: [X.1H4, X.IL1] */
    /* JADX WARN: Type inference failed for: r14v20, types: [X.1H4, X.IKF] */
    /* JADX WARN: Type inference failed for: r14v21, types: [X.1H4, X.IP9] */
    /* JADX WARN: Type inference failed for: r14v22, types: [X.1GB] */
    /* JADX WARN: Type inference failed for: r14v25, types: [X.1H4, X.IKH] */
    /* JADX WARN: Type inference failed for: r14v26, types: [X.1H4, X.IKG] */
    /* JADX WARN: Type inference failed for: r14v27, types: [X.1H4, X.IOY] */
    /* JADX WARN: Type inference failed for: r14v28, types: [X.1H4, X.INR] */
    /* JADX WARN: Type inference failed for: r14v29, types: [X.1H4, X.IMv] */
    /* JADX WARN: Type inference failed for: r14v32, types: [X.1H4, X.ILv] */
    /* JADX WARN: Type inference failed for: r14v33, types: [X.1H4, X.ILw] */
    /* JADX WARN: Type inference failed for: r14v34, types: [X.1H4, X.ILx] */
    /* JADX WARN: Type inference failed for: r14v35, types: [X.1H4, X.ILy] */
    /* JADX WARN: Type inference failed for: r14v36, types: [X.1H4, X.IMR] */
    /* JADX WARN: Type inference failed for: r14v37, types: [X.1H4, X.IKL] */
    /* JADX WARN: Type inference failed for: r14v41, types: [X.1H4, X.IMw] */
    /* JADX WARN: Type inference failed for: r14v9, types: [X.1H4, X.IN6] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A00() {
        C39648Isc c39648Isc;
        C39649Isd c39649Isd;
        AbstractC37438Hqe abstractC37438Hqe;
        String str;
        AbstractC39633IsN abstractC39633IsN;
        C39650Ise c39650Ise;
        IO4 io4;
        IO4 io42;
        if (this instanceof C39614Is4) {
            ((AbstractC37438Hqe) this.A02.getValue()).A07();
            WriteWithAICreationViewModel writeWithAICreationViewModelA0K = AbstractC40523JHq.A00(this).A0K();
            C36488HVg c36488HVg = new C36488HVg(this, 16);
            C29101DnA c29101DnAA1N = AbstractC36435HSq.A1N(this, 36);
            C29101DnA c29101DnAA1N2 = AbstractC36435HSq.A1N(this, 37);
            boolean zA01 = C42031JuB.A01();
            ?? c38477IMw = new C38477IMw();
            c38477IMw.A00 = writeWithAICreationViewModelA0K;
            c38477IMw.A03 = c36488HVg;
            c38477IMw.A02 = c29101DnAA1N;
            c38477IMw.A01 = c29101DnAA1N2;
            c38477IMw.A04 = zA01;
            io42 = c38477IMw;
        } else {
            if (this instanceof C39628IsI) {
                C39628IsI c39628IsI = (C39628IsI) this;
                return new C38528IOv(JHW.A00(c39628IsI).A09(), JHW.A00(c39628IsI).A01, (C37465HrF) c39628IsI.A01.getValue());
            }
            if (this instanceof C39613Is3) {
                Fragment fragment = this.mParentFragment;
                C24750yX.A0K(fragment, "null cannot be cast to non-null type com.meta.metaai.psi.fragment.MetaAIPsiBaseLauncherFragment");
                C37462Hr8 c37462Hr8 = (C37462Hr8) ((C39636IsQ) fragment).A00.getValue();
                C24750yX.A0G(c37462Hr8, 1);
                ?? ikl = new IKL();
                ikl.A00 = c37462Hr8;
                io42 = ikl;
            } else if (this instanceof C39630IsK) {
                C39630IsK c39630IsK = (C39630IsK) this;
                Bundle bundleRequireArguments = c39630IsK.requireArguments();
                String string = bundleRequireArguments.getString("USER_PROMPT_KEY", "");
                Fragment fragment2 = c39630IsK.mParentFragment;
                C24750yX.A0K(fragment2, "null cannot be cast to non-null type com.meta.metaai.psi.fragment.MetaAIPsiBaseLauncherFragment");
                C37462Hr8 c37462Hr82 = (C37462Hr8) ((C39636IsQ) fragment2).A00.getValue();
                C24750yX.A0F(string);
                MetaAIPsiConversationModel metaAIPsiConversationModelA01 = C39630IsK.A01(c39630IsK);
                boolean z = bundleRequireArguments.getBoolean("IS_SINGLE_FRAGMENT", false);
                AbstractC22360AkL.A1N(string, c37462Hr82);
                ?? imr = new IMR();
                imr.A02 = string;
                imr.A00 = metaAIPsiConversationModelA01;
                imr.A03 = z;
                imr.A01 = c37462Hr82;
                io42 = imr;
            } else if (this instanceof C39612Is2) {
                PromptSheetAIViewModel promptSheetAIViewModel = (PromptSheetAIViewModel) JHJ.A00(this).A02.getValue();
                C43744KkS c43744KkSA00 = C43744KkS.A00(this, 28);
                C43986Kod c43986KodA00 = C43986Kod.A00(this, 31);
                C24750yX.A0G(promptSheetAIViewModel, 1);
                ?? c38453ILy = new C38453ILy();
                c38453ILy.A00 = promptSheetAIViewModel;
                c38453ILy.A01 = c43744KkSA00;
                c38453ILy.A02 = c43986KodA00;
                io42 = c38453ILy;
            } else if (this instanceof C39611Is1) {
                Fragment fragmentA0c = AbstractC36437HSs.A0c(this);
                if (!(fragmentA0c instanceof C39650Ise) || (c39650Ise = (C39650Ise) fragmentA0c) == null) {
                    throw AnonymousClass001.A0P("Parent fragment must be DeterministicThreadFragment");
                }
                DeterministicThreadAIViewModel deterministicThreadAIViewModel = (DeterministicThreadAIViewModel) c39650Ise.A03.getValue();
                C43986Kod c43986KodA002 = C43986Kod.A00(this, 30);
                C43744KkS c43744KkSA002 = C43744KkS.A00(this, 16);
                C24750yX.A0G(deterministicThreadAIViewModel, 1);
                ?? c38452ILx = new C38452ILx();
                c38452ILx.A00 = deterministicThreadAIViewModel;
                c38452ILx.A02 = c43986KodA002;
                c38452ILx.A01 = c43744KkSA002;
                io42 = c38452ILx;
            } else if (this instanceof C39610Is0) {
                DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = (DeterministicThreadAIAskMetaAiViewModel) JHI.A00(this).A00.getValue();
                C43986Kod c43986KodA003 = C43986Kod.A00(this, 29);
                C43744KkS c43744KkSA003 = C43744KkS.A00(this, 11);
                C24750yX.A0G(deterministicThreadAIAskMetaAiViewModel, 1);
                ?? c38451ILw = new C38451ILw();
                c38451ILw.A00 = deterministicThreadAIAskMetaAiViewModel;
                c38451ILw.A02 = c43986KodA003;
                c38451ILw.A01 = c43744KkSA003;
                io42 = c38451ILw;
            } else if (this instanceof C39609Irz) {
                C0K4 c0k4 = this.A02;
                AnonymousClass473 anonymousClass473 = ((C39666Isu) AbstractC36435HSq.A17(c0k4.getValue())).A00;
                KOb kOb = ((C39666Isu) AbstractC36435HSq.A17(c0k4.getValue())).A01;
                E52 e52 = new E52(this, 8);
                C18P.A1I(anonymousClass473, kOb);
                ?? c38450ILv = new C38450ILv();
                c38450ILv.A00 = anonymousClass473;
                c38450ILv.A01 = kOb;
                c38450ILv.A02 = e52;
                io42 = c38450ILv;
            } else {
                if (this instanceof C39608Iry) {
                    Fragment fragment3 = this.mParentFragment;
                    if (!(fragment3 instanceof AbstractC39633IsN) || (abstractC39633IsN = (AbstractC39633IsN) fragment3) == null) {
                        return AbstractC22352AkD.A0P();
                    }
                    AbstractC37459Hr4 abstractC37459Hr4 = (AbstractC37459Hr4) (abstractC39633IsN instanceof C39576IrS ? ((C39576IrS) abstractC39633IsN).A01 : ((C39575IrR) abstractC39633IsN).A01).getValue();
                    C24750yX.A0G(abstractC37459Hr4, 1);
                    IKI iki = new IKI();
                    iki.A00 = abstractC37459Hr4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return iki;
                }
                if (this instanceof C39607Irx) {
                    C23105AxC c23105AxC = (C23105AxC) JHH.A00(this).A03.getValue();
                    J92 j92 = ((C42770KKr) JHH.A00(this).A07()).A00.A01;
                    C43760Kki c43760KkiA01 = C43760Kki.A01(this, 35);
                    C43760Kki c43760KkiA012 = C43760Kki.A01(this, 36);
                    C43760Kki c43760KkiA013 = C43760Kki.A01(this, 37);
                    C18P.A1I(c23105AxC, j92);
                    ?? c38476IMv = new C38476IMv();
                    c38476IMv.A00 = c23105AxC;
                    c38476IMv.A01 = j92;
                    c38476IMv.A04 = c43760KkiA01;
                    c38476IMv.A02 = c43760KkiA012;
                    c38476IMv.A03 = c43760KkiA013;
                    io42 = c38476IMv;
                } else {
                    if (this instanceof C39629IsJ) {
                        C41786JnX c41786JnXA03 = AbstractC41937Js4.A03(AbstractC36437HSs.A0r(this));
                        ImagineVideoViewModel imagineVideoViewModel = JHC.A00(this).A02;
                        if (imagineVideoViewModel != null) {
                            String str2 = AbstractC36435HSq.A1D(imagineVideoViewModel.A0Q).A0E;
                            ImagineVideoViewModel imagineVideoViewModel2 = JHC.A00(this).A02;
                            if (imagineVideoViewModel2 != null) {
                                String strA00 = JHE.A00(AbstractC36435HSq.A1D(imagineVideoViewModel2.A0Q).A0B);
                                C24750yX.A0G(str2, 1);
                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                linkedHashMapA10.put("upsell_type", str2);
                                linkedHashMapA10.put("upsell_button_action", strA00);
                                C62112rg c62112rgA0A = C18O.A0A(c41786JnXA03.A00, "nme_gai_waterfall_event");
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.A5q(EnumC40048IzO.MOVIE_GEN, "surface");
                                    c62112rgA0A.A5q(EnumC40072Izm.A02, "event");
                                    c62112rgA0A.A5q(EnumC40047IzN.ENTRYPOINT, "stage");
                                    c62112rgA0A.A7f("entrypoint", "nme_gai_meta_ai_movie_gen_generation_dialog");
                                    c62112rgA0A.A6Z("extra_data", linkedHashMapA10);
                                    c62112rgA0A.Beo();
                                }
                                ImagineVideoViewModel imagineVideoViewModel3 = JHC.A00(this).A02;
                                if (imagineVideoViewModel3 != null) {
                                    C40343JAm c40343JAm = JHC.A00(this).A01;
                                    if (c40343JAm != null) {
                                        C43760Kki c43760KkiA014 = C43760Kki.A01(this, 14);
                                        C43752Kka c43752KkaA00 = C43752Kka.A00(c41786JnXA03, this, 42);
                                        C43341Kdl c43341Kdl = new C43341Kdl(this, 2);
                                        C29Y c29y = C29X.A02;
                                        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A00, 100.0f, 0);
                                        ?? inr = new INR();
                                        inr.A02 = imagineVideoViewModel3;
                                        inr.A01 = c40343JAm;
                                        inr.A06 = true;
                                        inr.A04 = c43760KkiA014;
                                        inr.A05 = c43752KkaA00;
                                        inr.A03 = c43341Kdl;
                                        inr.A00 = c29xA0S;
                                        io42 = inr;
                                    } else {
                                        str = "promptPiece";
                                    }
                                } else {
                                    str = "viewModel";
                                }
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    if (this instanceof C39632IsM) {
                        ImagineVideoViewModel imagineVideoViewModelA0t = AbstractC36437HSs.A0t((C39632IsM) this);
                        C29X c29xA0T = AbstractC36439HSu.A0T();
                        C24750yX.A0G(imagineVideoViewModelA0t, 1);
                        ?? ioy = new IOY();
                        ioy.A01 = imagineVideoViewModelA0t;
                        ioy.A00 = c29xA0T;
                        io42 = ioy;
                    } else if (this instanceof C39540Iqh) {
                        AbstractC37452Hqt abstractC37452HqtA1B = AbstractC36435HSq.A1B(((AbstractC39621IsB) this).A06);
                        C24750yX.A0G(abstractC37452HqtA1B, 1);
                        ?? ikg = new IKG();
                        ikg.A00 = abstractC37452HqtA1B;
                        io42 = ikg;
                    } else if (this instanceof C39539Iqg) {
                        AbstractC39621IsB abstractC39621IsB = (AbstractC39621IsB) this;
                        C24750yX.A0G(((AbstractC37436Hqc) abstractC39621IsB).A03.getValue(), 0);
                        AbstractC37452Hqt abstractC37452HqtA1B2 = AbstractC36435HSq.A1B(abstractC39621IsB.A06);
                        C24750yX.A0G(abstractC37452HqtA1B2, 1);
                        ?? ikh = new IKH();
                        ikh.A00 = abstractC37452HqtA1B2;
                        io42 = ikh;
                    } else {
                        if (this instanceof C39538Iqf) {
                            AbstractC39621IsB abstractC39621IsB2 = (AbstractC39621IsB) this;
                            C0K4 c0k42 = ((AbstractC37436Hqc) abstractC39621IsB2).A03;
                            C24750yX.A0G(c0k42.getValue(), 0);
                            return new IPA((AnonymousClass473) c0k42.getValue(), (C41916Jrg) abstractC39621IsB2.A02.getValue(), AbstractC36435HSq.A1B(abstractC39621IsB2.A06), (String) abstractC39621IsB2.A00.getValue());
                        }
                        if (this instanceof C39541Iqi) {
                            C39541Iqi c39541Iqi = (C39541Iqi) this;
                            ?? r14 = c39541Iqi.A00;
                            io4 = r14;
                            if (r14 == 0) {
                                AnonymousClass473 anonymousClass473A0r = AbstractC36437HSs.A0r(c39541Iqi);
                                C43989Kok c43989KokA01 = C43989Kok.A01(c39541Iqi, 6);
                                JGO jgo = c39541Iqi.A01;
                                C43989Kok c43989KokA012 = C43989Kok.A01(c39541Iqi, 7);
                                AbstractC22360AkL.A1N(anonymousClass473A0r, jgo);
                                C38472IMr c38472IMr = new C38472IMr();
                                c38472IMr.A02 = anonymousClass473A0r;
                                c38472IMr.A00 = c39541Iqi;
                                c38472IMr.A04 = c43989KokA01;
                                c38472IMr.A01 = jgo;
                                c38472IMr.A03 = c43989KokA012;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c39541Iqi.A00 = c38472IMr;
                                return c38472IMr;
                            }
                            return io4;
                        }
                        if (this instanceof C39537Iqe) {
                            AbstractC39621IsB abstractC39621IsB3 = (AbstractC39621IsB) this;
                            AnonymousClass473 anonymousClass473A0r2 = AbstractC36437HSs.A0r(abstractC39621IsB3);
                            C41782JnS c41782JnS = (C41782JnS) abstractC39621IsB3.A04.getValue();
                            boolean zA1Z = C18P.A1Z(abstractC39621IsB3.A01);
                            C43989Kok c43989KokA013 = C43989Kok.A01(abstractC39621IsB3, 5);
                            C18P.A1I(anonymousClass473A0r2, c41782JnS);
                            ?? ip9 = new IP9();
                            ip9.A00 = anonymousClass473A0r2;
                            ip9.A01 = c41782JnS;
                            ip9.A03 = zA1Z;
                            ip9.A02 = c43989KokA013;
                            io42 = ip9;
                        } else if (this instanceof C39619Is9) {
                            C37446Hqn c37446Hqn = (C37446Hqn) ((C39619Is9) this).A01.getValue();
                            C24750yX.A0G(c37446Hqn, 1);
                            ?? ikf = new IKF();
                            ikf.A00 = c37446Hqn;
                            io42 = ikf;
                        } else if (this instanceof C39617Is7) {
                            C37451Hqs c37451Hqs = (C37451Hqs) ((C39617Is7) this).A00.getValue();
                            C29X c29xA0T2 = AbstractC36439HSu.A0T();
                            C24750yX.A0G(c37451Hqs, 1);
                            ?? il1 = new IL1();
                            il1.A01 = c37451Hqs;
                            il1.A00 = c29xA0T2;
                            io42 = il1;
                        } else if (this instanceof C39631IsL) {
                            C37453Hqx c37453HqxA0p = AbstractC36438HSt.A0p(this);
                            C29X c29xA0T3 = AbstractC36439HSu.A0T();
                            C24750yX.A0G(c37453HqxA0p, 1);
                            ?? il0 = new IL0();
                            il0.A01 = c37453HqxA0p;
                            il0.A00 = c29xA0T3;
                            io42 = il0;
                        } else if (this instanceof C39625IsF) {
                            C39625IsF c39625IsF = (C39625IsF) this;
                            C29X c29xA0T4 = AbstractC36439HSu.A0T();
                            InspirationViewModel inspirationViewModel = (InspirationViewModel) c39625IsF.A01.getValue();
                            AnonymousClass473 anonymousClass473A09 = AbstractC40491JGk.A00(c39625IsF).A09();
                            C24750yX.A0G(inspirationViewModel, 1);
                            ?? c38524IOr = new C38524IOr();
                            c38524IOr.A02 = inspirationViewModel;
                            c38524IOr.A00 = c29xA0T4;
                            c38524IOr.A01 = anonymousClass473A09;
                            io42 = c38524IOr;
                        } else if (this instanceof C39623IsD) {
                            C37447Hqo c37447Hqo = (C37447Hqo) ((C39623IsD) this).A00.getValue();
                            C29X c29xA0T5 = AbstractC36439HSu.A0T();
                            C24750yX.A0G(c37447Hqo, 1);
                            ?? c38426IKx = new C38426IKx();
                            c38426IKx.A01 = c37447Hqo;
                            c38426IKx.A00 = c29xA0T5;
                            io42 = c38426IKx;
                        } else if (this instanceof C39622IsC) {
                            C37457Hr2 c37457Hr2 = (C37457Hr2) ((C39622IsC) this).A00.getValue();
                            C29X c29xA0T6 = AbstractC36439HSu.A0T();
                            C24750yX.A0G(c37457Hr2, 1);
                            ?? c38424IKv = new C38424IKv();
                            c38424IKv.A01 = c37457Hr2;
                            c38424IKv.A00 = c29xA0T6;
                            io42 = c38424IKv;
                        } else if (this instanceof C39616Is6) {
                            C37456Hr1 c37456Hr1 = (C37456Hr1) ((C39616Is6) this).A00.getValue();
                            C29X c29xA0T7 = AbstractC36439HSu.A0T();
                            C24750yX.A0G(c37456Hr1, 1);
                            ?? c38423IKu = new C38423IKu();
                            c38423IKu.A01 = c37456Hr1;
                            c38423IKu.A00 = c29xA0T7;
                            io42 = c38423IKu;
                        } else if (this instanceof C39615Is5) {
                            C37449Hqq c37449Hqq = (C37449Hqq) ((C39615Is5) this).A00.getValue();
                            C29X c29xA0T8 = AbstractC36439HSu.A0T();
                            C24750yX.A0G(c37449Hqq, 1);
                            ?? c38422IKt = new C38422IKt();
                            c38422IKt.A01 = c37449Hqq;
                            c38422IKt.A00 = c29xA0T8;
                            io42 = c38422IKt;
                        } else if (this instanceof C39624IsE) {
                            C39624IsE c39624IsE = (C39624IsE) this;
                            C29X c29xA0T9 = AbstractC36439HSu.A0T();
                            CanvasIcebreakersViewModel canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) c39624IsE.A01.getValue();
                            AnonymousClass473 anonymousClass473A092 = AbstractC40489JGi.A00(c39624IsE).A09();
                            C24750yX.A0G(canvasIcebreakersViewModel, 1);
                            ?? c38438ILj = new C38438ILj();
                            c38438ILj.A02 = canvasIcebreakersViewModel;
                            c38438ILj.A00 = c29xA0T9;
                            c38438ILj.A01 = anonymousClass473A092;
                            io42 = c38438ILj;
                        } else if (this instanceof C39626IsG) {
                            C39626IsG c39626IsG = (C39626IsG) this;
                            CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) c39626IsG.A02.getValue();
                            boolean z2 = AbstractC36435HSq.A19(AbstractC41823JoG.A01(c39626IsG).A0A).A0J;
                            C29Y c29y2 = C29X.A02;
                            C29X c29xA0Q = AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0);
                            C24750yX.A0G(canvasCreationViewModel, 1);
                            ?? c38523IOq = new C38523IOq();
                            c38523IOq.A01 = canvasCreationViewModel;
                            c38523IOq.A02 = z2;
                            c38523IOq.A00 = c29xA0Q;
                            io42 = c38523IOq;
                        } else if (this instanceof C39618Is8) {
                            C39618Is8 c39618Is8 = (C39618Is8) this;
                            AnonymousClass473 anonymousClass473A0r3 = AbstractC36437HSs.A0r(c39618Is8);
                            int iA01 = AnonymousClass001.A01(c39618Is8.A00.getValue());
                            EnumC39780Iun enumC39780Iun = (EnumC39780Iun) c39618Is8.A01.getValue();
                            C43991Kom c43991KomA01 = C43991Kom.A01(c39618Is8, 26);
                            AbstractC22360AkL.A1N(anonymousClass473A0r3, enumC39780Iun);
                            ?? c38468IMn = new C38468IMn();
                            c38468IMn.A03 = anonymousClass473A0r3;
                            c38468IMn.A01 = c39618Is8;
                            c38468IMn.A00 = iA01;
                            c38468IMn.A02 = enumC39780Iun;
                            c38468IMn.A04 = c43991KomA01;
                            io42 = c38468IMn;
                        } else if (this instanceof C39620IsA) {
                            C39620IsA c39620IsA = (C39620IsA) this;
                            C37445Hqm c37445Hqm = (C37445Hqm) c39620IsA.A02.getValue();
                            float f = AbstractC41134Jcj.A01(c39620IsA).A00;
                            String str3 = AbstractC41134Jcj.A01(c39620IsA).A06;
                            C29X c29xA0T10 = AbstractC36439HSu.A0T();
                            C27806D5g c27806D5g = (C27806D5g) c39620IsA.A01.getValue();
                            C43983Koa c43983KoaA00 = C43983Koa.A00(c39620IsA, 7);
                            C18O.A1O(c37445Hqm, 1, c27806D5g);
                            ?? in6 = new IN6();
                            in6.A03 = c37445Hqm;
                            in6.A00 = f;
                            in6.A01 = c29xA0T10;
                            in6.A04 = str3;
                            in6.A05 = c43983KoaA00;
                            in6.A02 = c27806D5g;
                            io42 = in6;
                        } else {
                            if (!(this instanceof C39627IsH)) {
                                if (this instanceof C39606Irw) {
                                    Fragment fragment4 = this.mParentFragment;
                                    if (!(fragment4 instanceof C39637IsR) || (abstractC37438Hqe = (AbstractC37438Hqe) fragment4) == null) {
                                        return AbstractC22352AkD.A0P();
                                    }
                                    abstractC37438Hqe.A07();
                                    throw AnonymousClass001.A0R("steps");
                                }
                                if (!(this instanceof C39605Irv)) {
                                    Fragment fragment5 = this.mParentFragment;
                                    if (!(fragment5 instanceof C39648Isc) || (c39648Isc = (C39648Isc) fragment5) == null) {
                                        return AbstractC22352AkD.A0P();
                                    }
                                    C37464HrD c37464HrD = (C37464HrD) c39648Isc.A02.getValue();
                                    C24750yX.A0G(c37464HrD, 1);
                                    IKB ikb = new IKB();
                                    ikb.A00 = c37464HrD;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return ikb;
                                }
                                Fragment fragment6 = this.mParentFragment;
                                if (!(fragment6 instanceof C39649Isd) || (c39649Isd = (C39649Isd) fragment6) == null) {
                                    return AbstractC22352AkD.A0P();
                                }
                                long j = IOP.A01;
                                C37460Hr5 c37460Hr5 = (C37460Hr5) c39649Isd.A01.getValue();
                                C24750yX.A0G(c37460Hr5, 1);
                                IOP iop = new IOP();
                                iop.A00 = c37460Hr5;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return iop;
                            }
                            C39627IsH c39627IsH = (C39627IsH) this;
                            C37448Hqp c37448Hqp = (C37448Hqp) c39627IsH.A02.getValue();
                            C37461Hr6 c37461Hr6 = (C37461Hr6) c39627IsH.A03.getValue();
                            float f2 = AbstractC41134Jcj.A01(c39627IsH).A00;
                            EnumC39808IvF enumC39808IvF = AbstractC41134Jcj.A01(c39627IsH).A04;
                            EnumC39809IvG enumC39809IvG = AbstractC41134Jcj.A01(c39627IsH).A05;
                            C29X c29xA0T11 = AbstractC36439HSu.A0T();
                            HT6 ht6 = new HT6(c39627IsH, 34);
                            HT6 ht62 = new HT6(c39627IsH, 35);
                            C43983Koa c43983KoaA002 = C43983Koa.A00(c39627IsH, 5);
                            HT6 ht63 = new HT6(c39627IsH, 36);
                            C43983Koa c43983KoaA003 = C43983Koa.A00(c39627IsH, 6);
                            C43759Kkh c43759KkhA01 = C43759Kkh.A01(c39627IsH, 13);
                            C43759Kkh c43759KkhA012 = C43759Kkh.A01(c39627IsH, 14);
                            int i = AbstractC41134Jcj.A01(c39627IsH).A01;
                            int i2 = AbstractC41134Jcj.A01(c39627IsH).A03;
                            C27806D5g c27806D5g2 = (C27806D5g) c39627IsH.A01.getValue();
                            C18P.A1I(c37448Hqp, c37461Hr6);
                            C24750yX.A0G(c27806D5g2, 16);
                            IO4 io43 = new IO4();
                            io43.A07 = c37448Hqp;
                            io43.A08 = c37461Hr6;
                            io43.A00 = f2;
                            io43.A05 = enumC39808IvF;
                            io43.A06 = enumC39809IvG;
                            io43.A03 = c29xA0T11;
                            io43.A0D = ht6;
                            io43.A0E = ht62;
                            io43.A0B = c43983KoaA002;
                            io43.A0F = ht63;
                            io43.A0C = c43983KoaA003;
                            io43.A0A = c43759KkhA01;
                            io43.A09 = c43759KkhA012;
                            io43.A01 = i;
                            io43.A02 = i2;
                            io43.A04 = c27806D5g2;
                            io42 = io43;
                        }
                    }
                }
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        io4 = io42;
        return io4;
    }

    public EnumC39955Ixc A03() {
        if (this instanceof C39538Iqf) {
            return EnumC39955Ixc.A04;
        }
        return (EnumC39955Ixc) (this instanceof C39631IsL ? ((C39631IsL) this).A01 : this instanceof C39620IsA ? ((C39620IsA) this).A00 : this instanceof C39627IsH ? ((C39627IsH) this).A00 : this.A04).getValue();
    }

    public C42023Ju0 A04() {
        C39648Isc c39648Isc;
        C39637IsR c39637IsR;
        if (this instanceof C39614Is4) {
            return AbstractC40523JHq.A00(this).A0K().A08();
        }
        if (this instanceof C39628IsI) {
            return AbstractC36435HSq.A1E(((C39628IsI) this).A00);
        }
        if (this instanceof C39613Is3) {
            return new C42023Ju0(null, null, null, null, null, null, null, null, C18N.A0t(requireContext(), 2132031158), null, null, 16777198, false, false, false, false, false);
        }
        if (this instanceof C39630IsK) {
            C39630IsK c39630IsK = (C39630IsK) this;
            boolean z = c39630IsK.requireArguments().getBoolean("IS_SINGLE_FRAGMENT", false);
            return new C42023Ju0(null, null, null, !z ? new C41778JnO(EnumC40032Iyw.A0k, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43986Kod.A00(c39630IsK, 46), 2132031155) : null, null, null, null, null, C39630IsK.A01(c39630IsK).A00, null, null, 16776878, false, !z, false, false, false);
        }
        if (this instanceof C39609Irz) {
            Fragment fragment = this.mParentFragment;
            C24750yX.A0K(fragment, "null cannot be cast to non-null type com.meta.metaai.p13ntransparency.core.impl.fragment.PersonalizationTransparencyFragment");
            return AbstractC36435HSq.A1E(((C39651Isf) fragment).A04);
        }
        if (this instanceof C39608Iry) {
            return C42023Ju0.A00(null, null, AbstractC36437HSs.A0u(this), null, EnumC40033Iyx.A04, null, null, 16776191, 0L, false, false, false, false);
        }
        if (this instanceof C39629IsJ) {
            return new C42023Ju0(null, null, EnumC39955Ixc.A03, null, null, EnumC40033Iyx.A3v, null, null, "", null, null, 16755630, false, false, false, false, false);
        }
        if (this instanceof C39632IsM) {
            return (C42023Ju0) ((C0WC) ((C39632IsM) this).A01.getValue()).getValue();
        }
        if (this instanceof AbstractC39621IsB) {
            AbstractC39621IsB abstractC39621IsB = (AbstractC39621IsB) this;
            if (abstractC39621IsB instanceof C39539Iqg) {
                return C42023Ju0.A00(null, null, AbstractC36437HSs.A0u(abstractC39621IsB), null, null, null, null, 16776959, 0L, false, false, true, false);
            }
            if (abstractC39621IsB instanceof C39538Iqf) {
                return C42023Ju0.A00(null, EnumC39955Ixc.A04, AbstractC36437HSs.A0u(abstractC39621IsB), new C41778JnO(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43989Kok.A01(abstractC39621IsB, 10), 2132026375), EnumC40033Iyx.A41, null, null, 16771775, 0L, false, false, true, false);
            }
            if (!(abstractC39621IsB instanceof C39541Iqi)) {
                return C42023Ju0.A00(null, null, AbstractC36437HSs.A0u(abstractC39621IsB), new C41778JnO(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43989Kok.A01(abstractC39621IsB, 4), 2132026375), null, null, null, 16777151, 0L, false, false, false, false);
            }
            C41775JnL c41775JnLA00 = !AbstractC36439HSu.A0l(abstractC39621IsB.A05).A0F ? C41775JnL.A00(null, abstractC39621IsB.requireContext().getString(2132025592), C0RG.A01, C18N.A0t(abstractC39621IsB.requireContext(), 2132025592), C36628Had.A00(abstractC39621IsB, 37)) : null;
            return C42023Ju0.A00(null, null, AbstractC36437HSs.A0u(abstractC39621IsB), new C41778JnO(EnumC40032Iyw.A0k, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43989Kok.A01(abstractC39621IsB, 8), 2132026531), null, null, c41775JnLA00 != null ? C24750yX.A07(c41775JnLA00) : C17700kr.A00, 16776767, 0L, false, false, true, false);
        }
        if (this instanceof C39619Is9) {
            return AbstractC36435HSq.A1E(((C39619Is9) this).A00);
        }
        if (this instanceof C39631IsL) {
            return AbstractC36435HSq.A1E(((C39631IsL) this).A02);
        }
        if (this instanceof C39625IsF) {
            return AbstractC36435HSq.A1E(((C39625IsF) this).A00);
        }
        if (this instanceof C39624IsE) {
            return AbstractC36435HSq.A1E(((C39624IsE) this).A00);
        }
        if (this instanceof C39626IsG) {
            return AbstractC36435HSq.A1E(((C39626IsG) this).A00);
        }
        if (this instanceof C39618Is8) {
            return C42023Ju0.A00(null, null, AbstractC36437HSs.A0u(this), new C41778JnO(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43955Ko3.A00, 2132026375), EnumC40033Iyx.A3J, C18N.A0t(requireContext(), 2132026374), null, 16775850, AbstractC165627oS.A0F(), false, false, true, false);
        }
        if (!(this instanceof C39620IsA)) {
            if (this instanceof C39627IsH) {
                String strA0t = C18N.A0t(requireContext(), 2132018429);
                EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0R;
                boolean z2 = AbstractC41134Jcj.A01(this).A08;
                C29Y c29y = C29X.A02;
                int iA00 = JHQ.A00(requireContext(), A03(), EnumC40033Iyx.A3J);
                Integer num = C0RG.A00;
                return new C42023Ju0(null, AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(num, new C480229l(iA00))), A03(), new C41778JnO(EnumC40032Iyw.A0V, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, num, C43955Ko3.A00, 2132026375), C39673It1.A00, null, null, enumC40028Iys, strA0t, null, null, 16624812, false, true, z2, false, false);
            }
            if (this instanceof C39606Irw) {
                Fragment fragment2 = this.mParentFragment;
                return (!(fragment2 instanceof C39637IsR) || (c39637IsR = (C39637IsR) fragment2) == null) ? AbstractC36437HSs.A0u(this) : c39637IsR.A0J();
            }
            if (!(this instanceof C39604Iru)) {
                return AbstractC36437HSs.A0u(this);
            }
            Fragment fragment3 = this.mParentFragment;
            return (!(fragment3 instanceof C39648Isc) || (c39648Isc = (C39648Isc) fragment3) == null) ? AbstractC36437HSs.A0u(this) : c39648Isc.A0J(requireContext(), C37464HrD.A01(c39648Isc));
        }
        String strA0t2 = C18N.A0t(requireContext(), 2132018429);
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A0U;
        boolean z3 = AbstractC41134Jcj.A01(this).A08;
        C29Y c29y2 = C29X.A02;
        int iA002 = JHQ.A00(requireContext(), A03(), EnumC40033Iyx.A3J);
        Integer num2 = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(num2, new C480229l(iA002)));
        EnumC39955Ixc enumC39955IxcA03 = A03();
        C39673It1 c39673It1 = C39673It1.A00;
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0V;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2O;
        C41778JnO c41778JnO = new C41778JnO(enumC40032Iyw, null, enumC40033Iyx, null, null, null, EnumC40028Iys.A02, null, num2, C43955Ko3.A00, 2132026375);
        String strA0t3 = C18N.A0t(requireContext(), 2132032658);
        EnumC40032Iyw enumC40032Iyw2 = EnumC40032Iyw.A0P;
        C36628Had c36628HadA00 = C36628Had.A00(this, 11);
        EnumC40028Iys enumC40028Iys3 = EnumC40028Iys.A0P;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2G;
        return new C42023Ju0(null, null, c29xA0d, enumC39955IxcA03, c41778JnO, c39673It1, null, null, enumC40028Iys2, strA0t2, null, null, AbstractC16250gj.A1H(new C41775JnL(enumC40032Iyw2, enumC40033Iyx, enumC40033Iyx2, enumC40028Iys3, null, num2, strA0t3, c36628HadA00, true), new C41775JnL(EnumC40032Iyw.A2P, enumC40033Iyx, enumC40033Iyx2, enumC40028Iys3, null, num2, C18N.A0t(requireContext(), 2132021111), C36628Had.A00(this, 10), true)), AbstractC165627oS.A0H(), false, false, false, true, z3, false, false, false, true, false);
    }

    public boolean A05() {
        ImagineGenerationImageRepository imagineGenerationImageRepository;
        AbstractC37452Hqt abstractC37452HqtA1B;
        J14 j14;
        Object value;
        if (this instanceof C39630IsK) {
            Fragment fragment = this.mParentFragment;
            C24750yX.A0K(fragment, "null cannot be cast to non-null type com.meta.metaai.psi.fragment.MetaAIPsiBaseLauncherFragment");
            ((C39636IsQ) fragment).A0J();
            return true;
        }
        if (this instanceof C39632IsM) {
            C39632IsM c39632IsM = (C39632IsM) this;
            ImagineVideoViewModel imagineVideoViewModelA0t = AbstractC36437HSs.A0t(c39632IsM);
            C41786JnX c41786JnX = imagineVideoViewModelA0t.A0D;
            Integer num = C0RG.A00;
            ImagineVideoParams imagineVideoParams = imagineVideoViewModelA0t.A0G;
            String str = imagineVideoParams.A08;
            c41786JnX.A02(num, num, str, null, str, null, null, "ImagineVideoViewModel", JH9.A00(imagineVideoParams), imagineVideoParams.A0B, ImagineVideoViewModel.A02(imagineVideoViewModelA0t, null), false, true);
            C0WF c0wf = imagineVideoViewModelA0t.A0Q;
            if (!AbstractC36435HSq.A1D(c0wf).A0f) {
                if (AbstractC36435HSq.A1D(c0wf).A0e) {
                    C0WC c0wc = imagineVideoViewModelA0t.A0O;
                    do {
                        value = c0wc.getValue();
                    } while (!c0wc.AH4(value, C42034JuE.A00(null, null, null, (C42034JuE) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -1025, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                    return true;
                }
                if (imagineVideoViewModelA0t.A01 != null) {
                    imagineVideoViewModelA0t.A0N.DG3(C41732Jmd.A00);
                    return true;
                }
            }
            C39632IsM.A01(c39632IsM);
            return true;
        }
        if (this instanceof AbstractC39621IsB) {
            AbstractC39621IsB abstractC39621IsB = (AbstractC39621IsB) this;
            if (abstractC39621IsB instanceof C39541Iqi) {
                C2IO.A02(null);
                boolean z = AbstractC36439HSu.A0l(abstractC39621IsB.A05).A0F;
                abstractC37452HqtA1B = AbstractC36435HSq.A1B(abstractC39621IsB.A06);
                if (!z) {
                    j14 = C39559Ir0.A00;
                }
                abstractC37452HqtA1B.A08(j14);
                return true;
            }
            abstractC37452HqtA1B = AbstractC36435HSq.A1B(abstractC39621IsB.A06);
            j14 = C39550Iqr.A00;
            abstractC37452HqtA1B.A08(j14);
            return true;
        }
        if (this instanceof C39623IsD) {
            C37447Hqo c37447Hqo = (C37447Hqo) ((C39623IsD) this).A00.getValue();
            c37447Hqo.A0I.ADv(null);
            imagineGenerationImageRepository = c37447Hqo.A05;
        } else {
            if (!(this instanceof C39622IsC)) {
                if (!(this instanceof C39626IsG)) {
                    return false;
                }
                AbstractC41823JoG.A01(this).A0J();
                return true;
            }
            C37457Hr2 c37457Hr2 = (C37457Hr2) ((C39622IsC) this).A00.getValue();
            c37457Hr2.A0D.ADv(null);
            imagineGenerationImageRepository = c37457Hr2.A05;
        }
        imagineGenerationImageRepository.A08();
        imagineGenerationImageRepository.A04.A00.evictAll();
        imagineGenerationImageRepository.A09();
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1431943775);
        ((AbstractC39424Ioo) this.A02.getValue()).A0G(A04());
        EnumC39955Ixc enumC39955IxcA03 = A03();
        C43762Kkk c43762KkkA01 = C43762Kkk.A01(this, 13);
        C24750yX.A0G(enumC39955IxcA03, 1);
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        AnonymousClass473 anonymousClass473A0r = AbstractC36437HSs.A0r(this);
        InterfaceC44164Ks8 interfaceC44164Ks8 = (InterfaceC44164Ks8) this.A00.getValue();
        LithoView lithoViewA01 = AbstractC41938Js5.A01(contextRequireContext, this, AbstractC41938Js5.A03(contextRequireContext2, enumC39955IxcA03, interfaceC44164Ks8 instanceof KKK ? interfaceC44164Ks8 : null, anonymousClass473A0r, c43762KkkA01), enumC39955IxcA03);
        C0DX.A08(850272717, iA02);
        return lithoViewA01;
    }
}
