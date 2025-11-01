package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3Z implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public List metaTags;
    public FEn mutation;
    public FP0 mutationType;
    public List participants;
    public Integer randomNonce;
    public Map requestContext;
    public Boolean snippetOnly;
    public Long tqSeqId;
    public EnumC182298hz ttl;
    public String type;
    public Map untypedData;
    public static final C58942lE A02 = ECF.A0z("messageMetadata", (byte) 12, 1);
    public static final C58942lE A0C = ECF.A0z("type", (byte) 11, 2);
    public static final C58942lE A0D = ECF.A0z("untypedData", DalvikInternals.IOPRIO_CLASS_SHIFT, 3);
    public static final C58942lE A0B = ECF.A0z("ttl", (byte) 8, 4);
    public static final C58942lE A04 = ECH.A0Y("mutation", (byte) 12);
    public static final C58942lE A05 = ECH.A0Z("mutationType", (byte) 8);
    public static final C58942lE A09 = ECH.A0a("snippetOnly", (byte) 2);
    public static final C58942lE A00 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A0A = ECK.A0m();
    public static final C58942lE A08 = ECF.A0z("requestContext", DalvikInternals.IOPRIO_CLASS_SHIFT, 1012);
    public static final C58942lE A07 = ECK.A0s();
    public static final C58942lE A06 = ECF.A0z("participants", (byte) 15, 1014);
    public static final C58942lE A01 = ECK.A0o();
    public static final C58942lE A03 = ECK.A0p();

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
            abstractC30253EFc.A0y(A02);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.type != null) {
            abstractC30253EFc.A0y(A0C);
            abstractC30253EFc.A12(this.type);
        }
        if (this.untypedData != null) {
            abstractC30253EFc.A0y(A0D);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.untypedData);
            Iterator itA12 = AnonymousClass001.A12(this.untypedData);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA12);
            }
        }
        if (this.ttl != null) {
            abstractC30253EFc.A0y(A0B);
            EnumC182298hz enumC182298hz = this.ttl;
            abstractC30253EFc.A0w(enumC182298hz == null ? 0 : enumC182298hz.value);
        }
        if (this.mutation != null) {
            abstractC30253EFc.A0y(A04);
            this.mutation.DM3(abstractC30253EFc);
        }
        if (this.mutationType != null) {
            abstractC30253EFc.A0y(A05);
            FP0 fp0 = this.mutationType;
            abstractC30253EFc.A0w(fp0 != null ? fp0.value : 0);
        }
        if (this.snippetOnly != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.snippetOnly);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA122 = AnonymousClass001.A12(this.requestContext);
            while (itA122.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA122);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.participants);
            Iterator it = this.participants.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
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
                if (obj instanceof H3Z) {
                    H3Z h3z = (H3Z) obj;
                    H5E h5e = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(h5e);
                    H5E h5e2 = h3z.messageMetadata;
                    if (GTE.A05(h5e, h5e2, zA1S, AnonymousClass001.A1S(h5e2))) {
                        String str = this.type;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h3z.type;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Map map = this.untypedData;
                            boolean zA1S3 = AnonymousClass001.A1S(map);
                            Map map2 = h3z.untypedData;
                            if (GTE.A0F(map, map2, zA1S3, AnonymousClass001.A1S(map2))) {
                                EnumC182298hz enumC182298hz = this.ttl;
                                boolean zA1S4 = AnonymousClass001.A1S(enumC182298hz);
                                EnumC182298hz enumC182298hz2 = h3z.ttl;
                                if (GTE.A06(enumC182298hz, enumC182298hz2, zA1S4, AnonymousClass001.A1S(enumC182298hz2))) {
                                    FEn fEn = this.mutation;
                                    boolean zA1S5 = AnonymousClass001.A1S(fEn);
                                    FEn fEn2 = h3z.mutation;
                                    if (GTE.A05(fEn, fEn2, zA1S5, AnonymousClass001.A1S(fEn2))) {
                                        FP0 fp0 = this.mutationType;
                                        boolean zA1S6 = AnonymousClass001.A1S(fp0);
                                        FP0 fp02 = h3z.mutationType;
                                        if (GTE.A06(fp0, fp02, zA1S6, AnonymousClass001.A1S(fp02))) {
                                            Boolean bool = this.snippetOnly;
                                            boolean zA1S7 = AnonymousClass001.A1S(bool);
                                            Boolean bool2 = h3z.snippetOnly;
                                            if (GTE.A07(bool, bool2, zA1S7, AnonymousClass001.A1S(bool2))) {
                                                Long l = this.irisSeqId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l);
                                                Long l2 = h3z.irisSeqId;
                                                if (GTE.A0B(l, l2, zA1S8, AnonymousClass001.A1S(l2))) {
                                                    Long l3 = this.tqSeqId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l3);
                                                    Long l4 = h3z.tqSeqId;
                                                    if (GTE.A0B(l3, l4, zA1S9, AnonymousClass001.A1S(l4))) {
                                                        Map map3 = this.requestContext;
                                                        boolean zA1S10 = AnonymousClass001.A1S(map3);
                                                        Map map4 = h3z.requestContext;
                                                        if (GTE.A0G(map3, map4, zA1S10, AnonymousClass001.A1S(map4))) {
                                                            Integer num = this.randomNonce;
                                                            boolean zA1S11 = AnonymousClass001.A1S(num);
                                                            Integer num2 = h3z.randomNonce;
                                                            if (GTE.A0A(num, num2, zA1S11, AnonymousClass001.A1S(num2))) {
                                                                List list = this.participants;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list);
                                                                List list2 = h3z.participants;
                                                                if (GTE.A0E(list, list2, zA1S12, AnonymousClass001.A1S(list2))) {
                                                                    List list3 = this.irisTags;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list3);
                                                                    List list4 = h3z.irisTags;
                                                                    if (GTE.A0E(list3, list4, zA1S13, AnonymousClass001.A1S(list4))) {
                                                                        List list5 = this.metaTags;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(list5);
                                                                        List list6 = h3z.metaTags;
                                                                        if (!GTE.A0E(list5, list6, zA1S14, AnonymousClass001.A1S(list6))) {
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
        return Arrays.deepHashCode(new Object[]{this.messageMetadata, this.type, this.untypedData, this.ttl, this.mutation, this.mutationType, this.snippetOnly, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
