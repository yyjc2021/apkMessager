package com.meta.wearable.acdc.sdk.device;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AbstractC36440HSv;
import p000X.AnonymousClass001;
import p000X.BT8;
import p000X.C08R;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0MK;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C18P;
import p000X.C39705ItX;
import p000X.C42895KPv;
import p000X.EnumC39758IuR;
import p000X.EnumC39786Iut;
import p000X.EnumC39787Iuu;
import p000X.EnumC39827IvY;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.meta.wearable.acdc.sdk.device.MetaWearable$wifiDirectConnectionJob$2$1", m489f = "MetaWearable.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class MetaWearable$wifiDirectConnectionJob$2$1 extends C0NU implements C08R {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ Object L$2;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ C42895KPv this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaWearable$wifiDirectConnectionJob$2$1(C42895KPv c42895KPv, InterfaceC09350Kg interfaceC09350Kg) {
        super(5, interfaceC09350Kg);
        this.this$0 = c42895KPv;
    }

    @Override // p000X.C08R
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zA1U = AnonymousClass001.A1U(obj2);
        MetaWearable$wifiDirectConnectionJob$2$1 metaWearable$wifiDirectConnectionJob$2$1 = new MetaWearable$wifiDirectConnectionJob$2$1(this.this$0, (InterfaceC09350Kg) obj5);
        metaWearable$wifiDirectConnectionJob$2$1.L$0 = obj;
        metaWearable$wifiDirectConnectionJob$2$1.Z$0 = zA1U;
        metaWearable$wifiDirectConnectionJob$2$1.L$1 = obj3;
        metaWearable$wifiDirectConnectionJob$2$1.L$2 = obj4;
        return metaWearable$wifiDirectConnectionJob$2$1.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        Object obj2 = this.L$0;
        boolean z = this.Z$0;
        Object obj3 = this.L$1;
        Object obj4 = this.L$2;
        C39705ItX c39705ItX = C39705ItX.A00;
        String str = this.this$0.A06;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC36440HSv.A1B(obj2, "HIGH: Link Connection Inputs Changed [transportEvent=", sbA0k, z);
        sbA0k.append(", systemWiFiEvent=");
        sbA0k.append(obj3);
        sbA0k.append(", wifiDirectAddressPort=");
        sbA0k.append(obj4);
        c39705ItX.mo3i(str, C18P.A0p(sbA0k));
        EnumC39758IuR enumC39758IuR = ((obj3 == EnumC39786Iut.A03 || obj3 == EnumC39786Iut.A04) && (obj2 == EnumC39787Iuu.A02 || obj2 == EnumC39787Iuu.A04) && obj4 != null) ? EnumC39758IuR.A02 : EnumC39758IuR.A03;
        Boolean boolValueOf = Boolean.valueOf(z);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("The android OS indicated that something is connected, but it's unclear whether it's ");
        sbA0k2.append(EnumC39827IvY.A04);
        return new C0MK(enumC39758IuR, boolValueOf, new BT8(C0RG.A00, AnonymousClass001.A0e(" or something else.", sbA0k2), 1011));
    }
}
