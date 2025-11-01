package p000X;

import android.content.Context;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26714CiN {
    public final D3X A00;

    public C26714CiN(Context context, ThreadSummary threadSummary, String str, List list) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        D3X d3x = new D3X();
        d3x.A02 = C1Y9.A02;
        d3x.A00 = -1;
        d3x.A06 = C1YE.A01;
        d3x.A01 = context;
        d3x.A05 = threadSummary;
        d3x.A07 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = d3x;
    }
}
