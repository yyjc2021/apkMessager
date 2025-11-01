package p000X;

import java.io.Serializable;

/* renamed from: X.H3v, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35831H3v implements InterfaceC36431HSl, Serializable, Cloneable {
    public String reengagementThreadType;
    public C35827H3r threadKey;
    public EnumC32545FOv updateAction;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("reengagementThreadType", (byte) 11, 2);
    public static final C58942lE A02 = ECF.A0z("updateAction", (byte) 8, 3);

    public static void A00(C35831H3v c35831H3v) {
        if (c35831H3v.threadKey == null) {
            throw FEj.A00(c35831H3v);
        }
        if (c35831H3v.reengagementThreadType == null) {
            throw FEj.A02(c35831H3v, "Required field 'reengagementThreadType' was not present! Struct: ");
        }
        if (c35831H3v.updateAction == null) {
            throw FEj.A02(c35831H3v, "Required field 'updateAction' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.reengagementThreadType != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.reengagementThreadType);
        }
        if (this.updateAction != null) {
            abstractC30253EFc.A0y(A02);
            EnumC32545FOv enumC32545FOv = this.updateAction;
            abstractC30253EFc.A0w(enumC32545FOv == null ? 0 : enumC32545FOv.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35831H3v) {
                    C35831H3v c35831H3v = (C35831H3v) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35831H3v.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.reengagementThreadType;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35831H3v.reengagementThreadType;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            EnumC32545FOv enumC32545FOv = this.updateAction;
                            boolean zA1S3 = AnonymousClass001.A1S(enumC32545FOv);
                            EnumC32545FOv enumC32545FOv2 = c35831H3v.updateAction;
                            if (!GTE.A06(enumC32545FOv, enumC32545FOv2, zA1S3, AnonymousClass001.A1S(enumC32545FOv2))) {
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
        return ECK.A06(this.threadKey, this.reengagementThreadType, this.updateAction);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
