package p000X;

import androidx.compose.p002ui.layout.SubcomposeSlotReusePolicy;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class TLB {
    public C58602TZa A00;
    public final SubcomposeSlotReusePolicy A01;
    public final Function2 A02;
    public final Function2 A03;
    public final Function2 A04;

    public TLB(SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.A01 = subcomposeSlotReusePolicy;
        this.A04 = new HTW(this, 6);
        this.A02 = new HTW(this, 4);
        this.A03 = new HTW(this, 5);
    }

    public TLB() {
        this(C58720TbX.A00);
    }
}
