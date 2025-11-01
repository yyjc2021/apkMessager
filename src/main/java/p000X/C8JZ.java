package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.8JZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8JZ implements InterfaceC36431HSl, Serializable, Cloneable {
    public final Boolean allows_screen_share;
    public final EnumC198569Zn issue_action;
    public final String issue_action_context_serialized = "";
    public final Set issue_action_target_uids;
    public static final C58942lE A00 = new C58942lE("allows_screen_share", (byte) 2, 1);
    public static final C58942lE A02 = new C58942lE("issue_action", (byte) 8, 2);
    public static final C58942lE A03 = new C58942lE("issue_action_target_uids", (byte) 14, 3);
    public static final C58942lE A01 = new C58942lE("issue_action_context_serialized", (byte) 11, 4);

    public C8JZ(EnumC198569Zn enumC198569Zn, Boolean bool, Set set) {
        this.allows_screen_share = bool;
        this.issue_action = enumC198569Zn;
        this.issue_action_target_uids = set;
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.allows_screen_share != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A14(this.allows_screen_share.booleanValue());
        }
        if (this.issue_action != null) {
            abstractC30253EFc.A0y(A02);
            EnumC198569Zn enumC198569Zn = this.issue_action;
            abstractC30253EFc.A0w(enumC198569Zn == null ? 0 : enumC198569Zn.value);
        }
        if (this.issue_action_target_uids != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A11(new C8NL(this.issue_action_target_uids.size(), (byte) 11));
            Iterator it = this.issue_action_target_uids.iterator();
            while (it.hasNext()) {
                abstractC30253EFc.A12(AnonymousClass001.A0h(it));
            }
        }
        if (this.issue_action_context_serialized != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.issue_action_context_serialized);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C8JZ) {
                    C8JZ c8jz = (C8JZ) obj;
                    Boolean bool = this.allows_screen_share;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = c8jz.allows_screen_share;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        EnumC198569Zn enumC198569Zn = this.issue_action;
                        boolean zA1S2 = AnonymousClass001.A1S(enumC198569Zn);
                        EnumC198569Zn enumC198569Zn2 = c8jz.issue_action;
                        if (GTE.A06(enumC198569Zn, enumC198569Zn2, zA1S2, AnonymousClass001.A1S(enumC198569Zn2))) {
                            Set set = this.issue_action_target_uids;
                            boolean zA1S3 = AnonymousClass001.A1S(set);
                            Set set2 = c8jz.issue_action_target_uids;
                            if (GTE.A0H(set, set2, zA1S3, AnonymousClass001.A1S(set2))) {
                                String str = this.issue_action_context_serialized;
                                boolean zA1S4 = AnonymousClass001.A1S(str);
                                String str2 = c8jz.issue_action_context_serialized;
                                if (!GTE.A0D(str, str2, zA1S4, AnonymousClass001.A1S(str2))) {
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
        return Arrays.deepHashCode(new Object[]{this.allows_screen_share, this.issue_action, this.issue_action_target_uids, this.issue_action_context_serialized});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
