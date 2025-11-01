package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PopoverParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hqz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37455Hqz extends AndroidViewModel {
    public int A00;
    public Application A01;
    public J66 A02;
    public AnonymousClass473 A03;
    public EnumC39781Iuo A04;
    public C41805Jnw A05;
    public C41854JqZ A06;
    public C42000JtW A07;
    public ImagineGenerationImageRepository A08;
    public JYL A09;
    public C41688Jlp A0A;
    public AbstractC40253J6q A0B;
    public AbstractC40110J0z A0C;
    public ImagineCreateParams A0D;
    public ImagineFeature A0E;
    public PopoverParams A0F;
    public ImagineNetworkService A0G;
    public MetaAIFeedbackNetworkService A0H;
    public MetaAINuxRepository A0I;
    public String A0J;
    public String A0K;
    public List A0L;
    public C0K4 A0M;
    public C06E A0N;
    public InterfaceC880948m A0O;
    public InterfaceC880948m A0P;
    public InterfaceC880948m A0Q;
    public InterfaceC17500kW A0R;
    public InterfaceC17500kW A0S;
    public C0WC A0T;
    public C0WC A0U;
    public C0WC A0V;
    public C0WC A0W;
    public C0WC A0X;
    public C0WC A0Y;
    public C0WF A0Z;
    public C0WF A0a;
    public C0WF A0b;
    public C0WF A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public String[] A0l;

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C41754Jmz A00(ImagineSuggestion imagineSuggestion) {
        C03R c03rA17;
        String str;
        Integer num = C0RG.A01;
        String str2 = imagineSuggestion.A07;
        PromptSummaryData promptSummaryData = null;
        if (str2 == null) {
            return null;
        }
        String str3 = imagineSuggestion.A08;
        String str4 = imagineSuggestion.A0B;
        String str5 = imagineSuggestion.A0A;
        EnumC39826IvX enumC39826IvX = EnumC39826IvX.A04;
        ImagineCreateParams imagineCreateParams = this.A0D;
        MediaEditParams mediaEditParams = imagineCreateParams.A07;
        if (mediaEditParams != null) {
            Integer num2 = mediaEditParams.A05;
            Integer num3 = mediaEditParams.A04;
            c03rA17 = (num2 == null || num3 == null) ? imagineCreateParams.A04 == ImageAspectRatio.A03 ? ImagineNetworkService.A0B : ImagineNetworkService.A0A : C18N.A17(num2, num3);
        }
        EnumC40013Iyc enumC40013Iyc = imagineSuggestion.A03 == EnumC39849Ivu.A0B ? EnumC40013Iyc.A04 : EnumC40013Iyc.A02;
        SuggestionsPromptMetadata suggestionsPromptMetadata = imagineSuggestion.A04;
        if (suggestionsPromptMetadata != null && (str = suggestionsPromptMetadata.A05) != null) {
            promptSummaryData = new PromptSummaryData(str, null, num, null);
        }
        return new C41754Jmz(null, new ImagineGeneratedMedia(enumC39826IvX, enumC40013Iyc, promptSummaryData, null, suggestionsPromptMetadata, null, str2, "", str3, null, str4, str5, null, null, null, null, null, imagineSuggestion.A09, AnonymousClass001.A0t(), c03rA17, imagineSuggestion.A0D, false), num, str3);
    }

    public static final void A01(C37455Hqz c37455Hqz) {
        if (c37455Hqz.A0O.BV1()) {
            C42000JtW c42000JtW = c37455Hqz.A07;
            C0K4 c0k4 = c42000JtW.A05;
            AbstractC36435HSq.A0y(c0k4).markerEnd(325715894, (short) 4);
            AbstractC36435HSq.A0y(c0k4).markerEnd(325725822, (short) 4);
            c42000JtW.A00 = null;
            c37455Hqz.A0O.ADv(null);
        }
    }

    public static final void A02(C37455Hqz c37455Hqz) {
        C42853KNy c42853KNy;
        List list;
        ImagineGenerationImageRepository imagineGenerationImageRepository = c37455Hqz.A08;
        Object value = imagineGenerationImageRepository.A0B.getValue();
        if (!(value instanceof C42853KNy) || (c42853KNy = (C42853KNy) value) == null || (list = c42853KNy.A01) == null || !(!list.isEmpty())) {
            A03(c37455Hqz);
        }
        A04(c37455Hqz, new C39508IqB((InterfaceC44182KsQ) imagineGenerationImageRepository.A0E.getValue()), false);
    }

    public static final void A03(C37455Hqz c37455Hqz) {
        c37455Hqz.A0Q.ADv(null);
        c37455Hqz.A0Q = c37455Hqz.A08.A06(c37455Hqz.A02, c37455Hqz.A0g, c37455Hqz.A0i, c37455Hqz.A0e, !c37455Hqz.A0h, c37455Hqz.A0f);
    }

    public static final void A04(C37455Hqz c37455Hqz, AbstractC40253J6q abstractC40253J6q, boolean z) {
        C39509IqC c39509IqC;
        JZE jze;
        C06E c06e = c37455Hqz.A0N;
        if (!c06e.isEmpty() && c06e.A0P().getClass() == abstractC40253J6q.getClass()) {
            c06e.removeFirst();
        }
        if (c06e.isEmpty() && z) {
            c06e.addFirst(new C39508IqB((InterfaceC44182KsQ) c37455Hqz.A08.A0E.getValue()));
        }
        c06e.addFirst(abstractC40253J6q);
        while (!AbstractC22355AkG.A1a(abstractC40253J6q, c37455Hqz.A0U)) {
        }
        if (!(abstractC40253J6q instanceof C39509IqC) || (jze = (c39509IqC = (C39509IqC) abstractC40253J6q).A00) == null) {
            return;
        }
        A0B(c37455Hqz, jze.A01, c39509IqC.A01, false, ((C41770JnF) c37455Hqz.A0W.getValue()).A03);
    }

    public static final void A05(C37455Hqz c37455Hqz, AbstractC40110J0z abstractC40110J0z) {
        while (!AbstractC22355AkG.A1a(abstractC40110J0z, c37455Hqz.A0V)) {
        }
    }

    public static final void A06(C37455Hqz c37455Hqz, J10 j10) {
        if (c37455Hqz.A0g) {
            C39516IqJ c39516IqJ = new C39516IqJ();
            c39516IqJ.A00 = j10;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A05(c37455Hqz, c39516IqJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(C37455Hqz c37455Hqz, ImagineSuggestion imagineSuggestion, int i) {
        String str;
        ImagineSuggestion imagineSuggestion2;
        int iA0D = AbstractC36436HSr.A0D(imagineSuggestion.A01, 0);
        if (iA0D == 1) {
            str = "contextual";
        } else if (iA0D == 3) {
            str = "user_generated";
        } else {
            if (iA0D != 2 && iA0D != 0) {
                throw C18N.A16();
            }
            str = "suggested";
        }
        c37455Hqz.A0K = str;
        C41805Jnw c41805Jnw = c37455Hqz.A05;
        EnumC39849Ivu enumC39849Ivu = imagineSuggestion.A03;
        boolean zA1W = C18O.A1W(enumC39849Ivu, EnumC39849Ivu.A0B);
        boolean z = imagineSuggestion.A0D;
        c41805Jnw.A0A(str, enumC39849Ivu.name(), String.valueOf(imagineSuggestion.A09), i, zA1W, false, z);
        C41854JqZ.A00(c37455Hqz.A06, "icebreaker_tile_clicked");
        int iOrdinal = enumC39849Ivu.ordinal();
        if (iOrdinal != 8) {
            if (iOrdinal == 16) {
                C40267J7i c40267J7i = (C40267J7i) c37455Hqz.A0M.getValue();
                if (c40267J7i != null) {
                    c40267J7i.A00(EnumC40062Izc.ICEBREAKER_CLICK, AnonymousClass001.A0K());
                }
            } else if (iOrdinal != 9) {
                if (iOrdinal != 3 && iOrdinal != 17) {
                    return;
                }
                if (c37455Hqz.A0f) {
                    C39514IqH c39514IqH = new C39514IqH();
                    c39514IqH.A00 = imagineSuggestion;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A05(c37455Hqz, c39514IqH);
                    return;
                }
            } else if (c37455Hqz.A08.A00 == EnumC39782Iup.A03) {
                C39525IqS c39525IqS = new C39525IqS();
                c39525IqS.A01 = imagineSuggestion;
                c39525IqS.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A06(c37455Hqz, c39525IqS);
                return;
            }
        }
        String str2 = imagineSuggestion.A08;
        A0B(c37455Hqz, str2, null, false, imagineSuggestion.A0C);
        if (z) {
            imagineSuggestion2 = imagineSuggestion;
            if (c37455Hqz.A0D.A0F != C0RG.A01) {
                imagineSuggestion2 = null;
            }
        }
        A08(c37455Hqz, imagineSuggestion2, imagineSuggestion.A04, str2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A08(C37455Hqz c37455Hqz, ImagineSuggestion imagineSuggestion, SuggestionsPromptMetadata suggestionsPromptMetadata, String str, String str2) {
        C40267J7i c40267J7i;
        boolean zAreEqual;
        EnumC40062Izc enumC40062Izc;
        C41754Jmz c41754Jmz;
        boolean z;
        boolean z2;
        Integer num;
        String str3;
        C41754Jmz c41754Jmz2;
        ImagineGeneratedMedia imagineGeneratedMedia;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        String str4;
        C41754Jmz c41754JmzA00;
        c37455Hqz.A0j = true;
        String strA0r = AbstractC93744aC.A0r(str);
        boolean z3 = c37455Hqz.A0g;
        if (z3 && AbstractC22359AkK.A1a(c37455Hqz.A0Y) && c37455Hqz.A08.A00 == EnumC39782Iup.A03) {
            C41854JqZ.A00(c37455Hqz.A06, "icebreakers_screen_launch_memu_onboarding");
            A06(c37455Hqz, new C39529IqW(suggestionsPromptMetadata, strA0r, str2, false));
            return;
        }
        AbstractC40253J6q abstractC40253J6q = c37455Hqz.A0B;
        if (abstractC40253J6q instanceof C39508IqB) {
            C41854JqZ.A00(c37455Hqz.A06, "icebreakers_screen_prompt_submitted");
            c37455Hqz.A05.A06(EnumC40060Iza.ICEBREAKER, c37455Hqz.A0K, z3 && A0C(c37455Hqz, strA0r));
            if (c37455Hqz.A0E == ImagineFeature.A07 && c37455Hqz.A0h && (c40267J7i = (C40267J7i) c37455Hqz.A0M.getValue()) != null) {
                zAreEqual = C24750yX.areEqual(c37455Hqz.A0K, "suggested");
                enumC40062Izc = EnumC40062Izc.GENERATE_BUTTON_CLICK;
                c40267J7i.A00(enumC40062Izc, Boolean.valueOf(zAreEqual));
            }
        } else if (abstractC40253J6q instanceof C39509IqC) {
            C41854JqZ.A00(c37455Hqz.A06, "result_screen_prompt_submitted");
            c37455Hqz.A05.A06(EnumC40060Iza.RESULT, c37455Hqz.A0K, z3 && A0C(c37455Hqz, strA0r));
            if (c37455Hqz.A0E == ImagineFeature.A07 && c37455Hqz.A0h && (c40267J7i = (C40267J7i) c37455Hqz.A0M.getValue()) != null) {
                zAreEqual = C24750yX.areEqual(c37455Hqz.A0K, "suggested");
                enumC40062Izc = EnumC40062Izc.REGENERATE_BUTTON_CLICK;
                c40267J7i.A00(enumC40062Izc, Boolean.valueOf(zAreEqual));
            }
        } else if (abstractC40253J6q instanceof C39510IqD) {
            C41854JqZ.A00(c37455Hqz.A06, "topical_result_screen_prompt_submitted");
            c37455Hqz.A05.A06(EnumC40060Iza.TOPICAL_RESULT, c37455Hqz.A0K, z3 && A0C(c37455Hqz, strA0r));
        }
        if (strA0r.length() == 0 || AbstractC18130li.A0Q(strA0r)) {
            return;
        }
        A01(c37455Hqz);
        JYL jyl = c37455Hqz.A09;
        C40318J9n c40318J9n = (C40318J9n) jyl.A04.getValue();
        if (c40318J9n != null) {
            c41754Jmz = new C41754Jmz(null, c40318J9n.A02, C0RG.A01, strA0r);
            if (A0C(c37455Hqz, strA0r)) {
                c41754Jmz = null;
            }
        }
        jyl.A00();
        if (imagineSuggestion != null && (c41754JmzA00 = c37455Hqz.A00(imagineSuggestion)) != null) {
            c41754Jmz = c41754JmzA00;
        }
        List listA1F = AbstractC16250gj.A1F(c41754Jmz);
        int i = c37455Hqz.A00;
        A04(c37455Hqz, new C39509IqC(new JZE(strA0r, listA1F, i, false), str2, false, !C42031JuB.A07(c37455Hqz.A03)), false);
        int size = i - listA1F.size();
        if (size > 0) {
            boolean zAreEqual2 = C24750yX.areEqual(c37455Hqz.A0K, "suggested");
            A01(c37455Hqz);
            ImagineGenerationImageRepository imagineGenerationImageRepository = c37455Hqz.A08;
            imagineGenerationImageRepository.A04.A00.evictAll();
            imagineGenerationImageRepository.A09();
            String strA04 = C24750yX.A04(strA0r);
            if (strA04.length() > 0) {
                strA04 = AbstractC10760Rg.A0N(AbstractC93734aB.A18(strA04, 1), Character.toUpperCase(strA04.charAt(0)));
            }
            C0WF c0wf = imagineGenerationImageRepository.A0D;
            JZE jze = (JZE) c0wf.getValue();
            SuggestionsPromptMetadata suggestionsPromptMetadata2 = null;
            String str5 = jze != null ? jze.A01 : null;
            JZE jze2 = (JZE) c0wf.getValue();
            if (jze2 != null) {
                List<C41754Jmz> list = jze2.A02;
                if ((list instanceof Collection) && list.isEmpty()) {
                    z = false;
                } else {
                    for (C41754Jmz c41754Jmz3 : list) {
                        if (c41754Jmz3.A00 != null || ((imagineGeneratedMedia2 = c41754Jmz3.A01) != null && (str4 = imagineGeneratedMedia2.A0H) != null && !AbstractC18130li.A0Q(str4))) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                }
            }
            boolean zAreEqual3 = C24750yX.areEqual(strA04, str5);
            ImagineCreateParams imagineCreateParams = c37455Hqz.A0D;
            if (!imagineCreateParams.A0P || zAreEqual2) {
                z2 = false;
            } else {
                z2 = true;
                if (z) {
                }
            }
            if (zAreEqual3) {
                JZE jze3 = (JZE) c0wf.getValue();
                if (jze3 != null && (c41754Jmz2 = (C41754Jmz) AbstractC12100Xa.A0X(jze3.A02)) != null && (imagineGeneratedMedia = c41754Jmz2.A01) != null) {
                    suggestionsPromptMetadata2 = imagineGeneratedMedia.A04;
                }
                boolean z4 = !z;
                boolean z5 = false;
                if (c37455Hqz.A0g && (num = c37455Hqz.A0D.A0E) != C0RG.A00) {
                    if (num != C0RG.A0C) {
                        z5 = c37455Hqz.A0k;
                    } else if (num == C0RG.A01 && !z4) {
                        z5 = true;
                    }
                }
                boolean z6 = imagineCreateParams.A0W;
                boolean zA07 = C42031JuB.A07(c37455Hqz.A03);
                C24750yX.A0G(c37455Hqz.A03, 0);
                C1BN.A0A();
                boolean zA1X = C18N.A1X(C1CO.A08(), 36324217755358615L);
                C1BN.A0A();
                c37455Hqz.A0O = imagineGenerationImageRepository.A07(c41754Jmz, suggestionsPromptMetadata2, strA04, str2, size, zAreEqual2, z5, z6, zA07, zA1X, C18N.A1X(C1CO.A08(), 36324217756013982L), z2);
                c37455Hqz.A0K = "user_generated";
                c37455Hqz.A04 = EnumC39781Iuo.A03;
            }
            suggestionsPromptMetadata2 = suggestionsPromptMetadata;
            boolean z7 = suggestionsPromptMetadata2 == null || (str3 = suggestionsPromptMetadata2.A01) == null || AbstractC18130li.A0Q(str3);
            boolean z42 = !z7;
            boolean z52 = false;
            if (c37455Hqz.A0g) {
                if (num != C0RG.A0C) {
                }
            }
            boolean z62 = imagineCreateParams.A0W;
            boolean zA072 = C42031JuB.A07(c37455Hqz.A03);
            C24750yX.A0G(c37455Hqz.A03, 0);
            C1BN.A0A();
            boolean zA1X2 = C18N.A1X(C1CO.A08(), 36324217755358615L);
            C1BN.A0A();
            c37455Hqz.A0O = imagineGenerationImageRepository.A07(c41754Jmz, suggestionsPromptMetadata2, strA04, str2, size, zAreEqual2, z52, z62, zA072, zA1X2, C18N.A1X(C1CO.A08(), 36324217756013982L), z2);
            c37455Hqz.A0K = "user_generated";
            c37455Hqz.A04 = EnumC39781Iuo.A03;
        }
    }

    public static final void A09(C37455Hqz c37455Hqz, SpotlightItem spotlightItem, int i, int i2) {
        ImagineSuggestion imagineSuggestion;
        boolean z;
        List list = spotlightItem.A02;
        ImagineSuggestion imagineSuggestion2 = (ImagineSuggestion) AbstractC12100Xa.A0U(list);
        EnumC39849Ivu enumC39849Ivu = imagineSuggestion2.A03;
        boolean zA1W = C18O.A1W(enumC39849Ivu, EnumC39849Ivu.A0B);
        c37455Hqz.A05.A0A("suggested", enumC39849Ivu.name(), String.valueOf(imagineSuggestion2.A09), i, zA1W, true, imagineSuggestion2.A0D);
        C41854JqZ.A00(c37455Hqz.A06, "spotlight_tile_clicked");
        if (list.isEmpty()) {
            return;
        }
        if (zA1W && c37455Hqz.A08.A00 == EnumC39782Iup.A03) {
            C39526IqT c39526IqT = new C39526IqT();
            c39526IqT.A02 = spotlightItem;
            c39526IqT.A00 = i;
            c39526IqT.A01 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A06(c37455Hqz, c39526IqT);
            return;
        }
        if (!spotlightItem.A00() || !c37455Hqz.A0d) {
            if (!list.isEmpty() && (!(list instanceof Collection) || !list.isEmpty())) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((ImagineSuggestion) it.next()).A03 == EnumC39849Ivu.A0A) {
                        if (c37455Hqz.A0f) {
                            imagineSuggestion = (ImagineSuggestion) AbstractC12100Xa.A0U(list);
                        }
                    }
                }
                imagineSuggestion = (ImagineSuggestion) AbstractC12100Xa.A0U(list);
                if (imagineSuggestion.A03 == EnumC39849Ivu.A04) {
                }
                String str = imagineSuggestion.A08;
                A0B(c37455Hqz, str, null, false, imagineSuggestion.A0C);
                A08(c37455Hqz, null, imagineSuggestion.A04, str, null);
                return;
            }
            imagineSuggestion = (ImagineSuggestion) AbstractC12100Xa.A0U(list);
            if (imagineSuggestion.A03 == EnumC39849Ivu.A04 || !c37455Hqz.A0f) {
                String str2 = imagineSuggestion.A08;
                A0B(c37455Hqz, str2, null, false, imagineSuggestion.A0C);
                A08(c37455Hqz, null, imagineSuggestion.A04, str2, null);
                return;
            }
            C39514IqH c39514IqH = new C39514IqH();
            c39514IqH.A00 = imagineSuggestion;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A05(c37455Hqz, c39514IqH);
            return;
        }
        c37455Hqz.A0P.ADv(null);
        A01(c37455Hqz);
        ImagineGenerationImageRepository imagineGenerationImageRepository = c37455Hqz.A08;
        imagineGenerationImageRepository.A08();
        imagineGenerationImageRepository.A09();
        String str3 = spotlightItem.A01;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = spotlightItem.A00;
        if (str4 == null) {
            str4 = "";
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((ImagineSuggestion) obj).A0D) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            C41754Jmz c41754JmzA00 = c37455Hqz.A00((ImagineSuggestion) it2.next());
            if (c41754JmzA00 != null) {
                arrayListA0t2.add(c41754JmzA00);
            }
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                if (((ImagineSuggestion) it3.next()).A0C) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        A0B(c37455Hqz, null, null, false, z);
        A04(c37455Hqz, new C39510IqD(str3, str4, arrayListA0t2, !MetaAINuxRepository.A00(c37455Hqz.A0I).getBoolean("topical_results_long_press_tooltip", false)), false);
        ImagineGenerationImageRepository imagineGenerationImageRepository2 = c37455Hqz.A08;
        imagineGenerationImageRepository2.A08();
        imagineGenerationImageRepository2.A09();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj2 : list) {
            if (((ImagineSuggestion) obj2).A0D) {
                arrayListA0t3.add(obj2);
            }
        }
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        Iterator it4 = arrayListA0t3.iterator();
        while (it4.hasNext()) {
            C41754Jmz c41754JmzA002 = c37455Hqz.A00((ImagineSuggestion) it4.next());
            if (c41754JmzA002 != null) {
                arrayListA0t4.add(c41754JmzA002);
            }
        }
        c37455Hqz.A0P = ImagineGenerationImageRepository.A03(imagineGenerationImageRepository2, spotlightItem, c37455Hqz.A0D.A0E, arrayListA0t4, C42031JuB.A07(c37455Hqz.A03));
    }

    public static final void A0A(C37455Hqz c37455Hqz, EnumC39840Ivl enumC39840Ivl, String str, String str2) {
        AbstractC42681u7.A02(null, null, new C43321KdO(c37455Hqz, enumC39840Ivl, str, str2, null, 6), ViewModelKt.getViewModelScope(c37455Hqz), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0B(C37455Hqz c37455Hqz, String str, String str2, boolean z, boolean z2) {
        String strA04;
        String strA0r;
        PromptParams promptParams;
        boolean z3;
        ImagineGenerationImageRepository imagineGenerationImageRepository;
        boolean z4;
        boolean z5;
        if (str != null) {
            strA04 = C24750yX.A04(str);
            if (strA04.length() > 0) {
                strA04 = AbstractC10760Rg.A0N(AbstractC93734aB.A18(strA04, 1), Character.toUpperCase(strA04.charAt(0)));
            }
            if (strA04 != null) {
                strA0r = AbstractC93744aC.A0r(strA04);
            }
            String str3 = C24750yX.areEqual(strA0r, str2 == null ? AbstractC93744aC.A0r(str2) : null) ? null : str2;
            promptParams = c37455Hqz.A0D.A09;
            if (promptParams != null || !promptParams.A03) {
                z3 = z2;
            }
            if (strA04 != null || AbstractC18130li.A0Q(strA04)) {
                c37455Hqz.A0Y.DG3(false);
            }
            imagineGenerationImageRepository = c37455Hqz.A08;
            if (imagineGenerationImageRepository.A0G) {
                imagineGenerationImageRepository.A06.A04 = z3;
            }
            C0WC c0wc = c37455Hqz.A0W;
            C24750yX.A0G(c37455Hqz.A03, 0);
            if (promptParams == null) {
                z4 = promptParams.A02;
                z5 = promptParams.A04;
            } else {
                z4 = false;
                z5 = true;
            }
            c0wc.DG3(new C41770JnF(strA04, str3, z3, z, true, z4, z5, false));
        }
        strA04 = null;
        strA0r = null;
        if (C24750yX.areEqual(strA0r, str2 == null ? AbstractC93744aC.A0r(str2) : null)) {
        }
        promptParams = c37455Hqz.A0D.A09;
        if (promptParams != null) {
            if (z2) {
            }
        }
        if (strA04 != null) {
            c37455Hqz.A0Y.DG3(false);
        }
        imagineGenerationImageRepository = c37455Hqz.A08;
        if (imagineGenerationImageRepository.A0G) {
        }
        C0WC c0wc2 = c37455Hqz.A0W;
        C24750yX.A0G(c37455Hqz.A03, 0);
        if (promptParams == null) {
        }
        c0wc2.DG3(new C41770JnF(strA04, str3, z3, z, true, z4, z5, false));
    }

    public static final boolean A0C(C37455Hqz c37455Hqz, String str) {
        if (str != null) {
            List list = c37455Hqz.A0L;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((C03L) it.next()).A08(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void A0D() {
        String str;
        String str2;
        C41754Jmz c41754Jmz;
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (this.A0D.A0d) {
            ImagineGenerationImageRepository imagineGenerationImageRepository = this.A08;
            JTY jty = imagineGenerationImageRepository.A06;
            if (jty.A01 != null || jty.A02 != null) {
                if (AnonymousClass001.A1S(jty.A00)) {
                    A05(this, new C39524IqR(null, false));
                    imagineGenerationImageRepository.A06.A00 = null;
                    return;
                }
                A05(this, C39521IqO.A00);
                JTY jty2 = imagineGenerationImageRepository.A06;
                if (jty2.A01 != null) {
                    JZE jze = (JZE) imagineGenerationImageRepository.A0D.getValue();
                    String str3 = (jze == null || (c41754Jmz = (C41754Jmz) AbstractC12100Xa.A0V(jze.A02)) == null || (imagineGeneratedMedia = c41754Jmz.A01) == null) ? null : imagineGeneratedMedia.A07;
                    boolean z = imagineGenerationImageRepository.A0G ? jty2.A04 : false;
                    A04(this, new C39509IqC(jze, str3, false, !C42031JuB.A07(this.A03)), true);
                    A0B(this, jze != null ? jze.A01 : null, str3, false, z);
                } else if (jty2.A02 != null) {
                    C0WF c0wf = imagineGenerationImageRepository.A0F;
                    String str4 = ((J9P) c0wf.getValue()).A00.A01;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = ((J9P) c0wf.getValue()).A00.A00;
                    A04(this, new C39510IqD(str4, str5 != null ? str5 : "", ((J9P) c0wf.getValue()).A01, !MetaAINuxRepository.A00(this.A0I).getBoolean("topical_results_long_press_tooltip", false)), false);
                    A0B(this, null, null, false, false);
                }
                imagineGenerationImageRepository.A09();
                return;
            }
        }
        ImagineFeature imagineFeature = this.A0E;
        switch (imagineFeature.ordinal()) {
            case 0:
            case 2:
                C41805Jnw c41805Jnw = this.A05;
                ImagineCreateParams imagineCreateParams = c41805Jnw.A01;
                c41805Jnw.A02.A08(EnumC40067Izh.CREATE, TIM.A00(imagineCreateParams.A06), imagineCreateParams.A0L);
                if (TIM.A00(c41805Jnw.A01.A06) == EnumC56836SXz.A0y) {
                    C41805Jnw.A01(c41805Jnw, "unknown_imagine_source");
                }
                A05(this, C39521IqO.A00);
                A03(this);
                PromptParams promptParams = this.A0D.A09;
                if (promptParams != null) {
                    str = promptParams.A01;
                    str2 = promptParams.A00;
                } else {
                    str = null;
                    str2 = null;
                }
                if (imagineFeature == ImagineFeature.A07) {
                    if (str != null && str.length() != 0) {
                        A0B(this, str, str2, false, false);
                    }
                } else if (str != null && str.length() != 0) {
                    A08(this, null, null, str, str2);
                    A0B(this, str, str2, false, false);
                    return;
                }
                A04(this, new C39508IqB(KO0.A00), false);
                return;
            case 1:
            case 3:
            case 4:
            case 5:
                this.A05.A03();
                MediaEditParams mediaEditParams = this.A0D.A07;
                if (mediaEditParams != null) {
                    A05(this, new C39524IqR(mediaEditParams, mediaEditParams.A0E));
                    return;
                }
                return;
            default:
                throw C18N.A16();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f9  */
    /* JADX WARN: Type inference failed for: r2v19, types: [com.meta.metaai.imagine.service.model.ImagineSuggestion, com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0E(InterfaceC44170KsE interfaceC44170KsE, boolean z) {
        Object value;
        Object c39508IqB;
        C39508IqB c39508IqB2;
        C41854JqZ c41854JqZ;
        String str;
        String string;
        String str2;
        ?? r2;
        Object value2;
        Object c39510IqD;
        boolean z2;
        AbstractC40110J0z abstractC40110J0z;
        boolean z3;
        boolean z4;
        boolean z5;
        C39508IqB c39508IqB3;
        C41805Jnw c41805Jnw;
        String str3;
        boolean z6;
        EnumC40060Iza enumC40060Iza;
        C40267J7i c40267J7i;
        AbstractC40110J0z c39524IqR;
        String str4;
        String str5;
        if (interfaceC44170KsE instanceof KMG) {
            KMG kmg = (KMG) interfaceC44170KsE;
            boolean z7 = kmg.A03;
            int i = kmg.A00;
            boolean z8 = kmg.A04;
            EnumC39849Ivu enumC39849Ivu = kmg.A01;
            String str6 = kmg.A02;
            C41854JqZ.A00(this.A06, "spotlight_tile_visible");
            this.A05.A09("suggested", enumC39849Ivu.name(), str6, i, z7, true, z8);
            return;
        }
        if (interfaceC44170KsE instanceof KMD) {
            KMD kmd = (KMD) interfaceC44170KsE;
            A09(this, kmd.A02, kmd.A00, kmd.A01);
            return;
        }
        if (interfaceC44170KsE instanceof KMC) {
            KMC kmc = (KMC) interfaceC44170KsE;
            A07(this, kmc.A01, kmc.A00);
            return;
        }
        if (!(interfaceC44170KsE instanceof KMK)) {
            if (interfaceC44170KsE instanceof KMI) {
                KMI kmi = (KMI) interfaceC44170KsE;
                boolean z9 = kmi.A04;
                int i2 = kmi.A00;
                boolean z10 = kmi.A05;
                EnumC39996IyL enumC39996IyL = kmi.A01;
                EnumC39849Ivu enumC39849Ivu2 = kmi.A02;
                String str7 = kmi.A03;
                C41854JqZ.A00(this.A06, "icebreaker_tile_visible");
                C41805Jnw c41805Jnw2 = this.A05;
                int iA0D = AbstractC36436HSr.A0D(enumC39996IyL, 0);
                if (iA0D == 1) {
                    str5 = "contextual";
                } else if (iA0D == 3) {
                    str5 = "user_generated";
                } else {
                    if (iA0D != 2 && iA0D != 0) {
                        throw C18N.A16();
                    }
                    str5 = "suggested";
                }
                str4 = null;
                c41805Jnw2.A09(str5, enumC39849Ivu2.name(), str7, i2, z9, false, z10);
            } else if (interfaceC44170KsE instanceof KM9) {
                KM9 km9 = (KM9) interfaceC44170KsE;
                ImagineGeneratedMedia imagineGeneratedMedia = km9.A01;
                int i3 = km9.A00;
                C41854JqZ.A00(this.A06, "result_tile_visible");
                C41805Jnw c41805Jnw3 = this.A05;
                String str8 = this.A0K;
                boolean zA1W = C18O.A1W(imagineGeneratedMedia.A01, EnumC40013Iyc.A04);
                String str9 = imagineGeneratedMedia.A0B;
                str4 = imagineGeneratedMedia.A0C;
                c41805Jnw3.A0B(str8, null, str9, str4, imagineGeneratedMedia.A0A, i3, zA1W);
            } else {
                if (!(interfaceC44170KsE instanceof KMH)) {
                    if (interfaceC44170KsE instanceof KM2) {
                        ImagineGeneratedMedia imagineGeneratedMedia2 = ((KM2) interfaceC44170KsE).A00;
                        if (!AbstractC22353AkE.A1Z(imagineGeneratedMedia2.A08)) {
                            return;
                        }
                        if (imagineGeneratedMedia2.A00 == EnumC39826IvX.A02) {
                            this.A09.A00();
                        }
                        C41805Jnw c41805Jnw4 = this.A05;
                        String str10 = this.A0K;
                        if (this.A0g) {
                            boolean z11 = imagineGeneratedMedia2.A01 == EnumC40013Iyc.A04;
                            String str11 = imagineGeneratedMedia2.A0C;
                            c41805Jnw4.A08(str10, str11, 0, z11, false);
                            c41805Jnw4.A03();
                            String str12 = imagineGeneratedMedia2.A08;
                            String str13 = imagineGeneratedMedia2.A0F;
                            String str14 = imagineGeneratedMedia2.A09;
                            EnumC40013Iyc enumC40013Iyc = imagineGeneratedMedia2.A01;
                            int iOrdinal = enumC40013Iyc.ordinal();
                            boolean z12 = true;
                            ImagineCreateParams imagineCreateParams = this.A0D;
                            if (iOrdinal == 0) {
                                z12 = imagineCreateParams.A0R;
                            } else if (imagineCreateParams.A0R) {
                                C24750yX.A0G(this.A03, 0);
                                C1BN.A0A();
                                if (!C18N.A1X(C1CO.A08(), 36324217754506635L)) {
                                    z12 = false;
                                }
                            }
                            Boolean boolValueOf = Boolean.valueOf(z12);
                            C03R c03r = imagineGeneratedMedia2.A0J;
                            c39524IqR = new C39524IqR(new MediaEditParams(null, boolValueOf, (Integer) c03r.first, (Integer) c03r.second, C0RG.A0N, enumC40013Iyc.A00() ? C0RG.A01 : C0RG.A00, str12, str13, str14, null, null, str11, imagineGeneratedMedia2.A0D, C17700kr.A00, false, false), false);
                        }
                    } else {
                        if (interfaceC44170KsE instanceof KMA) {
                            KMA kma = (KMA) interfaceC44170KsE;
                            CharSequence charSequence = kma.A00;
                            String str15 = kma.A01;
                            String strA0r = AbstractC93744aC.A0r(String.valueOf(charSequence));
                            if (C24750yX.areEqual(strA0r, AbstractC93744aC.A0r(String.valueOf(((C41770JnF) this.A0W.getValue()).A01)))) {
                                return;
                            }
                            PromptParams promptParams = this.A0D.A09;
                            String str16 = promptParams != null ? promptParams.A01 : null;
                            this.A0k = (str16 == null || !C24750yX.areEqual(strA0r, str16)) && (this.A0k || strA0r.length() <= 1);
                            if (!A0C(this, strA0r)) {
                                z4 = this.A0h;
                            }
                            C0WC c0wc = this.A0Y;
                            boolean z13 = this.A0g;
                            if (z13) {
                                z5 = z4;
                            }
                            c0wc.DG3(Boolean.valueOf(z5));
                            A0B(this, String.valueOf(charSequence), str15, true, false);
                            this.A0K = "user_generated";
                            if (this.A0j) {
                                if (this.A0E == ImagineFeature.A07 && this.A0h && (c40267J7i = (C40267J7i) this.A0M.getValue()) != null) {
                                    c40267J7i.A00(EnumC40062Izc.BEGIN_TYPING, null);
                                }
                                AbstractC40253J6q abstractC40253J6q = this.A0B;
                                if (abstractC40253J6q instanceof C39508IqB) {
                                    C41854JqZ.A00(this.A06, "icebreakers_screen_started_typing");
                                    c41805Jnw = this.A05;
                                    str3 = this.A0K;
                                    z6 = z13 && z4;
                                    enumC40060Iza = EnumC40060Iza.ICEBREAKER;
                                } else if (abstractC40253J6q instanceof C39509IqC) {
                                    C41854JqZ.A00(this.A06, "result_screen_started_typing");
                                    c41805Jnw = this.A05;
                                    str3 = this.A0K;
                                    z6 = z13 && z4;
                                    enumC40060Iza = EnumC40060Iza.RESULT;
                                } else {
                                    if (abstractC40253J6q instanceof C39510IqD) {
                                        C41854JqZ.A00(this.A06, "topical_result_screen_started_typing");
                                        c41805Jnw = this.A05;
                                        str3 = this.A0K;
                                        z6 = z13 && z4;
                                        enumC40060Iza = EnumC40060Iza.TOPICAL_RESULT;
                                    }
                                    this.A0j = false;
                                }
                                C24750yX.A0G(str3, 0);
                                C41805Jnw.A00(enumC40060Iza, c41805Jnw, "begin_typing", str3, null, -1, false, z6, false, false);
                                this.A0j = false;
                            }
                            if (C42031JuB.A06(this.A03)) {
                                if (z13) {
                                    if (z4) {
                                        this.A09.A00();
                                        if (!C42031JuB.A05(this.A03)) {
                                            return;
                                        }
                                        C42813KMk c42813KMk = C42813KMk.A00;
                                        C39512IqF c39512IqF = new C39512IqF();
                                        c39512IqF.A00 = c42813KMk;
                                        c39512IqF.A01 = null;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c39508IqB3 = c39512IqF;
                                    }
                                    A04(this, c39508IqB3, false);
                                    return;
                                }
                                if (z4) {
                                    return;
                                }
                                if (AbstractC93744aC.A0r(strA0r).length() >= 7) {
                                    this.A0X.DG3(strA0r);
                                    return;
                                }
                                if (strA0r.length() == 0) {
                                    this.A09.A00();
                                    if (this.A0B instanceof C39512IqF) {
                                        return;
                                    }
                                    c39508IqB3 = new C39508IqB((InterfaceC44182KsQ) this.A08.A0E.getValue());
                                    A04(this, c39508IqB3, false);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (interfaceC44170KsE instanceof KMF) {
                            KMF kmf = (KMF) interfaceC44170KsE;
                            ImagineGeneratedMedia imagineGeneratedMedia3 = kmf.A01;
                            boolean z14 = kmf.A02;
                            boolean z15 = kmf.A03;
                            int i4 = kmf.A00;
                            if (this.A0D.A0Z && !z) {
                                C41805Jnw c41805Jnw5 = this.A05;
                                String str17 = this.A0K;
                                if (this.A0g) {
                                    boolean z16 = imagineGeneratedMedia3.A01 == EnumC40013Iyc.A04;
                                    c41805Jnw5.A08(str17, imagineGeneratedMedia3.A0C, i4, z16, imagineGeneratedMedia3.A0L);
                                }
                            }
                            C41805Jnw c41805Jnw6 = this.A05;
                            String str18 = this.A0K;
                            if (this.A0g) {
                                z3 = imagineGeneratedMedia3.A01 == EnumC40013Iyc.A04;
                            }
                            c41805Jnw6.A0D(str18, imagineGeneratedMedia3.A0A, imagineGeneratedMedia3.A0C, imagineGeneratedMedia3.A0D, imagineGeneratedMedia3.A08, z3, z14);
                            this.A04 = EnumC39781Iuo.A02;
                            AbstractC42681u7.A02(null, C8RU.A01, new C43319KdM(this, imagineGeneratedMedia3, null, z14, z15), AbstractC36435HSq.A1O(this), 2);
                            return;
                        }
                        if (!(interfaceC44170KsE instanceof KM6)) {
                            if (interfaceC44170KsE instanceof KMX) {
                                C41805Jnw c41805Jnw7 = this.A05;
                                C41803Jns c41803Jns = c41805Jnw7.A02;
                                ImagineCreateParams imagineCreateParams2 = c41805Jnw7.A01;
                                c41803Jns.A05(EnumC40067Izh.CREATE, TIM.A00(imagineCreateParams2.A06), imagineCreateParams2.A0L);
                                return;
                            }
                            if (interfaceC44170KsE instanceof KML) {
                                KML kml = (KML) interfaceC44170KsE;
                                if (!kml.A09) {
                                    this.A05.A0C(this.A0K, kml.A06, kml.A07, kml.A08, kml.A04, C18O.A1W(kml.A03, EnumC40013Iyc.A04));
                                }
                                String str19 = kml.A04;
                                String strA0q = AbstractC36439HSu.A0q(str19, str19);
                                C41649Jl8 c41649Jl8 = C41649Jl8.A00;
                                Application application = this.application;
                                C24750yX.A0K(application, AbstractC22351AkC.A00(13));
                                c41649Jl8.A00(application, kml.A02, strA0q, kml.A05, AbstractC10760Rg.A0Z("Imagine_", strA0q));
                                return;
                            }
                            if (interfaceC44170KsE instanceof C42804KMb) {
                                A03(this);
                                return;
                            }
                            if (interfaceC44170KsE instanceof KMB) {
                                KMB kmb = (KMB) interfaceC44170KsE;
                                String str20 = kmb.A00;
                                String str21 = kmb.A01;
                                this.A05.A05(z ? EnumC40067Izh.EDIT : EnumC40067Izh.CREATE);
                                A0A(this, EnumC39840Ivl.A09, str20, str21);
                                this.A0T.D60(C41727JmY.A00);
                                return;
                            }
                            if (interfaceC44170KsE instanceof KM8) {
                                C41805Jnw c41805Jnw8 = this.A05;
                                String str22 = this.A0K;
                                if (this.A0g) {
                                    z2 = ((KM8) interfaceC44170KsE).A01;
                                }
                                c41805Jnw8.A0B(str22, String.valueOf(this.A09.A00), null, null, null, 0, z2);
                                C42000JtW c42000JtW = this.A07;
                                int i5 = ((KM8) interfaceC44170KsE).A00;
                                C42000JtW.A00(c42000JtW).markerPoint(325725822, i5, "rendered");
                                C42000JtW.A00(c42000JtW).markerEnd(325725822, i5, (short) 2);
                                return;
                            }
                            if (interfaceC44170KsE instanceof KMJ) {
                                KMJ kmj = (KMJ) interfaceC44170KsE;
                                this.A08.A04.A00.put(kmj.A01, kmj.A00);
                                return;
                            }
                            if (interfaceC44170KsE instanceof KME) {
                                KME kme = (KME) interfaceC44170KsE;
                                A0A(this, EnumC39840Ivl.A02, kme.A01, kme.A02);
                                A0F(kme.A00, kme.A03);
                                return;
                            }
                            if (interfaceC44170KsE instanceof C42806KMd) {
                                this.A05.A07(EnumC40060Iza.ICEBREAKER, false);
                                c41854JqZ = this.A06;
                                str = "icebreaker_list_scrolled";
                            } else if (interfaceC44170KsE instanceof C42805KMc) {
                                this.A05.A07(EnumC40060Iza.ICEBREAKER, true);
                                c41854JqZ = this.A06;
                                str = "spotlight_list_scrolled";
                            } else if (interfaceC44170KsE instanceof C42803KMa) {
                                this.A05.A07(EnumC40060Iza.RESULT, false);
                                c41854JqZ = this.A06;
                                str = "result_list_scrolled";
                            } else {
                                if (interfaceC44170KsE instanceof C42809KMg) {
                                    C41854JqZ.A00(this.A06, "topical_result_tool_tip_dismissed");
                                    MetaAINuxRepository.A00(this.A0I).edit().putBoolean("topical_results_long_press_tooltip", true).commit();
                                    C0WC c0wc2 = this.A0U;
                                    do {
                                        value2 = c0wc2.getValue();
                                        c39510IqD = (AbstractC40253J6q) value2;
                                        if (c39510IqD instanceof C39510IqD) {
                                            C39510IqD c39510IqD2 = (C39510IqD) c39510IqD;
                                            String str23 = c39510IqD2.A01;
                                            String str24 = c39510IqD2.A00;
                                            List list = c39510IqD2.A02;
                                            C24750yX.A0G(str23, 0);
                                            C24750yX.A0H(str24, 1, list);
                                            c39510IqD = new C39510IqD(str23, str24, list, false);
                                        }
                                    } while (!c0wc2.AH4(value2, c39510IqD));
                                    return;
                                }
                                if (interfaceC44170KsE instanceof KM7) {
                                    ImagineGeneratedMedia imagineGeneratedMedia4 = ((KM7) interfaceC44170KsE).A00;
                                    C41854JqZ.A00(this.A06, "topical_result_more_results_clicked");
                                    string = imagineGeneratedMedia4.A09;
                                    str2 = imagineGeneratedMedia4.A07;
                                    r2 = 0;
                                } else if (interfaceC44170KsE instanceof C42807KMe) {
                                    this.A05.A07(EnumC40060Iza.TOPICAL_RESULT, false);
                                    c41854JqZ = this.A06;
                                    str = "topical_result_list_scrolled";
                                } else if (interfaceC44170KsE instanceof C42808KMf) {
                                    c41854JqZ = this.A06;
                                    str = "topical_result_long_press";
                                } else {
                                    if (interfaceC44170KsE instanceof KMR) {
                                        return;
                                    }
                                    if (!(interfaceC44170KsE instanceof KMS)) {
                                        if (interfaceC44170KsE instanceof KMM) {
                                            C0WC c0wc3 = this.A0U;
                                            do {
                                                value = c0wc3.getValue();
                                                c39508IqB = (AbstractC40253J6q) value;
                                                if ((c39508IqB instanceof C39508IqB) && (c39508IqB2 = (C39508IqB) c39508IqB) != null) {
                                                    InterfaceC44182KsQ interfaceC44182KsQ = c39508IqB2.A00;
                                                    C24750yX.A0G(interfaceC44182KsQ, 0);
                                                    c39508IqB = new C39508IqB(interfaceC44182KsQ);
                                                }
                                            } while (!c0wc3.AH4(value, c39508IqB));
                                            return;
                                        }
                                        return;
                                    }
                                    C39514IqH c39514IqH = new C39514IqH();
                                    c39514IqH.A00 = null;
                                    abstractC40110J0z = c39514IqH;
                                }
                            }
                            C41854JqZ.A00(c41854JqZ, str);
                            return;
                        }
                        ImagineGeneratedMedia imagineGeneratedMedia5 = ((KM6) interfaceC44170KsE).A00;
                        C24750yX.A0G(imagineGeneratedMedia5, 1);
                        C39517IqK c39517IqK = new C39517IqK();
                        c39517IqK.A00 = imagineGeneratedMedia5;
                        abstractC40110J0z = c39517IqK;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c39524IqR = abstractC40110J0z;
                    }
                    A05(this, c39524IqR);
                    return;
                }
                KMH kmh = (KMH) interfaceC44170KsE;
                EnumC40013Iyc enumC40013Iyc2 = kmh.A01;
                int i6 = kmh.A00;
                String str25 = kmh.A03;
                String str26 = kmh.A04;
                String str27 = kmh.A02;
                C41854JqZ.A00(this.A06, "topical_result_tile_visible");
                str4 = null;
                this.A05.A0B(this.A0K, null, str25, str26, str27, i6, C18O.A1W(enumC40013Iyc2, EnumC40013Iyc.A04));
            }
            this.A07.A07(str4);
            return;
        }
        KMK kmk = (KMK) interfaceC44170KsE;
        string = kmk.A00.toString();
        str2 = kmk.A01;
        r2 = 0;
        this.A0Y.getValue();
        A08(this, r2, r2, string, str2);
    }

    @NeverInline
    public final void A0F(FeedbackSuggestionPreviewState feedbackSuggestionPreviewState, boolean z) {
        this.A05.A04(z ? EnumC40067Izh.EDIT : EnumC40067Izh.CREATE);
        C39519IqM c39519IqM = new C39519IqM();
        c39519IqM.A00 = feedbackSuggestionPreviewState;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05(this, c39519IqM);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if ((r1 instanceof p000X.C39510IqD) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        if (p000X.AbstractC165607oQ.A1b(r0) == true) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0G() {
        C41805Jnw.A01(this.A05, AbstractC22351AkC.A00(453));
        if (!(this.A0B instanceof C39508IqB)) {
            C06E c06e = this.A0N;
            if (!c06e.isEmpty()) {
                if (c06e.size() == 1) {
                    AbstractC40253J6q abstractC40253J6q = this.A0B;
                    if (abstractC40253J6q instanceof C39509IqC) {
                        C41854JqZ.A01(this.A06, "dropped_off_from_results_screen");
                        if (this.A0D.A0O) {
                            A0B(this, null, null, false, false);
                        }
                        A05(this, C39520IqN.A00);
                        return true;
                    }
                    return true;
                }
                c06e.removeFirst();
                Object objA0Q = c06e.A0Q();
                if (objA0Q instanceof C39512IqF) {
                    A0B(this, null, null, false, false);
                    c06e.removeFirst();
                }
                if (!c06e.isEmpty()) {
                    AbstractC40253J6q c39510IqD = (AbstractC40253J6q) c06e.removeFirst();
                    if (objA0Q instanceof C39508IqB) {
                        this.A09.A00();
                        A0B(this, null, null, false, false);
                    }
                    if (c39510IqD instanceof C39508IqB) {
                        this.A0k = false;
                        ImagineGenerationImageRepository imagineGenerationImageRepository = this.A08;
                        imagineGenerationImageRepository.A08();
                        Object value = imagineGenerationImageRepository.A0B.getValue();
                        if (value instanceof C42853KNy) {
                            C42853KNy c42853KNy = (C42853KNy) value;
                            if (c42853KNy != null) {
                                List list = c42853KNy.A01;
                                if (list != null) {
                                }
                            }
                        }
                    } else if (c39510IqD instanceof C39510IqD) {
                        A0B(this, null, null, false, false);
                        C39510IqD c39510IqD2 = (C39510IqD) c39510IqD;
                        List list2 = ((J9P) this.A08.A0F.getValue()).A01;
                        boolean z = !MetaAINuxRepository.A00(this.A0I).getBoolean("topical_results_long_press_tooltip", false);
                        String str = c39510IqD2.A01;
                        String str2 = c39510IqD2.A00;
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        c39510IqD = new C39510IqD(str, str2, list2, z);
                    }
                    A04(this, c39510IqD, false);
                    return true;
                }
                return true;
                A02(this);
                return true;
            }
        }
        C41854JqZ.A01(this.A06, "dropped_off_from_icebreakers_screen");
        A05(this, C39520IqN.A00);
        return false;
    }
}
