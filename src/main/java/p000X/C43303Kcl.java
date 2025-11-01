package p000X;

import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import com.meta.wearable.acdc.sdk.socketfactory.ble.BluetoothLowEnergySocketFactory;
import com.meta.wearable.acdc.sdk.socketfactory.ble.GattHandler;

/* renamed from: X.Kcl */
/* loaded from: classes8.dex */
public final class C43303Kcl extends C0M7 {

    /* renamed from: $t */
    public final int f2494$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43303Kcl(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f2494$t = i;
        this.A03 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C43303Kcl) && ((C43303Kcl) obj).f2494$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f2494$t;
        this.A02 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return LinkConnectionJob.A00((LinkConnectionJob) this.A03, null, null, this);
            case 1:
                return BluetoothLowEnergySocketFactory.A02(null, (BluetoothLowEnergySocketFactory) this.A03, null, this);
            case 2:
                return GattHandler.A00(null, (GattHandler) this.A03, this, null);
            case 3:
                return C44065Kq5.A04(null, null, null, null, null, this, null, null, (C44065Kq5) this.A03);
            case 4:
                return C41647Jl4.A00(null, null, null, null, null, null, this, null, null, (C41647Jl4) this.A03);
            default:
                return C42036JuI.A04(null, this, null, (C42036JuI) this.A03);
        }
    }
}
