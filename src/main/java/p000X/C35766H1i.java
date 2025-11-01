package p000X;

import java.io.Serializable;

/* renamed from: X.H1i, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35766H1i implements InterfaceC36431HSl, Serializable, Cloneable {
    public String message_on_action;
    public String title;
    public static final C58942lE A01 = ECF.A0z("title", (byte) 11, 1);
    public static final C58942lE A00 = ECK.A0v("message_on_action", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.title == null) {
            throw FEj.A01(this, "Required field 'title' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.title != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.title);
        }
        if (this.message_on_action != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.message_on_action);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35766H1i) {
                    C35766H1i c35766H1i = (C35766H1i) obj;
                    String str = this.title;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35766H1i.title;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.message_on_action;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c35766H1i.message_on_action;
                        if (!GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.title, this.message_on_action);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
