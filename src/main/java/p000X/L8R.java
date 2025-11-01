package p000X;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes9.dex */
public abstract class L8R implements C4H3, InterfaceC161947hw {
    public final C60212oG A00;
    public final InterfaceC76643fi A01;
    public final C0NH A02;
    public final InterfaceC17960lN A03;
    public final Object A04 = AnonymousClass001.A0S();
    public final ConcurrentMap A05 = new ConcurrentHashMap();
    public final C48992Ea A06;
    public final C48992Ea A07;
    public final InterfaceC89704Gj A08;
    public final AnonymousClass456 A09;
    public final C122355pR A0A;
    public final InterfaceC161567hK A0B;
    public final String A0C;

    public L8R(C2EZ c2ez, C60212oG c60212oG, InterfaceC89704Gj interfaceC89704Gj, InterfaceC76643fi interfaceC76643fi, C0NH c0nh, AnonymousClass456 anonymousClass456, InterfaceC17960lN interfaceC17960lN, C122355pR c122355pR, InterfaceC161567hK interfaceC161567hK) {
        this.A03 = interfaceC17960lN;
        this.A02 = c0nh;
        this.A0C = c122355pR.A00;
        this.A08 = interfaceC89704Gj;
        this.A01 = interfaceC76643fi;
        this.A0B = interfaceC161567hK;
        this.A0A = c122355pR;
        this.A07 = c2ez.A00(AbstractC10760Rg.A0Z(c122355pR.A01, "_overall"));
        this.A06 = c2ez.A00(AbstractC10760Rg.A0Z(c122355pR.A01, "_disk"));
        this.A00 = c60212oG;
        this.A09 = anonymousClass456;
    }

    public InterfaceC76133eY A00(MZ9 mz9, final InputStream inputStream) {
        return this.A01.BUE(mz9.A00(), new InterfaceC75553dF() { // from class: X.2wA
            @Override // p000X.InterfaceC75553dF
            public void DM5(OutputStream outputStream) throws IOException {
                C0DY.A00(inputStream, outputStream);
            }
        });
    }

    public boolean A01(MZ9 mz9) {
        return this.A01.BRV(mz9.A00());
    }

    @Override // p000X.C4H3
    public void AG0() {
        this.A01.AFG();
    }

    @Override // p000X.InterfaceC161947hw
    public C2R7 AVk(String str, long j) {
        C2R7 c2r7A0H = ECF.A0H("media_cache_size");
        String str2 = this.A0C;
        String strA0Z = AbstractC10760Rg.A0Z(str2, "_memory_cache_size");
        synchronized (this.A04) {
        }
        c2r7A0H.A0C(strA0Z, 0);
        c2r7A0H.A0C(AbstractC10760Rg.A0Z(str2, "_memory_cache_count"), 0);
        c2r7A0H.A0D(AbstractC10760Rg.A0Z(str2, "_file_cache_size"), this.A01.BEF());
        return c2r7A0H;
    }
}
