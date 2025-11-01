package com.meta.metaai.imagine.memu.impl.service;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36435HSq;
import p000X.AbstractC41827JoK;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18P;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C39542Iqj;
import p000X.C40317J9m;
import p000X.C41019Jaq;
import p000X.C41029Jb0;
import p000X.C41058JbT;
import p000X.C41059JbU;
import p000X.C41749Jmu;
import p000X.C42463K8n;
import p000X.C42464K8o;
import p000X.C43306Kco;
import p000X.C43308Kcq;
import p000X.C4JT;
import p000X.C53928Qj7;
import p000X.C58472je;
import p000X.C99824lL;
import p000X.ECE;
import p000X.EnumC44931LCz;
import p000X.HT4;
import p000X.IC0;
import p000X.IC1;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44740L3w;
import p000X.InterfaceC44741L3x;
import p000X.InterfaceC44742L3y;
import p000X.InterfaceC60216UDy;
import p000X.JGT;
import p000X.JGU;
import p000X.K8O;
import p000X.K8R;
import p000X.KLH;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MEmuNetworkService {
    public static final KLH A03 = new KLH(EnumC44931LCz.A0a, 95, true);
    public Context A00;
    public C4JT A01;
    public AnonymousClass473 A02;

    public static final String A00(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return "LEFT";
        }
        if (iIntValue == 1) {
            return "RIGHT";
        }
        if (iIntValue == 2) {
            return "CENTER";
        }
        if (iIntValue == 3) {
            return "CAMERA_ROLL";
        }
        throw C18N.A16();
    }

    public static void A01(AbstractCollection abstractCollection, Iterator it) {
        C41749Jmu c41749Jmu = (C41749Jmu) it.next();
        C58472je c58472je = new C58472je(180);
        c58472je.A0A("photo_handle", c41749Jmu.A02);
        c58472je.A0A("orientation", A00(c41749Jmu.A01));
        abstractCollection.add(c58472je);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(Bitmap bitmap, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        if (C43308Kcq.A04(0, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            Context context = this.A00;
            AnonymousClass473 anonymousClass473 = this.A02;
            KLH klh = A03;
            c43308KcqA02.A00 = 1;
            objA00 = JGT.A00(context, bitmap, anonymousClass473, klh, c43308KcqA02);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        return ((C53928Qj7) objA00).A05;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(C41749Jmu c41749Jmu, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C23000AvB c23000AvB;
        Object obj;
        Object obj2;
        if (C23000AvB.A01(49, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 49);
            }
        }
        Object objA01 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(181);
            c58472jeA0H.A0A("prompt", str);
            if (c41749Jmu != null) {
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(180);
                c58472jeA0H2.A0A("photo_handle", c41749Jmu.A02);
                c58472jeA0H2.A0A("orientation", "CENTER");
                c58472jeA0H.A06(c58472jeA0H2, "center_photo");
            }
            if (str2 != null) {
                c58472jeA0H.A0A("photo_handle", str2);
            }
            try {
                Object objA0n = AbstractC93754aD.A0n(C41059JbU.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.MEmuPreviewPhotoMutation.BuilderForInput");
                C42464K8o c42464K8o = (C42464K8o) objA0n;
                c42464K8o.A01.A01(c58472jeA0H, "input");
                C99824lL c99824lLA00 = C42464K8o.A00(c42464K8o);
                c99824lLA00.setMaxToleratedCacheAgeMs(0L);
                C4JT c4jt = this.A01;
                c23000AvB.A00 = 1;
                objA01 = AbstractC41827JoK.A01(c4jt, c99824lLA00, c23000AvB);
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
            C0AX.A01(objA01);
        }
        Object objA18 = (JGU) objA01;
        if (objA18 instanceof C25860CHg) {
            Object obj3 = (InterfaceC44742L3y) JGU.A01(objA18);
            C40317J9m c40317J9m = null;
            if (obj3 != null && (obj = (InterfaceC44741L3x) ((HT4) obj3).A0L(-543521374, IC1.class, 1578192684)) != null && (obj2 = (InterfaceC44740L3w) ((HT4) obj).A0L(696777252, IC0.class, 1868652348)) != null) {
                String strA0i = C18P.A0i();
                String strA0t = ((HT4) obj2).A0t(-1385596168);
                if (strA0t != null) {
                    c40317J9m = new C40317J9m();
                    c40317J9m.A01 = strA0i;
                    c40317J9m.A02 = strA0t;
                    c40317J9m.A00 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            objA18 = AbstractC36435HSq.A18(c40317J9m);
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return objA18;
        }
        if (objA18 instanceof C39433Iox) {
            return C39433Iox.A00(C39542Iqj.A00);
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(String str, String str2, String str3, String str4, InterfaceC09350Kg interfaceC09350Kg, InterfaceC60216UDy interfaceC60216UDy, boolean z) throws Exception {
        C43306Kco c43306KcoA01;
        if (C43306Kco.A02(1, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 1);
            }
        }
        Object objA01 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            try {
                Object objA0n = AbstractC93754aD.A0n(C41029Jb0.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.CreateMEmuProfileMutation.BuilderForInput");
                K8R k8r = (K8R) objA0n;
                GraphQlCallInput graphQlCallInputA0H = AbstractC22352AkD.A0H(176);
                graphQlCallInputA0H.A07("has_data_use_restrictions", Boolean.valueOf(z));
                ArrayList arrayListA1R = AnonymousClass177.A1R(interfaceC60216UDy);
                Iterator<E> it = interfaceC60216UDy.iterator();
                while (it.hasNext()) {
                    A01(arrayListA1R, it);
                }
                graphQlCallInputA0H.A0B("photos", arrayListA1R);
                graphQlCallInputA0H.A0A("thread_type", str);
                graphQlCallInputA0H.A0A(ECE.A00(720), str2);
                GraphQlQueryParamSet graphQlQueryParamSet = k8r.A01;
                graphQlQueryParamSet.A01(graphQlCallInputA0H, "input");
                graphQlQueryParamSet.A06("surface", str3);
                graphQlQueryParamSet.A06("intent", str4);
                C99824lL c99824lLA00 = K8R.A00(k8r);
                C4JT c4jt = this.A01;
                C24750yX.A0F(c99824lLA00);
                c43306KcoA01.A01 = this;
                c43306KcoA01.A00 = 1;
                objA01 = AbstractC41827JoK.A01(c4jt, c99824lLA00, c43306KcoA01);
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
            C0AX.A01(objA01);
        }
        Object objA18 = (JGU) objA01;
        if (objA18 instanceof C25860CHg) {
            objA18 = AbstractC36435HSq.A18(JGU.A01(objA18));
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return objA18;
        }
        if (objA18 instanceof C39433Iox) {
            return C39433Iox.A00(C39542Iqj.A00);
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(List list, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        if (C43308Kcq.A04(1, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 1);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            try {
                Object objA0n = AbstractC93754aD.A0n(C41058JbT.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIVerifyMEmuPhotosMutation.BuilderForInput");
                C42463K8n c42463K8n = (C42463K8n) objA0n;
                GraphQlCallInput graphQlCallInputA0H = AbstractC22352AkD.A0H(182);
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    A01(arrayListA1R, it);
                }
                graphQlCallInputA0H.A0B("photos", arrayListA1R);
                c42463K8n.A01.A01(graphQlCallInputA0H, "input");
                C99824lL c99824lLA00 = C42463K8n.A00(c42463K8n);
                C4JT c4jt = this.A01;
                C24750yX.A0F(c99824lLA00);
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
        Object objA18 = (JGU) objA00;
        if (objA18 instanceof C25860CHg) {
            objA18 = AbstractC36435HSq.A18(JGU.A01(objA18));
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return objA18;
        }
        if (objA18 instanceof C39433Iox) {
            return C39433Iox.A00(C39542Iqj.A00);
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(InterfaceC09350Kg interfaceC09350Kg, InterfaceC60216UDy interfaceC60216UDy) throws Exception {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(48, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 48);
            }
        }
        Object objA01 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            try {
                Object objA0n = AbstractC93754aD.A0n(C41019Jaq.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.AddMEmuProfilePhotosMutation.BuilderForInput");
                K8O k8o = (K8O) objA0n;
                GraphQlCallInput graphQlCallInputA0H = AbstractC22352AkD.A0H(175);
                ArrayList arrayListA1R = AnonymousClass177.A1R(interfaceC60216UDy);
                Iterator<E> it = interfaceC60216UDy.iterator();
                while (it.hasNext()) {
                    A01(arrayListA1R, it);
                }
                graphQlCallInputA0H.A0B("photos", arrayListA1R);
                k8o.A01.A01(graphQlCallInputA0H, "input");
                C99824lL c99824lLA00 = K8O.A00(k8o);
                C4JT c4jt = this.A01;
                C24750yX.A0F(c99824lLA00);
                c23000AvB.A00 = 1;
                objA01 = AbstractC41827JoK.A01(c4jt, c99824lLA00, c23000AvB);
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
            C0AX.A01(objA01);
        }
        Object objA18 = (JGU) objA01;
        if (objA18 instanceof C25860CHg) {
            objA18 = AbstractC36435HSq.A18(JGU.A01(objA18));
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return objA18;
        }
        if (objA18 instanceof C39433Iox) {
            return C39433Iox.A00(C39542Iqj.A00);
        }
        throw C18N.A16();
    }
}
