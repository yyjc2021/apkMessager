package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3N implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer accountStatusUserType;
    public Integer fbType;
    public Long irisSeqId;
    public List irisTags;
    public String logicalGroup;
    public List metaTags;
    public Boolean onTemporaryTestUDB;
    public String ownershipToken;
    public Integer randomNonce;
    public Map requestContext;
    public Long tqSeqId;
    public static final C58942lE A01 = ECF.A0z("fbType", (byte) 8, 1);
    public static final C58942lE A06 = ECK.A0u("onTemporaryTestUDB");
    public static final C58942lE A04 = ECF.A0z("logicalGroup", (byte) 11, 3);
    public static final C58942lE A07 = ECH.A0X("ownershipToken", (byte) 11);
    public static final C58942lE A00 = ECH.A0Y("accountStatusUserType", (byte) 8);
    public static final C58942lE A02 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A0A = ECK.A0m();
    public static final C58942lE A09 = ECK.A0r();
    public static final C58942lE A08 = ECK.A0s();
    public static final C58942lE A03 = ECF.A0z("irisTags", (byte) 15, 1015);
    public static final C58942lE A05 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.fbType != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.fbType);
        }
        if (this.onTemporaryTestUDB != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.onTemporaryTestUDB);
        }
        if (this.logicalGroup != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.logicalGroup);
        }
        if (this.ownershipToken != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.ownershipToken);
        }
        if (this.accountStatusUserType != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.accountStatusUserType);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it2 = this.metaTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H3N) {
                    H3N h3n = (H3N) obj;
                    Integer num = this.fbType;
                    boolean zA1S = AnonymousClass001.A1S(num);
                    Integer num2 = h3n.fbType;
                    if (GTE.A0A(num, num2, zA1S, AnonymousClass001.A1S(num2))) {
                        Boolean bool = this.onTemporaryTestUDB;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = h3n.onTemporaryTestUDB;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            String str = this.logicalGroup;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h3n.logicalGroup;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                String str3 = this.ownershipToken;
                                boolean zA1S4 = AnonymousClass001.A1S(str3);
                                String str4 = h3n.ownershipToken;
                                if (GTE.A0D(str3, str4, zA1S4, AnonymousClass001.A1S(str4))) {
                                    Integer num3 = this.accountStatusUserType;
                                    boolean zA1S5 = AnonymousClass001.A1S(num3);
                                    Integer num4 = h3n.accountStatusUserType;
                                    if (GTE.A0A(num3, num4, zA1S5, AnonymousClass001.A1S(num4))) {
                                        Long l = this.irisSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l);
                                        Long l2 = h3n.irisSeqId;
                                        if (GTE.A0B(l, l2, zA1S6, AnonymousClass001.A1S(l2))) {
                                            Long l3 = this.tqSeqId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l3);
                                            Long l4 = h3n.tqSeqId;
                                            if (GTE.A0B(l3, l4, zA1S7, AnonymousClass001.A1S(l4))) {
                                                Map map = this.requestContext;
                                                boolean zA1S8 = AnonymousClass001.A1S(map);
                                                Map map2 = h3n.requestContext;
                                                if (GTE.A0G(map, map2, zA1S8, AnonymousClass001.A1S(map2))) {
                                                    Integer num5 = this.randomNonce;
                                                    boolean zA1S9 = AnonymousClass001.A1S(num5);
                                                    Integer num6 = h3n.randomNonce;
                                                    if (GTE.A0A(num5, num6, zA1S9, AnonymousClass001.A1S(num6))) {
                                                        List list = this.irisTags;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list);
                                                        List list2 = h3n.irisTags;
                                                        if (GTE.A0E(list, list2, zA1S10, AnonymousClass001.A1S(list2))) {
                                                            List list3 = this.metaTags;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list3);
                                                            List list4 = h3n.metaTags;
                                                            if (!GTE.A0E(list3, list4, zA1S11, AnonymousClass001.A1S(list4))) {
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
        return Arrays.deepHashCode(new Object[]{this.fbType, this.onTemporaryTestUDB, this.logicalGroup, this.ownershipToken, this.accountStatusUserType, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
