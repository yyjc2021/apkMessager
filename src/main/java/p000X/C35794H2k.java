package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H2k, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35794H2k implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long composerBadgeCount;
    public Boolean invalidate_cache;
    public Boolean reset_all;
    public Long tabBadgeCount;
    public C35827H3r threadKey;
    public String type;
    public static final C58942lE A04 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("composerBadgeCount", (byte) 10, 2);
    public static final C58942lE A03 = ECK.A0w("tabBadgeCount", (byte) 10);
    public static final C58942lE A05 = ECF.A0z("type", (byte) 11, 4);
    public static final C58942lE A02 = ECH.A0Y("reset_all", (byte) 2);
    public static final C58942lE A01 = ECH.A0Z("invalidate_cache", (byte) 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.type == null) {
            throw FEj.A01(this, "Required field 'type' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A04);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.composerBadgeCount != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.composerBadgeCount);
        }
        if (this.tabBadgeCount != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.tabBadgeCount);
        }
        if (this.type != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.type);
        }
        if (this.reset_all != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.reset_all);
        }
        if (this.invalidate_cache != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.invalidate_cache);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35794H2k) {
                    C35794H2k c35794H2k = (C35794H2k) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35794H2k.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.composerBadgeCount;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35794H2k.composerBadgeCount;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Long l3 = this.tabBadgeCount;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c35794H2k.tabBadgeCount;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                String str = this.type;
                                boolean zA1S4 = AnonymousClass001.A1S(str);
                                String str2 = c35794H2k.type;
                                if (GTE.A0D(str, str2, zA1S4, AnonymousClass001.A1S(str2))) {
                                    Boolean bool = this.reset_all;
                                    boolean zA1S5 = AnonymousClass001.A1S(bool);
                                    Boolean bool2 = c35794H2k.reset_all;
                                    if (GTE.A07(bool, bool2, zA1S5, AnonymousClass001.A1S(bool2))) {
                                        Boolean bool3 = this.invalidate_cache;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool3);
                                        Boolean bool4 = c35794H2k.invalidate_cache;
                                        if (!GTE.A07(bool3, bool4, zA1S6, AnonymousClass001.A1S(bool4))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.composerBadgeCount, this.tabBadgeCount, this.type, this.reset_all, this.invalidate_cache});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
