package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes5.dex */
public final class AGw implements InterfaceC36431HSl, Serializable, Cloneable {
    public H09 attribution;
    public Long recipient;
    public Long sender;
    public EnumC198559Zm state;
    public C21317AGz threadKey;
    public static final C58942lE A01 = new C58942lE("recipient", (byte) 10, 1);
    public static final C58942lE A02 = new C58942lE("sender", (byte) 10, 2);
    public static final C58942lE A03 = new C58942lE("state", (byte) 8, 3);
    public static final C58942lE A00 = new C58942lE("attribution", (byte) 12, 4);
    public static final C58942lE A04 = new C58942lE("threadKey", (byte) 12, 5);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.recipient != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.recipient);
        }
        if (this.sender != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.sender);
        }
        if (this.state != null) {
            abstractC30253EFc.A0y(A03);
            EnumC198559Zm enumC198559Zm = this.state;
            abstractC30253EFc.A0w(enumC198559Zm == null ? 0 : enumC198559Zm.value);
        }
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A04);
            this.threadKey.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof AGw) {
                    AGw aGw = (AGw) obj;
                    Long l = this.recipient;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = aGw.recipient;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.sender;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = aGw.sender;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            EnumC198559Zm enumC198559Zm = this.state;
                            boolean zA1S3 = AnonymousClass001.A1S(enumC198559Zm);
                            EnumC198559Zm enumC198559Zm2 = aGw.state;
                            if (GTE.A06(enumC198559Zm, enumC198559Zm2, zA1S3, AnonymousClass001.A1S(enumC198559Zm2))) {
                                C21317AGz c21317AGz = this.threadKey;
                                boolean zA1S4 = AnonymousClass001.A1S(c21317AGz);
                                C21317AGz c21317AGz2 = aGw.threadKey;
                                if (!GTE.A05(c21317AGz, c21317AGz2, zA1S4, AnonymousClass001.A1S(c21317AGz2))) {
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.recipient, this.sender, this.state, null, this.threadKey});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
