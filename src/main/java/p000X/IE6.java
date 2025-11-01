package p000X;

import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IE6 extends AbstractC37843Hyi {

    /* renamed from: $t */
    public final int f2240$t;
    public final Object A00;

    public IE6(Object obj, int i) {
        this.f2240$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        switch (this.f2240$t) {
            case 0:
                C38272IEf.A03((C38272IEf) this.A00);
                break;
            case 1:
                C18960nH.A0E(KD9.__redex_internal_original_name, "Failed to load gallery image");
                break;
            case 2:
                C37116Hin c37116Hin = (C37116Hin) this.A00;
                CallerContext callerContext = C37116Hin.A05;
                C273418w.A06(c37116Hin.A03).DBR(C37116Hin.A05.A0G(), "Failed to fetch profile photo");
                break;
            default:
                ((Function1) this.A00).invoke(null);
                break;
        }
    }
}
