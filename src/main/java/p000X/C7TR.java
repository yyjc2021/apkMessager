package p000X;

import java.util.Arrays;

/* renamed from: X.7TR */
/* loaded from: classes4.dex */
public final class C7TR {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public C6LV A06;
    public Object A07;
    public Object A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C7TR c7tr = (C7TR) obj;
                if (this.A02 != c7tr.A02 || this.A03 != c7tr.A03 || this.A05 != c7tr.A05 || this.A04 != c7tr.A04 || this.A00 != c7tr.A00 || this.A01 != c7tr.A01 || !AbstractC57752iI.A00(this.A06, c7tr.A06) || !AbstractC57752iI.A00(this.A08, c7tr.A08) || !AbstractC57752iI.A00(this.A07, c7tr.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A08, Integer.valueOf(this.A02), this.A06, this.A07, Integer.valueOf(this.A03), Long.valueOf(this.A05), Long.valueOf(this.A04), Integer.valueOf(this.A00), Integer.valueOf(this.A01)});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("mediaItem=");
        sbA0k.append(this.A02);
        sbA0k.append(", period=");
        sbA0k.append(this.A03);
        sbA0k.append(", pos=");
        sbA0k.append(this.A05);
        String string = sbA0k.toString();
        int i = this.A00;
        if (i == -1) {
            return string;
        }
        StringBuilder sbA0n = AnonymousClass001.A0n(string);
        sbA0n.append(", contentPos=");
        sbA0n.append(this.A04);
        sbA0n.append(", adGroup=");
        sbA0n.append(i);
        sbA0n.append(", ad=");
        return AbstractC93734aB.A1A(sbA0n, this.A01);
    }
}
