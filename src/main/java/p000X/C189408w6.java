package p000X;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8w6 */
/* loaded from: classes5.dex */
public final class C189408w6 extends C0RQ implements Function1 {
    public final /* synthetic */ long $attachmentPk;
    public final /* synthetic */ C2JG $retryablePhotoPresent;
    public final /* synthetic */ boolean $useSubmessageRenderingStrategy;
    public final /* synthetic */ C189378w3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C189408w6(C2JG c2jg, C189378w3 c189378w3, long j, boolean z) {
        super(1);
        this.$useSubmessageRenderingStrategy = z;
        this.this$0 = c189378w3;
        this.$retryablePhotoPresent = c2jg;
        this.$attachmentPk = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z = false;
        if (!this.$useSubmessageRenderingStrategy && !((Set) this.$retryablePhotoPresent.A00()).contains(Long.valueOf(this.$attachmentPk))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
