package com.meta.metaai.imagine.service;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.LigerSamplePolicy;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditE2eeAttachment;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.AbstractC40499JGs;
import p000X.AbstractC40500JGt;
import p000X.AbstractC40502JGv;
import p000X.AbstractC40504JGx;
import p000X.AbstractC40505JGy;
import p000X.AbstractC40506JGz;
import p000X.AbstractC41827JoK;
import p000X.AbstractC42037JuK;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass473;
import p000X.C03R;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C28997Dkn;
import p000X.C29008Dky;
import p000X.C36564HYr;
import p000X.C38163IAa;
import p000X.C38164IAb;
import p000X.C38166IAd;
import p000X.C38180IAr;
import p000X.C38181IAs;
import p000X.C38182IAt;
import p000X.C38184IAv;
import p000X.C38185IAw;
import p000X.C39433Iox;
import p000X.C40887JWq;
import p000X.C41032Jb3;
import p000X.C41033Jb4;
import p000X.C41034Jb5;
import p000X.C41039JbA;
import p000X.C41045JbG;
import p000X.C42031JuB;
import p000X.C42450K8a;
import p000X.C42452K8c;
import p000X.C42453K8d;
import p000X.C42454K8e;
import p000X.C42455K8f;
import p000X.C43253Kbf;
import p000X.C43306Kco;
import p000X.C43308Kcq;
import p000X.C43627KiX;
import p000X.C4JT;
import p000X.C58472je;
import p000X.C5U2;
import p000X.C99824lL;
import p000X.ECG;
import p000X.EZI;
import p000X.EnumC39983Iy8;
import p000X.EnumC40013Iyc;
import p000X.EnumC40036Iz2;
import p000X.EnumC40037IzD;
import p000X.EnumC44931LCz;
import p000X.HT4;
import p000X.IAT;
import p000X.IAU;
import p000X.IAX;
import p000X.IAZ;
import p000X.IB3;
import p000X.IB4;
import p000X.IBO;
import p000X.IBP;
import p000X.IBR;
import p000X.IBS;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44693L2b;
import p000X.InterfaceC44694L2c;
import p000X.InterfaceC44695L2d;
import p000X.InterfaceC44696L2e;
import p000X.InterfaceC44697L2f;
import p000X.InterfaceC44698L2g;
import p000X.InterfaceC44699L2h;
import p000X.InterfaceC44700L2i;
import p000X.InterfaceC44712L2u;
import p000X.InterfaceC44713L2v;
import p000X.InterfaceC44714L2w;
import p000X.InterfaceC44715L2x;
import p000X.InterfaceC44716L2y;
import p000X.InterfaceC44794L5y;
import p000X.InterfaceC44795L5z;
import p000X.JGU;
import p000X.K8T;
import p000X.K8U;
import p000X.K8V;
import p000X.K8W;
import p000X.K8X;
import p000X.K8Z;
import p000X.KLH;
import p000X.L2Y;
import p000X.L2Z;
import p000X.L33;
import p000X.L34;
import p000X.L3N;
import p000X.L3O;
import p000X.L3P;
import p000X.L3Q;
import p000X.L3R;
import p000X.L3Z;
import p000X.L60;
import p000X.L61;
import p000X.L63;
import p000X.L64;
import p000X.L65;
import p000X.L66;
import p000X.TIM;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ImagineNetworkService {
    public final int A00;
    public final Context A01;
    public final AnonymousClass473 A02;
    public final ImagineSource A03;
    public final C40887JWq A04;
    public final String A05;
    public final String A06;
    public static final C03R A09 = new C03R(768, 768);
    public static final C03R A08 = C18O.A0y(576, 1024);
    public static final C03R A0B = new C03R(1280, 1280);
    public static final C03R A0A = C18O.A0y(1080, 1920);
    public static final KLH A07 = new KLH(EnumC44931LCz.A0a, 100, true);

    public ImagineNetworkService(Context context, AnonymousClass473 anonymousClass473, ImagineSource imagineSource, String str, String str2) {
        C18P.A1I(context, anonymousClass473);
        this.A01 = context;
        this.A02 = anonymousClass473;
        this.A03 = imagineSource;
        this.A05 = str;
        this.A06 = str2;
        this.A04 = new C40887JWq(context, anonymousClass473);
        this.A00 = C42031JuB.A00(anonymousClass473);
    }

    public static final C58472je A00(MediaEditE2eeParams mediaEditE2eeParams) {
        if (mediaEditE2eeParams == null) {
            return null;
        }
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(177);
        MediaEditE2eeAttachment mediaEditE2eeAttachment = mediaEditE2eeParams.A00;
        c58472jeA0H.A0A("attachment_message_otid", mediaEditE2eeAttachment.A03);
        Long l = mediaEditE2eeAttachment.A02;
        AbstractC36441HSw.A0a(c58472jeA0H, mediaEditE2eeAttachment, l != null ? l.toString() : null);
        return c58472jeA0H;
    }

    private final String A01(String str) {
        if (str != null) {
            return "INTENTS_EDIT";
        }
        ImagineSource imagineSource = ImagineSource.A0Z;
        ImagineSource imagineSource2 = ImagineSource.A0b;
        ImagineSource imagineSource3 = ImagineSource.A0X;
        ImagineSource imagineSource4 = ImagineSource.A15;
        ImagineSource imagineSource5 = ImagineSource.A0u;
        ImagineSource imagineSource6 = ImagineSource.A18;
        ImagineSource imagineSource7 = ImagineSource.A16;
        Set setA18 = ECG.A18(new ImagineSource[]{imagineSource, imagineSource2, imagineSource3, imagineSource4, imagineSource5, imagineSource6, imagineSource7});
        ImagineSource imagineSource8 = this.A03;
        if (setA18.contains(imagineSource8)) {
            return "USER_UPLOADED_IMG_MSG";
        }
        if (ECG.A18(new ImagineSource[]{ImagineSource.A0c, ImagineSource.A0Y, ImagineSource.A0a, ImagineSource.A0W, imagineSource7, ImagineSource.A14, ImagineSource.A0t, ImagineSource.A17}).contains(imagineSource8)) {
            return "GENERATED_IMAGE_MSG";
        }
        return null;
    }

    public static void A02(GraphQlQueryParamSet graphQlQueryParamSet, ImagineNetworkService imagineNetworkService) {
        graphQlQueryParamSet.A06("surface", TIM.A01(imagineNetworkService.A03));
        graphQlQueryParamSet.A06("surface_string_override", imagineNetworkService.A05);
    }

    public final C43253Kbf A03(EnumC40013Iyc enumC40013Iyc, ImageAspectRatio imageAspectRatio, String str, String str2, String str3, int i, boolean z) {
        C24750yX.A0G(str2, 4);
        if (z && i != 1) {
            throw AnonymousClass001.A0L("Only 1 image at a time supported for StreamU");
        }
        EZI eziA00 = AbstractC42037JuK.A00(imageAspectRatio, str);
        eziA00.A0A("intent", enumC40013Iyc.value);
        eziA00.A09("num_images", Integer.valueOf(i));
        eziA00.A07("is_streamu_request", Boolean.valueOf(z));
        C42453K8d c42453K8dA00 = AbstractC40505JGy.A00();
        GraphQlQueryParamSet graphQlQueryParamSet = c42453K8dA00.A01;
        graphQlQueryParamSet.A01(eziA00, "params");
        A02(graphQlQueryParamSet, this);
        graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", str2);
        C99824lL c99824lLA00 = C42453K8d.A00(c42453K8dA00);
        c99824lLA00.setNetworkTimeoutSeconds(this.A00);
        return new C43253Kbf(imageAspectRatio, str, str3, str2, AbstractC41827JoK.A02(this.A04.A00(str), c99824lLA00), 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(int i, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        Object objA06;
        Object obj;
        if (C43308Kcq.A04(6, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i2 = c43308KcqA02.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 6);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c43308KcqA02.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, AbstractC22352AkD.A0k(i), "prompt_num");
            C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, TIM.A01(this.A03), "surface");
            C06T.A00(c06tA0Q2, this.A05, "surface_string_override");
            try {
                Object objA0n = AbstractC93754aD.A0n(C41032Jb3.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIEditBackdropSuggestionsMutation.BuilderForParams");
                K8U k8u = (K8U) objA0n;
                C58472je c58472je = k8u.A01.A00;
                AbstractC22354AkF.A1B(c06tA0Q, c58472je, "params");
                AbstractC22354AkF.A1B(c06tA0Q2, c58472je, "surface");
                C99824lL c99824lLA00 = K8U.A00(k8u);
                c99824lLA00.setNetworkTimeoutSeconds(this.A00);
                objA00 = C43308Kcq.A00(this.A04.A00, c99824lLA00, c43308KcqA02);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        JGU jgu = (JGU) objA00;
        if (jgu instanceof C25860CHg) {
            Object obj2 = (InterfaceC44694L2c) JGU.A01(jgu);
            if (obj2 != null && (obj = (InterfaceC44693L2b) ((HT4) obj2).A0L(-777675518, IAX.class, -1449110168)) != null) {
                return AbstractC36435HSq.A18(AbstractC93764aE.A0R((HT4) obj, 661869171));
            }
            objA06 = new ImagineError.Unknown(null, false);
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            objA06 = AbstractC42037JuK.A06(jgu);
        }
        return C39433Iox.A00(objA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(Bitmap bitmap, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        if (C43308Kcq.A04(9, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 9);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C36564HYr c36564HYr = new C36564HYr(bitmap, this, (InterfaceC09350Kg) null, 5);
                c43308KcqA02.A00 = 1;
                objA00 = C5U2.A00(c43308KcqA02, c36564HYr, LocationComponentOptions.STALE_STATE_DELAY_MS);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            return (String) objA00;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0169 A[PHI: r6
      0x0169: PHI (r6v4 X.L65) = (r6v3 X.L65), (r6v7 X.L65) binds: [B:107:0x00ae, B:129:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(EnumC40037IzD enumC40037IzD, EnumC40013Iyc enumC40013Iyc, ImageAspectRatio imageAspectRatio, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        C29008Dky c29008Dky;
        String str4;
        Object objA06;
        L33 l33;
        L65 l65A0V;
        EnumC40036Iz2 enumC40036Iz2Amn;
        Object obj;
        String strA0g;
        String strA1J;
        L66 l66A0W;
        ImagineGeneratedMedia imagineGeneratedMediaA07;
        L34 l34;
        Object objBPJ;
        String str5 = str;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        String str6 = str2;
        String str7 = str3;
        if (C29008Dky.A02(26, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 26);
            }
        }
        Object objA01 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        boolean booleanValue = true;
        String strA0t = null;
        if (i2 == 0) {
            C0AX.A01(objA01);
            EZI eziA00 = AbstractC42037JuK.A00(imageAspectRatio2, str5);
            eziA00.A0A("intent", enumC40013Iyc.value);
            eziA00.A07("is_initial_request", Boolean.valueOf(z2));
            if (!z) {
                eziA00.A0B("blocked_intents", C24750yX.A07(EnumC40013Iyc.A04.value));
            }
            C58472je c58472jeA0U = AbstractC36436HSr.A0U();
            if (enumC40037IzD != null) {
                int iOrdinal = enumC40037IzD.ordinal();
                str4 = iOrdinal != 4 ? iOrdinal != 5 ? null : "RECEIVER_STICKER_MIMICRY" : "SENDER_STICKER_MIMICRY";
            } else {
                str4 = null;
            }
            c58472jeA0U.A0A("sub_entrypoint", str4);
            String strA0p = AbstractC36439HSu.A0p(c58472jeA0U, this);
            C42452K8c c42452K8cA00 = AbstractC40504JGx.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = c42452K8cA00.A01;
            graphQlQueryParamSet.A01(eziA00, "params");
            AbstractC36439HSu.A1P(graphQlQueryParamSet, this, strA0p);
            graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", str6);
            graphQlQueryParamSet.A01(c58472jeA0U, "entrypoint_params");
            C99824lL c99824lLA00 = C42452K8c.A00(c42452K8cA00);
            c99824lLA00.setNetworkTimeoutSeconds(this.A00);
            C4JT c4jtA00 = this.A04.A00(str5);
            c29008Dky.A01 = str5;
            C29008Dky.A00(imageAspectRatio2, str6, str7, c29008Dky, 1);
            objA01 = AbstractC41827JoK.A01(c4jtA00, c99824lLA00, c29008Dky);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            str7 = (String) c29008Dky.A04;
            str6 = (String) c29008Dky.A03;
            imageAspectRatio2 = (ImageAspectRatio) c29008Dky.A02;
            str5 = (String) c29008Dky.A01;
            C0AX.A01(objA01);
        }
        JGU jgu = (JGU) objA01;
        if (jgu instanceof C25860CHg) {
            L63 l63 = (L63) JGU.A01(jgu);
            if (l63 == null || (objBPJ = l63.BPJ()) == null) {
                l33 = null;
            } else {
                l33 = (L33) AbstractC36438HSt.A0r((HT4) objBPJ, IB3.class, -340323263, 1958220878);
                if (l33 != null) {
                    l65A0V = AbstractC36440HSv.A0V(l33);
                }
                strA0g = AbstractC36440HSv.A0g(l63.BPJ());
                Object objBPJ2 = l63.BPJ();
                strA1J = (objBPJ2 != null || (l34 = (L34) AbstractC36439HSu.A0P((HT4) objBPJ2, IB4.class, -1253371219)) == null) ? null : AbstractC36435HSq.A1J(l34);
                if (l33 != null && (l66A0W = AbstractC36440HSv.A0W(l33)) != null) {
                    imagineGeneratedMediaA07 = AbstractC42037JuK.A07(null, l66A0W, imageAspectRatio2, null, str5, str7, strA0g, strA1J, str6, null);
                    if (imagineGeneratedMediaA07 != null) {
                        return AbstractC36435HSq.A18(imagineGeneratedMediaA07);
                    }
                }
                if (l65A0V == null) {
                    enumC40036Iz2Amn = l65A0V.Amn();
                    obj = l65A0V;
                } else {
                    enumC40036Iz2Amn = null;
                    obj = l65A0V;
                }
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
            l65A0V = null;
            l65A0V = l65A0V;
            if (l63 != null) {
                strA0g = AbstractC36440HSv.A0g(l63.BPJ());
                Object objBPJ22 = l63.BPJ();
                if (objBPJ22 != null) {
                    if (l33 != null) {
                        imagineGeneratedMediaA07 = AbstractC42037JuK.A07(null, l66A0W, imageAspectRatio2, null, str5, str7, strA0g, strA1J, str6, null);
                        if (imagineGeneratedMediaA07 != null) {
                        }
                    }
                    if (l65A0V == null) {
                    }
                    if (enumC40036Iz2Amn != EnumC40036Iz2.A0S) {
                    }
                }
            }
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            objA06 = AbstractC42037JuK.A06(jgu);
        }
        return C39433Iox.A00(objA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A07(ImageAspectRatio imageAspectRatio, ImagineGeneratedMedia imagineGeneratedMedia, ImagineGeneratedMedia imagineGeneratedMedia2, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        String string;
        boolean z;
        MediaEditE2eeParams mediaEditE2eeParams;
        Long l;
        L3Q l3q;
        L66 l66A0W;
        L3Q l3q2;
        ImagineGeneratedMedia imagineGeneratedMedia3 = imagineGeneratedMedia;
        if (C43306Kco.A02(18, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 18);
            }
        }
        Object objA01 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        String strA0p = null;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C58472je c58472jeA00 = A00(imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A03 : null);
            if (imagineGeneratedMedia2 == null || (mediaEditE2eeParams = imagineGeneratedMedia2.A03) == null || (l = mediaEditE2eeParams.A01) == null) {
                string = null;
            } else {
                string = l.toString();
                if (string != null) {
                    z = true;
                    if (c58472jeA00 == null) {
                    }
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, imagineGeneratedMedia3.A08, "media_id");
                    C06T.A00(c06tA0Q, (!z || imagineGeneratedMedia2 == null) ? null : imagineGeneratedMedia2.A08, "previous_media_id");
                    if (!z) {
                        string = null;
                    }
                    C06T.A00(c06tA0Q, string, "server_thread_key");
                    if (!z) {
                        c58472jeA00 = null;
                    }
                    if (c58472jeA00 != null) {
                        AbstractC36436HSr.A1J(c06tA0Q, c58472jeA00, "previous_media_e2ee_attachment");
                    }
                    C06T.A00(c06tA0Q, AbstractC42037JuK.A09(imageAspectRatio), "orientation");
                    C58472je c58472jeA0U = AbstractC36436HSr.A0U();
                    String strA0p2 = AbstractC36439HSu.A0p(c58472jeA0U, this);
                    C42455K8f c42455K8fA00 = AbstractC40506JGz.A00();
                    GraphQlQueryParamSet graphQlQueryParamSet = c42455K8fA00.A01;
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "params");
                    AbstractC36439HSu.A1P(graphQlQueryParamSet, this, strA0p2);
                    graphQlQueryParamSet.A01(c58472jeA0U, "entrypoint_params");
                    C99824lL c99824lLA00 = C42455K8f.A00(c42455K8fA00);
                    c99824lLA00.setNetworkTimeoutSeconds(this.A00);
                    C4JT c4jtA00 = this.A04.A00(imagineGeneratedMedia3.A09);
                    c43306KcoA01.A01 = imagineGeneratedMedia3;
                    c43306KcoA01.A00 = 1;
                    objA01 = AbstractC41827JoK.A01(c4jtA00, c99824lLA00, c43306KcoA01);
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
                if (c58472jeA00 != null) {
                }
                C06T.A00(c06tA0Q2, AbstractC42037JuK.A09(imageAspectRatio), "orientation");
                C58472je c58472jeA0U2 = AbstractC36436HSr.A0U();
                String strA0p22 = AbstractC36439HSu.A0p(c58472jeA0U2, this);
                C42455K8f c42455K8fA002 = AbstractC40506JGz.A00();
                GraphQlQueryParamSet graphQlQueryParamSet2 = c42455K8fA002.A01;
                GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSet2, "params");
                AbstractC36439HSu.A1P(graphQlQueryParamSet2, this, strA0p22);
                graphQlQueryParamSet2.A01(c58472jeA0U2, "entrypoint_params");
                C99824lL c99824lLA002 = C42455K8f.A00(c42455K8fA002);
                c99824lLA002.setNetworkTimeoutSeconds(this.A00);
                C4JT c4jtA002 = this.A04.A00(imagineGeneratedMedia3.A09);
                c43306KcoA01.A01 = imagineGeneratedMedia3;
                c43306KcoA01.A00 = 1;
                objA01 = AbstractC41827JoK.A01(c4jtA002, c99824lLA002, c43306KcoA01);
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
        if (!(jgu instanceof C25860CHg)) {
            if (jgu instanceof C39433Iox) {
                return AbstractC42037JuK.A01(jgu);
            }
            throw C18N.A16();
        }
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
            if (objA0V != null) {
                strA0p = ((HT4) objA0V).A0p();
            }
        }
        return C39433Iox.A00(new ImagineError.Unknown(strA0p, true));
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(ImageAspectRatio imageAspectRatio, ImagineGeneratedMedia imagineGeneratedMedia, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        L2Y l2y;
        L66 l66A0W;
        L2Z l2z;
        ImagineGeneratedMedia imagineGeneratedMedia2 = imagineGeneratedMedia;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        if (C28997Dkn.A00(30, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 30);
            }
        }
        Object objA01 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, imagineGeneratedMedia2.A08, "previous_image_id");
            C06T.A00(c06tA0Q, C18O.A0e(), "client_mutation_id");
            String strA01 = A01(imagineGeneratedMedia2.A0D);
            if (strA01 != null) {
                C06T.A00(c06tA0Q, strA01, "previous_media_id_source");
            }
            C58472je c58472jeA0U = AbstractC36436HSr.A0U();
            String strA0p = AbstractC36439HSu.A0p(c58472jeA0U, this);
            K8T k8tA00 = AbstractC40499JGs.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = k8tA00.A01;
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "params");
            AbstractC36439HSu.A1P(graphQlQueryParamSet, this, strA0p);
            graphQlQueryParamSet.A01(c58472jeA0U, "entrypoint_params");
            C99824lL c99824lLA00 = K8T.A00(k8tA00);
            c99824lLA00.setNetworkTimeoutSeconds(this.A00);
            C4JT c4jtA00 = this.A04.A00(imagineGeneratedMedia2.A09);
            AbstractC36439HSu.A1V(imagineGeneratedMedia2, imageAspectRatio2, c28997Dkn, 1);
            objA01 = AbstractC41827JoK.A01(c4jtA00, c99824lLA00, c28997Dkn);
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
        return AbstractC41827JoK.A00(imagineGeneratedMediaA07, C43627KiX.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A09(ImageAspectRatio imageAspectRatio, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C28997Dkn c28997Dkn;
        ImagineError imagineErrorA06;
        String strA0t;
        InterfaceC44715L2x interfaceC44715L2x;
        L66 l66A0W;
        ImagineGeneratedMedia imagineGeneratedMediaA07;
        InterfaceC44716L2y interfaceC44716L2y;
        InterfaceC44715L2x interfaceC44715L2x2;
        L66 l66A0W2;
        String str3 = str;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        if (C28997Dkn.A00(32, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i2 = c28997Dkn.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 32);
            }
        }
        Object objA01 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c28997Dkn.A00;
        if (i3 == 0) {
            C0AX.A01(objA01);
            EZI ezi = new EZI(106);
            ezi.A0A("prompt", str3);
            ezi.A09("seed", AbstractC22352AkD.A0k(i));
            ezi.A0A("client_mutation_id", C18O.A0e());
            ezi.A0A("orientation", AbstractC42037JuK.A09(imageAspectRatio2));
            ezi.A0A("enhancer", str2);
            C58472je c58472jeA0U = AbstractC36436HSr.A0U();
            String strA0p = AbstractC36439HSu.A0p(c58472jeA0U, this);
            try {
                Object objA0n = AbstractC93754aD.A0n(C41039JbA.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineGenerateFlashMutation.BuilderForParams");
                C42450K8a c42450K8a = (C42450K8a) objA0n;
                GraphQlQueryParamSet graphQlQueryParamSet = c42450K8a.A01;
                graphQlQueryParamSet.A01(ezi, "params");
                AbstractC36439HSu.A1P(graphQlQueryParamSet, this, strA0p);
                graphQlQueryParamSet.A01(c58472jeA0U, "entrypoint_params");
                C99824lL c99824lLA00 = C42450K8a.A00(c42450K8a);
                c99824lLA00.setMaxToleratedCacheAgeMs(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                c99824lLA00.setNetworkTimeoutSeconds(this.A00);
                C4JT c4jtA00 = this.A04.A00(str3);
                AbstractC36439HSu.A1V(str3, imageAspectRatio2, c28997Dkn, 1);
                objA01 = AbstractC41827JoK.A01(c4jtA00, c99824lLA00, c28997Dkn);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            imageAspectRatio2 = (ImageAspectRatio) c28997Dkn.A02;
            str3 = (String) c28997Dkn.A01;
            C0AX.A01(objA01);
        }
        JGU jgu = (JGU) objA01;
        if (jgu instanceof C25860CHg) {
            L61 l61 = (L61) JGU.A01(jgu);
            if (l61 == null) {
                imagineErrorA06 = new ImagineError.InvalidResponse(null);
            } else {
                Object objBPI = l61.BPI();
                L3Z l3zAsc = (objBPI == null || (interfaceC44715L2x2 = (InterfaceC44715L2x) AbstractC36438HSt.A0r((HT4) objBPI, C38184IAv.class, -340323263, -1692507836)) == null || (l66A0W2 = AbstractC36440HSv.A0W(interfaceC44715L2x2)) == null) ? null : l66A0W2.Asc();
                String strA0g = AbstractC36440HSv.A0g(l61.BPI());
                Object objBPI2 = l61.BPI();
                String strA1J = (objBPI2 == null || (interfaceC44716L2y = (InterfaceC44716L2y) AbstractC36439HSu.A0P((HT4) objBPI2, C38185IAw.class, 2067954481)) == null) ? null : AbstractC36435HSq.A1J(interfaceC44716L2y);
                if (l3zAsc != null) {
                    HT4 ht4 = (HT4) l3zAsc;
                    ht4.A0t(116076);
                    strA0t = ht4.A0t(-859601281);
                } else {
                    strA0t = null;
                }
                Object objBPI3 = l61.BPI();
                if (objBPI3 != null && (interfaceC44715L2x = (InterfaceC44715L2x) AbstractC36438HSt.A0r((HT4) objBPI3, C38184IAv.class, -340323263, -1692507836)) != null && (l66A0W = AbstractC36440HSv.A0W(interfaceC44715L2x)) != null && (imagineGeneratedMediaA07 = AbstractC42037JuK.A07(EnumC40013Iyc.A02, l66A0W, imageAspectRatio2, null, str3, null, strA0g, strA1J, null, null)) != null && strA0t != null) {
                    return AbstractC36435HSq.A18(imagineGeneratedMediaA07);
                }
                if (l3zAsc != null) {
                    ImagineError.IgnoreMEmu ignoreMEmu = new ImagineError.IgnoreMEmu();
                    ignoreMEmu.A00 = null;
                    ignoreMEmu.A01 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    imagineErrorA06 = ignoreMEmu;
                }
            }
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            imagineErrorA06 = AbstractC42037JuK.A06(jgu);
        }
        return C39433Iox.A00(imagineErrorA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0A(MediaEditE2eeParams mediaEditE2eeParams, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        String string;
        boolean z;
        Long l;
        Object objA06;
        Object obj;
        if (C43308Kcq.A04(7, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 7);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C58472je c58472jeA00 = A00(mediaEditE2eeParams);
            try {
                if (mediaEditE2eeParams == null || (l = mediaEditE2eeParams.A01) == null) {
                    string = null;
                } else {
                    string = l.toString();
                    if (string != null) {
                        z = true;
                        if (c58472jeA00 == null) {
                        }
                        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                        if (z) {
                            str = null;
                        }
                        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str, "imagine_image_ent");
                        if (!z) {
                            string = null;
                        }
                        C06T.A00(c06tA0Q, string, "server_thread_key");
                        if (!z) {
                            c58472jeA00 = null;
                        }
                        if (c58472jeA00 != null) {
                            AbstractC36436HSr.A1J(c06tA0Q, c58472jeA00, "e2ee_attachment");
                        }
                        Object objA0s = AbstractC36438HSt.A0s(C41034Jb5.class);
                        C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIEditSuggestionsMutation.BuilderForParams");
                        K8W k8w = (K8W) objA0s;
                        GraphQlQueryParamSet graphQlQueryParamSet = k8w.A01;
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "params");
                        A02(graphQlQueryParamSet, this);
                        C99824lL c99824lLA00 = K8W.A00(k8w);
                        c99824lLA00.setNetworkTimeoutSeconds(this.A00);
                        objA00 = C43308Kcq.A00(this.A04.A00, c99824lLA00, c43308KcqA02);
                        if (objA00 == c0ay) {
                            return c0ay;
                        }
                    }
                }
                Object objA0s2 = AbstractC36438HSt.A0s(C41034Jb5.class);
                C24750yX.A0K(objA0s2, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIEditSuggestionsMutation.BuilderForParams");
                K8W k8w2 = (K8W) objA0s2;
                GraphQlQueryParamSet graphQlQueryParamSet2 = k8w2.A01;
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet2, "params");
                A02(graphQlQueryParamSet2, this);
                C99824lL c99824lLA002 = K8W.A00(k8w2);
                c99824lLA002.setNetworkTimeoutSeconds(this.A00);
                objA00 = C43308Kcq.A00(this.A04.A00, c99824lLA002, c43308KcqA02);
                if (objA00 == c0ay) {
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
            z = false;
            AnonymousClass067 anonymousClass0672 = GraphQlCallInput.A02;
            if (z) {
            }
            C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass0672, str, "imagine_image_ent");
            if (!z) {
            }
            C06T.A00(c06tA0Q2, string, "server_thread_key");
            if (!z) {
            }
            if (c58472jeA00 != null) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        JGU jgu = (JGU) objA00;
        if (jgu instanceof C25860CHg) {
            Object obj2 = (InterfaceC44700L2i) JGU.A01(jgu);
            if (obj2 != null && (obj = (InterfaceC44699L2h) ((HT4) obj2).A0L(-1474798089, C38166IAd.class, -1101946242)) != null) {
                return AbstractC36435HSq.A18(AbstractC93764aE.A0R((HT4) obj, -1525319953));
            }
            objA06 = new ImagineError.Unknown(null, false);
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            objA06 = AbstractC42037JuK.A06(jgu);
        }
        return C39433Iox.A00(objA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0B(ImagineGeneratedMedia imagineGeneratedMedia, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) throws Exception {
        C28997Dkn c28997Dkn;
        Object objA06;
        InterfaceC44695L2d interfaceC44695L2d;
        Object objA0V;
        L66 l66A0W;
        ImagineGeneratedMedia imagineGeneratedMediaA07;
        InterfaceC44696L2e interfaceC44696L2e;
        ImagineGeneratedMedia imagineGeneratedMedia2 = imagineGeneratedMedia;
        String str2 = str;
        if (C28997Dkn.A00(31, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 31);
            }
        }
        Object objA01 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        boolean booleanValue = true;
        if (i2 == 0) {
            C0AX.A01(objA01);
            String str3 = z ? "USER_UPLOADED_IMG_FROM_DEVICE" : "INTENTS_EDIT";
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, imagineGeneratedMedia2.A08, "previous_image_id");
            C06T.A00(c06tA0Q, str2, "prompt");
            C06T.A00(c06tA0Q, str3, "previous_media_id_source");
            C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, TIM.A01(this.A03), "surface");
            C06T.A00(c06tA0Q2, this.A05, "surface_string_override");
            try {
                Object objA0n = AbstractC93754aD.A0n(C41033Jb4.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIEditImageBackdropMutation.BuilderForParams");
                K8V k8v = (K8V) objA0n;
                C58472je c58472je = k8v.A01.A00;
                AbstractC22354AkF.A1B(c06tA0Q, c58472je, "params");
                AbstractC22354AkF.A1B(c06tA0Q2, c58472je, "surface");
                C99824lL c99824lLA00 = K8V.A00(k8v);
                c99824lLA00.setNetworkTimeoutSeconds(this.A00);
                C4JT c4jtA00 = this.A04.A00(str2);
                AbstractC36439HSu.A1V(imagineGeneratedMedia2, str2, c28997Dkn, 1);
                objA01 = AbstractC41827JoK.A01(c4jtA00, c99824lLA00, c28997Dkn);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            str2 = (String) c28997Dkn.A02;
            imagineGeneratedMedia2 = (ImagineGeneratedMedia) c28997Dkn.A01;
            C0AX.A01(objA01);
        }
        JGU jgu = (JGU) objA01;
        if (jgu instanceof C25860CHg) {
            Object obj = (InterfaceC44698L2g) JGU.A01(jgu);
            String strA0t = null;
            if (obj != null) {
                HT4 ht4 = (HT4) obj;
                Object obj2 = (InterfaceC44697L2f) ht4.A0L(1043273682, C38164IAb.class, -827476167);
                if (obj2 != null) {
                    interfaceC44695L2d = (InterfaceC44695L2d) AbstractC36438HSt.A0r((HT4) obj2, IAZ.class, -340323263, 1281444876);
                    if (interfaceC44695L2d != null) {
                        objA0V = AbstractC36440HSv.A0V(interfaceC44695L2d);
                    }
                    String strA0g = AbstractC36440HSv.A0g((InterfaceC44697L2f) ht4.A0L(1043273682, C38164IAb.class, -827476167));
                    Object obj3 = (InterfaceC44697L2f) ht4.A0L(1043273682, C38164IAb.class, -827476167);
                    String strA1J = (obj3 != null || (interfaceC44696L2e = (InterfaceC44696L2e) AbstractC36439HSu.A0P((HT4) obj3, C38163IAa.class, -716294567)) == null) ? null : AbstractC36435HSq.A1J(interfaceC44696L2e);
                    if (interfaceC44695L2d == null && (l66A0W = AbstractC36440HSv.A0W(interfaceC44695L2d)) != null && (imagineGeneratedMediaA07 = AbstractC42037JuK.A07(imagineGeneratedMedia2.A01, l66A0W, null, null, str2, null, strA0g, strA1J, null, imagineGeneratedMedia2.A0J)) != null) {
                        return AbstractC36435HSq.A18(imagineGeneratedMediaA07);
                    }
                    if (objA0V != null) {
                        HT4 ht42 = (HT4) objA0V;
                        strA0t = ht42.A0t(497766598);
                        booleanValue = ht42.getBooleanValue(1354550834);
                    }
                } else {
                    interfaceC44695L2d = null;
                }
                objA0V = null;
                String strA0g2 = AbstractC36440HSv.A0g((InterfaceC44697L2f) ht4.A0L(1043273682, C38164IAb.class, -827476167));
                Object obj32 = (InterfaceC44697L2f) ht4.A0L(1043273682, C38164IAb.class, -827476167);
                if (obj32 != null) {
                    if (interfaceC44695L2d == null) {
                    }
                    if (objA0V != null) {
                    }
                }
            }
            objA06 = new ImagineError.Unknown(strA0t, booleanValue);
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            objA06 = AbstractC42037JuK.A06(jgu);
        }
        return C39433Iox.A00(objA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0145 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x018f A[PHI: r3
      0x018f: PHI (r3v11 X.L65) = (r3v10 X.L65), (r3v14 X.L65) binds: [B:130:0x00bb, B:171:0x0164] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0C(ImagineGeneratedMedia imagineGeneratedMedia, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        C43306Kco c43306KcoA01;
        String string;
        boolean z3;
        String strA01;
        Long l;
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
        if (C43306Kco.A02(12, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 12);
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
            C58472je c58472jeA00 = A00(mediaEditE2eeParams);
            if (mediaEditE2eeParams == null || (l = mediaEditE2eeParams.A01) == null) {
                string = null;
            } else {
                string = l.toString();
                if (string != null) {
                    z3 = true;
                    if (c58472jeA00 == null) {
                    }
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "prompt");
                    C06T.A00(c06tA0Q, !z3 ? null : imagineGeneratedMedia2.A08, "previous_image_id");
                    C06T.A00(c06tA0Q, C18O.A0e(), "client_mutation_id");
                    if (!z3) {
                        string = null;
                    }
                    C06T.A00(c06tA0Q, string, "server_thread_key");
                    if (!z3) {
                        c58472jeA00 = null;
                    }
                    if (c58472jeA00 != null) {
                        AbstractC36436HSr.A1J(c06tA0Q, c58472jeA00, "e2ee_attachment");
                    }
                    strA01 = A01(imagineGeneratedMedia2.A0D);
                    if (strA01 != null) {
                        C06T.A00(c06tA0Q, strA01, "previous_media_id_source");
                    }
                    C58472je c58472jeA0U = AbstractC36436HSr.A0U();
                    String strA0p = AbstractC36439HSu.A0p(c58472jeA0U, this);
                    K8Z k8zA00 = AbstractC40502JGv.A00();
                    GraphQlQueryParamSet graphQlQueryParamSet = k8zA00.A01;
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "params");
                    AbstractC36439HSu.A1P(graphQlQueryParamSet, this, strA0p);
                    graphQlQueryParamSet.A01(c58472jeA0U, "entrypoint_params");
                    C99824lL c99824lLA00 = K8Z.A00(k8zA00);
                    c99824lLA00.setNetworkTimeoutSeconds(this.A00);
                    C40887JWq c40887JWq = this.A04;
                    C4JT c4jtA00 = !z ? c40887JWq.A01 : z2 ? c40887JWq.A00(str) : c40887JWq.A00;
                    c43306KcoA01.A01 = imagineGeneratedMedia2;
                    c43306KcoA01.A00 = 1;
                    objA01 = AbstractC41827JoK.A01(c4jtA00, c99824lLA00, c43306KcoA01);
                    if (objA01 == c0ay) {
                        return c0ay;
                    }
                }
            }
            z3 = false;
            C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "prompt");
            C06T.A00(c06tA0Q2, !z3 ? null : imagineGeneratedMedia2.A08, "previous_image_id");
            C06T.A00(c06tA0Q2, C18O.A0e(), "client_mutation_id");
            if (!z3) {
            }
            C06T.A00(c06tA0Q2, string, "server_thread_key");
            if (!z3) {
            }
            if (c58472jeA00 != null) {
            }
            strA01 = A01(imagineGeneratedMedia2.A0D);
            if (strA01 != null) {
            }
            C58472je c58472jeA0U2 = AbstractC36436HSr.A0U();
            String strA0p2 = AbstractC36439HSu.A0p(c58472jeA0U2, this);
            K8Z k8zA002 = AbstractC40502JGv.A00();
            GraphQlQueryParamSet graphQlQueryParamSet2 = k8zA002.A01;
            GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSet2, "params");
            AbstractC36439HSu.A1P(graphQlQueryParamSet2, this, strA0p2);
            graphQlQueryParamSet2.A01(c58472jeA0U2, "entrypoint_params");
            C99824lL c99824lLA002 = K8Z.A00(k8zA002);
            c99824lLA002.setNetworkTimeoutSeconds(this.A00);
            C40887JWq c40887JWq2 = this.A04;
            if (!z) {
            }
            c43306KcoA01.A01 = imagineGeneratedMedia2;
            c43306KcoA01.A00 = 1;
            objA01 = AbstractC41827JoK.A01(c4jtA00, c99824lLA002, c43306KcoA01);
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

    /* JADX WARN: Removed duplicated region for block: B:73:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0D(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        Object objBPL;
        EnumC39983Iy8 enumC39983Iy8;
        Object objBPL2;
        if (C43308Kcq.A04(5, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 5);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "photo_handle");
            K8X k8xA00 = AbstractC40500JGt.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = k8xA00.A01;
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "params");
            A02(graphQlQueryParamSet, this);
            C4JT c4jt = this.A04.A00;
            C99824lL c99824lLA00 = K8X.A00(k8xA00);
            c99824lLA00.setNetworkTimeoutSeconds(this.A00);
            objA00 = C43308Kcq.A00(c4jt, c99824lLA00, c43308KcqA02);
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
        if (!(jgu instanceof C25860CHg)) {
            if (jgu instanceof C39433Iox) {
                return null;
            }
            throw C18N.A16();
        }
        InterfaceC44795L5z interfaceC44795L5z = (InterfaceC44795L5z) JGU.A01(jgu);
        if (interfaceC44795L5z == null || (objBPL = interfaceC44795L5z.BPL()) == null || (enumC39983Iy8 = (EnumC39983Iy8) ((HT4) objBPL).A0f(EnumC39983Iy8.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == null || enumC39983Iy8.ordinal() != 2 || (objBPL2 = interfaceC44795L5z.BPL()) == null) {
            return null;
        }
        return ((HT4) objBPL2).A0t(1617059422);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0E(String str, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        Object unknown;
        Object obj;
        Object obj2;
        if (C43308Kcq.A04(8, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 8);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            try {
                Object objA0n = AbstractC93754aD.A0n(C41045JbG.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImaginePromptSummarizationMutation.BuilderForPrompt");
                C42454K8e c42454K8e = (C42454K8e) objA0n;
                C24750yX.A0G(str, 0);
                c42454K8e.A01.A06("prompt", str);
                C99824lL c99824lLA00 = C42454K8e.A00(c42454K8e);
                c99824lLA00.setMaxToleratedCacheAgeMs(LocationComponentOptions.STALE_STATE_DELAY_MS);
                objA00 = C43308Kcq.A00(this.A04.A00(str), c99824lLA00, c43308KcqA02);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        JGU jgu = (JGU) objA00;
        if (jgu instanceof C39433Iox) {
            unknown = AbstractC42037JuK.A06(jgu);
        } else {
            if (!(jgu instanceof C25860CHg)) {
                throw C18N.A16();
            }
            Object obj3 = (L3P) JGU.A01(jgu);
            if (obj3 != null && (obj = (L3O) ((HT4) obj3).A0L(311078879, IBP.class, -1123129861)) != null && (obj2 = (L3N) AbstractC36438HSt.A0r((HT4) obj, IBO.class, -340323263, 634038758)) != null) {
                HT4 ht4 = (HT4) obj2;
                String strA0t = ht4.A0t(-2057226784);
                String strA0t2 = ht4.A0t(37109963);
                String strA0t3 = ht4.A0t(1847552473);
                if (strA0t != null) {
                    return AbstractC36435HSq.A18(new PromptSummaryData(strA0t, strA0t2, C0RG.A00, strA0t3));
                }
            }
            unknown = new ImagineError.Unknown(null, false);
        }
        return C39433Iox.A00(unknown);
    }
}
