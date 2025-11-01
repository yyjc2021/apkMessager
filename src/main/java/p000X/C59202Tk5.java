package p000X;

import java.io.Serializable;

/* renamed from: X.Tk5 */
/* loaded from: classes11.dex */
public final class C59202Tk5 implements InterfaceC36431HSl, Serializable, Cloneable {
    public SY7 display_mode;
    public Long mtl;
    public Long timestamp;
    public static final C58942lE A02 = ECF.A0z("timestamp", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0v("mtl", (byte) 10);
    public static final C58942lE A00 = ECF.A0z("display_mode", (byte) 8, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.mtl != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.mtl);
        }
        if (this.display_mode != null) {
            abstractC30253EFc.A0y(A00);
            SY7 sy7 = this.display_mode;
            abstractC30253EFc.A0w(sy7 == null ? 0 : sy7.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59202Tk5) {
                    C59202Tk5 c59202Tk5 = (C59202Tk5) obj;
                    Long l = this.timestamp;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59202Tk5.timestamp;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.mtl;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c59202Tk5.mtl;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            SY7 sy7 = this.display_mode;
                            boolean zA1S3 = AnonymousClass001.A1S(sy7);
                            SY7 sy72 = c59202Tk5.display_mode;
                            if (!GTE.A06(sy7, sy72, zA1S3, AnonymousClass001.A1S(sy72))) {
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
        return ECK.A06(this.timestamp, this.mtl, this.display_mode);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
