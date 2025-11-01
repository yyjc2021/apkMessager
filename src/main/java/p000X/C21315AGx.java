package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.AGx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21315AGx implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long creatorId;
    public EnumC198529Zj event;
    public Long gameId;
    public Boolean isEligible;
    public Long matchId;
    public EnumC198539Zk matchStatus;
    public static final C58942lE A04 = new C58942lE("matchId", (byte) 10, 1);
    public static final C58942lE A01 = new C58942lE("event", (byte) 8, 2);
    public static final C58942lE A03 = new C58942lE("isEligible", (byte) 2, 3);
    public static final C58942lE A02 = new C58942lE("gameId", (byte) 10, 4);
    public static final C58942lE A00 = new C58942lE("creatorId", (byte) 10, 5);
    public static final C58942lE A05 = new C58942lE("matchStatus", (byte) 8, 6);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.matchId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.matchId);
        }
        if (this.event != null) {
            abstractC30253EFc.A0y(A01);
            EnumC198529Zj enumC198529Zj = this.event;
            abstractC30253EFc.A0w(enumC198529Zj == null ? 0 : enumC198529Zj.value);
        }
        if (this.isEligible != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A14(this.isEligible.booleanValue());
        }
        if (this.gameId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.gameId);
        }
        if (this.creatorId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.creatorId);
        }
        if (this.matchStatus != null) {
            abstractC30253EFc.A0y(A05);
            EnumC198539Zk enumC198539Zk = this.matchStatus;
            abstractC30253EFc.A0w(enumC198539Zk != null ? enumC198539Zk.value : 0);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C21315AGx) {
                    C21315AGx c21315AGx = (C21315AGx) obj;
                    Long l = this.matchId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c21315AGx.matchId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        EnumC198529Zj enumC198529Zj = this.event;
                        boolean zA1S2 = AnonymousClass001.A1S(enumC198529Zj);
                        EnumC198529Zj enumC198529Zj2 = c21315AGx.event;
                        if (GTE.A06(enumC198529Zj, enumC198529Zj2, zA1S2, AnonymousClass001.A1S(enumC198529Zj2))) {
                            Boolean bool = this.isEligible;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = c21315AGx.isEligible;
                            if (GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
                                Long l3 = this.gameId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = c21315AGx.gameId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    Long l5 = this.creatorId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l5);
                                    Long l6 = c21315AGx.creatorId;
                                    if (GTE.A0B(l5, l6, zA1S5, AnonymousClass001.A1S(l6))) {
                                        EnumC198539Zk enumC198539Zk = this.matchStatus;
                                        boolean zA1S6 = AnonymousClass001.A1S(enumC198539Zk);
                                        EnumC198539Zk enumC198539Zk2 = c21315AGx.matchStatus;
                                        if (!GTE.A06(enumC198539Zk, enumC198539Zk2, zA1S6, AnonymousClass001.A1S(enumC198539Zk2))) {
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
        return Arrays.deepHashCode(new Object[]{this.matchId, this.event, this.isEligible, this.gameId, this.creatorId, this.matchStatus});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
