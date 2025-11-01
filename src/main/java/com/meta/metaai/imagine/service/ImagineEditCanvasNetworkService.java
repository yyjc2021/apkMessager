package com.meta.metaai.imagine.service;

import android.content.Context;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditE2eeAttachment;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Set;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.AbstractC40499JGs;
import p000X.AbstractC40502JGv;
import p000X.AbstractC40506JGz;
import p000X.AbstractC41827JoK;
import p000X.AbstractC42037JuK;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18O;
import p000X.C25860CHg;
import p000X.C28997Dkn;
import p000X.C38180IAr;
import p000X.C38181IAs;
import p000X.C38182IAt;
import p000X.C39433Iox;
import p000X.C42455K8f;
import p000X.C43306Kco;
import p000X.C43626KiW;
import p000X.C4JT;
import p000X.C58472je;
import p000X.C99824lL;
import p000X.ECG;
import p000X.EnumC40036Iz2;
import p000X.HT4;
import p000X.IAT;
import p000X.IAU;
import p000X.IBR;
import p000X.IBS;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44712L2u;
import p000X.InterfaceC44713L2v;
import p000X.InterfaceC44714L2w;
import p000X.InterfaceC44794L5y;
import p000X.JGU;
import p000X.K8T;
import p000X.K8Z;
import p000X.L2Y;
import p000X.L2Z;
import p000X.L3Q;
import p000X.L3R;
import p000X.L60;
import p000X.L64;
import p000X.L65;
import p000X.L66;
import p000X.TIM;

/* loaded from: classes8.dex */
public final class ImagineEditCanvasNetworkService {
    public int A00;
    public Context A01;
    public C4JT A02;
    public AnonymousClass473 A03;
    public ImagineSource A04;
    public ImagineSharedNetworkService A05;
    public String A06;
    public String A07;

    private final String A00(boolean z) {
        if (!z) {
            return "INTENTS_EDIT";
        }
        Set setA18 = ECG.A18(new ImagineSource[]{ImagineSource.A0Z, ImagineSource.A0b, ImagineSource.A0X, ImagineSource.A15, ImagineSource.A0u});
        ImagineSource imagineSource = this.A04;
        if (setA18.contains(imagineSource)) {
            return "USER_UPLOADED_IMG_MSG";
        }
        if (ECG.A18(new ImagineSource[]{ImagineSource.A0c, ImagineSource.A0Y, ImagineSource.A0a, ImagineSource.A0W, ImagineSource.A16, ImagineSource.A14, ImagineSource.A0p, ImagineSource.A0Q, ImagineSource.A0t}).contains(imagineSource)) {
            return "GENERATED_IMAGE_MSG";
        }
        return null;
    }

    public static void A01(GraphQlCallInput graphQlCallInput, GraphQlQueryParamSet graphQlQueryParamSet, ImagineEditCanvasNetworkService imagineEditCanvasNetworkService) {
        graphQlQueryParamSet.A06("surface", TIM.A01(imagineEditCanvasNetworkService.A04));
        graphQlQueryParamSet.A06("surface_string_override", imagineEditCanvasNetworkService.A06);
        graphQlQueryParamSet.A01(graphQlCallInput, "entrypoint_params");
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x013c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(ImageAspectRatio imageAspectRatio, ImagineGeneratedMedia imagineGeneratedMedia, ImagineGeneratedMedia imagineGeneratedMedia2, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        C58472je c58472jeA0H;
        String string;
        boolean z;
        MediaEditE2eeParams mediaEditE2eeParams;
        Long l;
        Object objA06;
        HT4 ht4;
        String strA0p;
        L3Q l3q;
        L66 l66A0W;
        L3Q l3q2;
        ImagineGeneratedMedia imagineGeneratedMedia3 = imagineGeneratedMedia;
        if (C43306Kco.A02(11, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 11);
            }
        }
        Object objA01 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        String str = null;
        if (i2 == 0) {
            C0AX.A01(objA01);
            MediaEditE2eeParams mediaEditE2eeParams2 = imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A03 : null;
            if (mediaEditE2eeParams2 != null) {
                c58472jeA0H = AbstractC22352AkD.A0H(177);
                MediaEditE2eeAttachment mediaEditE2eeAttachment = mediaEditE2eeParams2.A00;
                c58472jeA0H.A0A("attachment_message_otid", mediaEditE2eeAttachment.A03);
                Long l2 = mediaEditE2eeAttachment.A02;
                AbstractC36441HSw.A0a(c58472jeA0H, mediaEditE2eeAttachment, l2 != null ? l2.toString() : null);
            } else {
                c58472jeA0H = null;
            }
            if (imagineGeneratedMedia2 == null || (mediaEditE2eeParams = imagineGeneratedMedia2.A03) == null || (l = mediaEditE2eeParams.A01) == null) {
                string = null;
            } else {
                string = l.toString();
                if (string != null) {
                    z = true;
                    if (c58472jeA0H == null) {
                    }
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, imagineGeneratedMedia3.A08, "media_id");
                    C06T.A00(c06tA0Q, (!z || imagineGeneratedMedia2 == null) ? null : imagineGeneratedMedia2.A08, "previous_media_id");
                    if (!z) {
                        string = null;
                    }
                    C06T.A00(c06tA0Q, string, "server_thread_key");
                    if (!z) {
                        c58472jeA0H = null;
                    }
                    if (c58472jeA0H != null) {
                        AbstractC36436HSr.A1J(c06tA0Q, c58472jeA0H, "previous_media_e2ee_attachment");
                    }
                    C06T.A00(c06tA0Q, AbstractC42037JuK.A09(imageAspectRatio), "orientation");
                    C58472je c58472jeA0U = AbstractC36436HSr.A0U();
                    c58472jeA0U.A0A("surface_session_id", this.A07);
                    c58472jeA0U.A0A("surface", "CANVAS");
                    C42455K8f c42455K8fA00 = AbstractC40506JGz.A00();
                    GraphQlQueryParamSet graphQlQueryParamSet = c42455K8fA00.A01;
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "params");
                    A01(c58472jeA0U, graphQlQueryParamSet, this);
                    C99824lL c99824lLA00 = C42455K8f.A00(c42455K8fA00);
                    c99824lLA00.setNetworkTimeoutSeconds(this.A00);
                    C4JT c4jt = this.A02;
                    c43306KcoA01.A01 = imagineGeneratedMedia3;
                    c43306KcoA01.A00 = 1;
                    objA01 = AbstractC41827JoK.A01(c4jt, c99824lLA00, c43306KcoA01);
                    if (objA01 == c0ay) {
                        return c0ay;
                    }
                }
            }
            z = false;
            C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, imagineGeneratedMedia3.A08, "media_id");
            if (z) {
                C06T.A00(c06tA0Q2, (!z || imagineGeneratedMedia2 == null) ? null : imagineGeneratedMedia2.A08, "previous_media_id");
                if (!z) {
                }
                C06T.A00(c06tA0Q2, string, "server_thread_key");
                if (!z) {
                }
                if (c58472jeA0H != null) {
                }
                C06T.A00(c06tA0Q2, AbstractC42037JuK.A09(imageAspectRatio), "orientation");
                C58472je c58472jeA0U2 = AbstractC36436HSr.A0U();
                c58472jeA0U2.A0A("surface_session_id", this.A07);
                c58472jeA0U2.A0A("surface", "CANVAS");
                C42455K8f c42455K8fA002 = AbstractC40506JGz.A00();
                GraphQlQueryParamSet graphQlQueryParamSet2 = c42455K8fA002.A01;
                GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSet2, "params");
                A01(c58472jeA0U2, graphQlQueryParamSet2, this);
                C99824lL c99824lLA002 = C42455K8f.A00(c42455K8fA002);
                c99824lLA002.setNetworkTimeoutSeconds(this.A00);
                C4JT c4jt2 = this.A02;
                c43306KcoA01.A01 = imagineGeneratedMedia3;
                c43306KcoA01.A00 = 1;
                objA01 = AbstractC41827JoK.A01(c4jt2, c99824lLA002, c43306KcoA01);
                if (objA01 == c0ay) {
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            imagineGeneratedMedia3 = (ImagineGeneratedMedia) c43306KcoA01.A01;
            C0AX.A01(objA01);
        }
        JGU jgu = (JGU) objA01;
        if (jgu instanceof C25860CHg) {
            L64 l64 = (L64) JGU.A01(jgu);
            if (l64 != null) {
                L3R l3rBPK = l64.BPK();
                Object objA0V = (l3rBPK == null || (l3q2 = (L3Q) AbstractC12100Xa.A0V(AbstractC165607oQ.A0x((IBS) l3rBPK, IBR.class, -340323263, -1067206561))) == null) ? null : AbstractC36440HSv.A0V(l3q2);
                L3R l3rBPK2 = l64.BPK();
                if (l3rBPK2 != null && (l3q = (L3Q) AbstractC12100Xa.A0V(AbstractC165607oQ.A0x((IBS) l3rBPK2, IBR.class, -340323263, -1067206561))) != null && (l66A0W = AbstractC36440HSv.A0W(l3q)) != null) {
                    ImagineGeneratedMedia imagineGeneratedMediaA07 = AbstractC42037JuK.A07(imagineGeneratedMedia3.A01, l66A0W, null, null, imagineGeneratedMedia3.A09, null, null, null, null, imagineGeneratedMedia3.A0J);
                    if (imagineGeneratedMediaA07 != null) {
                        return AbstractC36435HSq.A18(imagineGeneratedMediaA07);
                    }
                }
                if (objA0V != null && (strA0p = (ht4 = (HT4) objA0V).A0p()) != null) {
                    if (strA0p.length() == 0) {
                        strA0p = ht4.A0t(497766598);
                    }
                    str = strA0p;
                }
            }
            objA06 = new ImagineError.Unknown(str, true);
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            objA06 = AbstractC42037JuK.A06(jgu);
        }
        return C39433Iox.A00(objA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(ImageAspectRatio imageAspectRatio, ImagineGeneratedMedia imagineGeneratedMedia, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        L2Y l2y;
        L66 l66A0W;
        L2Z l2z;
        ImagineGeneratedMedia imagineGeneratedMedia2 = imagineGeneratedMedia;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        if (C28997Dkn.A00(29, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 29);
            }
        }
        Object objA01 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, imagineGeneratedMedia2.A08, "previous_image_id");
            C06T.A00(c06tA0Q, C18O.A0e(), "client_mutation_id");
            String strA00 = A00(imagineGeneratedMedia2.A0K);
            if (strA00 != null) {
                C06T.A00(c06tA0Q, strA00, "previous_media_id_source");
            }
            C58472je c58472jeA0U = AbstractC36436HSr.A0U();
            c58472jeA0U.A0A("surface_session_id", this.A07);
            c58472jeA0U.A0A("surface", "CANVAS");
            K8T k8tA00 = AbstractC40499JGs.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = k8tA00.A01;
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "params");
            A01(c58472jeA0U, graphQlQueryParamSet, this);
            C99824lL c99824lLA00 = K8T.A00(k8tA00);
            c99824lLA00.setNetworkTimeoutSeconds(this.A00);
            C4JT c4jt = this.A02;
            AbstractC36439HSu.A1V(imagineGeneratedMedia2, imageAspectRatio2, c28997Dkn, 1);
            objA01 = AbstractC41827JoK.A01(c4jt, c99824lLA00, c28997Dkn);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            imageAspectRatio2 = (ImageAspectRatio) c28997Dkn.A02;
            imagineGeneratedMedia2 = (ImagineGeneratedMedia) c28997Dkn.A01;
            C0AX.A01(objA01);
        }
        JGU jgu = (JGU) objA01;
        if (!(jgu instanceof C25860CHg)) {
            if (jgu instanceof C39433Iox) {
                return AbstractC42037JuK.A01(jgu);
            }
            throw C18N.A16();
        }
        InterfaceC44794L5y interfaceC44794L5y = (InterfaceC44794L5y) JGU.A01(jgu);
        ImagineGeneratedMedia imagineGeneratedMediaA07 = null;
        if (interfaceC44794L5y != null) {
            String strA0g = AbstractC36440HSv.A0g(interfaceC44794L5y.BPG());
            Object objBPG = interfaceC44794L5y.BPG();
            String strA1J = (objBPG == null || (l2z = (L2Z) AbstractC36439HSu.A0P((HT4) objBPG, IAU.class, 215801535)) == null) ? null : AbstractC36435HSq.A1J(l2z);
            Object objBPG2 = interfaceC44794L5y.BPG();
            if (objBPG2 != null && (l2y = (L2Y) AbstractC36438HSt.A0r((HT4) objBPG2, IAT.class, -340323263, 785285619)) != null && (l66A0W = AbstractC36440HSv.A0W(l2y)) != null) {
                imagineGeneratedMediaA07 = AbstractC42037JuK.A07(imagineGeneratedMedia2.A01, l66A0W, imageAspectRatio2, null, imagineGeneratedMedia2.A09, null, strA0g, strA1J, null, null);
            }
        }
        return AbstractC41827JoK.A00(imagineGeneratedMediaA07, C43626KiW.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x015d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x017a A[PHI: r3
      0x017a: PHI (r3v10 X.L65) = (r3v9 X.L65), (r3v13 X.L65) binds: [B:128:0x00bb, B:164:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(ImagineGeneratedMedia imagineGeneratedMedia, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        C58472je c58472jeA0H;
        String string;
        boolean z;
        String strA00;
        Object objA06;
        L65 l65A0V;
        EnumC40036Iz2 enumC40036Iz2Amn;
        Object obj;
        InterfaceC44712L2u interfaceC44712L2u;
        L66 l66A0W;
        InterfaceC44713L2v interfaceC44713L2v;
        InterfaceC44714L2w interfaceC44714L2wBPH;
        InterfaceC44712L2u interfaceC44712L2u2;
        ImagineGeneratedMedia imagineGeneratedMedia2 = imagineGeneratedMedia;
        if (C43306Kco.A02(8, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 8);
            }
        }
        Object objA01 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        boolean booleanValue = true;
        String strA0t = null;
        if (i2 == 0) {
            C0AX.A01(objA01);
            MediaEditE2eeParams mediaEditE2eeParams = imagineGeneratedMedia2.A03;
            if (mediaEditE2eeParams != null) {
                c58472jeA0H = AbstractC22352AkD.A0H(177);
                MediaEditE2eeAttachment mediaEditE2eeAttachment = mediaEditE2eeParams.A00;
                c58472jeA0H.A0A("attachment_message_otid", mediaEditE2eeAttachment.A03);
                Long l = mediaEditE2eeAttachment.A02;
                AbstractC36441HSw.A0a(c58472jeA0H, mediaEditE2eeAttachment, l != null ? l.toString() : null);
                Long l2 = mediaEditE2eeParams.A01;
                if (l2 != null) {
                    string = l2.toString();
                    if (string != null) {
                        z = true;
                        if (c58472jeA0H == null) {
                        }
                        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "prompt");
                        C06T.A00(c06tA0Q, z ? null : imagineGeneratedMedia2.A08, "previous_image_id");
                        C06T.A00(c06tA0Q, C18O.A0e(), "client_mutation_id");
                        if (!z) {
                            string = null;
                        }
                        C06T.A00(c06tA0Q, string, "server_thread_key");
                        if (!z) {
                            c58472jeA0H = null;
                        }
                        if (c58472jeA0H != null) {
                            AbstractC36436HSr.A1J(c06tA0Q, c58472jeA0H, "e2ee_attachment");
                        }
                        strA00 = A00(imagineGeneratedMedia2.A0K);
                        if (strA00 != null) {
                            C06T.A00(c06tA0Q, strA00, "previous_media_id_source");
                        }
                        C58472je c58472jeA0U = AbstractC36436HSr.A0U();
                        c58472jeA0U.A0A("surface_session_id", this.A07);
                        c58472jeA0U.A0A("surface", "CANVAS");
                        K8Z k8zA00 = AbstractC40502JGv.A00();
                        GraphQlQueryParamSet graphQlQueryParamSet = k8zA00.A01;
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "params");
                        A01(c58472jeA0U, graphQlQueryParamSet, this);
                        C99824lL c99824lLA00 = K8Z.A00(k8zA00);
                        c99824lLA00.setNetworkTimeoutSeconds(this.A00);
                        C4JT c4jt = this.A02;
                        c43306KcoA01.A01 = imagineGeneratedMedia2;
                        c43306KcoA01.A00 = 1;
                        objA01 = AbstractC41827JoK.A01(c4jt, c99824lLA00, c43306KcoA01);
                        if (objA01 == c0ay) {
                            return c0ay;
                        }
                    }
                }
                z = false;
                C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "prompt");
                C06T.A00(c06tA0Q2, z ? null : imagineGeneratedMedia2.A08, "previous_image_id");
                C06T.A00(c06tA0Q2, C18O.A0e(), "client_mutation_id");
                if (!z) {
                }
                C06T.A00(c06tA0Q2, string, "server_thread_key");
                if (!z) {
                }
                if (c58472jeA0H != null) {
                }
                strA00 = A00(imagineGeneratedMedia2.A0K);
                if (strA00 != null) {
                }
                C58472je c58472jeA0U2 = AbstractC36436HSr.A0U();
                c58472jeA0U2.A0A("surface_session_id", this.A07);
                c58472jeA0U2.A0A("surface", "CANVAS");
                K8Z k8zA002 = AbstractC40502JGv.A00();
                GraphQlQueryParamSet graphQlQueryParamSet2 = k8zA002.A01;
                GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSet2, "params");
                A01(c58472jeA0U2, graphQlQueryParamSet2, this);
                C99824lL c99824lLA002 = K8Z.A00(k8zA002);
                c99824lLA002.setNetworkTimeoutSeconds(this.A00);
                C4JT c4jt2 = this.A02;
                c43306KcoA01.A01 = imagineGeneratedMedia2;
                c43306KcoA01.A00 = 1;
                objA01 = AbstractC41827JoK.A01(c4jt2, c99824lLA002, c43306KcoA01);
                if (objA01 == c0ay) {
                }
            } else {
                c58472jeA0H = null;
            }
            string = null;
            z = false;
            C06T c06tA0Q22 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "prompt");
            C06T.A00(c06tA0Q22, z ? null : imagineGeneratedMedia2.A08, "previous_image_id");
            C06T.A00(c06tA0Q22, C18O.A0e(), "client_mutation_id");
            if (!z) {
            }
            C06T.A00(c06tA0Q22, string, "server_thread_key");
            if (!z) {
            }
            if (c58472jeA0H != null) {
            }
            strA00 = A00(imagineGeneratedMedia2.A0K);
            if (strA00 != null) {
            }
            C58472je c58472jeA0U22 = AbstractC36436HSr.A0U();
            c58472jeA0U22.A0A("surface_session_id", this.A07);
            c58472jeA0U22.A0A("surface", "CANVAS");
            K8Z k8zA0022 = AbstractC40502JGv.A00();
            GraphQlQueryParamSet graphQlQueryParamSet22 = k8zA0022.A01;
            GraphQlQueryParamSet.A00(c06tA0Q22, graphQlQueryParamSet22, "params");
            A01(c58472jeA0U22, graphQlQueryParamSet22, this);
            C99824lL c99824lLA0022 = K8Z.A00(k8zA0022);
            c99824lLA0022.setNetworkTimeoutSeconds(this.A00);
            C4JT c4jt22 = this.A02;
            c43306KcoA01.A01 = imagineGeneratedMedia2;
            c43306KcoA01.A00 = 1;
            objA01 = AbstractC41827JoK.A01(c4jt22, c99824lLA0022, c43306KcoA01);
            if (objA01 == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            imagineGeneratedMedia2 = (ImagineGeneratedMedia) c43306KcoA01.A01;
            C0AX.A01(objA01);
        }
        JGU jgu = (JGU) objA01;
        if (jgu instanceof C25860CHg) {
            L60 l60 = (L60) JGU.A01(jgu);
            if (l60 == null || (interfaceC44714L2wBPH = l60.BPH()) == null || (interfaceC44712L2u2 = (InterfaceC44712L2u) AbstractC12100Xa.A0V(AbstractC165607oQ.A0x((C38182IAt) interfaceC44714L2wBPH, C38180IAr.class, -340323263, -1061739372))) == null) {
                l65A0V = null;
                l65A0V = l65A0V;
                if (l60 == null) {
                    enumC40036Iz2Amn = null;
                    obj = l65A0V;
                    if (enumC40036Iz2Amn != EnumC40036Iz2.A0S) {
                        objA06 = ImagineError.A00(obj);
                    } else {
                        if (obj != null) {
                            HT4 ht4 = (HT4) obj;
                            strA0t = ht4.A0t(497766598);
                            booleanValue = ht4.getBooleanValue(1354550834);
                        }
                        objA06 = new ImagineError.Unknown(strA0t, booleanValue);
                    }
                }
            } else {
                l65A0V = AbstractC36440HSv.A0V(interfaceC44712L2u2);
            }
            String strA0g = AbstractC36440HSv.A0g(l60.BPH());
            Object objBPH = l60.BPH();
            String strA1J = (objBPH == null || (interfaceC44713L2v = (InterfaceC44713L2v) AbstractC36439HSu.A0P((HT4) objBPH, C38181IAs.class, 697536970)) == null) ? null : AbstractC36435HSq.A1J(interfaceC44713L2v);
            InterfaceC44714L2w interfaceC44714L2wBPH2 = l60.BPH();
            if (interfaceC44714L2wBPH2 != null && (interfaceC44712L2u = (InterfaceC44712L2u) AbstractC12100Xa.A0V(AbstractC165607oQ.A0x((C38182IAt) interfaceC44714L2wBPH2, C38180IAr.class, -340323263, -1061739372))) != null && (l66A0W = AbstractC36440HSv.A0W(interfaceC44712L2u)) != null) {
                ImagineGeneratedMedia imagineGeneratedMediaA07 = AbstractC42037JuK.A07(imagineGeneratedMedia2.A01, l66A0W, null, null, imagineGeneratedMedia2.A09, null, strA0g, strA1J, null, imagineGeneratedMedia2.A0J);
                if (imagineGeneratedMediaA07 != null) {
                    return AbstractC36435HSq.A18(imagineGeneratedMediaA07);
                }
            }
            if (l65A0V != null) {
                enumC40036Iz2Amn = l65A0V.Amn();
                obj = l65A0V;
            }
            if (enumC40036Iz2Amn != EnumC40036Iz2.A0S) {
            }
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            objA06 = AbstractC42037JuK.A06(jgu);
        }
        return C39433Iox.A00(objA06);
    }
}
