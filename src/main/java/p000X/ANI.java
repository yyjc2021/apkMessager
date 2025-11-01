package p000X;

import android.net.Uri;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANI implements InterfaceC165467o1 {
    public final EnumC149266xR A00;
    public final C7qC A01;

    @NeverInline
    public ANI(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A01 = new C7qC(threadKey);
        this.A00 = EnumC149266xR.A0P;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C130906Du c130906DuA00;
        Uri uri;
        C24750yX.A0J(c1gb, interfaceC21908AcS);
        if (!this.A01.BZY(interfaceC21908AcS, i) || (c130906DuA00 = AbstractC202729jU.A00(interfaceC21908AcS)) == null || (uri = c130906DuA00.A00) == null) {
            return c1gb;
        }
        C195479Ju c195479Ju = new C195479Ju();
        c195479Ju.A01 = c1gb;
        c195479Ju.A00 = uri;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195479Ju;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
