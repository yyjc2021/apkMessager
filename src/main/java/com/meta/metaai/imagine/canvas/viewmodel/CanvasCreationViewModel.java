package com.meta.metaai.imagine.canvas.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC165617oR;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36440HSv;
import p000X.AbstractC40501JGu;
import p000X.AbstractC41827JoK;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass473;
import p000X.C03L;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0B1;
import p000X.C0G6;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C29040Dm2;
import p000X.C36447HTf;
import p000X.C36497HVq;
import p000X.C39473Ipc;
import p000X.C40963JZs;
import p000X.C40966JZv;
import p000X.C41689Jlq;
import p000X.C41743Jmo;
import p000X.C41789Jna;
import p000X.C41906JrU;
import p000X.C42779KLc;
import p000X.C42780KLd;
import p000X.C42781KLe;
import p000X.C42782KLf;
import p000X.C42783KLg;
import p000X.C42784KLh;
import p000X.C42849KNu;
import p000X.C43326KdT;
import p000X.C58472je;
import p000X.EnumC39783Iuq;
import p000X.EnumC39826IvX;
import p000X.HT9;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44166KsA;
import p000X.InterfaceC44807L6m;
import p000X.InterfaceC880948m;
import p000X.InterfaceC89604Fx;
import p000X.J9O;
import p000X.JZ2;
import p000X.K80;
import p000X.TIM;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class CanvasCreationViewModel extends AndroidViewModel {
    public Application A00;
    public AnonymousClass473 A01;
    public C41789Jna A02;
    public C40966JZv A03;
    public ImagineCanvasDataRepository A04;
    public ImagineCanvasParams A05;
    public EnumC39783Iuq A06;
    public C41689Jlq A07;
    public List A08;
    public List A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public Function2 A0E;
    public InterfaceC44807L6m A0F;
    public InterfaceC880948m A0G;
    public InterfaceC880948m A0H;
    public C0WC A0I;
    public C0WC A0J;
    public C0WF A0K;
    public C0WF A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public String[] A0P;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0AY A00(CanvasCreationViewModel canvasCreationViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(38, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(canvasCreationViewModel, interfaceC09350Kg, 38);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C0WF c0wf = canvasCreationViewModel.A04.A07;
            HT9 ht9 = new HT9(canvasCreationViewModel, 25);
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

    /* JADX WARN: Removed duplicated region for block: B:31:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0AY A01(CanvasCreationViewModel canvasCreationViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(39, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(canvasCreationViewModel, interfaceC09350Kg, 39);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C0WF c0wf = canvasCreationViewModel.A04.A08;
            HT9 ht9 = new HT9(canvasCreationViewModel, 26);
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

    public static final void A02(CanvasCreationViewModel canvasCreationViewModel, String str) throws Exception {
        canvasCreationViewModel.A0H.ADv(null);
        ImagineCanvasDataRepository imagineCanvasDataRepository = canvasCreationViewModel.A04;
        C24750yX.A0G(str, 0);
        C0WC c0wc = imagineCanvasDataRepository.A05;
        while (!c0wc.AH4(c0wc.getValue(), C42849KNu.A00)) {
        }
        ImagineCanvasNetworkService imagineCanvasNetworkService = imagineCanvasDataRepository.A03;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, TIM.A01(imagineCanvasNetworkService.A03), "surface");
        C06T.A00(c06tA0Q, imagineCanvasNetworkService.A05, "surface_string_override");
        K80 k80A00 = AbstractC40501JGu.A00();
        GraphQlQueryParamSet graphQlQueryParamSet = k80A00.A01;
        graphQlQueryParamSet.A06("prompt", str);
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "surface");
        graphQlQueryParamSet.A06("canvas_type", "CREATE");
        C58472je c58472jeA0L = AbstractC36440HSv.A0L(imagineCanvasNetworkService);
        c58472jeA0L.A0A("surface", "CANVAS");
        graphQlQueryParamSet.A01(c58472jeA0L, "entrypoint_params");
        InterfaceC89604Fx interfaceC89604FxACR = k80A00.ACR();
        interfaceC89604FxACR.setFreshCacheAgeMs(500L);
        interfaceC89604FxACR.setMaxToleratedCacheAgeMs(3000L);
        canvasCreationViewModel.A0H = C0B1.A03(imagineCanvasDataRepository.A04, AbstractC22355AkG.A0c(new C36497HVq(imagineCanvasDataRepository, null, 47), new C36447HTf(AbstractC41827JoK.A02(imagineCanvasNetworkService.A04.A00(str), interfaceC89604FxACR), 3)));
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(CanvasCreationViewModel canvasCreationViewModel, String str) {
        Object value;
        C40963JZs c40963JZs;
        boolean z;
        boolean z2;
        Object value2;
        C39473Ipc c39473Ipc;
        Iterator it = canvasCreationViewModel.A08.iterator();
        while (it.hasNext()) {
            ((InterfaceC880948m) it.next()).ADv(null);
        }
        canvasCreationViewModel.A08 = AnonymousClass001.A0t();
        String strA0r = AbstractC93744aC.A0r(str);
        EnumC39783Iuq enumC39783Iuq = canvasCreationViewModel.A06;
        if (((canvasCreationViewModel.A0O && A04(canvasCreationViewModel, str)) || canvasCreationViewModel.A05.A0I) && enumC39783Iuq != EnumC39783Iuq.A02) {
            C0WC c0wc = canvasCreationViewModel.A0I;
            do {
                value2 = c0wc.getValue();
                C24750yX.A0G(strA0r, 1);
                c39473Ipc = new C39473Ipc();
                c39473Ipc.A00 = strA0r;
            } while (!AbstractC36436HSr.A1Z(value2, c39473Ipc, c0wc));
            return;
        }
        if (((C40963JZs) canvasCreationViewModel.A0L.getValue()).A06.isEmpty()) {
            A02(canvasCreationViewModel, strA0r);
        }
        C0WC c0wc2 = canvasCreationViewModel.A0J;
        JZ2 jz2 = ((C40963JZs) c0wc2.getValue()).A00;
        boolean z3 = canvasCreationViewModel.A0M;
        boolean z4 = canvasCreationViewModel.A05.A0H;
        canvasCreationViewModel.A0G.ADv(null);
        ImagineCanvasDataRepository imagineCanvasDataRepository = canvasCreationViewModel.A04;
        C24750yX.A0G(strA0r, 0);
        C0WC c0wc3 = imagineCanvasDataRepository.A06;
        while (!c0wc3.AH4(c0wc3.getValue(), new JZ2(strA0r, C17700kr.A00, false))) {
        }
        J9O j9o = new J9O();
        j9o.A01 = strA0r;
        j9o.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        canvasCreationViewModel.A0G = C0B1.A03(imagineCanvasDataRepository.A04, AbstractC22355AkG.A0c(new C36497HVq(imagineCanvasDataRepository, null, 48), C0G6.A01(new C43326KdT(j9o, imagineCanvasDataRepository, null, z3, z4))));
        do {
            value = c0wc2.getValue();
            c40963JZs = (C40963JZs) value;
            z = c40963JZs.A09;
            if (!z) {
                z2 = strA0r.length() == 0;
            }
        } while (!c0wc2.AH4(value, C40963JZs.A00(null, jz2, c40963JZs.A02, strA0r, c40963JZs.A04, c40963JZs.A05, c40963JZs.A06, z, z2, false, false, z2)));
    }

    public static final boolean A04(CanvasCreationViewModel canvasCreationViewModel, String str) {
        if (str != null) {
            List list = canvasCreationViewModel.A09;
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

    public final void A05(InterfaceC44166KsA interfaceC44166KsA) {
        C41789Jna c41789Jna;
        String str;
        if (interfaceC44166KsA instanceof C42779KLc) {
            C42779KLc c42779KLc = (C42779KLc) interfaceC44166KsA;
            int i = c42779KLc.A00;
            this.A07.A01(new C41743Jmo(AbstractC165617oR.A0s(this.A00, Integer.valueOf(i), c42779KLc.A01, 2132026595), null));
            return;
        }
        if (interfaceC44166KsA instanceof C42783KLg) {
            c41789Jna = this.A02;
            C41789Jna.A00(c41789Jna);
            c41789Jna.A03.put("current_screen", "results");
            str = "screen_impression";
        } else if (interfaceC44166KsA instanceof C42780KLd) {
            c41789Jna = this.A02;
            C42780KLd c42780KLd = (C42780KLd) interfaceC44166KsA;
            String str2 = c42780KLd.A00;
            String str3 = c42780KLd.A02;
            String str4 = c42780KLd.A03;
            String str5 = c42780KLd.A01;
            C24750yX.A0G(str2, 0);
            C41789Jna.A00(c41789Jna);
            Map map = c41789Jna.A03;
            AbstractC36437HSs.A1W("current_screen", "results", str2, map);
            AbstractC36436HSr.A1U(str3, AbstractC22351AkC.A00(82), map);
            AbstractC36436HSr.A1U(str4, TraceFieldType.RequestID, map);
            AbstractC36436HSr.A1U(str5, "prompt_id", map);
            str = "imagine_media_impression";
        } else if (interfaceC44166KsA instanceof C42782KLf) {
            c41789Jna = this.A02;
            C41789Jna.A00(c41789Jna);
            c41789Jna.A03.put("current_screen", "results");
            str = "tap_prompt_bar";
        } else if (interfaceC44166KsA instanceof C42781KLe) {
            c41789Jna = this.A02;
            C41789Jna.A00(c41789Jna);
            Map map2 = c41789Jna.A03;
            map2.put("current_screen", "results");
            map2.put("button_name", "hamburger");
            str = "ui_button_tap";
        } else {
            if (!(interfaceC44166KsA instanceof C42784KLh)) {
                throw C18N.A16();
            }
            c41789Jna = this.A02;
            Map map3 = c41789Jna.A03;
            map3.clear();
            map3.put(TraceFieldType.ContentType, "result_images");
            map3.put("current_screen", "results");
            str = "scroll_content";
        }
        C41789Jna.A01(c41789Jna, str, false);
    }

    public final void A06(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        C41789Jna c41789Jna = this.A02;
        boolean z = ((C40963JZs) this.A0L.getValue()).A09;
        C41789Jna.A00(c41789Jna);
        C41789Jna.A01(c41789Jna, "model_request_sent", false);
        c41789Jna.A03.put("current_screen", z ? "prompt" : "results");
        A03(this, charSequence.toString());
    }

    public final void A07(boolean z) {
        String str;
        String str2;
        boolean z2;
        C41789Jna c41789Jna = this.A02;
        C40966JZv c40966JZv = this.A03;
        if (c40966JZv != null) {
            str = c40966JZv.A09;
            str2 = c40966JZv.A03;
        } else {
            str = null;
            str2 = null;
        }
        C41789Jna.A00(c41789Jna);
        Map map = c41789Jna.A03;
        AbstractC36436HSr.A1U(str, "response_id", map);
        AbstractC36436HSr.A1U(str2, "media_id", map);
        C41789Jna.A01(c41789Jna, "media_creation_finish", false);
        if (!z) {
            if (this.A05.A0Q) {
                this.A04.A05();
            }
            Function2 function2 = this.A0E;
            C40966JZv c40966JZv2 = this.A03;
            if (c40966JZv2 == null) {
                throw AnonymousClass001.A0O();
            }
            function2.invoke(C24750yX.A07(c40966JZv2), this.A0F);
            return;
        }
        JZ2 jz2 = ((C40963JZs) this.A0L.getValue()).A00;
        if (jz2 != null) {
            List list = jz2.A01;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C40966JZv c40966JZv3 = ((C41906JrU) it.next()).A00;
                if (c40966JZv3 != null) {
                    arrayListA0t.add(c40966JZv3);
                }
            }
            if (arrayListA0t.isEmpty()) {
                return;
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                arrayListA1R.add(((C40966JZv) it2.next()).A03);
            }
            if ((arrayListA0t instanceof Collection) && arrayListA0t.isEmpty()) {
                z2 = false;
            } else {
                Iterator it3 = arrayListA0t.iterator();
                while (it3.hasNext()) {
                    if (((C40966JZv) it3.next()).A01 == EnumC39826IvX.A07) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
            }
            AbstractC42681u7.A02(null, null, new C29040Dm2(arrayListA0t, this, arrayListA1R, null, 9, z2), ViewModelKt.getViewModelScope(this), 3);
        }
    }
}
