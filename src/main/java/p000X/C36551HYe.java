package p000X;

import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.HYe */
/* loaded from: classes8.dex */
public final class C36551HYe extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2151$t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36551HYe(InterfaceC09350Kg interfaceC09350Kg, C51179Olz c51179Olz) {
        super(2, interfaceC09350Kg);
        this.f2151$t = 1;
        this.A02 = c51179Olz;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        switch (this.f2151$t) {
            case 0:
                return new C36551HYe(this.A01, this.A02, interfaceC09350Kg, 0);
            case 1:
                C36551HYe c36551HYe = new C36551HYe(interfaceC09350Kg, (C51179Olz) this.A02);
                c36551HYe.A01 = obj;
                return c36551HYe;
            default:
                return new C36551HYe(this.A01, this.A02, interfaceC09350Kg, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C36551HYe) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x004e, code lost:
    
        if (r0.A04.DLK(r7) == r5) goto L74;
     */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Device device;
        Object objA00;
        C4KY c4ky;
        switch (this.f2151$t) {
            case 0:
                C0AY c0ay = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(obj);
                    Integer num = ((Device) this.A01).A07;
                    if (num != null) {
                        Transport transport = (Transport) this.A02;
                        int iIntValue = num.intValue();
                        Map map = transport.A08;
                        synchronized (map) {
                            device = (Device) map.remove(AbstractC22352AkD.A0k(iIntValue));
                        }
                        if (device != null) {
                            Transport.A06(transport, AbstractC10760Rg.A0i("Remote availability changed: remoteNodeId=", ", available=false", iIntValue));
                            Function3 function3 = transport.A01;
                            if (function3 == null) {
                                C24750yX.A0O("onRemoteAvailability");
                                throw C0RU.createAndThrow();
                            }
                            function3.invoke(AbstractC22352AkD.A0k(iIntValue), C18N.A0g(), EnumC39789Iuw.A03);
                        }
                    }
                    Device device2 = (Device) this.A01;
                    device2.A0B = null;
                    device2.A0A = null;
                    device2.A09 = null;
                    device2.A08 = null;
                    this.A00 = 1;
                    if (device2.A0I(this) == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                Transport.A04(((Device) this.A01).A00, (Transport) this.A02, C39709Ite.A00);
                return C0Es.A00;
            case 1:
                objA00 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(obj);
                    c4ky = (C4KY) this.A01;
                    C51179Olz c51179Olz = (C51179Olz) this.A02;
                    this.A01 = c4ky;
                    this.A00 = 1;
                    break;
                } else {
                    if (i2 != 1) {
                        C0AX.A01(obj);
                        return C0Es.A00;
                    }
                    c4ky = (C4KY) this.A01;
                    C0AX.A01(obj);
                }
                C51179Olz c51179Olz2 = (C51179Olz) this.A02;
                C36566HYu c36566HYu = new C36566HYu(c4ky, c51179Olz2);
                c4ky.DGA(c51179Olz2.A00().getStateBlocking());
                C43367KeF c43367KeF = new C43367KeF(c51179Olz2.A00().subscribe(c36566HYu), 8, c51179Olz2);
                this.A01 = null;
                this.A00 = 2;
                if (AbstractC85313yE.A00(this, c43367KeF, c4ky) == objA00) {
                    return objA00;
                }
                return C0Es.A00;
            default:
                C0AY c0ay2 = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                HZ8 hz8 = (HZ8) this.A02;
                Function0 function0 = (Function0) this.A01;
                this.A00 = 1;
                objA00 = HZ8.A00(this, function0, hz8);
                return objA00 == c0ay2 ? c0ay2 : objA00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36551HYe(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2151$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }
}
