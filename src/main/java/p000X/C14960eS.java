package p000X;

/* renamed from: X.0eS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14960eS implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C09100Iv c09100Iv = (C09100Iv) abstractC14600ds;
        long j = c09100Iv.rcharBytes;
        if (j != 0) {
            interfaceC14920eO.A53("rchar_bytes", j);
        }
        long j2 = c09100Iv.wcharBytes;
        if (j2 != 0) {
            interfaceC14920eO.A53("wchar_bytes", j2);
        }
        long j3 = c09100Iv.syscrCount;
        if (j3 != 0) {
            interfaceC14920eO.A53("syscr_count", j3);
        }
        long j4 = c09100Iv.syscwCount;
        if (j4 != 0) {
            interfaceC14920eO.A53("syscw_count", j4);
        }
        long j5 = c09100Iv.readBytes;
        if (j5 != 0) {
            interfaceC14920eO.A53("read_bytes", j5);
        }
        long j6 = c09100Iv.writeBytes;
        if (j6 != 0) {
            interfaceC14920eO.A53("write_bytes", j6);
        }
        long j7 = c09100Iv.cancelledWriteBytes;
        if (j7 != 0) {
            interfaceC14920eO.A53("cancelled_write_bytes", j7);
        }
        long j8 = c09100Iv.majorFaults;
        if (j8 != 0) {
            interfaceC14920eO.A53("major_faults_count", j8);
        }
        long j9 = c09100Iv.blkIoTicks;
        if (j9 != 0) {
            interfaceC14920eO.A53("blk_io_ticks", j9);
        }
    }
}
