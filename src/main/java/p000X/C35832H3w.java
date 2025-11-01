package p000X;

import java.io.Serializable;

/* renamed from: X.H3w, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35832H3w implements InterfaceC36431HSl, Serializable, Cloneable {
    public FP7 event;
    public Long livingRoomId;
    public C35827H3r threadKey;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A01 = ECF.A0z("livingRoomId", (byte) 10, 2);
    public static final C58942lE A00 = ECF.A0z("event", (byte) 8, 3);

    public static void A00(C35832H3w c35832H3w) {
        if (c35832H3w.threadKey == null) {
            throw FEj.A00(c35832H3w);
        }
        if (c35832H3w.livingRoomId == null) {
            throw FEj.A02(c35832H3w, "Required field 'livingRoomId' was not present! Struct: ");
        }
        if (c35832H3w.event == null) {
            throw FEj.A02(c35832H3w, "Required field 'event' was not present! Struct: ");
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
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A02);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.livingRoomId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.livingRoomId);
        }
        if (this.event != null) {
            abstractC30253EFc.A0y(A00);
            FP7 fp7 = this.event;
            abstractC30253EFc.A0w(fp7 == null ? 0 : fp7.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35832H3w) {
                    C35832H3w c35832H3w = (C35832H3w) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35832H3w.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.livingRoomId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35832H3w.livingRoomId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            FP7 fp7 = this.event;
                            boolean zA1S3 = AnonymousClass001.A1S(fp7);
                            FP7 fp72 = c35832H3w.event;
                            if (!GTE.A06(fp7, fp72, zA1S3, AnonymousClass001.A1S(fp72))) {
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
        return ECK.A06(this.threadKey, this.livingRoomId, this.event);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
