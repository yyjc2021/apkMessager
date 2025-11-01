package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Set;

/* renamed from: X.AGt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21313AGt implements InterfaceC36431HSl, Serializable, Cloneable {
    public Set action_capabilities_as_moderator;
    public Set action_capabilities_as_participant;
    public Set conference_capabilities_as_moderator;
    public Boolean is_moderator;
    public static final C58942lE A03 = new C58942lE("is_moderator", (byte) 2, 1);
    public static final C58942lE A00 = new C58942lE("action_capabilities_as_moderator", (byte) 14, 2);
    public static final C58942lE A01 = new C58942lE("action_capabilities_as_participant", (byte) 14, 3);
    public static final C58942lE A02 = new C58942lE("conference_capabilities_as_moderator", (byte) 14, 4);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.is_moderator != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A14(this.is_moderator.booleanValue());
        }
        if (this.action_capabilities_as_moderator != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A11(new C8NL(this.action_capabilities_as_moderator.size(), (byte) 8));
            for (EnumC198569Zn enumC198569Zn : this.action_capabilities_as_moderator) {
                abstractC30253EFc.A0w(enumC198569Zn == null ? 0 : enumC198569Zn.value);
            }
        }
        if (this.action_capabilities_as_participant != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A11(new C8NL(this.action_capabilities_as_participant.size(), (byte) 8));
            for (EnumC198569Zn enumC198569Zn2 : this.action_capabilities_as_participant) {
                abstractC30253EFc.A0w(enumC198569Zn2 == null ? 0 : enumC198569Zn2.value);
            }
        }
        if (this.conference_capabilities_as_moderator != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A11(new C8NL(this.conference_capabilities_as_moderator.size(), (byte) 8));
            for (EnumC198519Zi enumC198519Zi : this.conference_capabilities_as_moderator) {
                abstractC30253EFc.A0w(enumC198519Zi == null ? 0 : enumC198519Zi.value);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C21313AGt) {
                    C21313AGt c21313AGt = (C21313AGt) obj;
                    Boolean bool = this.is_moderator;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = c21313AGt.is_moderator;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        Set set = this.action_capabilities_as_moderator;
                        boolean zA1S2 = AnonymousClass001.A1S(set);
                        Set set2 = c21313AGt.action_capabilities_as_moderator;
                        if (GTE.A0H(set, set2, zA1S2, AnonymousClass001.A1S(set2))) {
                            Set set3 = this.action_capabilities_as_participant;
                            boolean zA1S3 = AnonymousClass001.A1S(set3);
                            Set set4 = c21313AGt.action_capabilities_as_participant;
                            if (GTE.A0H(set3, set4, zA1S3, AnonymousClass001.A1S(set4))) {
                                Set set5 = this.conference_capabilities_as_moderator;
                                boolean zA1S4 = AnonymousClass001.A1S(set5);
                                Set set6 = c21313AGt.conference_capabilities_as_moderator;
                                if (!GTE.A0H(set5, set6, zA1S4, AnonymousClass001.A1S(set6))) {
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
        return Arrays.deepHashCode(new Object[]{this.is_moderator, this.action_capabilities_as_moderator, this.action_capabilities_as_participant, this.conference_capabilities_as_moderator});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
