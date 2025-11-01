package com.facebook.xapp.messaging.threadview.renderer.mediastack.components;

import java.util.LinkedHashMap;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.C190398xt;
import p000X.C2JG;
import p000X.C86A;
import p000X.EnumC1728985n;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.threadview.renderer.mediastack.components.MediaStackGroupedComponent$render$1$invoke$$inlined$combine$1$3", m489f = "MediaStackGroupedComponent.kt", i = {}, m490l = {288}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MediaStackGroupedComponent$render$1$invoke$$inlined$combine$1$3 extends C0NU implements Function3 {
    public final /* synthetic */ C2JG $firstSuccessfullyDownloadedPhoto$inlined;
    public final /* synthetic */ C2JG $photoDownloadStates$inlined;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;
    public final /* synthetic */ C190398xt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaStackGroupedComponent$render$1$invoke$$inlined$combine$1$3(C2JG c2jg, C2JG c2jg2, C190398xt c190398xt, InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
        this.$photoDownloadStates$inlined = c2jg;
        this.$firstSuccessfullyDownloadedPhoto$inlined = c2jg2;
        this.this$0 = c190398xt;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        MediaStackGroupedComponent$render$1$invoke$$inlined$combine$1$3 mediaStackGroupedComponent$render$1$invoke$$inlined$combine$1$3 = new MediaStackGroupedComponent$render$1$invoke$$inlined$combine$1$3(this.$photoDownloadStates$inlined, this.$firstSuccessfullyDownloadedPhoto$inlined, this.this$0, (InterfaceC09350Kg) obj3);
        mediaStackGroupedComponent$render$1$invoke$$inlined$combine$1$3.L$0 = obj;
        mediaStackGroupedComponent$render$1$invoke$$inlined$combine$1$3.L$1 = obj2;
        return mediaStackGroupedComponent$render$1$invoke$$inlined$combine$1$3.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.L$0;
            C86A[] c86aArr = (C86A[]) ((Object[]) this.L$1);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            int length = c86aArr.length;
            int i2 = 0;
            for (C86A c86a : c86aArr) {
                linkedHashMapA10.put(new Long(c86a.A01), c86a.A02);
            }
            this.$photoDownloadStates$inlined.A03(linkedHashMapA10);
            while (true) {
                if (i2 >= length) {
                    break;
                }
                C86A c86a2 = c86aArr[i2];
                if (c86a2.A02 == EnumC1728985n.A05) {
                    long j = c86a2.A01;
                    if (j != -1) {
                        this.$firstSuccessfullyDownloadedPhoto$inlined.A03(this.this$0.A08.get(new Long(j)));
                    }
                } else {
                    i2++;
                }
            }
            C0Es c0Es = C0Es.A00;
            this.label = 1;
            if (interfaceC17470kT.emit(c0Es, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
