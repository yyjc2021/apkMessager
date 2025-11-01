package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Dd1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28573Dd1 implements Runnable {
    public static final String __redex_internal_original_name = "AiBotEmbodimentFragment$onViewCreated$2";
    public final /* synthetic */ C23330B3z A00;

    public RunnableC28573Dd1(C23330B3z c23330B3z) {
        this.A00 = c23330B3z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean zA14;
        int i;
        String strA03;
        BRT brt;
        C23143Axu c23143Axu = (C23143Axu) this.A00.A0J.getValue();
        if (C24750yX.areEqual(c23143Axu.A01.get("has_started_call"), true)) {
            return;
        }
        c23143Axu.A01.set("has_started_call", true);
        if (AbstractC26254CaP.A00(((BQV) c23143Axu.A0D.getValue()).A05)) {
            return;
        }
        int i2 = C23143Axu.A00(c23143Axu).A00;
        ThreadKey threadKey = c23143Axu.A07.A00;
        if (i2 != 1) {
            if (i2 > 1) {
                zA14 = threadKey.A14();
                i = 13;
            }
            i = 2;
            EnumC28021Bz enumC28021Bz = c23143Axu.A09;
            strA03 = enumC28021Bz == null ? AbstractC70593Md.A03(enumC28021Bz) : null;
            if (strA03 == null) {
                brt = new BRT(C2ON.A0x, null, strA03, null, null, null, null, null, null, null, null, null, threadKey.A14() ? AbstractC22353AkE.A0x(threadKey) : null, null, i, false);
            } else {
                brt = null;
            }
            C23154Ay6 c23154Ay6 = c23143Axu.A0A;
            long jA0w = threadKey.A0w();
            LifecycleOwner lifecycleOwner = c23143Axu.A00;
            String strA032 = enumC28021Bz == null ? AbstractC70593Md.A03(enumC28021Bz) : null;
            C2ON c2on = c23143Axu.A02;
            C27512CwT c27512CwT = (C27512CwT) C273418w.A0D(c23143Axu.A04);
            boolean z = !C18N.A1W(C273418w.A0B(c27512CwT.A01), AbstractC22356AkH.A0a(C28061Ce.A01, C27512CwT.A02, c27512CwT.A00));
            C29011Dl1 c29011Dl1 = new C29011Dl1(c23143Axu, null, 1);
            Boolean boolValueOf = Boolean.valueOf(z);
            long j = C23154Ay6.A0k;
            C23154Ay6.A02(lifecycleOwner, c2on, brt, c23154Ay6, true, boolValueOf, null, C18O.A0e(), strA032, null, c29011Dl1, jA0w, false, false, true);
        }
        zA14 = threadKey.A14();
        i = 12;
        if (!zA14) {
            i = 2;
        }
        EnumC28021Bz enumC28021Bz2 = c23143Axu.A09;
        if (enumC28021Bz2 == null) {
        }
        if (strA03 == null) {
        }
        C23154Ay6 c23154Ay62 = c23143Axu.A0A;
        long jA0w2 = threadKey.A0w();
        LifecycleOwner lifecycleOwner2 = c23143Axu.A00;
        if (enumC28021Bz2 == null) {
        }
        C2ON c2on2 = c23143Axu.A02;
        C27512CwT c27512CwT2 = (C27512CwT) C273418w.A0D(c23143Axu.A04);
        boolean z2 = !C18N.A1W(C273418w.A0B(c27512CwT2.A01), AbstractC22356AkH.A0a(C28061Ce.A01, C27512CwT.A02, c27512CwT2.A00));
        C29011Dl1 c29011Dl12 = new C29011Dl1(c23143Axu, null, 1);
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        long j2 = C23154Ay6.A0k;
        C23154Ay6.A02(lifecycleOwner2, c2on2, brt, c23154Ay62, true, boolValueOf2, null, C18O.A0e(), strA032, null, c29011Dl12, jA0w2, false, false, true);
    }
}
