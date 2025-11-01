package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4L implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("actorFbId", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A11("emoji", HIL.A00(7), (byte) 11);
    public static final C58942lE A02 = ECK.A0w("timestamp", (byte) 10);
    public static final C58942lE A03 = ECF.A0z("ttl", (byte) 8, 4);
    public Long actorFbId;
    public String emoji;
    public Long timestamp;
    public EnumC182298hz ttl;

    public static void A00(H4L h4l) {
        if (h4l.actorFbId == null) {
            throw FEj.A02(h4l, "Required field 'actorFbId' was not present! Struct: ");
        }
        if (h4l.emoji == null) {
            throw FEj.A02(h4l, "Required field 'emoji' was not present! Struct: ");
        }
        if (h4l.timestamp == null) {
            throw FEj.A02(h4l, "Required field 'timestamp' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.emoji != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.emoji);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.ttl != null) {
            abstractC30253EFc.A0y(A03);
            EnumC182298hz enumC182298hz = this.ttl;
            abstractC30253EFc.A0w(enumC182298hz == null ? 0 : enumC182298hz.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4L) {
                    H4L h4l = (H4L) obj;
                    Long l = this.actorFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h4l.actorFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.emoji;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h4l.emoji;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l3 = this.timestamp;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = h4l.timestamp;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                EnumC182298hz enumC182298hz = this.ttl;
                                boolean zA1S4 = AnonymousClass001.A1S(enumC182298hz);
                                EnumC182298hz enumC182298hz2 = h4l.ttl;
                                if (!GTE.A06(enumC182298hz, enumC182298hz2, zA1S4, AnonymousClass001.A1S(enumC182298hz2))) {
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
        return ECK.A07(this.actorFbId, this.emoji, this.timestamp, this.ttl);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
