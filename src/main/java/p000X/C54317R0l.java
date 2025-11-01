package p000X;

import java.util.Collections;
import java.util.List;

/* renamed from: X.R0l, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54317R0l implements InterfaceC55899Rs1 {
    public List A00;

    @Override // p000X.InterfaceC55899Rs1
    public List AhT(long j) {
        return j >= 0 ? this.A00 : Collections.emptyList();
    }

    @Override // p000X.InterfaceC55899Rs1
    public long Amy(int i) {
        AbstractC116205dI.A05(AnonymousClass001.A1O(i));
        return 0L;
    }

    @Override // p000X.InterfaceC55899Rs1
    public int Amz() {
        return 1;
    }

    @Override // p000X.InterfaceC55899Rs1
    public int B1x(long j) {
        return j < 0 ? 0 : -1;
    }
}
