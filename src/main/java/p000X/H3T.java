package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3T implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean answered;
    public Long duration;
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public List metaTags;
    public List participants;
    public Integer randomNonce;
    public Map requestContext;
    public Long startTime;
    public Long tqSeqId;
    public static final C58942lE A04 = ECK.A0t();
    public static final C58942lE A00 = ECK.A0u("answered");
    public static final C58942lE A09 = ECF.A0z("startTime", (byte) 10, 3);
    public static final C58942lE A01 = ECH.A0X(TraceFieldType.Duration, (byte) 10);
    public static final C58942lE A02 = ECK.A0q();
    public static final C58942lE A0A = ECK.A0m();
    public static final C58942lE A08 = ECK.A0r();
    public static final C58942lE A07 = ECK.A0n();
    public static final C58942lE A06 = ECF.A0z("participants", (byte) 15, 1014);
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
        if (this.answered != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.answered);
        }
        if (this.startTime != null) {
            abstractC30253EFc.A0y(A09);
            C18Q.A0T(abstractC30253EFc, this.startTime);
        }
        if (this.duration != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.duration);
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
        if (this.participants != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.participants);
            Iterator it = this.participants.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A05);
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
                if (obj instanceof H3T) {
                    H3T h3t = (H3T) obj;
                    H5E h5e = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(h5e);
                    H5E h5e2 = h3t.messageMetadata;
                    if (GTE.A05(h5e, h5e2, zA1S, AnonymousClass001.A1S(h5e2))) {
                        Boolean bool = this.answered;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = h3t.answered;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            Long l = this.startTime;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h3t.startTime;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.duration;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = h3t.duration;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    Long l5 = this.irisSeqId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l5);
                                    Long l6 = h3t.irisSeqId;
                                    if (GTE.A0B(l5, l6, zA1S5, AnonymousClass001.A1S(l6))) {
                                        Long l7 = this.tqSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l7);
                                        Long l8 = h3t.tqSeqId;
                                        if (GTE.A0B(l7, l8, zA1S6, AnonymousClass001.A1S(l8))) {
                                            Map map = this.requestContext;
                                            boolean zA1S7 = AnonymousClass001.A1S(map);
                                            Map map2 = h3t.requestContext;
                                            if (GTE.A0G(map, map2, zA1S7, AnonymousClass001.A1S(map2))) {
                                                Integer num = this.randomNonce;
                                                boolean zA1S8 = AnonymousClass001.A1S(num);
                                                Integer num2 = h3t.randomNonce;
                                                if (GTE.A0A(num, num2, zA1S8, AnonymousClass001.A1S(num2))) {
                                                    List list = this.participants;
                                                    boolean zA1S9 = AnonymousClass001.A1S(list);
                                                    List list2 = h3t.participants;
                                                    if (GTE.A0E(list, list2, zA1S9, AnonymousClass001.A1S(list2))) {
                                                        List list3 = this.irisTags;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list3);
                                                        List list4 = h3t.irisTags;
                                                        if (GTE.A0E(list3, list4, zA1S10, AnonymousClass001.A1S(list4))) {
                                                            List list5 = this.metaTags;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list5);
                                                            List list6 = h3t.metaTags;
                                                            if (!GTE.A0E(list5, list6, zA1S11, AnonymousClass001.A1S(list6))) {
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
        return Arrays.deepHashCode(new Object[]{this.messageMetadata, this.answered, this.startTime, this.duration, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
