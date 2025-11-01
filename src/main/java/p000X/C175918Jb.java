package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.8Jb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175918Jb implements InterfaceC36431HSl, Serializable, Cloneable {
    public final C8JZ moderator;
    public final C175908Ja participant;
    public static final C58942lE A01 = new C58942lE("participant", (byte) 12, 1);
    public static final C58942lE A00 = new C58942lE("moderator", (byte) 12, 2);

    public C175918Jb(C8JZ c8jz, C175908Ja c175908Ja) {
        this.participant = c175908Ja;
        this.moderator = c8jz;
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.participant != null) {
            abstractC30253EFc.A0y(A01);
            this.participant.DM3(abstractC30253EFc);
        }
        if (this.moderator != null) {
            abstractC30253EFc.A0y(A00);
            this.moderator.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C175918Jb) {
                    C175918Jb c175918Jb = (C175918Jb) obj;
                    C175908Ja c175908Ja = this.participant;
                    boolean zA1S = AnonymousClass001.A1S(c175908Ja);
                    C175908Ja c175908Ja2 = c175918Jb.participant;
                    if (GTE.A05(c175908Ja, c175908Ja2, zA1S, AnonymousClass001.A1S(c175908Ja2))) {
                        C8JZ c8jz = this.moderator;
                        boolean zA1S2 = AnonymousClass001.A1S(c8jz);
                        C8JZ c8jz2 = c175918Jb.moderator;
                        if (!GTE.A05(c8jz, c8jz2, zA1S2, AnonymousClass001.A1S(c8jz2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.participant, this.moderator});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
