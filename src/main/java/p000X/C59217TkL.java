package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.TkL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59217TkL implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long clientTimestamp;
    public Long clipId;
    public Boolean isInLobby;
    public String mutationId;
    public Long surfaceId;
    public SY3 surfaceType;
    public static final C58942lE A05 = ECF.A0z("surfaceType", (byte) 8, 1);
    public static final C58942lE A04 = ECF.A0z("surfaceId", (byte) 10, 2);
    public static final C58942lE A01 = ECK.A0w("clipId", (byte) 10);
    public static final C58942lE A02 = ECH.A0X("isInLobby", (byte) 2);
    public static final C58942lE A03 = ECF.A0z("mutationId", (byte) 11, 5);
    public static final C58942lE A00 = ECH.A0Z("clientTimestamp", (byte) 10);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.surfaceType != null) {
            abstractC30253EFc.A0y(A05);
            SY3 sy3 = this.surfaceType;
            abstractC30253EFc.A0w(sy3 == null ? 0 : sy3.value);
        }
        if (this.surfaceId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.surfaceId);
        }
        if (this.clipId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.clipId);
        }
        if (this.isInLobby != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isInLobby);
        }
        if (this.mutationId != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.mutationId);
        }
        if (this.clientTimestamp != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.clientTimestamp);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59217TkL) {
                    C59217TkL c59217TkL = (C59217TkL) obj;
                    SY3 sy3 = this.surfaceType;
                    boolean zA1S = AnonymousClass001.A1S(sy3);
                    SY3 sy32 = c59217TkL.surfaceType;
                    if (GTE.A06(sy3, sy32, zA1S, AnonymousClass001.A1S(sy32))) {
                        Long l = this.surfaceId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c59217TkL.surfaceId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Long l3 = this.clipId;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c59217TkL.clipId;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                Boolean bool = this.isInLobby;
                                boolean zA1S4 = AnonymousClass001.A1S(bool);
                                Boolean bool2 = c59217TkL.isInLobby;
                                if (GTE.A07(bool, bool2, zA1S4, AnonymousClass001.A1S(bool2))) {
                                    String str = this.mutationId;
                                    boolean zA1S5 = AnonymousClass001.A1S(str);
                                    String str2 = c59217TkL.mutationId;
                                    if (GTE.A0D(str, str2, zA1S5, AnonymousClass001.A1S(str2))) {
                                        Long l5 = this.clientTimestamp;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = c59217TkL.clientTimestamp;
                                        if (!GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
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
        return Arrays.deepHashCode(new Object[]{this.surfaceType, this.surfaceId, this.clipId, this.isInLobby, this.mutationId, this.clientTimestamp});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
