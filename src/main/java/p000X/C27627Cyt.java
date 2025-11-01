package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Cyt */
/* loaded from: classes6.dex */
public final class C27627Cyt {
    public Long A00;
    public final C273418w A01 = AbstractC22354AkF.A0B();

    @NeverInline
    public final void A00(String str) {
        Long l = this.A00;
        if (l != null) {
            AbstractC22360AkL.A1C(this.A01, str, l.longValue());
        }
    }

    public final void A01(String str, long j) {
        Long l = this.A00;
        if (l != null) {
            AbstractC93744aC.A0O(this.A01).flowAnnotate(l.longValue(), str, j);
        }
    }

    public final void A02(String str, String str2) {
        Long l = this.A00;
        if (l != null) {
            AbstractC93744aC.A0O(this.A01).flowAnnotate(l.longValue(), str, str2);
        }
    }
}
