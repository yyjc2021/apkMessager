package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H4f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35841H4f implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long firstServerTimeMilliseconds;
    public C35838H4c messageInfo;
    public String msgType;
    public String payload;
    public H4C sessionFilter;
    public Long ttlMilliseconds;
    public static final C58942lE A03 = ECF.A0z("payload", (byte) 11, 1);
    public static final C58942lE A05 = ECF.A0z("ttlMilliseconds", (byte) 10, 2);
    public static final C58942lE A00 = ECK.A0w("firstServerTimeMilliseconds", (byte) 10);
    public static final C58942lE A02 = ECH.A0X("msgType", (byte) 11);
    public static final C58942lE A04 = ECF.A0z("sessionFilter", (byte) 12, 5);
    public static final C58942lE A01 = ECH.A0Z("messageInfo", (byte) 12);

    public static void A00(C35841H4f c35841H4f) {
        if (c35841H4f.payload == null) {
            throw FEj.A02(c35841H4f, "Required field 'payload' was not present! Struct: ");
        }
        if (c35841H4f.ttlMilliseconds == null) {
            throw FEj.A02(c35841H4f, "Required field 'ttlMilliseconds' was not present! Struct: ");
        }
        if (c35841H4f.firstServerTimeMilliseconds == null) {
            throw FEj.A02(c35841H4f, "Required field 'firstServerTimeMilliseconds' was not present! Struct: ");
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
        if (this.payload != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.payload);
        }
        if (this.ttlMilliseconds != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.ttlMilliseconds);
        }
        if (this.firstServerTimeMilliseconds != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.firstServerTimeMilliseconds);
        }
        if (this.msgType != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.msgType);
        }
        if (this.sessionFilter != null) {
            abstractC30253EFc.A0y(A04);
            this.sessionFilter.DM3(abstractC30253EFc);
        }
        if (this.messageInfo != null) {
            abstractC30253EFc.A0y(A01);
            this.messageInfo.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35841H4f) {
                    C35841H4f c35841H4f = (C35841H4f) obj;
                    String str = this.payload;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35841H4f.payload;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Long l = this.ttlMilliseconds;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35841H4f.ttlMilliseconds;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Long l3 = this.firstServerTimeMilliseconds;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c35841H4f.firstServerTimeMilliseconds;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                String str3 = this.msgType;
                                boolean zA1S4 = AnonymousClass001.A1S(str3);
                                String str4 = c35841H4f.msgType;
                                if (GTE.A0D(str3, str4, zA1S4, AnonymousClass001.A1S(str4))) {
                                    H4C h4c = this.sessionFilter;
                                    boolean zA1S5 = AnonymousClass001.A1S(h4c);
                                    H4C h4c2 = c35841H4f.sessionFilter;
                                    if (GTE.A05(h4c, h4c2, zA1S5, AnonymousClass001.A1S(h4c2))) {
                                        C35838H4c c35838H4c = this.messageInfo;
                                        boolean zA1S6 = AnonymousClass001.A1S(c35838H4c);
                                        C35838H4c c35838H4c2 = c35841H4f.messageInfo;
                                        if (!GTE.A05(c35838H4c, c35838H4c2, zA1S6, AnonymousClass001.A1S(c35838H4c2))) {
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
        return Arrays.deepHashCode(new Object[]{this.payload, this.ttlMilliseconds, this.firstServerTimeMilliseconds, this.msgType, this.sessionFilter, this.messageInfo});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
