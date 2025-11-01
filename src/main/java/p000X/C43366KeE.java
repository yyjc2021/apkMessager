package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeE */
/* loaded from: classes8.dex */
public final class C43366KeE extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $isFullSize;
    public final /* synthetic */ boolean $isListLayoutEnabled;
    public final /* synthetic */ IRK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43366KeE(IRK irk, boolean z, boolean z2) {
        super(0);
        this.this$0 = irk;
        this.$isFullSize = z;
        this.$isListLayoutEnabled = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        boolean z = this.$isFullSize;
        if (this.$isListLayoutEnabled) {
            i = MapboxConstants.ANIMATION_DURATION_SHORT;
        } else {
            i = 128;
            if (z) {
                i = 160;
            }
        }
        return Integer.valueOf(i);
    }
}
