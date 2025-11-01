package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rtc.tab.viewdata.calllogs.api.CallLog;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HGV implements Function {

    /* renamed from: $t */
    public final int f2067$t;
    public final Object A00;

    public HGV(Object obj, int i) {
        this.f2067$t = i;
        this.A00 = obj;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        switch (this.f2067$t) {
            case 1:
                C34639Gcp c34639Gcp = (C34639Gcp) this.A00;
                ThreadKey threadKey = ((CallLog) obj).A01;
                return !threadKey.A12() ? threadKey : ThreadKey.A0N(threadKey.A0x(), AbstractC22355AkG.A06(c34639Gcp.A00));
            case 2:
                return Integer.valueOf(((AtomicInteger) this.A00).getAndIncrement());
            case 3:
            default:
                return ((Function1) this.A00).invoke(obj);
            case 4:
                return new C37198HkG((IRJ) this.A00, (String) obj);
        }
    }
}
