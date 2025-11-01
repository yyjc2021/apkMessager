package p000X;

import android.os.Parcel;
import com.facebook.mqtt.service.ipc.IMqttSubscribeListener$Stub$Proxy;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.ReG */
/* loaded from: classes10.dex */
public final class C55264ReG extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3245$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55264ReG(Object obj, Object obj2, String str, int i, long j) {
        super(0);
        this.f3245$t = i;
        this.A01 = obj;
        this.A03 = str;
        this.A02 = obj2;
        this.A00 = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f3245$t != 0) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = ((RGt) this.A02).A00;
            C142236l4 c142236l4 = (C142236l4) this.A01;
            lightweightQuickPerformanceLogger.markerAnnotate(c142236l4.A08.A00, c142236l4.A06, this.A03, this.A00);
        } else {
            IMqttSubscribeListener$Stub$Proxy iMqttSubscribeListener$Stub$Proxy = (IMqttSubscribeListener$Stub$Proxy) this.A01;
            String str = this.A03;
            byte[] bArr = (byte[]) this.A02;
            long j = this.A00;
            int iA03 = C0DX.A03(-1445684537);
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(C18M.A00(1151));
                parcelObtain.writeString(str);
                parcelObtain.writeByteArray(bArr);
                parcelObtain.writeLong(j);
                AbstractC44811L6q.A0v(iMqttSubscribeListener$Stub$Proxy.A00, parcelObtain);
                parcelObtain.recycle();
                C0DX.A09(-1106763697, iA03);
            } catch (Throwable th) {
                parcelObtain.recycle();
                C0DX.A09(-442580223, iA03);
                throw th;
            }
        }
        return C0Es.A00;
    }
}
