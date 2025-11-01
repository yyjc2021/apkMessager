package p000X;

import com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.PregenerateSdpWrapper;
import com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.gen.PregenerateSdp;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aah, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21806Aah extends C0RQ implements Function1 {
    public static final C21806Aah A00 = new C21806Aah();

    public C21806Aah() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        long jA07 = AnonymousClass001.A07(obj);
        synchronized (PregenerateSdpWrapper.A01) {
            z = PregenerateSdpWrapper.A02;
        }
        int i = z ? 5 : 4;
        PregenerateSdpWrapper pregenerateSdpWrapper = new PregenerateSdpWrapper();
        pregenerateSdpWrapper.A00 = new PregenerateSdp(PregenerateSdp.initHybrid0(i, jA07));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pregenerateSdpWrapper;
    }
}
