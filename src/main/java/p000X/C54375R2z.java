package p000X;

import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.R2z, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54375R2z implements InterfaceC55635Rlx {
    public final /* synthetic */ int A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ boolean A02;

    public C54375R2z(List list, int i, boolean z) {
        this.A01 = list;
        this.A00 = i;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC55635Rlx
    public final boolean BWs(long j) {
        C53906QiN c53906QiN = (C53906QiN) this.A01.get(this.A00);
        if (c53906QiN != null) {
            return c53906QiN.A00.A05(TimeUnit.MICROSECONDS, j, this.A02);
        }
        throw AnonymousClass001.A0P("timeline effect should not be null.");
    }
}
