package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4M implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbid;
    public C35764H1g pinnedMessage;
    public FPA pinnedMessageAction;
    public C35827H3r threadKey;
    public static final C58942lE A03 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A02 = ECK.A0v("pinnedMessage", (byte) 12);
    public static final C58942lE A01 = ECF.A0z("pinnedMessageAction", (byte) 8, 3);
    public static final C58942lE A00 = ECF.A0z("actorFbid", (byte) 10, 4);

    public static void A00(H4M h4m) {
        if (h4m.threadKey == null) {
            throw FEj.A00(h4m);
        }
        if (h4m.pinnedMessage == null) {
            throw FEj.A02(h4m, "Required field 'pinnedMessage' was not present! Struct: ");
        }
        if (h4m.pinnedMessageAction == null) {
            throw FEj.A02(h4m, "Required field 'pinnedMessageAction' was not present! Struct: ");
        }
        if (h4m.actorFbid == null) {
            throw FEj.A02(h4m, "Required field 'actorFbid' was not present! Struct: ");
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
            abstractC30253EFc.A0y(A03);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.pinnedMessage != null) {
            abstractC30253EFc.A0y(A02);
            this.pinnedMessage.DM3(abstractC30253EFc);
        }
        if (this.pinnedMessageAction != null) {
            abstractC30253EFc.A0y(A01);
            FPA fpa = this.pinnedMessageAction;
            abstractC30253EFc.A0w(fpa == null ? 0 : fpa.value);
        }
        if (this.actorFbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbid);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4M) {
                    H4M h4m = (H4M) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h4m.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        C35764H1g c35764H1g = this.pinnedMessage;
                        boolean zA1S2 = AnonymousClass001.A1S(c35764H1g);
                        C35764H1g c35764H1g2 = h4m.pinnedMessage;
                        if (GTE.A05(c35764H1g, c35764H1g2, zA1S2, AnonymousClass001.A1S(c35764H1g2))) {
                            FPA fpa = this.pinnedMessageAction;
                            boolean zA1S3 = AnonymousClass001.A1S(fpa);
                            FPA fpa2 = h4m.pinnedMessageAction;
                            if (GTE.A06(fpa, fpa2, zA1S3, AnonymousClass001.A1S(fpa2))) {
                                Long l = this.actorFbid;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = h4m.actorFbid;
                                if (!GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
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
        return ECK.A07(this.threadKey, this.pinnedMessage, this.pinnedMessageAction, this.actorFbid);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
