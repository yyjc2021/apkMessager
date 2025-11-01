package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H3b, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35811H3b implements InterfaceC36431HSl, Serializable, Cloneable {
    public String coreGraphFolder;
    public List historyMessages;
    public Long irisSeqId;
    public List irisTags;
    public List metaTags;
    public C35861H4z metadataSync;
    public C35855H4t participantInfo;
    public Integer randomNonce;
    public Map requestContext;
    public List serializedMessages;
    public List serializedMessagingEmails;
    public C35827H3r threadKey;
    public Long tqSeqId;
    public List viewerFields;
    public static final C58942lE A0B = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A01 = ECF.A0z("historyMessages", (byte) 15, 2);
    public static final C58942lE A00 = ECF.A0z("coreGraphFolder", (byte) 11, 3);
    public static final C58942lE A04 = ECH.A0X("metadataSync", (byte) 12);
    public static final C58942lE A0A = ECH.A0Y("serializedMessagingEmails", (byte) 15);
    public static final C58942lE A09 = ECH.A0Z("serializedMessages", (byte) 15);
    public static final C58942lE A0D = ECH.A0a("viewerFields", (byte) 15);
    public static final C58942lE A06 = ECF.A0z("participantInfo", (byte) 12, 8);
    public static final C58942lE A02 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A0C = ECK.A0m();
    public static final C58942lE A08 = ECK.A0r();
    public static final C58942lE A07 = ECK.A0s();
    public static final C58942lE A03 = ECK.A0o();
    public static final C58942lE A05 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A01(this, "Required field 'threadKey' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0B);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.historyMessages != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.historyMessages);
            Iterator it = this.historyMessages.iterator();
            while (it.hasNext()) {
                H08.A06(abstractC30253EFc, it);
            }
        }
        if (this.coreGraphFolder != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.coreGraphFolder);
        }
        if (this.metadataSync != null) {
            abstractC30253EFc.A0y(A04);
            this.metadataSync.DM3(abstractC30253EFc);
        }
        if (this.serializedMessagingEmails != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.serializedMessagingEmails, (byte) 11);
            Iterator it2 = this.serializedMessagingEmails.iterator();
            while (it2.hasNext()) {
                abstractC30253EFc.A15((byte[]) it2.next());
            }
        }
        if (this.serializedMessages != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.serializedMessages, (byte) 11);
            Iterator it3 = this.serializedMessages.iterator();
            while (it3.hasNext()) {
                abstractC30253EFc.A15((byte[]) it3.next());
            }
        }
        if (this.viewerFields != null) {
            abstractC30253EFc.A0y(A0D);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.viewerFields, (byte) 11);
            Iterator it4 = this.viewerFields.iterator();
            while (it4.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it4);
            }
        }
        if (this.participantInfo != null) {
            abstractC30253EFc.A0y(A06);
            this.participantInfo.DM3(abstractC30253EFc);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it5 = this.irisTags.iterator();
            while (it5.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it5);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it6 = this.metaTags.iterator();
            while (it6.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it6);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35811H3b) {
                    C35811H3b c35811H3b = (C35811H3b) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35811H3b.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        List list = this.historyMessages;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35811H3b.historyMessages;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            String str = this.coreGraphFolder;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = c35811H3b.coreGraphFolder;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                C35861H4z c35861H4z = this.metadataSync;
                                boolean zA1S4 = AnonymousClass001.A1S(c35861H4z);
                                C35861H4z c35861H4z2 = c35811H3b.metadataSync;
                                if (GTE.A05(c35861H4z, c35861H4z2, zA1S4, AnonymousClass001.A1S(c35861H4z2))) {
                                    List list3 = this.serializedMessagingEmails;
                                    boolean zA1S5 = AnonymousClass001.A1S(list3);
                                    List list4 = c35811H3b.serializedMessagingEmails;
                                    if (!(AnonymousClass001.A1S(list4) ^ zA1S5) && (!zA1S5 || (list3 != null && list3.equals(list4)))) {
                                        List list5 = this.serializedMessages;
                                        boolean zA1S6 = AnonymousClass001.A1S(list5);
                                        List list6 = c35811H3b.serializedMessages;
                                        if ((AnonymousClass001.A1S(list6) ^ zA1S6) || (zA1S6 && (list5 == null || !list5.equals(list6)))) {
                                            return false;
                                        }
                                        List list7 = this.viewerFields;
                                        boolean zA1S7 = AnonymousClass001.A1S(list7);
                                        List list8 = c35811H3b.viewerFields;
                                        if (GTE.A0E(list7, list8, zA1S7, AnonymousClass001.A1S(list8))) {
                                            C35855H4t c35855H4t = this.participantInfo;
                                            boolean zA1S8 = AnonymousClass001.A1S(c35855H4t);
                                            C35855H4t c35855H4t2 = c35811H3b.participantInfo;
                                            if (GTE.A05(c35855H4t, c35855H4t2, zA1S8, AnonymousClass001.A1S(c35855H4t2))) {
                                                Long l = this.irisSeqId;
                                                boolean zA1S9 = AnonymousClass001.A1S(l);
                                                Long l2 = c35811H3b.irisSeqId;
                                                if (GTE.A0B(l, l2, zA1S9, AnonymousClass001.A1S(l2))) {
                                                    Long l3 = this.tqSeqId;
                                                    boolean zA1S10 = AnonymousClass001.A1S(l3);
                                                    Long l4 = c35811H3b.tqSeqId;
                                                    if (GTE.A0B(l3, l4, zA1S10, AnonymousClass001.A1S(l4))) {
                                                        Map map = this.requestContext;
                                                        boolean zA1S11 = AnonymousClass001.A1S(map);
                                                        Map map2 = c35811H3b.requestContext;
                                                        if (GTE.A0G(map, map2, zA1S11, AnonymousClass001.A1S(map2))) {
                                                            Integer num = this.randomNonce;
                                                            boolean zA1S12 = AnonymousClass001.A1S(num);
                                                            Integer num2 = c35811H3b.randomNonce;
                                                            if (GTE.A0A(num, num2, zA1S12, AnonymousClass001.A1S(num2))) {
                                                                List list9 = this.irisTags;
                                                                boolean zA1S13 = AnonymousClass001.A1S(list9);
                                                                List list10 = c35811H3b.irisTags;
                                                                if (GTE.A0E(list9, list10, zA1S13, AnonymousClass001.A1S(list10))) {
                                                                    List list11 = this.metaTags;
                                                                    boolean zA1S14 = AnonymousClass001.A1S(list11);
                                                                    List list12 = c35811H3b.metaTags;
                                                                    if (!GTE.A0E(list11, list12, zA1S14, AnonymousClass001.A1S(list12))) {
                                                                        return false;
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
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.historyMessages, this.coreGraphFolder, this.metadataSync, this.serializedMessagingEmails, this.serializedMessages, this.viewerFields, this.participantInfo, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
