package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8f1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C180838f1 extends C0RQ implements Function0 {
    public final /* synthetic */ long $maxPrimarySortOrderKey;
    public final /* synthetic */ long $minPrimarySortOrderKey;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ C83323tg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C180838f1(ThreadKey threadKey, C83323tg c83323tg, long j, long j2) {
        super(0);
        this.this$0 = c83323tg;
        this.$threadKey = threadKey;
        this.$minPrimarySortOrderKey = j;
        this.$maxPrimarySortOrderKey = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003b  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        C180798ex c180798exA00 = C83323tg.A00(this.this$0);
        C83323tg c83323tg = this.this$0;
        ThreadKey threadKey = this.$threadKey;
        C2S9 c2s9 = (C2S9) c83323tg.A06.A00.get();
        long j = this.$minPrimarySortOrderKey;
        long j2 = this.$maxPrimarySortOrderKey;
        C83323tg c83323tg2 = this.this$0;
        c83323tg2.A03.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317964282639628L)) {
            z = c83323tg2.A0S.get() == null;
        }
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(c2s9, 2);
        Object obj = c180798exA00.A07.get();
        C24750yX.A0C(obj);
        EnumC180808ey enumC180808ey = EnumC180808ey.A04;
        if (obj == enumC180808ey) {
            AbstractC202639jL.A00(c2s9, threadKey, null, j, false);
        }
        if (z) {
            Object obj2 = c180798exA00.A06.get();
            C24750yX.A0C(obj2);
            if (obj2 == enumC180808ey) {
                AbstractC202639jL.A00(c2s9, threadKey, null, j2, true);
            }
        }
        return C0Es.A00;
    }
}
