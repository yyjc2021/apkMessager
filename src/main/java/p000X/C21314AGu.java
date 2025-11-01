package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.AGu */
/* loaded from: classes5.dex */
public final class C21314AGu implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long appId;
    public Long creatorId;
    public Long matchId;
    public EnumC198539Zk matchStatus;
    public List participants;
    public static final C58942lE A02 = new C58942lE("matchId", (byte) 10, 1);
    public static final C58942lE A00 = new C58942lE("appId", (byte) 10, 2);
    public static final C58942lE A03 = new C58942lE("matchStatus", (byte) 8, 3);
    public static final C58942lE A04 = new C58942lE("participants", (byte) 15, 4);
    public static final C58942lE A01 = new C58942lE("creatorId", (byte) 10, 5);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.matchId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.matchId);
        }
        if (this.appId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.appId);
        }
        if (this.matchStatus != null) {
            abstractC30253EFc.A0y(A03);
            EnumC198539Zk enumC198539Zk = this.matchStatus;
            abstractC30253EFc.A0w(enumC198539Zk == null ? 0 : enumC198539Zk.value);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A0z(new C83453u7(this.participants.size(), (byte) 12));
            Iterator it = this.participants.iterator();
            while (it.hasNext()) {
                ((C21311AGr) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.creatorId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.creatorId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C21314AGu) {
                    C21314AGu c21314AGu = (C21314AGu) obj;
                    Long l = this.matchId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c21314AGu.matchId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.appId;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c21314AGu.appId;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            EnumC198539Zk enumC198539Zk = this.matchStatus;
                            boolean zA1S3 = AnonymousClass001.A1S(enumC198539Zk);
                            EnumC198539Zk enumC198539Zk2 = c21314AGu.matchStatus;
                            if (GTE.A06(enumC198539Zk, enumC198539Zk2, zA1S3, AnonymousClass001.A1S(enumC198539Zk2))) {
                                List list = this.participants;
                                boolean zA1S4 = AnonymousClass001.A1S(list);
                                List list2 = c21314AGu.participants;
                                if (GTE.A0E(list, list2, zA1S4, AnonymousClass001.A1S(list2))) {
                                    Long l5 = this.creatorId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l5);
                                    Long l6 = c21314AGu.creatorId;
                                    if (!GTE.A0B(l5, l6, zA1S5, AnonymousClass001.A1S(l6))) {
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
        return Arrays.deepHashCode(new Object[]{this.matchId, this.appId, this.matchStatus, this.participants, this.creatorId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
