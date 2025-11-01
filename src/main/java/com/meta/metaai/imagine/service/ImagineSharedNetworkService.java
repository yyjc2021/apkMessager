package com.meta.metaai.imagine.service;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.meta.metaai.imagine.model.ImagineSource;
import p000X.AbstractC40500JGt;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C43308Kcq;
import p000X.C43336Kdd;
import p000X.C4JT;
import p000X.C5U2;
import p000X.C99824lL;
import p000X.EnumC39983Iy8;
import p000X.EnumC44931LCz;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44795L5z;
import p000X.JGU;
import p000X.K8X;
import p000X.KLH;
import p000X.TIM;

/* loaded from: classes8.dex */
public final class ImagineSharedNetworkService {
    public Context A00;
    public C4JT A01;
    public AnonymousClass473 A02;
    public ImagineSource A03;
    public String A04;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Bitmap bitmap, EnumC44931LCz enumC44931LCz, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        if (C43308Kcq.A04(11, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 11);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C43336Kdd c43336Kdd = new C43336Kdd(bitmap, this, new KLH(enumC44931LCz, 100, true), (InterfaceC09350Kg) null, 22);
                c43308KcqA02.A00 = 1;
                objA00 = C5U2.A00(c43308KcqA02, c43336Kdd, LocationComponentOptions.STALE_STATE_DELAY_MS);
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

    /* JADX WARN: Removed duplicated region for block: B:73:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C43308Kcq c43308KcqA02;
        Object objBPL;
        EnumC39983Iy8 enumC39983Iy8;
        Object objBPL2;
        if (C43308Kcq.A04(10, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i2 = c43308KcqA02.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 10);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c43308KcqA02.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "photo_handle");
            K8X k8xA00 = AbstractC40500JGt.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = k8xA00.A01;
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "params");
            graphQlQueryParamSet.A06("surface", TIM.A01(this.A03));
            graphQlQueryParamSet.A06("surface_string_override", this.A04);
            C4JT c4jt = this.A01;
            C99824lL c99824lLA00 = K8X.A00(k8xA00);
            c99824lLA00.setNetworkTimeoutSeconds(i);
            objA00 = C43308Kcq.A00(c4jt, c99824lLA00, c43308KcqA02);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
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
}
