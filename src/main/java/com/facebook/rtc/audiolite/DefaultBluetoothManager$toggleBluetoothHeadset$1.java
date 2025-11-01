package com.facebook.rtc.audiolite;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C174298Bw;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.rtc.audiolite.DefaultBluetoothManager$toggleBluetoothHeadset$1", m489f = "DefaultBluetoothManager.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DefaultBluetoothManager$toggleBluetoothHeadset$1 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $on;
    public int label;
    public final /* synthetic */ C174298Bw this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultBluetoothManager$toggleBluetoothHeadset$1(C174298Bw c174298Bw, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = c174298Bw;
        this.$on = z;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new DefaultBluetoothManager$toggleBluetoothHeadset$1(this.this$0, interfaceC09350Kg, this.$on);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((DefaultBluetoothManager$toggleBluetoothHeadset$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        C174298Bw c174298Bw = this.this$0;
        boolean z = c174298Bw.A04;
        boolean z2 = this.$on;
        if (z == z2) {
            C174298Bw.A00(c174298Bw, z2);
        }
        return C0Es.A00;
    }
}
