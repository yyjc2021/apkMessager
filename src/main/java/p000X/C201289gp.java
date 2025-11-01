package p000X;

import com.google.common.base.Optional;
import java.util.Map;

/* renamed from: X.9gp */
/* loaded from: classes5.dex */
public final class C201289gp {
    public C0M4 A00;

    public final int A00() {
        Optional optionalA00 = ((C2Vc) this.A00.get()).A00();
        if (!optionalA00.isPresent()) {
            return 0;
        }
        Object obj = optionalA00.get();
        C24750yX.A0C(obj);
        return AnonymousClass001.A01(obj);
    }

    public final void A01(int i) {
        C52642Wd c52642Wd = (C52642Wd) C273418w.A0D(((C2Vc) this.A00.get()).A01);
        long j = i;
        Map map = c52642Wd.A03;
        C24750yX.A0B(map);
        AnonymousClass001.A1B("emoji_color_pref", j, map);
        C273418w.A0E(c52642Wd.A00).execute(new RunnableC21599ASx(c52642Wd, j));
    }
}
