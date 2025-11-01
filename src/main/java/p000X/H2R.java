package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H2R implements InterfaceC36431HSl, Serializable, Cloneable {
    public List messageIds;
    public Boolean shouldRetainThreadIfEmpty;
    public Boolean shouldRetractNotifications;
    public C35827H3r threadKey;
    public static final C58942lE A03 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("messageIds", (byte) 15, 2);
    public static final C58942lE A01 = ECK.A0w("shouldRetainThreadIfEmpty", (byte) 2);
    public static final C58942lE A02 = ECH.A0X("shouldRetractNotifications", (byte) 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.messageIds == null) {
            throw FEj.A02(this, "Required field 'messageIds' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A03);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageIds != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.messageIds);
            Iterator it = this.messageIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.shouldRetainThreadIfEmpty != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldRetainThreadIfEmpty);
        }
        if (this.shouldRetractNotifications != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldRetractNotifications);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2R) {
                    H2R h2r = (H2R) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h2r.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        List list = this.messageIds;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = h2r.messageIds;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            Boolean bool = this.shouldRetainThreadIfEmpty;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = h2r.shouldRetainThreadIfEmpty;
                            if (GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
                                Boolean bool3 = this.shouldRetractNotifications;
                                boolean zA1S4 = AnonymousClass001.A1S(bool3);
                                Boolean bool4 = h2r.shouldRetractNotifications;
                                if (!GTE.A07(bool3, bool4, zA1S4, AnonymousClass001.A1S(bool4))) {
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
        return ECK.A07(this.threadKey, this.messageIds, this.shouldRetainThreadIfEmpty, this.shouldRetractNotifications);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
