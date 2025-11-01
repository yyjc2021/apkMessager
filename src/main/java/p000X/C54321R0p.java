package p000X;

import androidx.media3.common.util.Util;
import com.google.common.collect.ByFunctionOrdering;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.NaturalOrdering;
import java.util.List;

/* renamed from: X.R0p, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54321R0p implements InterfaceC55899Rs1 {
    public static final AbstractC40221pF A02 = new ByFunctionOrdering(new C51154Ol6(5), NaturalOrdering.A02);
    public ImmutableList A00;
    public long[] A01;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55899Rs1
    public /* bridge */ /* synthetic */ List AhT(long j) {
        int iA07 = Util.A07(this.A01, j, false);
        return iA07 == -1 ? ImmutableList.m410of() : (ImmutableList) this.A00.get(iA07);
    }

    @Override // p000X.InterfaceC55899Rs1
    public long Amy(int i) {
        AbstractC116205dI.A05(AbstractC22357AkI.A1W(i, this.A00.size()));
        return this.A01[i];
    }

    @Override // p000X.InterfaceC55899Rs1
    public int Amz() {
        return this.A00.size();
    }

    @Override // p000X.InterfaceC55899Rs1
    public int B1x(long j) {
        int iA06 = Util.A06(this.A01, j, false);
        if (iA06 >= this.A00.size()) {
            return -1;
        }
        return iA06;
    }
}
