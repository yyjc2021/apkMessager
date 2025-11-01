package com.meta.metaai.imagine.canvas.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC16950jO;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36440HSv;
import p000X.AbstractC41827JoK;
import p000X.AbstractC42037JuK;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass189;
import p000X.C03L;
import p000X.C06T;
import p000X.C09H;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0B1;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C18P;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C36447HTf;
import p000X.C36497HVq;
import p000X.C39468IpX;
import p000X.C39469IpY;
import p000X.C39470IpZ;
import p000X.C41789Jna;
import p000X.C42457K8h;
import p000X.C42785KLi;
import p000X.C42786KLj;
import p000X.C42787KLk;
import p000X.C42788KLl;
import p000X.C42789KLm;
import p000X.C42790KLn;
import p000X.C42791KLo;
import p000X.C42792KLp;
import p000X.C42793KLq;
import p000X.C42794KLr;
import p000X.C42795KLs;
import p000X.C42796KLt;
import p000X.C42797KLu;
import p000X.C42849KNu;
import p000X.C58472je;
import p000X.C99824lL;
import p000X.ECG;
import p000X.EnumC39780Iun;
import p000X.EnumC39783Iuq;
import p000X.HT9;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC44167KsB;
import p000X.InterfaceC44180KsO;
import p000X.InterfaceC880948m;
import p000X.JAS;
import p000X.JH0;
import p000X.TIM;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class CanvasIcebreakersViewModel extends AndroidViewModel {
    public Application A00;
    public C41789Jna A01;
    public ImagineCanvasDataRepository A02;
    public ImagineCanvasParams A03;
    public EnumC39783Iuq A04;
    public List A05;
    public Function1 A06;
    public Function2 A07;
    public InterfaceC880948m A08;
    public C0WC A09;
    public C0WC A0A;
    public C0WF A0B;
    public C0WF A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public String[] A0K;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0AY A00(CanvasIcebreakersViewModel canvasIcebreakersViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(40, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(canvasIcebreakersViewModel, interfaceC09350Kg, 40);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C0WF c0wf = canvasIcebreakersViewModel.A02.A07;
            HT9 ht9 = new HT9(canvasIcebreakersViewModel, 27);
            c23000AvB.A00 = 1;
            if (c0wf.collect(ht9, c23000AvB) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw AbstractC22352AkD.A0t();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(CanvasIcebreakersViewModel canvasIcebreakersViewModel) throws Exception {
        boolean z;
        String str;
        canvasIcebreakersViewModel.A08.ADv(null);
        if (canvasIcebreakersViewModel.A0G) {
            z = canvasIcebreakersViewModel.A0D ? false : true;
        }
        ImagineCanvasDataRepository imagineCanvasDataRepository = canvasIcebreakersViewModel.A02;
        boolean z2 = !canvasIcebreakersViewModel.A03.A0I;
        C0WC c0wc = imagineCanvasDataRepository.A05;
        while (!c0wc.AH4(c0wc.getValue(), C42849KNu.A00)) {
        }
        ImagineCanvasNetworkService imagineCanvasNetworkService = imagineCanvasDataRepository.A03;
        ImageAspectRatio imageAspectRatio = imagineCanvasDataRepository.A02;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, TIM.A01(imagineCanvasNetworkService.A03), "surface");
        C06T.A00(c06tA0Q, imagineCanvasNetworkService.A05, "surface_string_override");
        C09H c09hA1O = AbstractC16950jO.A1O();
        c09hA1O.add("ICEBREAKER");
        if (!imagineCanvasNetworkService.A07) {
            c09hA1O.add("IMAGINE_SPOTLIGHT");
        }
        if (z) {
            c09hA1O.add("MEMU_SPOTLIGHT_NOT_ONBOARDED");
            c09hA1O.add("MEMU_SPOTLIGHT_ONBOARDED");
        }
        C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O);
        C58472je c58472jeA0L = AbstractC36440HSv.A0L(imagineCanvasNetworkService);
        c58472jeA0L.A0A("surface", "CANVAS");
        C42457K8h c42457K8hA00 = JH0.A00();
        GraphQlQueryParamSet graphQlQueryParamSet = c42457K8hA00.A01;
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "surface");
        graphQlQueryParamSet.A07("supported_unit_types", C18N.A0d(c09hA1P));
        graphQlQueryParamSet.A05("num_icebreakers", 4);
        graphQlQueryParamSet.A06("icebreaker_orientation", AbstractC42037JuK.A09(imageAspectRatio));
        graphQlQueryParamSet.A01(c58472jeA0L, "entrypoint_params");
        graphQlQueryParamSet.A04("wa_user_is_memu_eligible", Boolean.valueOf(z));
        if (z) {
            str = z2 ? "IMAGINE" : "MEMU";
            C99824lL c99824lLA00 = C42457K8h.A00(c42457K8hA00);
            c99824lLA00.setMaxToleratedCacheAgeMs(0L);
            c99824lLA00.setNetworkTimeoutSeconds(imagineCanvasNetworkService.A00);
            canvasIcebreakersViewModel.A08 = C0B1.A03(imagineCanvasDataRepository.A04, new AnonymousClass189((Function2) new C36497HVq(imagineCanvasDataRepository, null, 45), (InterfaceC17500kW) new C36447HTf(AbstractC41827JoK.A02(imagineCanvasNetworkService.A04.A00, c99824lLA00), 4), 4));
        }
        graphQlQueryParamSet.A06("icebreaker_intent_filter", str);
        C99824lL c99824lLA002 = C42457K8h.A00(c42457K8hA00);
        c99824lLA002.setMaxToleratedCacheAgeMs(0L);
        c99824lLA002.setNetworkTimeoutSeconds(imagineCanvasNetworkService.A00);
        canvasIcebreakersViewModel.A08 = C0B1.A03(imagineCanvasDataRepository.A04, new AnonymousClass189((Function2) new C36497HVq(imagineCanvasDataRepository, null, 45), (InterfaceC17500kW) new C36447HTf(AbstractC41827JoK.A02(imagineCanvasNetworkService.A04.A00, c99824lLA002), 4), 4));
    }

    public static final void A02(CanvasIcebreakersViewModel canvasIcebreakersViewModel, EnumC39783Iuq enumC39783Iuq, String str) {
        Object value;
        C39470IpZ c39470IpZ;
        C0WC c0wc = canvasIcebreakersViewModel.A09;
        do {
            value = c0wc.getValue();
            C24750yX.A0G(enumC39783Iuq, 2);
            c39470IpZ = new C39470IpZ();
            c39470IpZ.A01 = str;
            c39470IpZ.A00 = enumC39783Iuq;
        } while (!AbstractC36436HSr.A1Z(value, c39470IpZ, c0wc));
    }

    public static final boolean A03(CanvasIcebreakersViewModel canvasIcebreakersViewModel, String str) {
        List list = canvasIcebreakersViewModel.A05;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C03L) it.next()).A08(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void A04(InterfaceC44167KsB interfaceC44167KsB) {
        Object value;
        JAS jas;
        C41789Jna c41789Jna;
        String str;
        String str2;
        C41789Jna c41789Jna2;
        boolean z;
        int i;
        Map map;
        String str3;
        Map map2;
        String str4;
        String str5;
        if (!(interfaceC44167KsB instanceof C42795KLs)) {
            if (!(interfaceC44167KsB instanceof C42792KLp)) {
                if (interfaceC44167KsB.equals(C42794KLr.A00)) {
                    A01(this);
                    return;
                }
                if (interfaceC44167KsB instanceof C42785KLi) {
                    c41789Jna2 = this.A01;
                    C42785KLi c42785KLi = (C42785KLi) interfaceC44167KsB;
                    z = c42785KLi.A01;
                    i = c42785KLi.A00;
                    C41789Jna.A00(c41789Jna2);
                    map = c41789Jna2.A03;
                    str3 = "spotlight";
                } else {
                    if (interfaceC44167KsB.equals(C42796KLt.A00)) {
                        c41789Jna = this.A01;
                        C41789Jna.A00(c41789Jna);
                        map2 = c41789Jna.A03;
                        str4 = "spotlight";
                    } else if (interfaceC44167KsB instanceof C42787KLk) {
                        C41789Jna c41789Jna3 = this.A01;
                        C42787KLk c42787KLk = (C42787KLk) interfaceC44167KsB;
                        boolean z2 = c42787KLk.A02;
                        int i2 = c42787KLk.A00;
                        C41789Jna.A00(c41789Jna3);
                        Map map3 = c41789Jna3.A03;
                        map3.put(TraceFieldType.ContentType, "suggestion");
                        map3.put("current_screen", "icebreakers");
                        ECG.A1T("tile_index", map3, i2);
                        C41789Jna.A01(c41789Jna3, "suggestion_tile_tap", z2);
                        str5 = c42787KLk.A01.A08;
                    } else if (interfaceC44167KsB.equals(C42797KLu.A00)) {
                        c41789Jna = this.A01;
                        C41789Jna.A00(c41789Jna);
                        map2 = c41789Jna.A03;
                        str4 = "suggestion";
                    } else if (interfaceC44167KsB instanceof C42786KLj) {
                        c41789Jna2 = this.A01;
                        C42786KLj c42786KLj = (C42786KLj) interfaceC44167KsB;
                        z = c42786KLj.A01;
                        i = c42786KLj.A00;
                        C41789Jna.A00(c41789Jna2);
                        map = c41789Jna2.A03;
                        str3 = "suggestion";
                    } else {
                        if (interfaceC44167KsB instanceof C42788KLl) {
                            this.A01.A04(((C42788KLl) interfaceC44167KsB).A00);
                            A02(this, this.A04, null);
                            return;
                        }
                        if (interfaceC44167KsB instanceof C42790KLn) {
                            this.A01.A04(((C42790KLn) interfaceC44167KsB).A00);
                            C39468IpX c39468IpX = new C39468IpX();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A07.invoke((this.A0F && this.A0I) ? EnumC39780Iun.A02 : this.A0I ? EnumC39780Iun.A04 : EnumC39780Iun.A03, c39468IpX);
                            return;
                        }
                        if (interfaceC44167KsB instanceof C42789KLm) {
                            c41789Jna = this.A01;
                            str = ((C42789KLm) interfaceC44167KsB).A00;
                        } else {
                            if (!(interfaceC44167KsB instanceof C42791KLo)) {
                                if (!(interfaceC44167KsB instanceof C42793KLq)) {
                                    throw C18N.A16();
                                }
                                C0WC c0wc = this.A0A;
                                do {
                                    value = c0wc.getValue();
                                    JAS jas2 = (JAS) value;
                                    InterfaceC44180KsO interfaceC44180KsO = jas2.A01;
                                    ImageAspectRatio imageAspectRatio = jas2.A00;
                                    String str6 = jas2.A02;
                                    boolean z3 = jas2.A03;
                                    C24750yX.A0G(interfaceC44180KsO, 0);
                                    C18P.A1I(imageAspectRatio, str6);
                                    jas = new JAS();
                                    jas.A01 = interfaceC44180KsO;
                                    jas.A00 = imageAspectRatio;
                                    jas.A02 = str6;
                                    jas.A03 = z3;
                                    jas.A04 = false;
                                } while (!AbstractC36436HSr.A1Z(value, jas, c0wc));
                                return;
                            }
                            c41789Jna = this.A01;
                            str = ((C42791KLo) interfaceC44167KsB).A00;
                        }
                        C24750yX.A0G(str, 0);
                        C41789Jna.A00(c41789Jna);
                        Map map4 = c41789Jna.A03;
                        map4.put("current_screen", "inspiration");
                        map4.put("toolbar_text", str);
                        str2 = "toolbar_tile_impression";
                    }
                    map2.put(TraceFieldType.ContentType, str4);
                    map2.put("current_screen", "icebreakers");
                    str2 = "scroll_content";
                }
                map.put(TraceFieldType.ContentType, str3);
                map.put("current_screen", "icebreakers");
                ECG.A1T("tile_index", map, i);
                C41789Jna.A01(c41789Jna2, "suggestion_tile_impression", z);
                return;
            }
            C42792KLp c42792KLp = (C42792KLp) interfaceC44167KsB;
            str5 = ((ImagineSuggestion) c42792KLp.A02.A02.get(0)).A08;
            int i3 = c42792KLp.A00;
            boolean z4 = c42792KLp.A03;
            C41789Jna c41789Jna4 = this.A01;
            C41789Jna.A00(c41789Jna4);
            Map map5 = c41789Jna4.A03;
            map5.put(TraceFieldType.ContentType, "spotlight");
            map5.put("current_screen", "icebreakers");
            ECG.A1T("tile_index", map5, i3);
            C41789Jna.A01(c41789Jna4, "suggestion_tile_tap", z4);
            A05(str5);
            return;
        }
        c41789Jna = this.A01;
        C41789Jna.A00(c41789Jna);
        c41789Jna.A03.put("current_screen", "icebreakers");
        str2 = "screen_impression";
        C41789Jna.A01(c41789Jna, str2, false);
    }

    public final void A05(String str) {
        Object value;
        C39469IpY c39469IpY;
        C24750yX.A0G(str, 0);
        EnumC39783Iuq enumC39783Iuq = this.A04;
        if (!((this.A0G && A03(this, str)) || this.A03.A0I) || enumC39783Iuq == EnumC39783Iuq.A02) {
            A02(this, enumC39783Iuq, str);
            return;
        }
        C0WC c0wc = this.A09;
        do {
            value = c0wc.getValue();
            c39469IpY = new C39469IpY();
            c39469IpY.A00 = str;
        } while (!AbstractC36436HSr.A1Z(value, c39469IpY, c0wc));
    }
}
