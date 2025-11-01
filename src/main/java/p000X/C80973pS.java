package p000X;

import com.google.common.base.Optional;
import java.util.zip.CRC32;

/* renamed from: X.3pS */
/* loaded from: classes3.dex */
public final class C80973pS implements C4KR {
    public final C0M4 A03 = new C271818c(16795);
    public final C0M4 A04 = new C271818c(32862);
    public final C0M4 A05 = new C271818c(16518);
    public final C0M4 A01 = new C271818c(65725);
    public final InterfaceC17960lN A02 = (InterfaceC17960lN) C272118f.A01(131160);
    public long A00 = -1;

    private void A00(long j) {
        long j2 = j / 1000;
        long j3 = this.A00;
        if (j2 > j3) {
            long j4 = j3 * 1000;
            this.A00 = j2;
            C80983pT c80983pT = (C80983pT) this.A04.get();
            C80993pU c80993pU = c80983pT.A01;
            if (c80993pU == null) {
                String str = (String) AbstractC272018e.A05(66270);
                if (str == null) {
                    c80993pU = new C80993pU(c80983pT.A00, -1L);
                } else {
                    CRC32 crc32 = new CRC32();
                    crc32.update(str.getBytes());
                    long value = crc32.getValue();
                    long j5 = c80983pT.A00;
                    c80993pU = new C80993pU(j5, value % j5);
                    c80983pT.A01 = c80993pU;
                }
            }
            long j6 = c80993pU.A00;
            if (j6 == -1 || j6 != j2 % c80993pU.A01) {
                return;
            }
            C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) this.A05.get()), C1OD.A03, C18M.A00(1403));
            if (c62112rgA00.isSampled()) {
                c62112rgA00.A6X("activity_time", Long.valueOf(j));
                c62112rgA00.A6X("last_activity_time", Long.valueOf(j4));
                c62112rgA00.A6X("last_foreground_time", Long.valueOf(((C1GO) this.A01.get()).A0c));
                Optional optionalA00 = ((C2TX) this.A03.get()).A00();
                if (optionalA00.isPresent()) {
                    c62112rgA00.A7f("pigeon_reserved_keyword_module", optionalA00.get().toString());
                }
                c62112rgA00.Beo();
            }
        }
    }

    @Override // p000X.C4KR
    public void CZK(long j) {
        A00(j);
    }

    @Override // p000X.C4KR
    public void CaX(long j) {
        A00(j);
    }
}
