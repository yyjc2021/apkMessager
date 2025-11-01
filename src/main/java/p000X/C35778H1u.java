package p000X;

import java.io.Serializable;

/* renamed from: X.H1u, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35778H1u implements InterfaceC36431HSl, Serializable, Cloneable {
    public String cluster;
    public Long reply_story_id;
    public EnumC32568FPs type;
    public static final C58942lE A02 = ECF.A0z("type", (byte) 8, 1);
    public static final C58942lE A00 = ECF.A0z("cluster", (byte) 11, 2);
    public static final C58942lE A01 = ECF.A0z("reply_story_id", (byte) 10, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.type != null) {
            abstractC30253EFc.A0y(A02);
            EnumC32568FPs enumC32568FPs = this.type;
            abstractC30253EFc.A0w(enumC32568FPs == null ? 0 : enumC32568FPs.value);
        }
        if (this.cluster != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.cluster);
        }
        if (this.reply_story_id != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.reply_story_id);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35778H1u) {
                    C35778H1u c35778H1u = (C35778H1u) obj;
                    EnumC32568FPs enumC32568FPs = this.type;
                    boolean zA1S = AnonymousClass001.A1S(enumC32568FPs);
                    EnumC32568FPs enumC32568FPs2 = c35778H1u.type;
                    if (GTE.A06(enumC32568FPs, enumC32568FPs2, zA1S, AnonymousClass001.A1S(enumC32568FPs2))) {
                        String str = this.cluster;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35778H1u.cluster;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.reply_story_id;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = c35778H1u.reply_story_id;
                            if (!GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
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
        return ECK.A06(this.type, this.cluster, this.reply_story_id);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
