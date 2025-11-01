package com.meta.metaai.imagine.memu.impl;

import android.content.Context;
import com.facebook.graphservice.tree.TreeJNI;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC36440HSv;
import p000X.AbstractC41827JoK;
import p000X.AbstractC42037JuK;
import p000X.AbstractC93754aD;
import p000X.AbstractC99564kv;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C18N;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C41043JbE;
import p000X.C42031JuB;
import p000X.C79W;
import p000X.HT4;
import p000X.IBC;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC89604Fx;
import p000X.JGU;
import p000X.K81;
import p000X.L3B;
import p000X.L3C;

/* loaded from: classes8.dex */
public final class FoaImagineMemuProfileChecker {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(Context context, AnonymousClass473 anonymousClass473, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        Object obj;
        if (C23000AvB.A01(45, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 45);
            }
        }
        Object objA01 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C79W c79wA00 = AbstractC99564kv.A00(context, anonymousClass473, C0RG.A00);
            try {
                Object objA0n = AbstractC93754aD.A0n(C41043JbE.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineHasMEmuProfileQuery.Builder");
                InterfaceC89604Fx interfaceC89604FxACR = ((K81) objA0n).ACR();
                interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
                interfaceC89604FxACR.setNetworkTimeoutSeconds(C42031JuB.A00(anonymousClass473));
                c23000AvB.A00 = 1;
                objA01 = AbstractC41827JoK.A01(c79wA00, interfaceC89604FxACR, c23000AvB);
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
        JGU jgu = (JGU) objA01;
        if (jgu instanceof C25860CHg) {
            Object obj2 = (L3C) JGU.A01(jgu);
            return AbstractC36440HSv.A0U((obj2 == null || (obj = (L3B) ((HT4) obj2).A0L(-1563440934, IBC.class, -1678903145)) == null) ? false : ((TreeJNI) obj).getBooleanValue(-298948817));
        }
        if (jgu instanceof C39433Iox) {
            return AbstractC42037JuK.A01(jgu);
        }
        throw C18N.A16();
    }
}
