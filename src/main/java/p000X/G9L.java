package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.group.groupwarning.WarningBottomSheetFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.group.groupwarning.WarningBottomSheetParam;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G9L {
    public final C273418w A00 = C273318u.A00(67542);
    public final C273418w A01 = C273318u.A00(148069);

    public final void A00(Context context, C0X0 c0x0, ThreadSummary threadSummary, Function0 function0, boolean z) {
        AbstractC22360AkL.A1N(context, c0x0);
        if (threadSummary != null) {
            C273418w.A0G(this.A01);
            C33722FuX c33722FuX = new C33722FuX(function0);
            F0f f0f = new F0f();
            f0f.A00 = context;
            f0f.A07 = threadSummary;
            f0f.A01 = c0x0;
            f0f.A06 = c33722FuX;
            f0f.A02 = C273318u.A01(context, 100157);
            f0f.A03 = C273318u.A00(100609);
            f0f.A05 = C273318u.A00(100610);
            f0f.A04 = C273318u.A00(100608);
            CHG chg = MigBottomSheetDialogFragment.A00;
            Context context2 = f0f.A00;
            String strA0t = C18N.A0t(context2, 2132020127);
            String strA0t2 = C18N.A0t(context2, 2132020126);
            String strA0t3 = C18N.A0t(context2, 2132019312);
            String strA0t4 = C18N.A0t(context2, 2132019314);
            WarningBottomSheetParam warningBottomSheetParam = new WarningBottomSheetParam();
            warningBottomSheetParam.A03 = strA0t;
            warningBottomSheetParam.A00 = strA0t2;
            warningBottomSheetParam.A01 = strA0t3;
            warningBottomSheetParam.A02 = strA0t4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("param", warningBottomSheetParam);
            WarningBottomSheetFragment warningBottomSheetFragment = new WarningBottomSheetFragment();
            warningBottomSheetFragment.setArguments(bundleA0G);
            ((EDI) f0f).A00 = warningBottomSheetFragment;
            warningBottomSheetFragment.A00 = f0f;
            C273418w.A0G(f0f.A03);
            C273418w.A0G(f0f.A05);
            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
            EnumC32502FMu enumC32502FMuA00 = GGF.A00(threadKeyA0b);
            long jA0w = threadKeyA0b.A0w();
            C273418w.A0G(f0f.A04);
            f0f.A08 = GGE.A00(GR6.A01(threadSummary), FNA.A0J, enumC32502FMuA00, jA0w);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (z) {
                WarningBottomSheetFragment warningBottomSheetFragment2 = (WarningBottomSheetFragment) f0f.A04();
                if (C0A8.A01(c0x0)) {
                    warningBottomSheetFragment2.A0x(c0x0, "WarningBottomSheetFragment");
                    F0f f0f2 = warningBottomSheetFragment2.A00;
                    if (f0f2 != null) {
                        f0f2.A08.A03();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        function0.invoke();
    }
}
