package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H2n, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35797H2n implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long daysInStreak;
    public List emoji_list;
    public Long expiration_imminent;
    public Long streak_begin_timestamp;
    public Long streak_reciprocation_timestamp;
    public C35827H3r threadKey;
    public static final C58942lE A05 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("daysInStreak", (byte) 10, 2);
    public static final C58942lE A04 = ECK.A0w("streak_reciprocation_timestamp", (byte) 10);
    public static final C58942lE A03 = ECH.A0X("streak_begin_timestamp", (byte) 10);
    public static final C58942lE A02 = ECH.A0Y("expiration_imminent", (byte) 10);
    public static final C58942lE A01 = ECF.A0z("emoji_list", (byte) 15, 6);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A01(this, "Required field 'threadKey' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A05);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.daysInStreak != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.daysInStreak);
        }
        if (this.streak_reciprocation_timestamp != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.streak_reciprocation_timestamp);
        }
        if (this.streak_begin_timestamp != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.streak_begin_timestamp);
        }
        if (this.expiration_imminent != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.expiration_imminent);
        }
        if (this.emoji_list != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.emoji_list);
            Iterator it = this.emoji_list.iterator();
            while (it.hasNext()) {
                ((H24) it.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35797H2n) {
                    C35797H2n c35797H2n = (C35797H2n) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35797H2n.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.daysInStreak;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35797H2n.daysInStreak;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Long l3 = this.streak_reciprocation_timestamp;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c35797H2n.streak_reciprocation_timestamp;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                Long l5 = this.streak_begin_timestamp;
                                boolean zA1S4 = AnonymousClass001.A1S(l5);
                                Long l6 = c35797H2n.streak_begin_timestamp;
                                if (GTE.A0B(l5, l6, zA1S4, AnonymousClass001.A1S(l6))) {
                                    Long l7 = this.expiration_imminent;
                                    boolean zA1S5 = AnonymousClass001.A1S(l7);
                                    Long l8 = c35797H2n.expiration_imminent;
                                    if (GTE.A0B(l7, l8, zA1S5, AnonymousClass001.A1S(l8))) {
                                        List list = this.emoji_list;
                                        boolean zA1S6 = AnonymousClass001.A1S(list);
                                        List list2 = c35797H2n.emoji_list;
                                        if (!GTE.A0E(list, list2, zA1S6, AnonymousClass001.A1S(list2))) {
                                        }
                                    }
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.daysInStreak, this.streak_reciprocation_timestamp, this.streak_begin_timestamp, this.expiration_imminent, this.emoji_list});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
