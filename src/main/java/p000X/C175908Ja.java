package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.8Ja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175908Ja implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = new C58942lE("action_capabilities", (byte) 14, 1);
    public static final C58942lE A01 = new C58942lE("action_uuids_executed", (byte) 14, 2);
    public final Set action_capabilities;
    public final Set action_uuids_executed;

    public C175908Ja(Set set, Set set2) {
        this.action_capabilities = set;
        this.action_uuids_executed = set2;
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.action_capabilities != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A11(new C8NL(this.action_capabilities.size(), (byte) 8));
            for (EnumC198569Zn enumC198569Zn : this.action_capabilities) {
                abstractC30253EFc.A0w(enumC198569Zn == null ? 0 : enumC198569Zn.value);
            }
        }
        if (this.action_uuids_executed != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A11(new C8NL(this.action_uuids_executed.size(), (byte) 11));
            Iterator it = this.action_uuids_executed.iterator();
            while (it.hasNext()) {
                abstractC30253EFc.A12(AnonymousClass001.A0h(it));
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C175908Ja) {
                    C175908Ja c175908Ja = (C175908Ja) obj;
                    Set set = this.action_capabilities;
                    boolean zA1S = AnonymousClass001.A1S(set);
                    Set set2 = c175908Ja.action_capabilities;
                    if (GTE.A0H(set, set2, zA1S, AnonymousClass001.A1S(set2))) {
                        Set set3 = this.action_uuids_executed;
                        boolean zA1S2 = AnonymousClass001.A1S(set3);
                        Set set4 = c175908Ja.action_uuids_executed;
                        if (!GTE.A0H(set3, set4, zA1S2, AnonymousClass001.A1S(set4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.action_capabilities, this.action_uuids_executed});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
