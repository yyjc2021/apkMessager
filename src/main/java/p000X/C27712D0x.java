package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.EnumMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.D0x */
/* loaded from: classes6.dex */
public final class C27712D0x {
    /* JADX WARN: Multi-variable type inference failed */
    public static final CZT A00(Context context, ThreadKey threadKey, boolean z) {
        C7B c7b;
        if (z) {
            C79 c79 = new C79();
            c79.A00 = context;
            c79.A01 = threadKey;
            c7b = c79;
        } else if (threadKey.A15()) {
            C7A c7a = new C7A();
            c7a.A00 = context;
            c7a.A02 = threadKey;
            c7a.A01 = AbstractC165607oQ.A0L();
            c7a.A03 = new EnumMap(EnumC25958CLe.class);
            c7b = c7a;
        } else {
            C7B c7b2 = new C7B();
            c7b2.A00 = context;
            c7b2.A03 = threadKey;
            c7b2.A02 = C273318u.A00(147485);
            c7b2.A01 = AbstractC165607oQ.A0L();
            c7b2.A04 = new EnumMap(EnumC25958CLe.class);
            c7b = c7b2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7b;
    }
}
