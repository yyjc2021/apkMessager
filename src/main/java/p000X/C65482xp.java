package p000X;

import android.os.Parcel;
import com.facebook.mqtt.service.ipc.IMqttSubscribeListener$Stub$Proxy;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65482xp extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f287$t;
    public final int A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C65482xp(Object obj, String str, int i, int i2, boolean z) {
        super(0);
        this.f287$t = i2;
        this.A01 = obj;
        this.A03 = z;
        this.A02 = str;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f287$t != 0) {
            IMqttSubscribeListener$Stub$Proxy iMqttSubscribeListener$Stub$Proxy = (IMqttSubscribeListener$Stub$Proxy) this.A01;
            String str = this.A02;
            boolean z = this.A03;
            int i = this.A00;
            int iA03 = C0DX.A03(862514194);
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttSubscribeListener");
                parcelObtain.writeString(str);
                parcelObtain.writeInt(z ? 1 : 0);
                parcelObtain.writeInt(i);
                iMqttSubscribeListener$Stub$Proxy.A00.transact(2, parcelObtain, null, 1);
                parcelObtain.recycle();
                C0DX.A09(2135198950, iA03);
            } catch (Throwable th) {
                parcelObtain.recycle();
                C0DX.A09(-416007785, iA03);
                throw th;
            }
        } else {
            AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A01;
            int i2 = abstractC22375Akb.A03 + 1;
            abstractC22375Akb.A03 = i2;
            if (i2 <= 5) {
                QuickPerformanceLogger quickPerformanceLogger = abstractC22375Akb.A0D;
                quickPerformanceLogger.markerPoint(729355407, AbstractC10760Rg.A0V("mws_send_message_", i2));
                quickPerformanceLogger.markerAnnotate(729355407, AbstractC10760Rg.A0V("mws_supports_message_ext_", abstractC22375Akb.A03), this.A03);
                quickPerformanceLogger.markerAnnotate(729355407, AbstractC10760Rg.A0V("mws_message_sub_type_", abstractC22375Akb.A03), this.A02);
                quickPerformanceLogger.markerAnnotate(729355407, AbstractC10760Rg.A0V("mws_transport_channel_", abstractC22375Akb.A03), this.A00);
                String strA0V = AbstractC10760Rg.A0V("mws_send_message_", abstractC22375Akb.A03);
                quickPerformanceLogger.markerAnnotate(729355407, AbstractC10760Rg.A0Z(strA0V, "_mqtt_state"), abstractC22375Akb.A09);
                quickPerformanceLogger.markerAnnotate(729355407, AbstractC10760Rg.A0Z(strA0V, "_chatd_state"), abstractC22375Akb.A07);
            }
        }
        return C0Es.A00;
    }
}
