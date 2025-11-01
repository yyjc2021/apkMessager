package p000X;

import com.facebook.mqtt.service.MqttPublishListener;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rP */
/* loaded from: classes2.dex */
public final class C61952rP extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f127$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61952rP(int i, Object obj, Object obj2, Object obj3, boolean z) {
        super(0);
        this.f127$t = i;
        this.A02 = obj;
        this.A03 = z;
        this.A01 = obj2;
        this.A00 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f127$t != 0) {
            InterfaceC76563fY interfaceC76563fY = ((C58042ip) this.A02).A0C;
            if (interfaceC76563fY != null) {
                interfaceC76563fY.setForeground(this.A03, (byte[]) this.A01, (MqttPublishListener) this.A00);
            }
            return C0Es.A00;
        }
        if (!this.A03) {
            return null;
        }
        AbstractC42681u7.A02(null, null, new C22390Akq(this.A01, this.A02, null, 9), (C4D0) this.A00, 3);
        return null;
    }
}
