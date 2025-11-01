package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.3u6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83443u6 implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = new C58942lE("additional_contacts", (byte) 15, 1);
    public static final C58942lE A01 = new C58942lE("requestId", (byte) 11, 2);
    public final List additional_contacts;
    public final String requestId;

    public C83443u6(String str, List list) {
        this.additional_contacts = list;
        this.requestId = str;
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.additional_contacts != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A0z(new C83453u7(this.additional_contacts.size(), (byte) 10));
            Iterator it = this.additional_contacts.iterator();
            while (it.hasNext()) {
                abstractC30253EFc.A0x(((Number) it.next()).longValue());
            }
        }
        if (this.requestId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.requestId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C83443u6) {
                    C83443u6 c83443u6 = (C83443u6) obj;
                    List list = this.additional_contacts;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = c83443u6.additional_contacts;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        String str = this.requestId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c83443u6.requestId;
                        if (!GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.additional_contacts, this.requestId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
