package com.meta.metaai.imagine.edit.data;

import android.app.Application;
import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.imagine.model.MediaEditE2eeAttachment;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.ImagineEditCanvasNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC40501JGu;
import p000X.AbstractC41145Jcu;
import p000X.AbstractC41827JoK;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass177;
import p000X.AnonymousClass473;
import p000X.C03R;
import p000X.C066307b;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C28997Dkn;
import p000X.C36447HTf;
import p000X.C39433Iox;
import p000X.C39487Ipq;
import p000X.C41742Jmn;
import p000X.C41763Jn8;
import p000X.C43305Kcn;
import p000X.C43307Kcp;
import p000X.C58472je;
import p000X.EnumC39840Ivl;
import p000X.EnumC44931LCz;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44181KsP;
import p000X.InterfaceC89604Fx;
import p000X.JGU;
import p000X.JT5;
import p000X.K80;
import p000X.L69;
import p000X.TIM;

/* loaded from: classes8.dex */
public final class ImagineEditCanvasRepository {
    public Application A00;
    public AnonymousClass473 A01;
    public C39487Ipq A02;
    public ImagineEditCanvasNetworkService A03;
    public MetaAIFeedbackNetworkService A04;
    public C0WC A05;
    public C0WF A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Bitmap bitmap, ImagineEditCanvasRepository imagineEditCanvasRepository, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        JT5 jt5 = null;
        if (C28997Dkn.A00(27, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(imagineEditCanvasRepository, interfaceC09350Kg, 27);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AbstractC36439HSu.A1V(imagineEditCanvasRepository, null, c28997Dkn, 1);
            objA00 = bitmap == null ? null : imagineEditCanvasRepository.A03.A05.A00(bitmap, EnumC44931LCz.A0a, c28997Dkn);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    C0AX.A01(objA00);
                }
                throw AnonymousClass001.A0N();
            }
            jt5 = (JT5) c28997Dkn.A02;
            imagineEditCanvasRepository = (ImagineEditCanvasRepository) c28997Dkn.A01;
            C0AX.A01(objA00);
        }
        String str = (String) objA00;
        if (str == null) {
            if (jt5 != null) {
                JT5.A00(jt5, "image_upload_failure");
            }
            return null;
        }
        if (jt5 != null) {
            JT5.A00(jt5, "image_upload_success");
        }
        ImagineEditCanvasNetworkService imagineEditCanvasNetworkService = imagineEditCanvasRepository.A03;
        c28997Dkn.A01 = null;
        c28997Dkn.A02 = null;
        c28997Dkn.A00 = 2;
        objA00 = imagineEditCanvasNetworkService.A05.A01(str, c28997Dkn, imagineEditCanvasNetworkService.A00);
        return objA00 == c0ay ? c0ay : objA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C36447HTf A01(MediaEditE2eeParams mediaEditE2eeParams, String str, String str2) {
        String string;
        boolean z;
        Long l;
        C24750yX.A0G(str2, 1);
        ImagineEditCanvasNetworkService imagineEditCanvasNetworkService = this.A03;
        AnonymousClass067 anonymousClass067 = null;
        C06T c06tA02 = null;
        AnonymousClass067 anonymousClass0672 = GraphQlCallInput.A02;
        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass0672, TIM.A01(imagineEditCanvasNetworkService.A04), "surface");
        C06T.A00(c06tA0Q, imagineEditCanvasNetworkService.A06, "surface_string_override");
        boolean z2 = false;
        if (mediaEditE2eeParams != null) {
            anonymousClass067 = anonymousClass0672;
            MediaEditE2eeAttachment mediaEditE2eeAttachment = mediaEditE2eeParams.A00;
            String str3 = mediaEditE2eeAttachment.A03;
            c06tA02 = anonymousClass0672.A02();
            C06T.A00(c06tA02, str3, "attachment_message_otid");
            Long l2 = mediaEditE2eeAttachment.A02;
            C06T.A00(c06tA02, l2 != null ? l2.toString() : null, "attachment_message_timestamp");
            C06T.A00(c06tA02, Integer.valueOf(mediaEditE2eeAttachment.A00), TraceFieldType.ContentType);
            C06T.A00(c06tA02, mediaEditE2eeAttachment.A04, "direct_path");
            C06T.A00(c06tA02, mediaEditE2eeAttachment.A05, "encrypted_hash");
            C06T.A00(c06tA02, mediaEditE2eeAttachment.A06, "media_key");
            C06T.A00(c06tA02, String.valueOf(mediaEditE2eeAttachment.A01), "media_key_timestamp");
            C06T.A00(c06tA02, mediaEditE2eeAttachment.A07, "plaintext_hash");
            z2 = true;
        }
        if (mediaEditE2eeParams != null && (l = mediaEditE2eeParams.A01) != null) {
            string = l.toString();
            if (string != null) {
                z = true;
                if (!z2) {
                }
            }
            C58472je c58472jeA0U = AbstractC36436HSr.A0U();
            c58472jeA0U.A0A("entrypoint_context_type", str2);
            if (!z) {
                str = null;
            } else if (str == null) {
                str = "";
            }
            c58472jeA0U.A0A("entrypoint_context_id", str);
            c58472jeA0U.A0A("surface_session_id", imagineEditCanvasNetworkService.A07);
            c58472jeA0U.A0A("surface", "CANVAS");
            if (!z) {
                string = null;
            }
            c58472jeA0U.A0A("server_thread_key", string);
            if (!z) {
                z2 = false;
            }
            if (z2) {
                C06T c06tA03 = c58472jeA0U.A03();
                if (c06tA02 == null) {
                    c06tA02 = anonymousClass067.A02();
                }
                c06tA03.A0I(c06tA02, "e2ee_attachment");
            }
            K80 k80A00 = AbstractC40501JGu.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = k80A00.A01;
            graphQlQueryParamSet.A06("prompt", "");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "surface");
            graphQlQueryParamSet.A06("canvas_type", "IMAGE_EDIT");
            graphQlQueryParamSet.A01(c58472jeA0U, "entrypoint_params");
            InterfaceC89604Fx interfaceC89604FxACR = k80A00.ACR();
            interfaceC89604FxACR.setFreshCacheAgeMs(60000L);
            interfaceC89604FxACR.setMaxToleratedCacheAgeMs(86400000L);
            return new C36447HTf(AbstractC41827JoK.A02(imagineEditCanvasNetworkService.A02, interfaceC89604FxACR), 5);
        }
        string = null;
        z = false;
        C58472je c58472jeA0U2 = AbstractC36436HSr.A0U();
        c58472jeA0U2.A0A("entrypoint_context_type", str2);
        if (!z) {
        }
        c58472jeA0U2.A0A("entrypoint_context_id", str);
        c58472jeA0U2.A0A("surface_session_id", imagineEditCanvasNetworkService.A07);
        c58472jeA0U2.A0A("surface", "CANVAS");
        if (!z) {
        }
        c58472jeA0U2.A0A("server_thread_key", string);
        if (!z) {
        }
        if (z2) {
        }
        K80 k80A002 = AbstractC40501JGu.A00();
        GraphQlQueryParamSet graphQlQueryParamSet2 = k80A002.A01;
        graphQlQueryParamSet2.A06("prompt", "");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet2, "surface");
        graphQlQueryParamSet2.A06("canvas_type", "IMAGE_EDIT");
        graphQlQueryParamSet2.A01(c58472jeA0U2, "entrypoint_params");
        InterfaceC89604Fx interfaceC89604FxACR2 = k80A002.ACR();
        interfaceC89604FxACR2.setFreshCacheAgeMs(60000L);
        interfaceC89604FxACR2.setMaxToleratedCacheAgeMs(86400000L);
        return new C36447HTf(AbstractC41827JoK.A02(imagineEditCanvasNetworkService.A02, interfaceC89604FxACR2), 5);
    }

    public final C41763Jn8 A02() {
        C0WC c0wc = this.A05;
        List list = ((C41742Jmn) c0wc.getValue()).A01;
        int i = ((C41742Jmn) c0wc.getValue()).A00;
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return (C41763Jn8) list.get(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(Bitmap bitmap, String str, C03R c03r, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C43305Kcn c43305Kcn;
        ImagineEditCanvasRepository imagineEditCanvasRepository;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Object obj = str;
        C03R c03r2 = c03r;
        int i2 = i;
        if (C43305Kcn.A00(5, interfaceC09350Kg)) {
            c43305Kcn = (C43305Kcn) interfaceC09350Kg;
            int i3 = c43305Kcn.A01;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c43305Kcn.A01 = i3 - Integer.MIN_VALUE;
            } else {
                c43305Kcn = new C43305Kcn(this, interfaceC09350Kg, 5);
            }
        }
        Object objA00 = c43305Kcn.A05;
        C0AY c0ay = C0AY.A02;
        int i4 = c43305Kcn.A01;
        if (i4 == 0) {
            C0AX.A01(objA00);
            c43305Kcn.A02 = this;
            c43305Kcn.A03 = obj;
            c43305Kcn.A04 = c03r2;
            c43305Kcn.A00 = i2;
            c43305Kcn.A01 = 1;
            objA00 = A00(bitmap, this, c43305Kcn);
            if (objA00 != c0ay) {
                imagineEditCanvasRepository = this;
            }
            return c0ay;
        }
        if (i4 != 1) {
            throw AnonymousClass001.A0N();
        }
        i2 = c43305Kcn.A00;
        c03r2 = (C03R) c43305Kcn.A04;
        obj = c43305Kcn.A03;
        imagineEditCanvasRepository = (ImagineEditCanvasRepository) c43305Kcn.A02;
        C0AX.A01(objA00);
        String str2 = (String) objA00;
        c0ay = null;
        if (str2 != null) {
            C0WC c0wc = imagineEditCanvasRepository.A05;
            List list = ((C41742Jmn) c0wc.getValue()).A01;
            if (i2 >= 0 && i2 < list.size() && (imagineGeneratedMedia = ((C41763Jn8) list.get(i2)).A02) != null && C24750yX.areEqual(imagineGeneratedMedia.A0F, obj)) {
                ImagineGeneratedMedia imagineGeneratedMediaA00 = ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, str2, null, c03r2, 4194173);
                C41763Jn8 c41763Jn8 = (C41763Jn8) list.get(i2);
                boolean z = c41763Jn8.A05;
                String str3 = c41763Jn8.A04;
                ((C41742Jmn) c0wc.getValue()).A01.set(i2, new C41763Jn8(c41763Jn8.A00, c41763Jn8.A01, imagineGeneratedMediaA00, c41763Jn8.A03, str3, z));
                imagineEditCanvasRepository.A01(null, str2, "CANVAS_IMAGE");
                return str2;
            }
        }
        return c0ay;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(Bitmap bitmap, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        ImagineEditCanvasRepository imagineEditCanvasRepository;
        C41763Jn8 c41763Jn8A02;
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (C43307Kcp.A01(48, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 48);
            }
        }
        Object objA00 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c43307Kcp.A01 = this;
            c43307Kcp.A00 = 1;
            objA00 = A00(bitmap, this, c43307Kcp);
            if (objA00 != c0ay) {
                imagineEditCanvasRepository = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        imagineEditCanvasRepository = (ImagineEditCanvasRepository) c43307Kcp.A01;
        C0AX.A01(objA00);
        String str = (String) objA00;
        c0ay = null;
        if (str != null && (c41763Jn8A02 = imagineEditCanvasRepository.A02()) != null && (imagineGeneratedMedia = c41763Jn8A02.A02) != null) {
            ImagineGeneratedMedia imagineGeneratedMediaA00 = ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, str, null, null, 4194301);
            boolean z = c41763Jn8A02.A05;
            String str2 = c41763Jn8A02.A04;
            C41763Jn8 c41763Jn8 = new C41763Jn8(c41763Jn8A02.A00, c41763Jn8A02.A01, imagineGeneratedMediaA00, c41763Jn8A02.A03, str2, z);
            imagineEditCanvasRepository.A05.D60(new C41742Jmn(AnonymousClass001.A0t(), -1));
            imagineEditCanvasRepository.A07(c41763Jn8, null);
            return str;
        }
        return c0ay;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(EnumC39840Ivl enumC39840Ivl, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(44, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 44);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (str != null && str2 != null) {
                MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = this.A04;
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

    public final void A06() {
        C0WC c0wc = this.A05;
        int i = ((C41742Jmn) c0wc.getValue()).A00;
        if (i > 0) {
            List list = ((C41742Jmn) c0wc.getValue()).A01;
            if (((C41763Jn8) list.get(i)).A01 != null) {
                list.remove(i);
                while (!c0wc.AH4(c0wc.getValue(), new C41742Jmn(list, i - 1))) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A07(C41763Jn8 c41763Jn8, Integer num) {
        A06();
        C0WC c0wc = this.A05;
        List listSubList = ((C41742Jmn) c0wc.getValue()).A01;
        int i = ((C41742Jmn) c0wc.getValue()).A00 + 1;
        if (num != null) {
            C066307b c066307bA1J = AbstractC16250gj.A1J(listSubList);
            int iIntValue = num.intValue();
            if (c066307bA1J.A00(iIntValue)) {
                listSubList.add(iIntValue, c41763Jn8);
            } else {
                if (i != listSubList.size()) {
                    listSubList = listSubList.subList(0, i);
                }
                listSubList.add(c41763Jn8);
            }
        }
        while (!c0wc.AH4(c0wc.getValue(), new C41742Jmn(listSubList, i))) {
        }
    }

    public final void A08(InterfaceC44181KsP interfaceC44181KsP, String str) {
        Object value;
        int i;
        C24750yX.A0G(interfaceC44181KsP, 1);
        C0WC c0wc = this.A05;
        List list = ((C41742Jmn) c0wc.getValue()).A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C41763Jn8 c41763Jn8 = (C41763Jn8) it.next();
            ImagineGeneratedMedia imagineGeneratedMedia = c41763Jn8.A02;
            if (C24750yX.areEqual(imagineGeneratedMedia != null ? imagineGeneratedMedia.A08 : null, str)) {
                boolean z = c41763Jn8.A05;
                c41763Jn8 = new C41763Jn8(interfaceC44181KsP, c41763Jn8.A01, imagineGeneratedMedia, c41763Jn8.A03, c41763Jn8.A04, z);
            }
            arrayListA1R.add(c41763Jn8);
        }
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayListA1R);
        do {
            value = c0wc.getValue();
            i = ((C41742Jmn) value).A00;
            C24750yX.A0G(arrayListA0g, 0);
        } while (!c0wc.AH4(value, new C41742Jmn(arrayListA0g, i)));
    }
}
