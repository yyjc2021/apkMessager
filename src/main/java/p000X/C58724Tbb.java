package p000X;

/* renamed from: X.Tbb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58724Tbb implements UAV {
    @Override // p000X.UAV
    public void AF1(C59767TxJ c59767TxJ, C58734Tbl c58734Tbl, int i, long j, boolean z) {
        c58734Tbl.A0Y(c59767TxJ, j, z);
    }

    @Override // p000X.UAV
    public int AS2() {
        return 8;
    }

    @Override // p000X.UAV
    public boolean BUR(AbstractC58722TbZ abstractC58722TbZ) {
        return false;
    }

    @Override // p000X.UAV
    public boolean D7x(C58734Tbl c58734Tbl) {
        C59567Tsa c59567TsaBCx = c58734Tbl.BCx();
        boolean z = false;
        if (c59567TsaBCx != null && c59567TsaBCx.A00) {
            z = true;
        }
        return !z;
    }
}
