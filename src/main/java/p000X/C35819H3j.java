package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H3j, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35819H3j implements InterfaceC36431HSl, Serializable, Cloneable {
    public String amount;
    public Long completedTime;
    public Long creationTime;
    public String currency;
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public EnumC32572FPw messageType;
    public List metaTags;
    public List participants;
    public Integer randomNonce;
    public Long receiverCredentialId;
    public Long receiverId;
    public String receiverName;
    public Map requestContext;
    public Long requestId;
    public Long senderCredentialId;
    public Long senderId;
    public String senderName;
    public String subtype;
    public Long tqSeqId;
    public Long transferId;
    public static final C58942lE A06 = ECK.A0t();
    public static final C58942lE A0L = ECF.A0z("transferId", (byte) 10, 2);
    public static final C58942lE A07 = ECF.A0z("messageType", (byte) 8, 3);
    public static final C58942lE A0F = ECH.A0X("requestId", (byte) 10);
    public static final C58942lE A04 = ECK.A0q();
    public static final C58942lE A0K = ECK.A0m();
    public static final C58942lE A0J = ECF.A0z("subtype", (byte) 11, 1001);
    public static final C58942lE A00 = ECF.A0z("amount", (byte) 11, 1002);
    public static final C58942lE A03 = ECF.A0z("currency", (byte) 11, 1003);
    public static final C58942lE A02 = ECF.A0z("creationTime", (byte) 10, 1004);
    public static final C58942lE A01 = ECF.A0z("completedTime", (byte) 10, 1005);
    public static final C58942lE A0I = ECF.A0z("senderName", (byte) 11, 1006);
    public static final C58942lE A0H = ECF.A0z("senderId", (byte) 10, 1007);
    public static final C58942lE A0G = ECF.A0z("senderCredentialId", (byte) 10, 1008);
    public static final C58942lE A0D = ECF.A0z("receiverName", (byte) 11, 1009);
    public static final C58942lE A0C = ECF.A0z("receiverId", (byte) 10, 1010);
    public static final C58942lE A0B = ECF.A0z("receiverCredentialId", (byte) 10, 1011);
    public static final C58942lE A0E = ECK.A0r();
    public static final C58942lE A0A = ECK.A0s();
    public static final C58942lE A09 = ECF.A0z("participants", (byte) 15, 1014);
    public static final C58942lE A05 = ECK.A0o();
    public static final C58942lE A08 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.messageMetadata == null) {
            throw FEj.A01(this, "Required field 'messageMetadata' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.messageMetadata != null) {
            abstractC30253EFc.A0y(A06);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.transferId != null) {
            abstractC30253EFc.A0y(A0L);
            C18Q.A0T(abstractC30253EFc, this.transferId);
        }
        if (this.messageType != null) {
            abstractC30253EFc.A0y(A07);
            EnumC32572FPw enumC32572FPw = this.messageType;
            abstractC30253EFc.A0w(enumC32572FPw == null ? 0 : enumC32572FPw.value);
        }
        if (this.requestId != null) {
            abstractC30253EFc.A0y(A0F);
            C18Q.A0T(abstractC30253EFc, this.requestId);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.subtype != null) {
            abstractC30253EFc.A0y(A0J);
            abstractC30253EFc.A12(this.subtype);
        }
        if (this.amount != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.amount);
        }
        if (this.currency != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.currency);
        }
        if (this.creationTime != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.creationTime);
        }
        if (this.completedTime != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.completedTime);
        }
        if (this.senderName != null) {
            abstractC30253EFc.A0y(A0I);
            abstractC30253EFc.A12(this.senderName);
        }
        if (this.senderId != null) {
            abstractC30253EFc.A0y(A0H);
            C18Q.A0T(abstractC30253EFc, this.senderId);
        }
        if (this.senderCredentialId != null) {
            abstractC30253EFc.A0y(A0G);
            C18Q.A0T(abstractC30253EFc, this.senderCredentialId);
        }
        if (this.receiverName != null) {
            abstractC30253EFc.A0y(A0D);
            abstractC30253EFc.A12(this.receiverName);
        }
        if (this.receiverId != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.receiverId);
        }
        if (this.receiverCredentialId != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.receiverCredentialId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A0E);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.participants);
            Iterator it = this.participants.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0K);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35819H3j) {
                    C35819H3j c35819H3j = (C35819H3j) obj;
                    H5E h5e = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(h5e);
                    H5E h5e2 = c35819H3j.messageMetadata;
                    if (GTE.A05(h5e, h5e2, zA1S, AnonymousClass001.A1S(h5e2))) {
                        Long l = this.transferId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35819H3j.transferId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            EnumC32572FPw enumC32572FPw = this.messageType;
                            boolean zA1S3 = AnonymousClass001.A1S(enumC32572FPw);
                            EnumC32572FPw enumC32572FPw2 = c35819H3j.messageType;
                            if (GTE.A06(enumC32572FPw, enumC32572FPw2, zA1S3, AnonymousClass001.A1S(enumC32572FPw2))) {
                                Long l3 = this.requestId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = c35819H3j.requestId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    Long l5 = this.irisSeqId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l5);
                                    Long l6 = c35819H3j.irisSeqId;
                                    if (GTE.A0B(l5, l6, zA1S5, AnonymousClass001.A1S(l6))) {
                                        Long l7 = this.tqSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l7);
                                        Long l8 = c35819H3j.tqSeqId;
                                        if (GTE.A0B(l7, l8, zA1S6, AnonymousClass001.A1S(l8))) {
                                            String str = this.subtype;
                                            boolean zA1S7 = AnonymousClass001.A1S(str);
                                            String str2 = c35819H3j.subtype;
                                            if (GTE.A0D(str, str2, zA1S7, AnonymousClass001.A1S(str2))) {
                                                String str3 = this.amount;
                                                boolean zA1S8 = AnonymousClass001.A1S(str3);
                                                String str4 = c35819H3j.amount;
                                                if (GTE.A0D(str3, str4, zA1S8, AnonymousClass001.A1S(str4))) {
                                                    String str5 = this.currency;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str5);
                                                    String str6 = c35819H3j.currency;
                                                    if (GTE.A0D(str5, str6, zA1S9, AnonymousClass001.A1S(str6))) {
                                                        Long l9 = this.creationTime;
                                                        boolean zA1S10 = AnonymousClass001.A1S(l9);
                                                        Long l10 = c35819H3j.creationTime;
                                                        if (GTE.A0B(l9, l10, zA1S10, AnonymousClass001.A1S(l10))) {
                                                            Long l11 = this.completedTime;
                                                            boolean zA1S11 = AnonymousClass001.A1S(l11);
                                                            Long l12 = c35819H3j.completedTime;
                                                            if (GTE.A0B(l11, l12, zA1S11, AnonymousClass001.A1S(l12))) {
                                                                String str7 = this.senderName;
                                                                boolean zA1S12 = AnonymousClass001.A1S(str7);
                                                                String str8 = c35819H3j.senderName;
                                                                if (GTE.A0D(str7, str8, zA1S12, AnonymousClass001.A1S(str8))) {
                                                                    Long l13 = this.senderId;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(l13);
                                                                    Long l14 = c35819H3j.senderId;
                                                                    if (GTE.A0B(l13, l14, zA1S13, AnonymousClass001.A1S(l14))) {
                                                                        Long l15 = this.senderCredentialId;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(l15);
                                                                        Long l16 = c35819H3j.senderCredentialId;
                                                                        if (GTE.A0B(l15, l16, zA1S14, AnonymousClass001.A1S(l16))) {
                                                                            String str9 = this.receiverName;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(str9);
                                                                            String str10 = c35819H3j.receiverName;
                                                                            if (GTE.A0D(str9, str10, zA1S15, AnonymousClass001.A1S(str10))) {
                                                                                Long l17 = this.receiverId;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(l17);
                                                                                Long l18 = c35819H3j.receiverId;
                                                                                if (GTE.A0B(l17, l18, zA1S16, AnonymousClass001.A1S(l18))) {
                                                                                    Long l19 = this.receiverCredentialId;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(l19);
                                                                                    Long l20 = c35819H3j.receiverCredentialId;
                                                                                    if (GTE.A0B(l19, l20, zA1S17, AnonymousClass001.A1S(l20))) {
                                                                                        Map map = this.requestContext;
                                                                                        boolean zA1S18 = AnonymousClass001.A1S(map);
                                                                                        Map map2 = c35819H3j.requestContext;
                                                                                        if (GTE.A0G(map, map2, zA1S18, AnonymousClass001.A1S(map2))) {
                                                                                            Integer num = this.randomNonce;
                                                                                            boolean zA1S19 = AnonymousClass001.A1S(num);
                                                                                            Integer num2 = c35819H3j.randomNonce;
                                                                                            if (GTE.A0A(num, num2, zA1S19, AnonymousClass001.A1S(num2))) {
                                                                                                List list = this.participants;
                                                                                                boolean zA1S20 = AnonymousClass001.A1S(list);
                                                                                                List list2 = c35819H3j.participants;
                                                                                                if (GTE.A0E(list, list2, zA1S20, AnonymousClass001.A1S(list2))) {
                                                                                                    List list3 = this.irisTags;
                                                                                                    boolean zA1S21 = AnonymousClass001.A1S(list3);
                                                                                                    List list4 = c35819H3j.irisTags;
                                                                                                    if (GTE.A0E(list3, list4, zA1S21, AnonymousClass001.A1S(list4))) {
                                                                                                        List list5 = this.metaTags;
                                                                                                        boolean zA1S22 = AnonymousClass001.A1S(list5);
                                                                                                        List list6 = c35819H3j.metaTags;
                                                                                                        if (!GTE.A0E(list5, list6, zA1S22, AnonymousClass001.A1S(list6))) {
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
        return Arrays.deepHashCode(new Object[]{this.messageMetadata, this.transferId, this.messageType, this.requestId, this.irisSeqId, this.tqSeqId, this.subtype, this.amount, this.currency, this.creationTime, this.completedTime, this.senderName, this.senderId, this.senderCredentialId, this.receiverName, this.receiverId, this.receiverCredentialId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
