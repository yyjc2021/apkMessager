package p000X;

import android.os.IBinder;
import com.meta.wearable.acdc.ACDCService;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KoV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43978KoV extends C0RQ implements Function1 {
    public static final C43978KoV A00 = new C43978KoV();

    public C43978KoV() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ACDCService aCDCServiceA00 = ACDCService.Stub.A00((IBinder) obj);
        C24750yX.A0C(aCDCServiceA00);
        return aCDCServiceA00;
    }
}
