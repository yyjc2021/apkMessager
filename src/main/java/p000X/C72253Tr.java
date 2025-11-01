package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.3Tr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72253Tr implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = new C58942lE("folder", (byte) 11, 1);
    public static final C58942lE A01 = new C58942lE("viewed", (byte) 2, 2);
    public String folder;
    public Boolean viewed;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.folder != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.folder);
        }
        if (this.viewed != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A14(this.viewed.booleanValue());
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C72253Tr) {
                    C72253Tr c72253Tr = (C72253Tr) obj;
                    String str = this.folder;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c72253Tr.folder;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Boolean bool = this.viewed;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c72253Tr.viewed;
                        if (!GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.folder, this.viewed});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
