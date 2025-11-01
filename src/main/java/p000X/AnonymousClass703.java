package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import kotlin.jvm.functions.Function0;

/* renamed from: X.703 */
/* loaded from: classes4.dex */
public final class AnonymousClass703 extends C0RQ implements Function0 {
    public static final AnonymousClass703 A00 = new AnonymousClass703();

    public AnonymousClass703() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        long jAxI = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) C273518x.A00(131091).A00.get())).AxI(36602931067230698L);
        for (AnonymousClass702 anonymousClass702 : AnonymousClass702.values()) {
            if (anonymousClass702.ordinal() == jAxI) {
                return anonymousClass702;
            }
        }
        return AnonymousClass702.A04;
    }
}
