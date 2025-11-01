package p000X;

import java.io.IOException;
import java.util.Locale;

/* renamed from: X.4ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103084ro implements InterfaceC50857OfT {
    public final InterfaceC165557oC A00;

    public C103084ro(InterfaceC165557oC interfaceC165557oC) {
        C24750yX.A0G(interfaceC165557oC, 1);
        this.A00 = interfaceC165557oC;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
    
        if (r2.equals(r0) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        if (r2.equals("PRA") != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        r1 = new p000X.C103094rp(r4, r6);
        r1.A02 = new int[0];
        r1.A03 = new long[0];
        r1.A01 = new double[0];
        r1.A04 = new java.lang.String[0];
        r1.A05 = new byte[0][];
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        return r1;
     */
    @Override // p000X.InterfaceC50857OfT
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C79E CiQ(final String str) {
        C24750yX.A0G(str, 0);
        final InterfaceC165557oC interfaceC165557oC = this.A00;
        String string = AbstractC18130li.A0A(str).toString();
        if (string.length() >= 3) {
            String strSubstring = string.substring(0, 3);
            C24750yX.A0C(strSubstring);
            String upperCase = strSubstring.toUpperCase(Locale.ROOT);
            C24750yX.A0C(upperCase);
            int iHashCode = upperCase.hashCode();
            if (iHashCode != 79487) {
                if (iHashCode != 81978) {
                    String str2 = iHashCode == 85954 ? "WIT" : "SEL";
                }
            }
        }
        return new C79E(interfaceC165557oC, str) { // from class: X.4rv
            public final InterfaceC165227nZ A00;

            {
                super(interfaceC165557oC, str);
                this.A00 = interfaceC165557oC.AH5(str);
            }

            @Override // p000X.InterfaceC44831L7o
            public void ABk(int i, byte[] bArr) {
                C24750yX.A0G(bArr, 1);
                if (super.A00) {
                    A02();
                }
                this.A00.ABk(i, bArr);
            }

            @Override // p000X.InterfaceC44831L7o
            public void ABm(int i, double d) {
                A02();
                this.A00.ABm(i, d);
            }

            @Override // p000X.InterfaceC44831L7o
            public void ABr(int i, long j) {
                if (super.A00) {
                    A02();
                }
                this.A00.ABr(i, j);
            }

            @Override // p000X.InterfaceC44831L7o
            public void ABs(int i) {
                A02();
                this.A00.ABs(i);
            }

            @Override // p000X.InterfaceC44831L7o
            public void ABy(int i, String str3) {
                C24750yX.A0G(str3, 1);
                if (super.A00) {
                    A02();
                }
                this.A00.ABw(i, str3);
            }

            @Override // p000X.InterfaceC44831L7o
            public String BIV(int i) {
                A02();
                AbstractC103134ru.A01("no row");
                throw C0RU.createAndThrow();
            }

            @Override // p000X.InterfaceC44831L7o
            public boolean DD4() {
                if (super.A00) {
                    A02();
                }
                this.A00.ASU();
                return false;
            }

            @Override // p000X.InterfaceC44831L7o, java.lang.AutoCloseable
            public void close() throws IOException {
                this.A00.close();
                super.A00 = true;
            }

            @Override // p000X.InterfaceC44831L7o
            public byte[] getBlob(int i) {
                A02();
                AbstractC103134ru.A01("no row");
                throw C0RU.createAndThrow();
            }

            @Override // p000X.InterfaceC44831L7o
            public int getColumnCount() {
                A02();
                return 0;
            }

            @Override // p000X.InterfaceC44831L7o
            public String getColumnName(int i) {
                A02();
                AbstractC103134ru.A01("no row");
                throw C0RU.createAndThrow();
            }

            @Override // p000X.InterfaceC44831L7o
            public double getDouble(int i) {
                A02();
                AbstractC103134ru.A01("no row");
                throw C0RU.createAndThrow();
            }

            @Override // p000X.InterfaceC44831L7o
            public long getLong(int i) {
                A02();
                AbstractC103134ru.A01("no row");
                throw C0RU.createAndThrow();
            }

            @Override // p000X.InterfaceC44831L7o
            public boolean isNull(int i) {
                A02();
                AbstractC103134ru.A01("no row");
                throw C0RU.createAndThrow();
            }

            @Override // p000X.InterfaceC44831L7o
            public void reset() {
            }
        };
    }

    @Override // p000X.InterfaceC50857OfT, java.lang.AutoCloseable
    public void close() throws IOException {
        this.A00.close();
    }
}
