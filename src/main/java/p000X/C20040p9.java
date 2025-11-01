package p000X;

/* renamed from: X.0p9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20040p9 implements InterfaceC13230bV {
    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        long[] jArr = new long[8];
        AbstractC17930lJ.A02("/proc/self/status", jArr, C03Q.A00);
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        C19700oY.A02(AbstractC19630oQ.A0n, c19700oY, j);
        C19700oY.A02(AbstractC19630oQ.A0l, c19700oY, j2);
        C19700oY.A02(AbstractC19630oQ.A32, c19700oY, j3);
        C19700oY.A02(AbstractC19630oQ.A31, c19700oY, j4);
        C19700oY.A02(AbstractC19630oQ.A35, c19700oY, j5);
        C19700oY.A02(AbstractC19630oQ.A37, c19700oY, j6);
        C19700oY.A02(AbstractC19630oQ.A1f, c19700oY, j7);
        C19700oY.A02(AbstractC19630oQ.A3C, c19700oY, j8);
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
