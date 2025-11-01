package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnT */
/* loaded from: classes6.dex */
public final class C29120DnT extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1493$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29120DnT(int i, int i2, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.f1493$t = i2;
        this.A05 = obj;
        this.A03 = obj2;
        this.A04 = obj3;
        this.A01 = j;
        this.A00 = i;
        this.A02 = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet;
        Bundle bundleA0G;
        if (this.f1493$t != 0) {
            C38502INv c38502INv = (C38502INv) this.A05;
            if (c38502INv.A02 == null || !AbstractC165627oS.A1Y((C2JG) this.A03)) {
                return null;
            }
            C41744Jmp c41744Jmp = (C41744Jmp) this.A02;
            C479229a c479229a = (C479229a) this.A04;
            JHT.A00(c479229a.A06, c41744Jmp, c38502INv.A03, new C29714Dx7(10, this.A01, c479229a, c38502INv), 0.0f, this.A00, 0, 81, false);
            return null;
        }
        C0X0 c0x0 = (C0X0) this.A03;
        ThreadKey threadKey = (ThreadKey) this.A04;
        long j = this.A01;
        int i = this.A00;
        long j2 = ((EnumC170457xd) this.A02).loggingEntrypoint;
        boolean zA15 = threadKey.A15();
        CHG chg = MigBottomSheetDialogFragment.A00;
        if (zA15) {
            C24750yX.A0G(c0x0, 0);
            metaAiThreadSummaryBottomSheet = new MetaAiThreadSummaryBottomSheet();
            bundleA0G = C18N.A0G();
            bundleA0G.putLong("THREAD_ID_ARG", threadKey.A04);
            bundleA0G.putParcelable("THREAD_KEY", threadKey);
            bundleA0G.putLong("ENTRY_POINT_TYPE_ARG", j2);
            bundleA0G.putLong("UNREAD_TIMESTAMP_MS_ARG", j);
            bundleA0G.putLong("THREAD_TYPE_ARG", C140686i6.A00.A02(threadKey));
            bundleA0G.putInt("UNREAD_MESSAGES_COUNT_ARG", i);
        } else {
            zA15 = false;
            C24750yX.A0G(c0x0, 0);
            metaAiThreadSummaryBottomSheet = new MetaAiThreadSummaryBottomSheet();
            bundleA0G = C18N.A0G();
            bundleA0G.putLong("THREAD_ID_ARG", threadKey.A04);
            bundleA0G.putParcelable("THREAD_KEY", threadKey);
            bundleA0G.putDouble("START_TIMESTAMP_MS_ARG", j);
            bundleA0G.putLong("ENTRY_POINT_TYPE_ARG", j2);
            bundleA0G.putLong("THREAD_TYPE_ARG", C140686i6.A00.A02(threadKey));
        }
        bundleA0G.putBoolean("IS_E2EE_ARG", zA15);
        metaAiThreadSummaryBottomSheet.setArguments(bundleA0G);
        if (!c0x0.A1S() && !c0x0.A0B) {
            metaAiThreadSummaryBottomSheet.A0x(c0x0, AbstractC76793hO.A00(316));
        }
        return C0Es.A00;
    }
}
