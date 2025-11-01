package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H4g, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35842H4g implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbid;
    public List emojiCodePoints;
    public String sourceSurface;
    public FPU syncAction;
    public Long syncedFbGroupId;
    public C35827H3r threadKey;
    public static final C58942lE A05 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("actorFbid", (byte) 10, 2);
    public static final C58942lE A04 = ECF.A0z("syncAction", (byte) 8, 3);
    public static final C58942lE A02 = ECF.A0z("sourceSurface", (byte) 11, 4);
    public static final C58942lE A03 = ECH.A0Y("syncedFbGroupId", (byte) 10);
    public static final C58942lE A01 = ECF.A0z("emojiCodePoints", (byte) 15, 6);

    public static void A00(C35842H4g c35842H4g) {
        if (c35842H4g.threadKey == null) {
            throw FEj.A00(c35842H4g);
        }
        if (c35842H4g.actorFbid == null) {
            throw FEj.A02(c35842H4g, "Required field 'actorFbid' was not present! Struct: ");
        }
        if (c35842H4g.syncAction == null) {
            throw FEj.A02(c35842H4g, "Required field 'syncAction' was not present! Struct: ");
        }
        if (c35842H4g.sourceSurface == null) {
            throw FEj.A02(c35842H4g, "Required field 'sourceSurface' was not present! Struct: ");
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
            abstractC30253EFc.A0y(A05);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.actorFbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbid);
        }
        if (this.syncAction != null) {
            abstractC30253EFc.A0y(A04);
            FPU fpu = this.syncAction;
            abstractC30253EFc.A0w(fpu == null ? 0 : fpu.value);
        }
        if (this.sourceSurface != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.sourceSurface);
        }
        if (this.syncedFbGroupId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.syncedFbGroupId);
        }
        if (this.emojiCodePoints != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.emojiCodePoints);
            Iterator it = this.emojiCodePoints.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35842H4g) {
                    C35842H4g c35842H4g = (C35842H4g) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35842H4g.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.actorFbid;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35842H4g.actorFbid;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            FPU fpu = this.syncAction;
                            boolean zA1S3 = AnonymousClass001.A1S(fpu);
                            FPU fpu2 = c35842H4g.syncAction;
                            if (GTE.A06(fpu, fpu2, zA1S3, AnonymousClass001.A1S(fpu2))) {
                                String str = this.sourceSurface;
                                boolean zA1S4 = AnonymousClass001.A1S(str);
                                String str2 = c35842H4g.sourceSurface;
                                if (GTE.A0D(str, str2, zA1S4, AnonymousClass001.A1S(str2))) {
                                    Long l3 = this.syncedFbGroupId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = c35842H4g.syncedFbGroupId;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        List list = this.emojiCodePoints;
                                        boolean zA1S6 = AnonymousClass001.A1S(list);
                                        List list2 = c35842H4g.emojiCodePoints;
                                        if (!GTE.A0E(list, list2, zA1S6, AnonymousClass001.A1S(list2))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.actorFbid, this.syncAction, this.sourceSurface, this.syncedFbGroupId, this.emojiCodePoints});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
