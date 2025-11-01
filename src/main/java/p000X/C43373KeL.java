package p000X;

import android.text.style.ForegroundColorSpan;
import com.facebook.mqtt.service.ipc.IMqttPublishListener;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43373KeL extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2544$t;
    public final int A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43373KeL(Object obj, int i, int i2, boolean z) {
        super(0);
        this.f2544$t = i2;
        this.A01 = obj;
        this.A00 = i;
        this.A02 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f2544$t) {
            case 2:
                if (!this.A02) {
                    return C17700kr.A00;
                }
                int i = this.A00;
                int i2 = 255 / i;
                C38547IPo c38547IPo = (C38547IPo) this.A01;
                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                int i3 = 0;
                while (i3 < i) {
                    i3++;
                    arrayListA0u.add(new ForegroundColorSpan(AbstractC43351vP.A06(c38547IPo.A00, i3 * i2)));
                }
                return arrayListA0u;
            case 3:
                if (this.A02) {
                    AbstractC22353AkE.A1V(((C38549IPq) this.A01).A05, this.A00);
                    break;
                }
                break;
            default:
                IMqttPublishListener iMqttPublishListener = (IMqttPublishListener) this.A01;
                if (iMqttPublishListener != null) {
                    iMqttPublishListener.onTimeout(this.A00, this.A02);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
