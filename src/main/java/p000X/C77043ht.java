package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77043ht implements InterfaceC09780Mr {
    public long A00;
    public String A01;
    public String A02;
    public final InterfaceC09780Mr A03;

    public C77043ht(InterfaceC09780Mr interfaceC09780Mr) {
        this.A03 = interfaceC09780Mr;
    }

    @Override // p000X.InterfaceC09780Mr
    public void A8V(String str, long j) {
        this.A03.A8V(str, j);
    }

    @Override // p000X.InterfaceC09780Mr
    public void A8W(String str, String str2) {
        this.A03.A8W("loom_id", str2);
    }

    @Override // p000X.InterfaceC09780Mr
    public void A8X(String str, String[] strArr) {
        this.A03.A8X(str, strArr);
    }

    @Override // p000X.InterfaceC09780Mr
    public short AXC() {
        return this.A03.AXC();
    }

    @Override // p000X.InterfaceC09780Mr
    public String AZB(String str) {
        return this.A03.AZB(str);
    }

    @Override // p000X.InterfaceC09780Mr
    public AnonymousClass064 AZC() {
        return this.A03.AZC();
    }

    @Override // p000X.InterfaceC09780Mr
    public int Akm() {
        return this.A03.Akm();
    }

    @Override // p000X.InterfaceC09780Mr
    public long Akn() {
        return this.A03.Akn();
    }

    @Override // p000X.InterfaceC09780Mr
    public long Alz() {
        return this.A03.Alz();
    }

    @Override // p000X.InterfaceC09780Mr
    public int Amt() {
        return this.A03.Amt();
    }

    @Override // p000X.InterfaceC09780Mr
    public List AnV() {
        return this.A03.AnV();
    }

    @Override // p000X.InterfaceC09780Mr
    public int Atq() {
        return this.A03.Atq();
    }

    @Override // p000X.InterfaceC09780Mr
    public short AvJ() {
        return this.A03.AvJ();
    }

    @Override // p000X.InterfaceC09780Mr
    public String AvM() {
        String str = this.A01;
        return str == null ? StrictModeDI.empty : str;
    }

    @Override // p000X.InterfaceC09780Mr
    public String AvN() {
        return this.A02;
    }

    @Override // p000X.InterfaceC09780Mr
    public long AvW() {
        return TimeUnit.NANOSECONDS.toMillis(this.A00);
    }

    @Override // p000X.InterfaceC09780Mr
    public long AvX() {
        return this.A00;
    }

    @Override // p000X.InterfaceC09780Mr
    public C0EF B04() {
        return this.A03.B04();
    }

    @Override // p000X.InterfaceC09780Mr
    public long B10() {
        return this.A03.B10();
    }

    @Override // p000X.InterfaceC09780Mr
    public long B11() {
        return this.A03.B11();
    }

    @Override // p000X.InterfaceC09780Mr
    public InterfaceC14350dS B5C() {
        return this.A03.B5C();
    }

    @Override // p000X.InterfaceC09780Mr
    public C063105o B5l() {
        return this.A03.B5l();
    }

    @Override // p000X.InterfaceC09780Mr
    public C06R B6V() {
        return this.A03.B6V();
    }

    @Override // p000X.InterfaceC09780Mr
    public String BGr() {
        return this.A03.BGr();
    }

    @Override // p000X.InterfaceC09780Mr
    public List BHq() {
        return this.A03.BHq();
    }

    @Override // p000X.InterfaceC09780Mr
    public int BLs() {
        return this.A03.BLs();
    }

    @Override // p000X.InterfaceC09780Mr
    public String BLt() {
        return this.A03.BLt();
    }

    @Override // p000X.InterfaceC09780Mr
    public boolean BRB() {
        return this.A03.BRB();
    }

    @Override // p000X.InterfaceC09780Mr
    public boolean BZG(long j) {
        return this.A03.BZG(4294967296L);
    }

    @Override // p000X.InterfaceC09780Mr
    public boolean BcL() {
        return this.A03.BcL();
    }

    @Override // p000X.InterfaceC09780Mr
    public boolean BcP() {
        return this.A03.BcP();
    }

    @Override // p000X.InterfaceC09780Mr
    public int getFlags() {
        return this.A03.getFlags();
    }

    @Override // p000X.InterfaceC09780Mr
    public int getMarkerId() {
        return this.A03.getMarkerId();
    }

    @Override // p000X.InterfaceC09780Mr
    public long getTimestamp() {
        return this.A03.getTimestamp();
    }
}
