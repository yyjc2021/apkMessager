package p000X;

import com.facebook.fury.context.ReqContext;
import java.util.Arrays;
import java.util.EnumSet;

/* renamed from: X.24q */
/* loaded from: classes2.dex */
public final class C469424q {
    public final int A00;
    public final C468524g A01;
    public final ReqContext A02;
    public final Runnable A03;
    public final String A04;
    public final String A05;
    public final EnumSet A06;

    public C469424q(C468724i c468724i) {
        this.A04 = c468724i.A04;
        EnumSet enumSetNoneOf = c468724i.A06;
        enumSetNoneOf = enumSetNoneOf == null ? EnumSet.noneOf(AnonymousClass244.class) : enumSetNoneOf;
        this.A06 = enumSetNoneOf;
        enumSetNoneOf.add(c468724i.A07 ? AnonymousClass244.A06 : AnonymousClass244.A0B);
        this.A01 = c468724i.A00;
        this.A02 = c468724i.A01;
        this.A05 = c468724i.A05;
        Integer num = c468724i.A02;
        this.A00 = num != null ? num.intValue() : AbstractC105574xT.A00.getAndIncrement();
        this.A03 = c468724i.A03;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RunnableJob{jobId[");
        sbA0k.append(this.A00);
        sbA0k.append("] desc[");
        sbA0k.append(this.A04);
        sbA0k.append("] group[");
        sbA0k.append(this.A05);
        sbA0k.append("] deps[");
        sbA0k.append(Arrays.toString((int[]) null));
        sbA0k.append("] hints[");
        sbA0k.append(this.A06);
        return AnonymousClass001.A0e("]}", sbA0k);
    }
}
