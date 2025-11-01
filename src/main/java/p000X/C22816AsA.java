package p000X;

import androidx.savedstate.SavedStateRegistry;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AsA */
/* loaded from: classes6.dex */
public final class C22816AsA extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1016$t;
    public final Object A00;
    public final String A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22816AsA(Object obj, String str, int i, boolean z) {
        super(0);
        this.f1016$t = i;
        this.A00 = obj;
        this.A01 = str;
        this.A02 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f1016$t) {
            case 0:
                if (this.A02) {
                    SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.A00;
                    String str = this.A01;
                    C24750yX.A0G(str, 0);
                    savedStateRegistry.A01.A06(str);
                    break;
                }
                break;
            case 1:
                AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A00;
                int i = abstractC22375Akb.A04 + 1;
                abstractC22375Akb.A04 = i;
                abstractC22375Akb.A0B = true;
                if (i <= 5) {
                    QuickPerformanceLogger quickPerformanceLogger = abstractC22375Akb.A0D;
                    quickPerformanceLogger.markerPoint(729355407, AbstractC10760Rg.A0V("voip_notification_received_", i));
                    quickPerformanceLogger.markerAnnotate(729355407, AbstractC10760Rg.A0V("voip_notification_source_", abstractC22375Akb.A04), this.A01);
                    quickPerformanceLogger.markerAnnotate(729355407, AbstractC10760Rg.A0V("voip_notification_binary_", abstractC22375Akb.A04), this.A02);
                    break;
                }
                break;
            default:
                String str2 = this.A01;
                if (str2 != null) {
                    C37455Hqz.A08((C37455Hqz) this.A00, null, null, str2, null);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
