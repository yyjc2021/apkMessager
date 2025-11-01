package com.meta.metaai.imagine.canvas.repository;

import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.meta.metaai.imagine.memu.impl.FoaImagineMemuProfileChecker;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC07270Ab;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC40106J0v;
import p000X.AbstractC40503JGw;
import p000X.AbstractC41145Jcu;
import p000X.AbstractC41827JoK;
import p000X.AbstractC42037JuK;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass177;
import p000X.AnonymousClass189;
import p000X.AnonymousClass473;
import p000X.C05A;
import p000X.C066307b;
import p000X.C06T;
import p000X.C07260Aa;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0B1;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C22712AqD;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C2tq;
import p000X.C36447HTf;
import p000X.C36497HVq;
import p000X.C39433Iox;
import p000X.C39475Ipe;
import p000X.C39476Ipf;
import p000X.C40966JZv;
import p000X.C41044JbF;
import p000X.C41789Jna;
import p000X.C41906JrU;
import p000X.C42031JuB;
import p000X.C42451K8b;
import p000X.C42849KNu;
import p000X.C43252Kbe;
import p000X.C43571Khc;
import p000X.C4D0;
import p000X.C58472je;
import p000X.C99824lL;
import p000X.EnumC39783Iuq;
import p000X.EnumC39840Ivl;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC44180KsO;
import p000X.InterfaceC89604Fx;
import p000X.JGU;
import p000X.JT6;
import p000X.JZ2;
import p000X.K82;
import p000X.L69;
import p000X.TIM;

/* loaded from: classes8.dex */
public final class ImagineCanvasDataRepository {
    public EnumC39783Iuq A00;
    public final JT6 A01;
    public final ImageAspectRatio A02;
    public final ImagineCanvasNetworkService A03;
    public final C4D0 A04;
    public final C0WC A05;
    public final C0WC A06;
    public final C0WF A07;
    public final C0WF A08;
    public final boolean A09;
    public final MetaAIFeedbackNetworkService A0A;
    public final String A0B;

    public ImagineCanvasDataRepository(AnonymousClass473 anonymousClass473, ImageAspectRatio imageAspectRatio, ImagineCanvasNetworkService imagineCanvasNetworkService, EnumC39783Iuq enumC39783Iuq, MetaAIFeedbackNetworkService metaAIFeedbackNetworkService, String str, List list, C4D0 c4d0) {
        JZ2 jz2;
        this.A04 = c4d0;
        this.A03 = imagineCanvasNetworkService;
        this.A0A = metaAIFeedbackNetworkService;
        this.A0B = str;
        this.A02 = imageAspectRatio;
        this.A01 = (JT6) AbstractC36439HSu.A0o(anonymousClass473, JT6.class, C43571Khc.A00);
        this.A09 = C42031JuB.A02(anonymousClass473);
        C0VW c0vwA00 = AbstractC07270Ab.A00(C42849KNu.A00);
        this.A05 = c0vwA00;
        this.A07 = AbstractC22352AkD.A0z(c0vwA00);
        if (str == null || list == null) {
            jz2 = null;
        } else {
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(new C41906JrU((C40966JZv) it.next(), null, C0RG.A01, true));
            }
            jz2 = new JZ2(str, arrayListA1R, true);
        }
        C0VW c0vwA002 = AbstractC07270Ab.A00(jz2);
        this.A06 = c0vwA002;
        this.A08 = AbstractC22352AkD.A0z(c0vwA002);
        this.A00 = enumC39783Iuq == null ? EnumC39783Iuq.A04 : enumC39783Iuq;
    }

    public static final JZ2 A00(AbstractC40106J0v abstractC40106J0v, JZ2 jz2) {
        LinkedHashMap linkedHashMapA07;
        if (abstractC40106J0v instanceof C39476Ipf) {
            List<C40966JZv> list = ((C39476Ipf) abstractC40106J0v).A00;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            for (C40966JZv c40966JZv : list) {
                AbstractC22356AkH.A1V(c40966JZv.A03, new C41906JrU(c40966JZv, null, C0RG.A01, true), arrayListA1R);
            }
            linkedHashMapA07 = C05A.A04(C05A.A08(arrayListA1R));
        } else {
            if (!(abstractC40106J0v instanceof C39475Ipe)) {
                throw C18N.A16();
            }
            linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("-1", new C41906JrU(null, ((C39475Ipe) abstractC40106J0v).A00, C0RG.A0C, true)));
        }
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(jz2.A01);
        Iterator it = arrayListA0g.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C40966JZv c40966JZv2 = ((C41906JrU) next).A00;
            String str = c40966JZv2 != null ? c40966JZv2.A03 : null;
            Object obj = linkedHashMapA07.get(str);
            if (obj != null) {
                arrayListA0g.set(i, obj);
                C07260Aa.A02(linkedHashMapA07).remove(str);
            }
            i = i2;
        }
        C066307b c066307bA1J = AbstractC16250gj.A1J(arrayListA0g);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj2 : c066307bA1J) {
            if (((C41906JrU) arrayListA0g.get(AnonymousClass001.A01(obj2))).A02 == C0RG.A00) {
                arrayListA0t.add(obj2);
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            int iA08 = C18P.A08(it2);
            Object objA0O = AbstractC12100Xa.A0O(linkedHashMapA07.keySet());
            Object obj3 = linkedHashMapA07.get(objA0O);
            if (obj3 != null) {
                arrayListA0g.set(iA08, obj3);
                C07260Aa.A02(linkedHashMapA07).remove(objA0O);
            }
        }
        if (!linkedHashMapA07.isEmpty()) {
            arrayListA0g.addAll(linkedHashMapA07.values());
        }
        return new JZ2(jz2.A00, arrayListA0g, jz2.A02);
    }

    public static final void A01(ImagineCanvasDataRepository imagineCanvasDataRepository, Integer num, String str) {
        Object value;
        JZ2 jz2;
        C0WC c0wc = imagineCanvasDataRepository.A06;
        do {
            value = c0wc.getValue();
            JZ2 jz22 = (JZ2) value;
            jz2 = null;
            if (jz22 != null) {
                List<C41906JrU> list = jz22.A01;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                for (C41906JrU c41906JrU : list) {
                    C40966JZv c40966JZv = c41906JrU.A00;
                    arrayListA1R.add(new C41906JrU(c40966JZv, c41906JrU.A01, C24750yX.areEqual(c40966JZv != null ? c40966JZv.A03 : null, str) ? num : c41906JrU.A02, c41906JrU.A03));
                }
                jz2 = new JZ2(jz22.A00, arrayListA1R, jz22.A02);
            }
        } while (!c0wc.AH4(value, jz2));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum A02(InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(36, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 36);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ImagineCanvasNetworkService imagineCanvasNetworkService = this.A03;
            c23000AvB.A00 = 1;
            objA00 = new FoaImagineMemuProfileChecker().A00(imagineCanvasNetworkService.A01, imagineCanvasNetworkService.A02, c23000AvB);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        JGU jgu = (JGU) objA00;
        boolean z = jgu instanceof C25860CHg;
        return (z && AnonymousClass001.A1U(((C25860CHg) jgu).A00)) ? EnumC39783Iuq.A02 : z ? EnumC39783Iuq.A03 : EnumC39783Iuq.A04;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(Bitmap bitmap, C41789Jna c41789Jna, String str, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C22712AqD c22712AqD;
        ImagineCanvasDataRepository imagineCanvasDataRepository;
        String str2 = str;
        C41789Jna c41789Jna2 = c41789Jna;
        if (C22712AqD.A02(37, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 37);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C0WC c0wc = this.A06;
            while (!c0wc.AH4(c0wc.getValue(), new JZ2(str2, C17700kr.A00, false))) {
            }
            C22712AqD.A00(this, str2, c41789Jna2, c22712AqD, 1);
            objA00 = bitmap == null ? null : this.A03.A00(bitmap, c22712AqD);
            if (objA00 == c0ay) {
                return c0ay;
            }
            imagineCanvasDataRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c41789Jna2 = (C41789Jna) c22712AqD.A03;
            str2 = (String) c22712AqD.A02;
            imagineCanvasDataRepository = (ImagineCanvasDataRepository) c22712AqD.A01;
            C0AX.A01(objA00);
        }
        if (objA00 == null) {
            C41789Jna.A00(c41789Jna2);
            C41789Jna.A01(c41789Jna2, "image_upload_failed", false);
            return new C2tq(null);
        }
        C41789Jna.A00(c41789Jna2);
        C41789Jna.A01(c41789Jna2, "image_upload_success", false);
        ImagineCanvasNetworkService imagineCanvasNetworkService = imagineCanvasDataRepository.A03;
        ImageAspectRatio imageAspectRatio = ImageAspectRatio.A03;
        String strA0i = C18P.A0i();
        C24750yX.A0G(str2, 1);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, objA00, "image_handle");
        C06T.A00(c06tA0Q, 4, "num_images");
        C06T.A00(c06tA0Q, AbstractC42037JuK.A09(imageAspectRatio), "orientation");
        C06T.A00(c06tA0Q, str2, "prompt");
        C58472je c58472jeA0L = AbstractC36440HSv.A0L(imagineCanvasNetworkService);
        c58472jeA0L.A0A("surface", "INTENTS");
        C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, TIM.A01(imagineCanvasNetworkService.A03), "surface");
        C06T.A00(c06tA0Q2, imagineCanvasNetworkService.A05, "surface_string_override");
        C42451K8b c42451K8bA00 = AbstractC40503JGw.A00();
        GraphQlQueryParamSet graphQlQueryParamSet = c42451K8bA00.A01;
        C58472je c58472je = graphQlQueryParamSet.A00;
        AbstractC22354AkF.A1B(c06tA0Q, c58472je, "params");
        AbstractC22354AkF.A1B(c06tA0Q2, c58472je, "surface");
        graphQlQueryParamSet.A01(c58472jeA0L, "entrypoint_params");
        graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", strA0i);
        C99824lL c99824lLA00 = C42451K8b.A00(c42451K8bA00);
        c99824lLA00.setNetworkTimeoutSeconds(imagineCanvasNetworkService.A00);
        return C0B1.A03(imagineCanvasDataRepository.A04, new AnonymousClass189((Function2) new C36497HVq(imagineCanvasDataRepository, null, 49), (InterfaceC17500kW) new C43252Kbe(imageAspectRatio, str2, strA0i, AbstractC41827JoK.A02(imagineCanvasNetworkService.A04.A00, c99824lLA00), 1), 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(EnumC39840Ivl enumC39840Ivl, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(37, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 37);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = this.A0A;
            if (metaAIFeedbackNetworkService != null && str != null && str2 != null) {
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

    public final void A05() {
        JT6 jt6 = this.A01;
        JZ2 jz2 = (JZ2) this.A08.getValue();
        String str = this.A0B;
        EnumC39783Iuq enumC39783Iuq = this.A00;
        InterfaceC44180KsO interfaceC44180KsO = (InterfaceC44180KsO) this.A07.getValue();
        jt6.A00 = jz2;
        jt6.A03 = str;
        jt6.A02 = enumC39783Iuq;
        jt6.A01 = interfaceC44180KsO;
    }

    public final void A06(List list) throws Exception {
        C0WC c0wc = this.A05;
        while (!c0wc.AH4(c0wc.getValue(), C42849KNu.A00)) {
        }
        ImagineCanvasNetworkService imagineCanvasNetworkService = this.A03;
        C58472je c58472jeA0L = AbstractC36440HSv.A0L(imagineCanvasNetworkService);
        c58472jeA0L.A0A("surface", "CANVAS");
        try {
            Object objInvoke = C41044JbF.class.getMethod("create", null).invoke(null, null);
            C24750yX.A0K(objInvoke, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineInspirationCanvasAPIQuery.BuilderForEntrypointParams");
            K82 k82 = (K82) objInvoke;
            GraphQlQueryParamSet graphQlQueryParamSet = k82.A01;
            graphQlQueryParamSet.A01(c58472jeA0L, "entrypoint_params");
            graphQlQueryParamSet.A05(AbstractC22351AkC.A00(562), 2);
            graphQlQueryParamSet.A07("supported_suggestion_styles", list);
            InterfaceC89604Fx interfaceC89604FxACR = k82.ACR();
            interfaceC89604FxACR.setFreshCacheAgeMs(500L);
            interfaceC89604FxACR.setMaxToleratedCacheAgeMs(3000L);
            C0B1.A03(this.A04, AbstractC22355AkG.A0c(new C36497HVq(this, null, 46), new C36447HTf(AbstractC41827JoK.A02(imagineCanvasNetworkService.A04.A00, interfaceC89604FxACR), 2)));
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }
}
