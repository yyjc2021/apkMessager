package com.meta.metaai.imagine.service;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC40499JGs;
import p000X.AbstractC41827JoK;
import p000X.AbstractC42037JuK;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C28997Dkn;
import p000X.C36564HYr;
import p000X.C38170IAh;
import p000X.C38193IBe;
import p000X.C39433Iox;
import p000X.C40887JWq;
import p000X.C40966JZv;
import p000X.C41036Jb7;
import p000X.C41048JbJ;
import p000X.C42031JuB;
import p000X.C42456K8g;
import p000X.C43308Kcq;
import p000X.C43625KiV;
import p000X.C4JT;
import p000X.C58472je;
import p000X.C5U2;
import p000X.C99824lL;
import p000X.EnumC44931LCz;
import p000X.HT4;
import p000X.IAT;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44702L2k;
import p000X.InterfaceC44703L2l;
import p000X.InterfaceC44718L3a;
import p000X.InterfaceC44719L3b;
import p000X.InterfaceC44794L5y;
import p000X.JGU;
import p000X.K8T;
import p000X.K8Y;
import p000X.KLH;
import p000X.L2Y;
import p000X.L66;
import p000X.TIM;

/* loaded from: classes8.dex */
public final class ImagineCanvasNetworkService {
    public static final KLH A08 = new KLH(EnumC44931LCz.A0a, 100, true);
    public final int A00;
    public final Context A01;
    public final AnonymousClass473 A02;
    public final ImagineSource A03;
    public final C40887JWq A04;
    public final String A05;
    public final String A06;
    public final boolean A07;

    public ImagineCanvasNetworkService(Context context, AnonymousClass473 anonymousClass473, ImagineSource imagineSource, String str, String str2, boolean z) {
        this.A01 = context;
        this.A02 = anonymousClass473;
        this.A03 = imagineSource;
        this.A05 = str;
        this.A06 = str2;
        this.A07 = z;
        this.A04 = new C40887JWq(context, anonymousClass473);
        this.A00 = C42031JuB.A00(anonymousClass473);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Bitmap bitmap, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        if (C43308Kcq.A04(4, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 4);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                long jA04 = AbstractC22355AkG.A04(this.A00);
                C36564HYr c36564HYr = new C36564HYr(bitmap, this, (InterfaceC09350Kg) null, 4);
                c43308KcqA02.A00 = 1;
                objA00 = C5U2.A00(c43308KcqA02, c36564HYr, jA04);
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

    /* JADX WARN: Removed duplicated region for block: B:71:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(C40966JZv c40966JZv, ImageAspectRatio imageAspectRatio, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        Object objBPG;
        L2Y l2y;
        L66 l66A0W;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        if (C28997Dkn.A00(28, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 28);
            }
        }
        Object objA01 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, c40966JZv.A03, "previous_image_id");
            C06T.A00(c06tA0Q, C18O.A0e(), "client_mutation_id");
            if (!c40966JZv.A0E) {
                C06T.A00(c06tA0Q, "INTENTS_EDIT", "previous_media_id_source");
            }
            K8T k8tA00 = AbstractC40499JGs.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = k8tA00.A01;
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "params");
            graphQlQueryParamSet.A06("surface", TIM.A01(this.A03));
            graphQlQueryParamSet.A06("surface_string_override", this.A05);
            C58472je c58472jeA0L = AbstractC36440HSv.A0L(this);
            c58472jeA0L.A0A("surface", "CANVAS");
            graphQlQueryParamSet.A01(c58472jeA0L, "entrypoint_params");
            C99824lL c99824lLA00 = K8T.A00(k8tA00);
            c99824lLA00.setNetworkTimeoutSeconds(this.A00);
            C4JT c4jtA00 = this.A04.A00(c40966JZv.A05);
            AbstractC36439HSu.A1V(c40966JZv, imageAspectRatio, c28997Dkn, 1);
            objA01 = AbstractC41827JoK.A01(c4jtA00, c99824lLA00, c28997Dkn);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            imageAspectRatio2 = (ImageAspectRatio) c28997Dkn.A02;
            c40966JZv = (C40966JZv) c28997Dkn.A01;
            C0AX.A01(objA01);
        }
        JGU jgu = (JGU) objA01;
        if (jgu instanceof C25860CHg) {
            InterfaceC44794L5y interfaceC44794L5y = (InterfaceC44794L5y) JGU.A01(jgu);
            return AbstractC41827JoK.A00((interfaceC44794L5y == null || (objBPG = interfaceC44794L5y.BPG()) == null || (l2y = (L2Y) AbstractC36438HSt.A0r((HT4) objBPG, IAT.class, -340323263, 785285619)) == null || (l66A0W = AbstractC36440HSv.A0W(l2y)) == null) ? null : AbstractC42037JuK.A02(l66A0W, imageAspectRatio2, c40966JZv.A05, null, null, null), C43625KiV.A00);
        }
        if (jgu instanceof C39433Iox) {
            return AbstractC42037JuK.A01(jgu);
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        Object obj;
        if (C43308Kcq.A04(3, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        boolean z = true;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, AbstractC22351AkC.A00(594));
            C06T.A00(c06tA0Q, str2, "thread_key");
            try {
                Object objA0n = AbstractC93754aD.A0n(C41048JbJ.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineSendMediaToChatMutation.BuilderForParams");
                C42456K8g c42456K8g = (C42456K8g) objA0n;
                GraphQlQueryParamSet.A00(c06tA0Q, c42456K8g.A01, "params");
                C99824lL c99824lLA00 = C42456K8g.A00(c42456K8g);
                C4JT c4jt = this.A04.A00;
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
        JGU jgu = (JGU) objA00;
        if (jgu instanceof C25860CHg) {
            Object obj2 = (InterfaceC44719L3b) JGU.A01(jgu);
            if (obj2 == null || (obj = (InterfaceC44718L3a) ((HT4) obj2).A0L(1938698765, C38193IBe.class, -352093452)) == null || !AbstractC22353AkE.A1X((TreeJNI) obj)) {
            }
            return Boolean.valueOf(z);
        }
        if (!(jgu instanceof C39433Iox)) {
            throw C18N.A16();
        }
        z = false;
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(String str, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        if (C43308Kcq.A04(2, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 2);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        boolean z = true;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(179);
            c58472jeA0H.A0B("media_ent_ids", list);
            c58472jeA0H.A0A("thread_key", str);
            try {
                Object objA0n = AbstractC93754aD.A0n(C41036Jb7.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineBulkSendMediaToChatMutation.BuilderForParams");
                K8Y k8y = (K8Y) objA0n;
                k8y.A01.A01(c58472jeA0H, "params");
                C99824lL c99824lLA00 = K8Y.A00(k8y);
                C4JT c4jt = this.A04.A00;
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
        JGU jgu = (JGU) objA00;
        boolean z2 = false;
        if (jgu instanceof C25860CHg) {
            Object obj = (InterfaceC44703L2l) JGU.A01(jgu);
            if (obj != null) {
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x((HT4) obj, C38170IAh.class, 1919236532, 1318480830);
                if ((immutableListA0x instanceof Collection) && immutableListA0x.isEmpty()) {
                    z = false;
                    z2 = z;
                } else {
                    Iterator<E> it = immutableListA0x.iterator();
                    while (it.hasNext()) {
                        if (AbstractC22353AkE.A1X((TreeJNI) ((InterfaceC44702L2k) it.next()))) {
                            break;
                        }
                    }
                    z = false;
                    z2 = z;
                }
            }
        } else if (!(jgu instanceof C39433Iox)) {
            throw C18N.A16();
        }
        return Boolean.valueOf(z2);
    }
}
