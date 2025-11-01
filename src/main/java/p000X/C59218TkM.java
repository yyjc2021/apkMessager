package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.TkM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59218TkM implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long clientTimestamp;
    public String igThreadId;
    public Boolean isInReelsTogether;
    public String mutationId;
    public Long threadId;
    public SYB threadType;
    public static final C58942lE A04 = ECF.A0z("threadId", (byte) 10, 1);
    public static final C58942lE A05 = ECF.A0z("threadType", (byte) 8, 2);
    public static final C58942lE A02 = ECK.A0w("isInReelsTogether", (byte) 2);
    public static final C58942lE A03 = ECF.A0z("mutationId", (byte) 11, 4);
    public static final C58942lE A00 = ECH.A0Y("clientTimestamp", (byte) 10);
    public static final C58942lE A01 = ECH.A0Z("igThreadId", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.threadId);
        }
        if (this.threadType != null) {
            abstractC30253EFc.A0y(A05);
            SYB syb = this.threadType;
            abstractC30253EFc.A0w(syb == null ? 0 : syb.value);
        }
        if (this.isInReelsTogether != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isInReelsTogether);
        }
        if (this.mutationId != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.mutationId);
        }
        if (this.clientTimestamp != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.clientTimestamp);
        }
        if (this.igThreadId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.igThreadId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59218TkM) {
                    C59218TkM c59218TkM = (C59218TkM) obj;
                    Long l = this.threadId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59218TkM.threadId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        SYB syb = this.threadType;
                        boolean zA1S2 = AnonymousClass001.A1S(syb);
                        SYB syb2 = c59218TkM.threadType;
                        if (GTE.A06(syb, syb2, zA1S2, AnonymousClass001.A1S(syb2))) {
                            Boolean bool = this.isInReelsTogether;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = c59218TkM.isInReelsTogether;
                            if (GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
                                String str = this.mutationId;
                                boolean zA1S4 = AnonymousClass001.A1S(str);
                                String str2 = c59218TkM.mutationId;
                                if (GTE.A0D(str, str2, zA1S4, AnonymousClass001.A1S(str2))) {
                                    Long l3 = this.clientTimestamp;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = c59218TkM.clientTimestamp;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        String str3 = this.igThreadId;
                                        boolean zA1S6 = AnonymousClass001.A1S(str3);
                                        String str4 = c59218TkM.igThreadId;
                                        if (!GTE.A0D(str3, str4, zA1S6, AnonymousClass001.A1S(str4))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadId, this.threadType, this.isInReelsTogether, this.mutationId, this.clientTimestamp, this.igThreadId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
