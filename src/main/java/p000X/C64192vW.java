package p000X;

import com.facebook.mqtt.service.ipc.IMqttPublishListener;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2vW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64192vW extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f265$t;
    public final int A00;
    public final int A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C64192vW(Object obj, int i, int i2, int i3) {
        super(0);
        this.f265$t = i3;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f265$t) {
            case 0:
                AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A02;
                abstractC22375Akb.A07 = false;
                int i = abstractC22375Akb.A00;
                if (i <= 5) {
                    QuickPerformanceLogger quickPerformanceLogger = abstractC22375Akb.A0D;
                    quickPerformanceLogger.markerPoint(729355407, AbstractC10760Rg.A0V("chatd_disconnected_", i));
                    quickPerformanceLogger.markerAnnotate(729355407, AbstractC10760Rg.A0V("chatd_disconnected_source_", abstractC22375Akb.A00), this.A01);
                    quickPerformanceLogger.markerAnnotate(729355407, AbstractC10760Rg.A0V("chatd_disconnected_reason_", abstractC22375Akb.A00), this.A00);
                }
                abstractC22375Akb.A00++;
                break;
            case 1:
                AbstractC22375Akb abstractC22375Akb2 = (AbstractC22375Akb) this.A02;
                abstractC22375Akb2.A07 = false;
                int i2 = abstractC22375Akb2.A00;
                if (i2 <= 5) {
                    QuickPerformanceLogger quickPerformanceLogger2 = abstractC22375Akb2.A0D;
                    quickPerformanceLogger2.markerPoint(729355407, AbstractC10760Rg.A0V("chatd_connecting_", i2));
                    quickPerformanceLogger2.markerAnnotate(729355407, AbstractC10760Rg.A0V("chatd_connecting_source_", abstractC22375Akb2.A00), this.A01);
                    quickPerformanceLogger2.markerAnnotate(729355407, AbstractC10760Rg.A0V("chatd_connecting_reason_", abstractC22375Akb2.A00), this.A00);
                    break;
                }
                break;
            case 2:
            case 3:
            default:
                IMqttPublishListener iMqttPublishListener = (IMqttPublishListener) this.A02;
                if (iMqttPublishListener != null) {
                    iMqttPublishListener.onFailure(this.A01, this.A00);
                    break;
                }
                break;
            case 4:
                int i3 = this.A01;
                int i4 = this.A00;
                C09H c09hA1O = AbstractC16950jO.A1O();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i3);
                for (int i5 = 0; i5 < i3; i5++) {
                    arrayListA0u.add(Float.valueOf(0.0f));
                }
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (i6 < i4) {
                    arrayListA0u.set(i7, Float.valueOf(C18N.A00(arrayListA0u.get(i7)) + ((i4 <= 2 || (i4 == 3 && i6 == 0)) ? 100.0f : 50.0f)));
                    c09hA1O.add(Boolean.valueOf(C18O.A1S((C18N.A00(arrayListA0u.get(i7)) > 100.0f ? 1 : (C18N.A00(arrayListA0u.get(i7)) == 100.0f ? 0 : -1)))));
                    i7 = (i7 + 1) % i3;
                    while (C18N.A00(arrayListA0u.get(i7)) >= 100.0f && i8 < i3) {
                        i7 = (i7 + 1) % i3;
                        i8++;
                    }
                    if (i8 == i3) {
                        return AbstractC16950jO.A1P(c09hA1O);
                    }
                    i6++;
                }
                return AbstractC16950jO.A1P(c09hA1O);
        }
        return C0Es.A00;
    }
}
