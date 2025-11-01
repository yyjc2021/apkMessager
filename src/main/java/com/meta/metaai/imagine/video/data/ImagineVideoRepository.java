package com.meta.metaai.imagine.video.data;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.ImagineSharedNetworkService;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC41139Jco;
import p000X.AbstractC41827JoK;
import p000X.AbstractC47450MiK;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C03G;
import p000X.C03R;
import p000X.C05A;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0Js;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C104034tl;
import p000X.C104054tn;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C272118f;
import p000X.C28997Dkn;
import p000X.C2tq;
import p000X.C36646Hav;
import p000X.C38219ICe;
import p000X.C39433Iox;
import p000X.C40320J9p;
import p000X.C41050JbL;
import p000X.C41053JbO;
import p000X.C41054JbP;
import p000X.C41056JbR;
import p000X.C42458K8i;
import p000X.C42459K8j;
import p000X.C42460K8k;
import p000X.C42461K8l;
import p000X.C42811uK;
import p000X.C43308Kcq;
import p000X.C44926LCt;
import p000X.C4D0;
import p000X.C4JT;
import p000X.C51316OqH;
import p000X.C53928Qj7;
import p000X.C99824lL;
import p000X.DIU;
import p000X.EZI;
import p000X.EnumC39749IuI;
import p000X.EnumC39911Iwu;
import p000X.EnumC44931LCz;
import p000X.HT4;
import p000X.IC3;
import p000X.IC5;
import p000X.ICJ;
import p000X.ICK;
import p000X.ICL;
import p000X.ICM;
import p000X.ICN;
import p000X.ICO;
import p000X.ICP;
import p000X.ICQ;
import p000X.ICR;
import p000X.ICS;
import p000X.ICT;
import p000X.ICV;
import p000X.ICW;
import p000X.ICX;
import p000X.ICY;
import p000X.ICZ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44743L3z;
import p000X.InterfaceC44744L4a;
import p000X.InterfaceC44745L4b;
import p000X.JGU;
import p000X.KLG;
import p000X.KO2;
import p000X.KO3;
import p000X.KO4;
import p000X.L40;
import p000X.L41;
import p000X.L4F;
import p000X.L4G;
import p000X.L4H;
import p000X.L4I;
import p000X.L4J;
import p000X.L4K;
import p000X.L4L;
import p000X.L4M;
import p000X.L4N;
import p000X.L4O;
import p000X.L4P;
import p000X.L4Q;
import p000X.L4R;
import p000X.L4S;
import p000X.L4T;
import p000X.L4U;
import p000X.L4V;
import p000X.L4W;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ImagineVideoRepository {
    public static final KLG A0K;
    public Context A00;
    public C0Js A01;
    public C4JT A02;
    public AnonymousClass473 A03;
    public ImagineSource A04;
    public ImagineSharedNetworkService A05;
    public String A06;
    public C4D0 A07;
    public C0WC A08;
    public C0WC A09;
    public C0WC A0A;
    public C0WC A0B;
    public C0WC A0C;
    public C0WF A0D;
    public C0WF A0E;
    public C0WF A0F;
    public C0WF A0G;
    public C0WF A0H;
    public boolean A0I;
    public boolean A0J;

    static {
        EnumC44931LCz enumC44931LCz = EnumC44931LCz.A0Y;
        KLG klg = new KLG();
        klg.A00 = enumC44931LCz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0K = klg;
    }

    public static /* synthetic */ void A00() {
        AbstractC16250gj.A1H(EnumC39749IuI.A02, EnumC39749IuI.A03);
        new C2tq(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[LOOP:0: B:61:0x0045->B:82:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Bitmap bitmap, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        String str;
        ImagineVideoRepository imagineVideoRepository;
        KO3 ko3;
        String str2;
        if (C28997Dkn.A00(35, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 35);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C0WC c0wc = this.A0B;
            while (!c0wc.AH4(c0wc.getValue(), KO4.A00)) {
            }
            ImagineSharedNetworkService imagineSharedNetworkService = this.A05;
            c28997Dkn.A01 = this;
            str = "Failed to upload image";
            c28997Dkn.A02 = "Failed to upload image";
            c28997Dkn.A00 = 1;
            objA00 = imagineSharedNetworkService.A00(bitmap, EnumC44931LCz.A0a, c28997Dkn);
            if (objA00 == c0ay) {
                return c0ay;
            }
            imagineVideoRepository = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                str = (String) c28997Dkn.A02;
                imagineVideoRepository = (ImagineVideoRepository) c28997Dkn.A01;
                C0AX.A01(objA00);
                str2 = (String) objA00;
                if (str2 != null || AbstractC18130li.A0Q(str2)) {
                    ko3 = new KO3(str);
                } else {
                    KO2 ko2 = new KO2();
                    ko2.A00 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ko3 = ko2;
                }
                while (!AbstractC22355AkG.A1a(ko3, imagineVideoRepository.A0B)) {
                }
                return C0Es.A00;
            }
            str = (String) c28997Dkn.A02;
            imagineVideoRepository = (ImagineVideoRepository) c28997Dkn.A01;
            C0AX.A01(objA00);
        }
        String str3 = (String) objA00;
        if (str3 != null) {
            ImagineSharedNetworkService imagineSharedNetworkService2 = imagineVideoRepository.A05;
            int iMax = Math.max(30, 2000);
            AbstractC36439HSu.A1V(imagineVideoRepository, str, c28997Dkn, 2);
            objA00 = imagineSharedNetworkService2.A01(str3, c28997Dkn, iMax);
            if (objA00 == c0ay) {
                return c0ay;
            }
            str2 = (String) objA00;
            if (str2 != null) {
            }
            while (!AbstractC22355AkG.A1a(ko3, imagineVideoRepository.A0B)) {
            }
            return C0Es.A00;
        }
        ko3 = new KO3(str);
        while (!AbstractC22355AkG.A1a(ko3, imagineVideoRepository.A0B)) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(String str, String str2, String str3, String str4, String str5, String str6, String str7, InterfaceC09350Kg interfaceC09350Kg, boolean z) throws Exception {
        C28997Dkn c28997Dkn;
        Object obj;
        ImagineVideoGeneration imagineVideoGenerationA00;
        Object obj2;
        Object obj3;
        L41 l41;
        if (C28997Dkn.A00(34, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 34);
            }
        }
        Object objA01 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        String str8 = null;
        if (i2 == 0) {
            C0AX.A01(objA01);
            if ((str4 == null || AbstractC18130li.A0Q(str4)) && (str5 == null || AbstractC18130li.A0Q(str5))) {
                throw AnonymousClass001.A0L("Either prompt or promptPieceIds must be provided");
            }
            List listA07 = str5 != null ? C24750yX.A07(str5) : null;
            EZI ezi = new EZI(MinidumpReader.MODULE_FULL_SIZE);
            ezi.A0A("external_conversation_id", str);
            ezi.A0A("scene_ent_id", str3);
            if (str4 == null) {
                str4 = "";
            }
            ezi.A0A("prompt", str4);
            ezi.A0B("prompt_piece_ent_ids", listA07);
            ezi.A07("is_audio_passthrough", Boolean.valueOf(z));
            ezi.A0A("surface_type", "FOA_INTENTS");
            ezi.A0A("client_mutation_id", str7);
            ezi.A0A("src_video_ent_id", str6);
            try {
                Object objA0s = AbstractC36438HSt.A0s(C41054JbP.class);
                C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoSceneMutation.BuilderForInput");
                C42460K8k c42460K8k = (C42460K8k) objA0s;
                c42460K8k.A01.A01(ezi, "input");
                C4JT c4jt = this.A02;
                C99824lL c99824lLA00 = C42460K8k.A00(c42460K8k);
                c99824lLA00.setNetworkTimeoutSeconds(Math.max(30, 2000));
                AbstractC36439HSu.A1V(str2, str3, c28997Dkn, 1);
                objA01 = AbstractC41827JoK.A01(c4jt, c99824lLA00, c28997Dkn);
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
            str3 = (String) c28997Dkn.A02;
            str2 = (String) c28997Dkn.A01;
            C0AX.A01(objA01);
        }
        JGU jgu = (JGU) objA01;
        if (jgu instanceof C25860CHg) {
            Object obj4 = (L4W) JGU.A01(jgu);
            if (obj4 != null && (obj = (L4V) ((HT4) obj4).A0L(-1290899906, ICZ.class, 1801355603)) != null) {
                HT4 ht4 = (HT4) obj;
                Object obj5 = (L4U) ht4.A0L(-879520067, ICY.class, 448272017);
                if (obj5 != null) {
                    C24750yX.A0H(str2, 1, str3);
                    Object obj6 = (L4T) ((HT4) obj5).A0L(-1249574770, ICX.class, -811353320);
                    imagineVideoGenerationA00 = (obj6 == null || (obj2 = (L4S) AbstractC12100Xa.A0V(AbstractC22354AkF.A0q((HT4) obj6, ICW.class, -288718520))) == null || (obj3 = (L4R) ((HT4) obj2).A0T(ICV.class, 1906588588)) == null || (l41 = (L41) ((HT4) obj3).A0W(IC5.class, -1166442541, -2065934919, -1518090178)) == null) ? null : AbstractC41139Jco.A00(l41, str2, str3);
                } else {
                    imagineVideoGenerationA00 = null;
                }
                if (AbstractC22353AkE.A1X(ht4) && imagineVideoGenerationA00 != null) {
                    return AbstractC36435HSq.A18(imagineVideoGenerationA00);
                }
                String strA0t = ht4.A0t(-1938755376);
                if (strA0t != null && !AbstractC18130li.A0Q(strA0t)) {
                    str8 = strA0t;
                }
            }
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            C18960nH.A0N("ImagineVideoRepository", "Failed to update scene and start video generation", ((C39433Iox) jgu).A00);
        }
        return C39433Iox.A00(str8);
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x01c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(String str, String str2, String str3, String str4, String str5, String str6, InterfaceC09350Kg interfaceC09350Kg, boolean z) throws Exception {
        C43308Kcq c43308KcqA02;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        L41 l41;
        if (C43308Kcq.A04(13, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 13);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        String str7 = null;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if ((str3 == null || AbstractC18130li.A0Q(str3)) && (str4 == null || AbstractC18130li.A0Q(str4))) {
                throw AnonymousClass001.A0L("Either prompt or promptPieceIds must be provided");
            }
            List listA07 = str4 != null ? C24750yX.A07(str4) : null;
            EZI ezi = new EZI(109);
            ezi.A07("is_audio_passthrough", Boolean.valueOf(z));
            if (str3 == null) {
                str3 = "";
            }
            ezi.A0A("prompt", str3);
            ezi.A0B("prompt_piece_ent_ids", listA07);
            ezi.A0A("src_media_upload_id", str2);
            ezi.A0A("client_mutation_id", str5);
            ezi.A0A("source_remix_post_id", str6);
            EZI ezi2 = new EZI(107);
            ezi2.A0A("external_conversation_id", str);
            ezi2.A0A("project_title", "New Movie");
            ezi2.A0B("scene_gen_params", C24750yX.A07(ezi));
            ezi2.A0A("surface_type", "FOA_INTENTS");
            try {
                Object objA0s = AbstractC36438HSt.A0s(C41053JbO.class);
                C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoProjectMutation.BuilderForInput");
                C42459K8j c42459K8j = (C42459K8j) objA0s;
                c42459K8j.A01.A01(ezi2, "input");
                C4JT c4jt = this.A02;
                C99824lL c99824lLA00 = C42459K8j.A00(c42459K8j);
                c99824lLA00.setNetworkTimeoutSeconds(Math.max(30, 2000));
                objA00 = C43308Kcq.A00(c4jt, c99824lLA00, c43308KcqA02);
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
        if (jgu instanceof C25860CHg) {
            Object obj10 = (L4Q) JGU.A01(jgu);
            if (obj10 != null && (obj = (L4P) ((HT4) obj10).A0L(-751123540, ICT.class, 443357130)) != null) {
                HT4 ht4 = (HT4) obj;
                Object obj11 = (L4O) ht4.A0L(-309310695, ICS.class, -1143863636);
                ImagineVideoGeneration imagineVideoGenerationA00 = null;
                if (obj11 != null && (obj2 = (L4N) ((HT4) obj11).A0L(1121177857, ICR.class, 1548064686)) != null && (obj3 = (L4M) AbstractC12100Xa.A0V(AbstractC22354AkF.A0q((HT4) obj2, ICQ.class, -2136529281))) != null && (obj4 = (L4L) ((HT4) obj3).A0T(ICP.class, -1867650086)) != null && (obj5 = (L4K) ((HT4) obj4).A0L(-1495318186, ICO.class, 1755786301)) != null && (obj6 = (L4J) AbstractC12100Xa.A0V(AbstractC22354AkF.A0q((HT4) obj5, ICN.class, -2068234588))) != null && (obj7 = (L4I) ((HT4) obj6).A0T(ICM.class, -671091194)) != null) {
                    HT4 ht42 = (HT4) obj7;
                    Object obj12 = (L4H) ht42.A0L(-1249574770, ICL.class, -2144981037);
                    if (obj12 != null && (obj8 = (L4G) AbstractC12100Xa.A0V(AbstractC22354AkF.A0q((HT4) obj12, ICK.class, 825472366))) != null && (obj9 = (L4F) ((HT4) obj8).A0T(ICJ.class, 1286636986)) != null && (l41 = (L41) ((HT4) obj9).A0W(IC5.class, -1166442541, -2065934919, -1518090178)) != null) {
                        imagineVideoGenerationA00 = AbstractC41139Jco.A00(l41, ht4.A0t(-419323305), ht42.A0m());
                    }
                }
                if (AbstractC22353AkE.A1X(ht4) && imagineVideoGenerationA00 != null) {
                    return AbstractC36435HSq.A18(imagineVideoGenerationA00);
                }
                String strA0t = ht4.A0t(-1938755376);
                if (strA0t != null && !AbstractC18130li.A0Q(strA0t)) {
                    str7 = strA0t;
                }
            }
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            C18960nH.A0N("ImagineVideoRepository", "Failed to create video project and start video generation", ((C39433Iox) jgu).A00);
        }
        return C39433Iox.A00(str7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[LOOP:0: B:150:0x01b5->B:163:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(String str, InterfaceC09350Kg interfaceC09350Kg) throws IOException {
        C22712AqD c22712AqD;
        Map mapA07;
        String str2;
        ImagineVideoRepository imagineVideoRepository;
        Context context;
        Uri uriA0F;
        KLG klg;
        C42811uK c42811uKA0w;
        C104054tn c104054tn;
        String scheme;
        String path;
        C44926LCt c44926LCt;
        String message;
        KO3 ko3;
        C0WC c0wc;
        Object value;
        C40320J9p c40320J9p;
        String strA0c;
        if (C22712AqD.A02(38, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 38);
            }
        }
        Object objA0F = c22712AqD.A04;
        Object obj = C0AY.A02;
        int i2 = c22712AqD.A00;
        String str3 = null;
        if (i2 == 0) {
            C0AX.A01(objA0F);
            C0WC c0wc2 = this.A0B;
            while (!c0wc2.AH4(c0wc2.getValue(), KO4.A00)) {
            }
            mapA07 = C05A.A07(AbstractC93754aD.A1b(EnumC39911Iwu.A0O, String.valueOf(this.A01.now())));
            str2 = "Failed to upload video";
            try {
                context = this.A00;
                AnonymousClass473 anonymousClass473 = this.A03;
                uriA0F = AbstractC93734aB.A0F(str);
                klg = A0K;
                C22712AqD.A00(this, mapA07, "Failed to upload video", c22712AqD, 1);
                try {
                    C24750yX.A0G(klg, 2);
                    c42811uKA0w = AbstractC22360AkL.A0w(c22712AqD);
                    C24750yX.A0G(anonymousClass473, 0);
                    c104054tn = ((C104034tl) C272118f.A01(49403)).A00;
                    C24750yX.A0C(c104054tn);
                    C24750yX.A0G(context, 1);
                    scheme = uriA0F.getScheme();
                    if (scheme == null) {
                        scheme = "";
                    }
                    path = uriA0F.getPath();
                } catch (Exception e) {
                    e = e;
                    imagineVideoRepository = this;
                    C18960nH.A0H("ImagineVideoRepository", str2, e);
                    EnumC39911Iwu enumC39911Iwu = EnumC39911Iwu.A0K;
                    message = e.getMessage();
                    if (message == null) {
                        message = str2;
                    }
                    mapA07.put(enumC39911Iwu, message);
                    if (str3 == null) {
                        ko3 = new KO3(str2);
                        while (!AbstractC22355AkG.A1a(ko3, imagineVideoRepository.A0B)) {
                        }
                        c0wc = imagineVideoRepository.A08;
                        do {
                            value = c0wc.getValue();
                            Integer num = C0RG.A00;
                            mapA07.put(EnumC39911Iwu.A0J, String.valueOf(imagineVideoRepository.A01.now()));
                            obj = C0Es.A00;
                            C24750yX.A0G(num, 1);
                            c40320J9p = new C40320J9p();
                            c40320J9p.A00 = num;
                            c40320J9p.A02 = ko3 instanceof KO2;
                            c40320J9p.A01 = mapA07;
                        } while (!AbstractC36436HSr.A1Z(value, c40320J9p, c0wc));
                    }
                    return obj;
                }
            } catch (Exception e2) {
                e = e2;
            }
            if (path == null) {
                throw AnonymousClass001.A0H(AnonymousClass001.A0Z(uriA0F, AbstractC50862Ofx.A00(57), AnonymousClass001.A0k()));
            }
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(AbstractC18130li.A0G(path, path));
            if (scheme.equals("content")) {
                ContentResolver contentResolver = context.getContentResolver();
                C24750yX.A0C(contentResolver);
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uriA0F);
                if (inputStreamOpenInputStream == null) {
                    inputStreamOpenInputStream = new FileInputStream("");
                }
                c44926LCt = new C44926LCt(mimeTypeFromExtension, (String) null, inputStreamOpenInputStream);
            } else {
                c44926LCt = new C44926LCt(AnonymousClass001.A0G(path), mimeTypeFromExtension);
            }
            C51316OqH c51316OqH = new C51316OqH(AbstractC47450MiK.A00(klg));
            C03G c03gA0x = AbstractC22352AkD.A0x();
            c03gA0x.element = c104054tn.DBu(c51316OqH, c44926LCt, new DIU(c104054tn, c03gA0x, c42811uKA0w, 2));
            c42811uKA0w.BUr(C36646Hav.A00(c104054tn, c03gA0x, 17));
            objA0F = c42811uKA0w.A0F();
            if (objA0F != obj) {
                imagineVideoRepository = this;
            }
            return obj;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        str2 = (String) c22712AqD.A03;
        mapA07 = (Map) c22712AqD.A02;
        imagineVideoRepository = (ImagineVideoRepository) c22712AqD.A01;
        try {
            C0AX.A01(objA0F);
        } catch (Exception e3) {
            e = e3;
            C18960nH.A0H("ImagineVideoRepository", str2, e);
            EnumC39911Iwu enumC39911Iwu2 = EnumC39911Iwu.A0K;
            message = e.getMessage();
            if (message == null) {
            }
            mapA07.put(enumC39911Iwu2, message);
            if (str3 == null) {
            }
            return obj;
        }
        C53928Qj7 c53928Qj7 = (C53928Qj7) objA0F;
        C03R c03rA17 = C18N.A17(EnumC39911Iwu.A0M, c53928Qj7.A03);
        EnumC39911Iwu enumC39911Iwu3 = EnumC39911Iwu.A0I;
        String str4 = c53928Qj7.A06;
        if (str4 == null) {
            str4 = "";
        }
        C03R c03rA172 = C18N.A17(enumC39911Iwu3, str4);
        C03R c03rA173 = C18N.A17(EnumC39911Iwu.A0G, String.valueOf(c53928Qj7.A00));
        EnumC39911Iwu enumC39911Iwu4 = EnumC39911Iwu.A0N;
        Collection collection = c53928Qj7.A08;
        C03R c03rA174 = C18N.A17(enumC39911Iwu4, String.valueOf(collection != null ? AbstractC22352AkD.A0k(collection.size()) : null));
        C03R c03rA175 = C18N.A17(EnumC39911Iwu.A0L, String.valueOf(c53928Qj7.A07));
        EnumC39911Iwu enumC39911Iwu5 = EnumC39911Iwu.A0P;
        String str5 = c53928Qj7.A05;
        C03R c03rA176 = C18N.A17(enumC39911Iwu5, str5);
        EnumC39911Iwu enumC39911Iwu6 = EnumC39911Iwu.A04;
        Map map = c53928Qj7.A0A;
        if (map == null || (strA0c = AnonymousClass001.A0c("x-fb-connection-quality", map)) == null) {
            strA0c = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        mapA07.putAll(C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, c03rA176, C18N.A17(enumC39911Iwu6, strA0c)));
        str3 = str5;
        if (str3 == null || AbstractC18130li.A0Q(str3)) {
            ko3 = new KO3(str2);
        } else {
            KO2 ko2 = new KO2();
            ko2.A00 = str3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ko3 = ko2;
        }
        while (!AbstractC22355AkG.A1a(ko3, imagineVideoRepository.A0B)) {
        }
        c0wc = imagineVideoRepository.A08;
        do {
            value = c0wc.getValue();
            Integer num2 = C0RG.A00;
            mapA07.put(EnumC39911Iwu.A0J, String.valueOf(imagineVideoRepository.A01.now()));
            obj = C0Es.A00;
            C24750yX.A0G(num2, 1);
            c40320J9p = new C40320J9p();
            c40320J9p.A00 = num2;
            c40320J9p.A02 = ko3 instanceof KO2;
            c40320J9p.A01 = mapA07;
        } while (!AbstractC36436HSr.A1Z(value, c40320J9p, c0wc));
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C43308Kcq c43308KcqA02;
        Object obj;
        if (C43308Kcq.A04(14, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 14);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        boolean z2 = true;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "response_id");
            C06T.A00(c06tA0Q, z ? "BOT_FEEDBACK_POSITIVE" : "BOT_FEEDBACK_NEGATIVE", "feedback_kind");
            try {
                Object objA0n = AbstractC93754aD.A0n(C41050JbL.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoFeedbackMutation.BuilderForParams");
                C42458K8i c42458K8i = (C42458K8i) objA0n;
                GraphQlQueryParamSet.A00(c06tA0Q, c42458K8i.A01, "params");
                objA00 = C43308Kcq.A00(this.A02, C42458K8i.A00(c42458K8i), c43308KcqA02);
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
        if (jgu instanceof C25860CHg) {
            Object obj2 = (L40) JGU.A01(jgu);
            if (obj2 == null || (obj = (InterfaceC44743L3z) ((HT4) obj2).A0L(-2050361406, IC3.class, -1340291751)) == null || !((TreeJNI) obj).getBooleanValue(348678395)) {
            }
            return Boolean.valueOf(z2);
        }
        if (!(jgu instanceof C39433Iox)) {
            throw C18N.A16();
        }
        C18960nH.A0O("ImagineVideoRepository", "Failed to submit metagen feedback", ((C39433Iox) jgu).A00);
        z2 = false;
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        Object obj;
        if (C43308Kcq.A04(12, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 12);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            try {
                Object objA0n = AbstractC93754aD.A0n(C41056JbR.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAINMEMoiveGenActivateFreemiumMutation.Builder");
                C42461K8l c42461K8l = (C42461K8l) objA0n;
                C4JT c4jt = this.A02;
                C99824lL c99824lLA00 = C42461K8l.A00(c42461K8l);
                c99824lLA00.setNetworkTimeoutSeconds(Math.max(30, 2000));
                objA00 = C43308Kcq.A00(c4jt, c99824lLA00, c43308KcqA02);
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
        boolean zA1X = false;
        if (jgu instanceof C25860CHg) {
            Object obj2 = (InterfaceC44745L4b) JGU.A01(jgu);
            if (obj2 != null && (obj = (InterfaceC44744L4a) ((HT4) obj2).A0L(510082719, C38219ICe.class, -1242390507)) != null) {
                zA1X = AbstractC22353AkE.A1X((TreeJNI) obj);
            }
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            C18960nH.A0N("ImagineVideoRepository", "Failed to activate movie gen feature", ((C39433Iox) jgu).A00);
        }
        return Boolean.valueOf(zA1X);
    }
}
