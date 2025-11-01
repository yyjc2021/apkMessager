package p000X;

import android.os.SystemClock;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dwr */
/* loaded from: classes6.dex */
public final class C29698Dwr extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1526$t;
    public final long A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29698Dwr(long j, int i) {
        super(1);
        this.f1526$t = i;
        this.A00 = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws ExecutionException, InterruptedException, TimeoutException {
        switch (this.f1526$t) {
            case 0:
                List listA0x = AbstractC22355AkG.A0x(obj);
                long j = this.A00;
                for (Object obj2 : listA0x) {
                    if (((BQZ) obj2).A00 == j) {
                        return obj2;
                    }
                }
                return null;
            case 1:
                C27569Cxn c27569Cxn = (C27569Cxn) C272118f.A01(83304);
                long j2 = this.A00;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27569Cxn.A00), "messenger_active_now_contact_impression_event");
                if (c62112rgA0A.isSampled()) {
                    B01 b01 = new B01();
                    AbstractC22360AkL.A14(C2KN.A01, b01);
                    b01.A01(EnumC131656Hr.A06, "entry_point");
                    B02 b02 = new B02();
                    b02.A01(EnumC81693qi.A1t, "type");
                    B04 b04 = new B04();
                    AbstractC22358AkJ.A16(b04, j2);
                    B03 b03 = new B03();
                    b03.A01(C2KS.A06, "type");
                    b03.A02(b04, "user");
                    b03.A02(b02, "button");
                    AbstractC22362AkN.A1F(b01, b03, c62112rgA0A);
                    break;
                }
                break;
            case 2:
                Iterable iterable = (Iterable) obj;
                C24750yX.A0G(iterable, 0);
                Set setA0w = AbstractC12100Xa.A0w(iterable);
                setA0w.add(Long.valueOf(this.A00));
                return setA0w;
            case 3:
                C51764P1g c51764P1g = (C51764P1g) obj;
                C24750yX.A0G(c51764P1g, 0);
                return C53977QkE.A00(c51764P1g, TimeUnit.NANOSECONDS, this.A00);
            case 4:
            case 5:
                Future future = (Future) obj;
                C24750yX.A0G(future, 0);
                Object obj3 = future.get(this.A00 - SystemClock.elapsedRealtime(), TimeUnit.MILLISECONDS);
                C24750yX.A0C(obj3);
                return obj3;
            case 6:
                AbstractC187758sT abstractC187758sT = (AbstractC187758sT) obj;
                C24750yX.A0G(abstractC187758sT, 0);
                abstractC187758sT.A02 = this.A00;
                break;
            case 7:
                AnonymousClass813 anonymousClass813 = (AnonymousClass813) obj;
                C24750yX.A0G(anonymousClass813, 0);
                anonymousClass813.A01 = this.A00;
                break;
            default:
                int iA01 = AnonymousClass001.A01(obj);
                int iA00 = C49502Gb.A00(this.A00) / 2;
                if (iA00 > iA01 * 0.95d) {
                    iA01 = iA00;
                }
                return Integer.valueOf(iA01);
        }
        return C0Es.A00;
    }
}
