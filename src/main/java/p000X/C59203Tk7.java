package p000X;

import java.io.Serializable;

/* renamed from: X.Tk7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59203Tk7 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer length;
    public String mid;
    public Integer offset;
    public static final C58942lE A01 = ECF.A0z("mid", (byte) 11, 1);
    public static final C58942lE A02 = ECF.A0z("offset", (byte) 8, 2);
    public static final C58942lE A00 = ECK.A0w("length", (byte) 8);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.mid != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.mid);
        }
        if (this.offset != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.offset);
        }
        if (this.length != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.length);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59203Tk7) {
                    C59203Tk7 c59203Tk7 = (C59203Tk7) obj;
                    String str = this.mid;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c59203Tk7.mid;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Integer num = this.offset;
                        boolean zA1S2 = AnonymousClass001.A1S(num);
                        Integer num2 = c59203Tk7.offset;
                        if (GTE.A0A(num, num2, zA1S2, AnonymousClass001.A1S(num2))) {
                            Integer num3 = this.length;
                            boolean zA1S3 = AnonymousClass001.A1S(num3);
                            Integer num4 = c59203Tk7.length;
                            if (!GTE.A0A(num3, num4, zA1S3, AnonymousClass001.A1S(num4))) {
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
        return ECK.A06(this.mid, this.offset, this.length);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
