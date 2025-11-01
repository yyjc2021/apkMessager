package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H3B implements InterfaceC36431HSl, Serializable, Cloneable {
    public List blacklistedAppIds;
    public List blacklistedEndpoints;
    public C35838H4c messageInfo;
    public String payload;
    public H4C sessionFilter;
    public Long ttlMilliseconds;
    public String type;
    public List whitelisteAppIds;
    public List whitelistedEndpoints;
    public static final C58942lE A03 = ECF.A0z("payload", (byte) 11, 1);
    public static final C58942lE A05 = ECF.A0z("ttlMilliseconds", (byte) 10, 2);
    public static final C58942lE A06 = ECK.A0w("type", (byte) 11);
    public static final C58942lE A01 = ECF.A0z("blacklistedEndpoints", (byte) 15, 4);
    public static final C58942lE A07 = ECH.A0Y("whitelistedEndpoints", (byte) 15);
    public static final C58942lE A00 = ECH.A0Z("blacklistedAppIds", (byte) 15);
    public static final C58942lE A08 = ECH.A0a("whitelisteAppIds", (byte) 15);
    public static final C58942lE A04 = ECF.A0z("sessionFilter", (byte) 12, 8);
    public static final C58942lE A02 = ECH.A0b("messageInfo", (byte) 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.payload == null) {
            throw FEj.A02(this, "Required field 'payload' was not present! Struct: ");
        }
        if (this.type == null) {
            throw FEj.A02(this, "Required field 'type' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.payload != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.payload);
        }
        if (this.ttlMilliseconds != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.ttlMilliseconds);
        }
        if (this.type != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.type);
        }
        if (this.blacklistedEndpoints != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.blacklistedEndpoints, (byte) 11);
            Iterator it = this.blacklistedEndpoints.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.whitelistedEndpoints != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.whitelistedEndpoints, (byte) 11);
            Iterator it2 = this.whitelistedEndpoints.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.blacklistedAppIds != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.blacklistedAppIds, (byte) 10);
            Iterator it3 = this.blacklistedAppIds.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it3);
            }
        }
        if (this.whitelisteAppIds != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.whitelisteAppIds, (byte) 10);
            Iterator it4 = this.whitelisteAppIds.iterator();
            while (it4.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it4);
            }
        }
        if (this.sessionFilter != null) {
            abstractC30253EFc.A0y(A04);
            this.sessionFilter.DM3(abstractC30253EFc);
        }
        if (this.messageInfo != null) {
            abstractC30253EFc.A0y(A02);
            this.messageInfo.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H3B) {
                    H3B h3b = (H3B) obj;
                    String str = this.payload;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h3b.payload;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Long l = this.ttlMilliseconds;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h3b.ttlMilliseconds;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str3 = this.type;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h3b.type;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                List list = this.blacklistedEndpoints;
                                boolean zA1S4 = AnonymousClass001.A1S(list);
                                List list2 = h3b.blacklistedEndpoints;
                                if (GTE.A0E(list, list2, zA1S4, AnonymousClass001.A1S(list2))) {
                                    List list3 = this.whitelistedEndpoints;
                                    boolean zA1S5 = AnonymousClass001.A1S(list3);
                                    List list4 = h3b.whitelistedEndpoints;
                                    if (GTE.A0E(list3, list4, zA1S5, AnonymousClass001.A1S(list4))) {
                                        List list5 = this.blacklistedAppIds;
                                        boolean zA1S6 = AnonymousClass001.A1S(list5);
                                        List list6 = h3b.blacklistedAppIds;
                                        if (GTE.A0E(list5, list6, zA1S6, AnonymousClass001.A1S(list6))) {
                                            List list7 = this.whitelisteAppIds;
                                            boolean zA1S7 = AnonymousClass001.A1S(list7);
                                            List list8 = h3b.whitelisteAppIds;
                                            if (GTE.A0E(list7, list8, zA1S7, AnonymousClass001.A1S(list8))) {
                                                H4C h4c = this.sessionFilter;
                                                boolean zA1S8 = AnonymousClass001.A1S(h4c);
                                                H4C h4c2 = h3b.sessionFilter;
                                                if (GTE.A05(h4c, h4c2, zA1S8, AnonymousClass001.A1S(h4c2))) {
                                                    C35838H4c c35838H4c = this.messageInfo;
                                                    boolean zA1S9 = AnonymousClass001.A1S(c35838H4c);
                                                    C35838H4c c35838H4c2 = h3b.messageInfo;
                                                    if (!GTE.A05(c35838H4c, c35838H4c2, zA1S9, AnonymousClass001.A1S(c35838H4c2))) {
                                                    }
                                                }
                                            }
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
        return Arrays.deepHashCode(new Object[]{this.payload, this.ttlMilliseconds, this.type, this.blacklistedEndpoints, this.whitelistedEndpoints, this.blacklistedAppIds, this.whitelisteAppIds, this.sessionFilter, this.messageInfo});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
