package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.QYb */
/* loaded from: classes10.dex */
public final class C53700QYb {
    public static final ThreadLocal A03 = new ThreadLocal();
    public int A00;
    public C52573Ppg A01;
    public volatile int A02;

    public static C51404Osb A00(C53700QYb c53700QYb) {
        short s;
        ThreadLocal threadLocal = A03;
        C51404Osb c51404Osb = (C51404Osb) threadLocal.get();
        if (c51404Osb == null) {
            c51404Osb = new C51404Osb();
            threadLocal.set(c51404Osb);
        }
        C51405Osc c51405Osc = c53700QYb.A01.A02;
        int i = c53700QYb.A00;
        int iA02 = c51405Osc.A02(6);
        if (iA02 != 0) {
            int i2 = iA02 + c51405Osc.A00;
            int i3 = i2 + c51405Osc.A04.getInt(i2) + 4 + (i * 4);
            int i4 = i3 + c51405Osc.A04.getInt(i3);
            ByteBuffer byteBuffer = c51405Osc.A04;
            c51404Osb.A04 = byteBuffer;
            if (byteBuffer != null) {
                c51404Osb.A00 = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                c51404Osb.A02 = i5;
                s = c51404Osb.A04.getShort(i5);
            } else {
                s = 0;
                c51404Osb.A00 = 0;
                c51404Osb.A02 = 0;
            }
            c51404Osb.A01 = s;
        }
        return c51404Osb;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.toString());
        sbA0k.append(", id:");
        C51404Osb c51404OsbA00 = A00(this);
        int iA02 = c51404OsbA00.A02(4);
        C18N.A1Q(sbA0k, iA02 != 0 ? c51404OsbA00.A04.getInt(iA02 + c51404OsbA00.A00) : 0);
        sbA0k.append(", codepoints:");
        C51404Osb c51404OsbA002 = A00(this);
        int iA022 = c51404OsbA002.A02(16);
        if (iA022 != 0) {
            int iA00 = AbstractC53895QiB.A00(c51404OsbA002, iA022);
            for (int i = 0; i < iA00; i++) {
                C18N.A1Q(sbA0k, AbstractC53895QiB.A01(A00(this), i));
                sbA0k.append(" ");
            }
        }
        return sbA0k.toString();
    }
}
