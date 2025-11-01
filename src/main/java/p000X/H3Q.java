package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3Q implements InterfaceC36431HSl, Serializable, Cloneable {
    public List attachments;
    public Map data;
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public List metaTags;
    public List participants;
    public Integer randomNonce;
    public Map requestContext;
    public Long tqSeqId;
    public EnumC182298hz ttl;
    public static final C58942lE A04 = ECK.A0t();
    public static final C58942lE A00 = ECF.A0z("attachments", (byte) 15, 2);
    public static final C58942lE A0A = ECF.A0z("ttl", (byte) 8, 3);
    public static final C58942lE A01 = ECF.A0z("data", DalvikInternals.IOPRIO_CLASS_SHIFT, 4);
    public static final C58942lE A02 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A09 = ECK.A0m();
    public static final C58942lE A08 = ECF.A0z("requestContext", DalvikInternals.IOPRIO_CLASS_SHIFT, 1012);
    public static final C58942lE A07 = ECK.A0s();
    public static final C58942lE A06 = ECK.A0i();
    public static final C58942lE A03 = ECK.A0o();
    public static final C58942lE A05 = ECK.A0p();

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
            abstractC30253EFc.A0y(A04);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.attachments != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.attachments);
            Iterator it = this.attachments.iterator();
            while (it.hasNext()) {
                ECK.A1V(abstractC30253EFc, it);
            }
        }
        if (this.ttl != null) {
            abstractC30253EFc.A0y(A0A);
            EnumC182298hz enumC182298hz = this.ttl;
            abstractC30253EFc.A0w(enumC182298hz == null ? 0 : enumC182298hz.value);
        }
        if (this.data != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.data);
            Iterator itA12 = AnonymousClass001.A12(this.data);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA12);
            }
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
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
            Iterator it2 = this.participants.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it2);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it3 = this.irisTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it4 = this.metaTags.iterator();
            while (it4.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it4);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A09);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H3Q) {
                    H3Q h3q = (H3Q) obj;
                    H5E h5e = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(h5e);
                    H5E h5e2 = h3q.messageMetadata;
                    if (GTE.A05(h5e, h5e2, zA1S, AnonymousClass001.A1S(h5e2))) {
                        List list = this.attachments;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = h3q.attachments;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            EnumC182298hz enumC182298hz = this.ttl;
                            boolean zA1S3 = AnonymousClass001.A1S(enumC182298hz);
                            EnumC182298hz enumC182298hz2 = h3q.ttl;
                            if (GTE.A06(enumC182298hz, enumC182298hz2, zA1S3, AnonymousClass001.A1S(enumC182298hz2))) {
                                Map map = this.data;
                                boolean zA1S4 = AnonymousClass001.A1S(map);
                                Map map2 = h3q.data;
                                if (GTE.A0F(map, map2, zA1S4, AnonymousClass001.A1S(map2))) {
                                    Long l = this.irisSeqId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l);
                                    Long l2 = h3q.irisSeqId;
                                    if (GTE.A0B(l, l2, zA1S5, AnonymousClass001.A1S(l2))) {
                                        Long l3 = this.tqSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l3);
                                        Long l4 = h3q.tqSeqId;
                                        if (GTE.A0B(l3, l4, zA1S6, AnonymousClass001.A1S(l4))) {
                                            Map map3 = this.requestContext;
                                            boolean zA1S7 = AnonymousClass001.A1S(map3);
                                            Map map4 = h3q.requestContext;
                                            if (GTE.A0G(map3, map4, zA1S7, AnonymousClass001.A1S(map4))) {
                                                Integer num = this.randomNonce;
                                                boolean zA1S8 = AnonymousClass001.A1S(num);
                                                Integer num2 = h3q.randomNonce;
                                                if (GTE.A0A(num, num2, zA1S8, AnonymousClass001.A1S(num2))) {
                                                    List list3 = this.participants;
                                                    boolean zA1S9 = AnonymousClass001.A1S(list3);
                                                    List list4 = h3q.participants;
                                                    if (GTE.A0E(list3, list4, zA1S9, AnonymousClass001.A1S(list4))) {
                                                        List list5 = this.irisTags;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list5);
                                                        List list6 = h3q.irisTags;
                                                        if (GTE.A0E(list5, list6, zA1S10, AnonymousClass001.A1S(list6))) {
                                                            List list7 = this.metaTags;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list7);
                                                            List list8 = h3q.metaTags;
                                                            if (!GTE.A0E(list7, list8, zA1S11, AnonymousClass001.A1S(list8))) {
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
        return Arrays.deepHashCode(new Object[]{this.messageMetadata, this.attachments, this.ttl, this.data, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
