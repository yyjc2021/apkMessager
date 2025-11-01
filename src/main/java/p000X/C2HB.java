package p000X;

import com.facebook.litho.ComponentsSystrace;
import com.facebook.rendercore.RenderTreeNode;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;

@Deprecated(message = "Marked for removal; check out D4182567 for context. ")
/* renamed from: X.2HB */
/* loaded from: classes2.dex */
public final class C2HB implements C4KX, InterfaceC88704Bn {
    public static final AtomicInteger A0G = new AtomicInteger(1);
    public C2IT A00;
    public C2IT A01;
    public InterfaceC44614KzY A02;
    public List A03;
    public boolean A04;
    public boolean A05;
    public C2IB A06;
    public final int A07;
    public final int A08;
    public final C2I8 A09;
    public final C2G5 A0A;
    public final C2GT A0B;
    public final C20H A0C;
    public final InterfaceC88734Bq A0D = ComponentsSystrace.A00;
    public final Map A0E;
    public final boolean A0F;

    public C2HB(C2I8 c2i8, C2G5 c2g5, C20H c20h, Map map, int i, int i2, boolean z) {
        this.A0A = c2g5;
        this.A08 = i;
        this.A0C = c20h;
        this.A07 = i2;
        this.A0F = z;
        this.A0E = map;
        this.A09 = c2i8;
        this.A0B = C2GS.A03(c2g5.A03);
        this.A03 = c2i8.A0E;
        this.A02 = c2i8.A0C;
    }

    public int A00(long j) {
        Object objA07 = this.A09.A06.A07(-1, j);
        if (objA07 != null) {
            return ((Number) objA07).intValue();
        }
        throw AnonymousClass001.A0O();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C2IB A01() {
        C2IB c2ib = this.A06;
        if (c2ib != null) {
            return c2ib;
        }
        C2I8 c2i8 = this.A09;
        List list = c2i8.A0H;
        RenderTreeNode renderTreeNode = (RenderTreeNode) list.get(0);
        long jA0M = renderTreeNode.A07.A0M();
        if (jA0M != 0) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0W("Root render unit has invalid id ", jA0M));
        }
        int size = list.size();
        RenderTreeNode[] renderTreeNodeArr = new RenderTreeNode[size];
        for (int i = 0; i < size; i++) {
            renderTreeNodeArr[i] = list.get(i);
        }
        AnonymousClass033 anonymousClass033 = c2i8.A06;
        long j = c2i8.A04;
        int i2 = this.A07;
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        C2IB c2ib2 = new C2IB(anonymousClass033, renderTreeNode, null, null, renderTreeNodeArr, i2, j);
        this.A06 = c2ib2;
        return c2ib2;
    }

    public RenderTreeNode A02(int i) {
        return (RenderTreeNode) this.A09.A0H.get(i);
    }

    public final boolean A03(int i, int i2) {
        C2I8 c2i8 = this.A09;
        long j = c2i8.A04;
        return C2I9.A00(AbstractC49512Gc.A03(j), i, c2i8.A03) && C2I9.A00(AbstractC49512Gc.A02(j), i2, c2i8.A00);
    }

    @Override // p000X.C4KX
    public Set B9g() {
        return this.A09.A0Q;
    }

    @Override // p000X.C4KX
    public List BOG() {
        return this.A09.A0J;
    }

    @Override // p000X.InterfaceC88704Bn
    public boolean BZo() {
        return false;
    }

    @Override // p000X.C4KX
    public boolean BaI() {
        return this.A05;
    }
}
