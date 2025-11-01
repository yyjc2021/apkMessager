package com.meta.metaai.imagine.creation.impl.data;

import android.app.Application;
import android.util.LruCache;
import com.facebook.graphservice.tree.TreeJNI;
import com.meta.metaai.imagine.creation.model.EntrypointContextParams;
import com.meta.metaai.imagine.memu.impl.FoaImagineMemuProfileChecker;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC066207a;
import p000X.AbstractC07270Ab;
import p000X.AbstractC09700Me;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36440HSv;
import p000X.AbstractC40487JGg;
import p000X.AbstractC41145Jcu;
import p000X.AbstractC41827JoK;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass473;
import p000X.C066307b;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0B1;
import p000X.C0G6;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C17480kU;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C28014DIl;
import p000X.C29039Dm1;
import p000X.C29040Dm2;
import p000X.C39433Iox;
import p000X.C39487Ipq;
import p000X.C39564IrE;
import p000X.C39565IrF;
import p000X.C39566IrG;
import p000X.C40957JZm;
import p000X.C41754Jmz;
import p000X.C42000JtW;
import p000X.C42441K7r;
import p000X.C43248Kba;
import p000X.C43249Kbb;
import p000X.C43307Kcp;
import p000X.C43331KdY;
import p000X.C43332KdZ;
import p000X.C43333Kda;
import p000X.C43336Kdd;
import p000X.C43890Kn0;
import p000X.C4D0;
import p000X.C4JT;
import p000X.ComponentCallbacks2C42073Jv0;
import p000X.EnumC39782Iup;
import p000X.EnumC39840Ivl;
import p000X.EnumC39849Ivu;
import p000X.EnumC40013Iyc;
import p000X.EnumC40037IzD;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC880948m;
import p000X.InterfaceC89604Fx;
import p000X.J15;
import p000X.J66;
import p000X.J9P;
import p000X.JGU;
import p000X.JH6;
import p000X.JTY;
import p000X.JZE;
import p000X.K8M;
import p000X.KO0;
import p000X.L69;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ImagineGenerationImageRepository {
    public EnumC39782Iup A00;
    public final Application A01;
    public final EnumC40037IzD A02;
    public final C42000JtW A03;
    public final C39487Ipq A04;
    public final ComponentCallbacks2C42073Jv0 A05;
    public final JTY A06;
    public final ImageAspectRatio A07;
    public final ImagineNetworkService A08;
    public final C4D0 A09;
    public final C0WC A0A;
    public final C0WC A0B;
    public final C0WC A0C;
    public final C0WF A0D;
    public final C0WF A0E;
    public final C0WF A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final AnonymousClass473 A0K;
    public final EntrypointContextParams A0L;
    public final MetaAIFeedbackNetworkService A0M;
    public final String A0N;
    public final boolean A0O;
    public final boolean A0P;

    public ImagineGenerationImageRepository(Application application, EnumC40037IzD enumC40037IzD, AnonymousClass473 anonymousClass473, C42000JtW c42000JtW, EntrypointContextParams entrypointContextParams, ImageAspectRatio imageAspectRatio, ImagineNetworkService imagineNetworkService, MetaAIFeedbackNetworkService metaAIFeedbackNetworkService, String str, C4D0 c4d0, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Object next;
        Object value;
        String str2;
        AbstractC22360AkL.A1O(application, imagineNetworkService);
        C24750yX.A0G(c42000JtW, 6);
        this.A09 = c4d0;
        this.A0K = anonymousClass473;
        this.A01 = application;
        this.A08 = imagineNetworkService;
        this.A07 = imageAspectRatio;
        this.A03 = c42000JtW;
        this.A0M = metaAIFeedbackNetworkService;
        this.A0G = z;
        this.A0H = z2;
        this.A0N = str;
        this.A0J = z3;
        this.A0O = z4;
        this.A0P = z5;
        this.A0I = z6;
        this.A02 = enumC40037IzD;
        this.A0L = entrypointContextParams;
        this.A06 = AbstractC40487JGg.A00(anonymousClass473);
        C39487Ipq c39487Ipq = new C39487Ipq();
        this.A04 = c39487Ipq;
        ComponentCallbacks2C42073Jv0 componentCallbacks2C42073Jv0 = new ComponentCallbacks2C42073Jv0();
        componentCallbacks2C42073Jv0.A00 = new LruCache(10);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = componentCallbacks2C42073Jv0;
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A0A = c0vwA00;
        this.A0D = AbstractC22352AkD.A0z(c0vwA00);
        C17700kr c17700kr = C17700kr.A00;
        SpotlightItem spotlightItem = new SpotlightItem(null, null, c17700kr, c17700kr, false);
        J9P j9p = new J9P();
        j9p.A00 = spotlightItem;
        j9p.A01 = c17700kr;
        C0VW c0vwA11 = AbstractC22355AkG.A11(j9p);
        this.A0C = c0vwA11;
        this.A0F = AbstractC22352AkD.A0z(c0vwA11);
        C0VW c0vwA002 = AbstractC07270Ab.A00(KO0.A00);
        this.A0B = c0vwA002;
        this.A0E = AbstractC22352AkD.A0z(c0vwA002);
        this.A00 = EnumC39782Iup.A04;
        application.registerComponentCallbacks(c39487Ipq);
        JTY jty = this.A06;
        JZE jze = jty.A01;
        if (jze != null) {
            if (this.A0H) {
                C43890Kn0 c43890Kn0 = C43890Kn0.A00;
                List list = jze.A02;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list) {
                    if (AnonymousClass001.A1U(c43890Kn0.invoke(obj))) {
                        arrayListA0t.add(obj);
                    }
                }
                C0WC c0wc = this.A0A;
                do {
                    value = c0wc.getValue();
                    str2 = jze.A01;
                } while (!c0wc.AH4(value, new JZE(str2, arrayListA0t, jze.A00, jze.A03)));
                C41754Jmz c41754Jmz = (C41754Jmz) AbstractC12100Xa.A0V(arrayListA0t);
                ImagineGeneratedMedia imagineGeneratedMedia = c41754Jmz != null ? c41754Jmz.A01 : null;
                List list2 = jze.A02;
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj2 : list2) {
                    if (!AnonymousClass001.A1U(c43890Kn0.invoke(obj2))) {
                        arrayListA0t2.add(obj2);
                    }
                }
                if (arrayListA0t2.isEmpty()) {
                    return;
                }
                A07(null, imagineGeneratedMedia != null ? imagineGeneratedMedia.A04 : null, str2, imagineGeneratedMedia != null ? imagineGeneratedMedia.A07 : null, arrayListA0t2.size(), false, false, this.A0I, false, false, false, true);
                return;
            }
            return;
        }
        J9P j9p2 = jty.A02;
        if (j9p2 == null || !this.A0H) {
            return;
        }
        List list3 = j9p2.A01;
        ArrayList<C41754Jmz> arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj3 : list3) {
            if (((C41754Jmz) obj3).A02 != C0RG.A01) {
                arrayListA0t3.add(obj3);
            }
        }
        while (!AbstractC22355AkG.A1a(j9p2, this.A0C)) {
        }
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        for (C41754Jmz c41754Jmz2 : arrayListA0t3) {
            Iterator it = j9p2.A00.A02.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (C24750yX.areEqual(((ImagineSuggestion) next).A08, c41754Jmz2.A03)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ImagineSuggestion imagineSuggestion = (ImagineSuggestion) next;
            if (imagineSuggestion != null) {
                arrayListA0t4.add(new C40957JZm(imagineSuggestion.A03 == EnumC39849Ivu.A0B ? EnumC40013Iyc.A04 : EnumC40013Iyc.A02, imagineSuggestion.A04, imagineSuggestion.A08, imagineSuggestion.A05, -1, true, true, false, false));
            }
        }
        C0B1.A03(this.A09, new C43248Kba(this, C0G6.A01(new C29040Dm2(this, arrayListA0t4, null, 10, false)), 1));
    }

    public static final JZE A00(JZE jze, SuggestionsPromptMetadata suggestionsPromptMetadata, String str, List list, int i) {
        List list2 = jze.A02;
        int i2 = 0;
        int iMax = Math.max(0, AbstractC22353AkE.A05(list2, i));
        int iMin = Math.min(list2.size(), list.size() + iMax);
        ArrayList arrayListA0v = AnonymousClass001.A0v(list2);
        Iterator it = AbstractC16250gj.A1J(arrayListA0v.subList(iMax, iMin)).iterator();
        while (it.hasNext()) {
            ((AbstractC09700Me) it).A00();
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            arrayListA0v.set(iMax + i2, A01((J15) list.get(i2), suggestionsPromptMetadata, str));
            i2 = i3;
        }
        if (!(arrayListA0v instanceof Collection) || !arrayListA0v.isEmpty()) {
            Iterator it2 = arrayListA0v.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Integer num = ((C41754Jmz) it2.next()).A02;
                Integer num2 = C0RG.A0C;
                if (num == num2) {
                    int size = arrayListA0v.size();
                    for (int size2 = (arrayListA0v.size() - i) + list.size(); size2 < size; size2++) {
                        arrayListA0v.set(size2, new C41754Jmz(null, null, num2, str));
                    }
                }
            }
        }
        int i4 = jze.A00;
        boolean z = jze.A03;
        C24750yX.A0G(str, 0);
        return new JZE(str, arrayListA0v, i4, z);
    }

    public static final C41754Jmz A01(J15 j15, SuggestionsPromptMetadata suggestionsPromptMetadata, String str) {
        ImagineError imagineError;
        Integer num;
        ImagineGeneratedMedia imagineGeneratedMediaA00;
        if (j15 instanceof C39565IrF) {
            num = C0RG.A01;
            imagineError = null;
            imagineGeneratedMediaA00 = ImagineGeneratedMedia.A00(null, ((C39565IrF) j15).A00, suggestionsPromptMetadata, null, null, null, 4190207);
        } else {
            if (!(j15 instanceof C39564IrE)) {
                if (C24750yX.areEqual(j15, C39566IrG.A00)) {
                    return new C41754Jmz(null, null, C0RG.A00, str);
                }
                throw C18N.A16();
            }
            imagineError = ((C39564IrE) j15).A00;
            num = imagineError instanceof ImagineError.Cancelled ? C0RG.A00 : C0RG.A0C;
            imagineGeneratedMediaA00 = null;
        }
        return new C41754Jmz(imagineError, imagineGeneratedMediaA00, num, str);
    }

    public static final J9P A02(C40957JZm c40957JZm, J9P j9p, J15 j15, boolean z) {
        int iIntValue;
        Integer numValueOf = Integer.valueOf(c40957JZm.A00);
        if (!z) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            Iterator it = j9p.A01.iterator();
            iIntValue = 0;
            while (true) {
                if (!it.hasNext()) {
                    iIntValue = -1;
                    break;
                }
                if (((C41754Jmz) it.next()).A02 == C0RG.A00) {
                    break;
                }
                iIntValue++;
            }
        } else {
            iIntValue = numValueOf.intValue();
        }
        C41754Jmz c41754JmzA01 = A01(j15, c40957JZm.A02, c40957JZm.A04);
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(j9p.A01);
        if (iIntValue != -1) {
            arrayListA0g.set(iIntValue, c41754JmzA01);
        } else {
            arrayListA0g.add(c41754JmzA01);
        }
        SpotlightItem spotlightItem = j9p.A00;
        J9P j9p2 = new J9P();
        j9p2.A00 = spotlightItem;
        j9p2.A01 = arrayListA0g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j9p2;
    }

    public static final InterfaceC880948m A03(ImagineGenerationImageRepository imagineGenerationImageRepository, SpotlightItem spotlightItem, Integer num, List list, boolean z) {
        Object value;
        int size;
        boolean zIsEmpty;
        J9P j9p;
        SuggestionsPromptMetadata suggestionsPromptMetadata;
        String str;
        ArrayList arrayListA0e = AbstractC12100Xa.A0e(spotlightItem.A03, spotlightItem.A02);
        C0WC c0wc = imagineGenerationImageRepository.A0C;
        do {
            value = c0wc.getValue();
            size = list.size();
            zIsEmpty = ((J9P) value).A01.isEmpty();
            ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0e);
            Iterator it = arrayListA0e.iterator();
            while (it.hasNext()) {
                arrayListA1S.add(new C41754Jmz(null, null, C0RG.A00, ((ImagineSuggestion) it.next()).A08));
            }
            ArrayList arrayListA0e2 = AbstractC12100Xa.A0e(arrayListA1S, list);
            j9p = new J9P();
            j9p.A00 = spotlightItem;
            j9p.A01 = arrayListA0e2;
        } while (!AbstractC36436HSr.A1Z(value, j9p, c0wc));
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0e);
        Iterator it2 = arrayListA0e.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            ImagineSuggestion imagineSuggestion = (ImagineSuggestion) next;
            EnumC40013Iyc enumC40013Iyc = imagineSuggestion.A03 == EnumC39849Ivu.A0B ? EnumC40013Iyc.A04 : EnumC40013Iyc.A02;
            arrayListA1S2.add(new C40957JZm(enumC40013Iyc, imagineSuggestion.A04, imagineSuggestion.A08, imagineSuggestion.A05, i + size, true, num == C0RG.A01 && enumC40013Iyc == EnumC40013Iyc.A04 && ((suggestionsPromptMetadata = imagineSuggestion.A04) == null || (str = suggestionsPromptMetadata.A01) == null || AbstractC18130li.A0Q(str)), false, zIsEmpty));
            i = i2;
        }
        return C0B1.A03(imagineGenerationImageRepository.A09, new C43249Kbb(imagineGenerationImageRepository, C0G6.A01(z ? C43336Kdd.A00(imagineGenerationImageRepository, arrayListA1S2, null, 14) : new C29040Dm2(imagineGenerationImageRepository, arrayListA1S2, null, 10, false)), z));
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum A04(AnonymousClass473 anonymousClass473, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        ImagineGenerationImageRepository imagineGenerationImageRepository;
        if (C43307Kcp.A01(41, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 41);
            }
        }
        Object objA00 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ImagineNetworkService imagineNetworkService = this.A08;
            c43307Kcp.A01 = this;
            c43307Kcp.A00 = 1;
            objA00 = new FoaImagineMemuProfileChecker().A00(imagineNetworkService.A01, anonymousClass473, c43307Kcp);
            if (objA00 == c0ay) {
                return c0ay;
            }
            imagineGenerationImageRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            imagineGenerationImageRepository = (ImagineGenerationImageRepository) c43307Kcp.A01;
            C0AX.A01(objA00);
        }
        JGU jgu = (JGU) objA00;
        EnumC39782Iup enumC39782Iup = jgu instanceof C25860CHg ? AnonymousClass001.A1U(((C25860CHg) jgu).A00) ? EnumC39782Iup.A02 : EnumC39782Iup.A03 : EnumC39782Iup.A04;
        imagineGenerationImageRepository.A00 = enumC39782Iup;
        return enumC39782Iup;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(EnumC39840Ivl enumC39840Ivl, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(43, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 43);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (str != null && str2 != null) {
                MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = this.A0M;
                String strA00 = AbstractC41145Jcu.A00(enumC39840Ivl);
                c23000AvB.A00 = 1;
                objA00 = metaAIFeedbackNetworkService.A00(str, str2, strA00, "IMAGINE", "FOA_INTENTS", null, c23000AvB);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return C18N.A0g();
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        Object objA0U = (JGU) objA00;
        if (objA0U instanceof C25860CHg) {
            Object objBPN = ((L69) ((C25860CHg) objA0U).A00).BPN();
            objA0U = AbstractC36440HSv.A0U(objBPN != null && ((TreeJNI) objBPN).getBooleanValue(348678395));
        } else if (!(objA0U instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA0U instanceof C25860CHg) {
            return ((C25860CHg) objA0U).A00;
        }
        if (!(objA0U instanceof C39433Iox)) {
            throw C18N.A16();
        }
        return C18N.A0g();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC880948m A06(J66 j66, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        int i;
        C43248Kba c43248Kba;
        int i2;
        if (z4) {
            i = z ? 16 : 8;
        }
        C0WC c0wc = this.A0B;
        while (!c0wc.AH4(c0wc.getValue(), KO0.A00)) {
        }
        ImagineNetworkService imagineNetworkService = this.A08;
        if (j66 == null) {
            c43248Kba = new C43248Kba(imagineNetworkService, AbstractC41827JoK.A02(imagineNetworkService.A04.A00, JH6.A00(this.A0L, this.A07, imagineNetworkService.A03, imagineNetworkService.A05, imagineNetworkService.A06, i, imagineNetworkService.A00, z, z4, this.A0P, z2, z3, z5)), 3);
            i2 = 11;
        } else {
            synchronized (j66.A04) {
                if (j66.A02 == null) {
                    j66.A02 = null;
                    j66.A02 = new K8M();
                    C4JT c4jt = j66.A00;
                    InterfaceC89604Fx interfaceC89604FxACR = j66.A01.ACR();
                    Function1 function1 = j66.A05;
                    C24750yX.A0F(interfaceC89604FxACR);
                    function1.invoke(interfaceC89604FxACR);
                    c4jt.ASb(new C28014DIl(j66, 25), new C42441K7r(j66, 1), interfaceC89604FxACR);
                }
            }
            c43248Kba = new C43248Kba(imagineNetworkService, AbstractC22352AkD.A0z(j66.A06), 2);
            i2 = 12;
        }
        return C0B1.A03(this.A09, AbstractC22355AkG.A0c(new C43331KdY(this, null, i2), c43248Kba));
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC880948m A07(C41754Jmz c41754Jmz, SuggestionsPromptMetadata suggestionsPromptMetadata, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Object value;
        List listA0e;
        int size;
        boolean zAreEqual;
        boolean z8;
        ArrayList arrayListA0u;
        C17480kU c17480kUA01;
        int i2;
        int i3;
        Function2 c29039Dm1;
        C24750yX.A0G(str, 0);
        C0WC c0wc = this.A0A;
        do {
            value = c0wc.getValue();
            JZE jze = (JZE) value;
            listA0e = z7 ? AbstractC12100Xa.A0e(AbstractC16250gj.A1F(c41754Jmz), jze != null ? jze.A02 : C17700kr.A00) : AbstractC16250gj.A1F(c41754Jmz);
            size = listA0e.size();
            zAreEqual = C24750yX.areEqual(jze != null ? jze.A01 : null, str);
            if (jze != null) {
                z8 = jze.A02.isEmpty();
            }
            arrayListA0u = AnonymousClass001.A0u(i);
            for (int i4 = 0; i4 < i; i4++) {
                arrayListA0u.add(new C41754Jmz(null, null, C0RG.A00, str));
            }
        } while (!c0wc.AH4(value, new JZE(str, AbstractC12100Xa.A0e(arrayListA0u, listA0e), i, false)));
        C066307b c066307bA09 = AbstractC066207a.A09(0, i);
        ArrayList arrayListA1S = AnonymousClass177.A1S(c066307bA09);
        Iterator it = c066307bA09.iterator();
        while (it.hasNext()) {
            int iA03 = AbstractC22352AkD.A03(it);
            arrayListA1S.add(new C40957JZm((this.A0P && this.A0O) ? EnumC40013Iyc.A07 : (str2 != null && str.equalsIgnoreCase(this.A0N) && this.A0O) ? EnumC40013Iyc.A06 : this.A0O ? EnumC40013Iyc.A04 : (z3 && iA03 == 0) ? EnumC40013Iyc.A03 : EnumC40013Iyc.A02, suggestionsPromptMetadata, str, str2, iA03 + size, z, z2, zAreEqual, z8));
        }
        if (!z6) {
            if (z4) {
                c17480kUA01 = C0G6.A01(C43336Kdd.A00(this, arrayListA1S, null, 14));
                i2 = 13;
            } else if (z5) {
                c17480kUA01 = C0G6.A01(new C43333Kda(this, (C40957JZm) AbstractC12100Xa.A0U(arrayListA1S), (InterfaceC09350Kg) null, i, 2));
                i3 = 7;
            } else {
                c17480kUA01 = C0G6.A01(new C29040Dm2(this, arrayListA1S, null, 10, false));
                i2 = 14;
            }
            c29039Dm1 = new C29039Dm1(this, null, i2, z4);
            return C0B1.A03(this.A09, AbstractC22355AkG.A0c(c29039Dm1, c17480kUA01));
        }
        c17480kUA01 = C0G6.A01(new C43333Kda(this, (C40957JZm) AbstractC12100Xa.A0U(arrayListA1S), (InterfaceC09350Kg) null, i, 3));
        i3 = 6;
        c29039Dm1 = new C43332KdZ(this, null, i, i3);
        return C0B1.A03(this.A09, AbstractC22355AkG.A0c(c29039Dm1, c17480kUA01));
    }

    public final void A08() {
        C0WC c0wc = this.A0A;
        while (!c0wc.AH4(c0wc.getValue(), null)) {
        }
    }

    public final void A09() {
        JTY jty = this.A06;
        jty.A04 = false;
        jty.A00 = null;
        jty.A01 = null;
        jty.A02 = null;
        jty.A03 = null;
    }
}
