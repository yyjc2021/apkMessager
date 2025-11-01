package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H3h, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35817H3h implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean acknowledged;
    public Boolean answered;
    public List callCaptureAttachments;
    public String callId;
    public Long duration;
    public FPB eventType;
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public List metaTags;
    public List participants;
    public Integer randomNonce;
    public Map requestContext;
    public Long startTime;
    public Long tqSeqId;
    public static final C58942lE A08 = ECK.A0t();
    public static final C58942lE A01 = new C58942lE("answered", (byte) 2, 2);
    public static final C58942lE A0D = ECF.A0z("startTime", (byte) 10, 3);
    public static final C58942lE A04 = ECH.A0X(TraceFieldType.Duration, (byte) 10);
    public static final C58942lE A05 = ECF.A0z("eventType", (byte) 8, 5);
    public static final C58942lE A00 = ECH.A0Z("acknowledged", (byte) 2);
    public static final C58942lE A03 = ECF.A0z("callId", (byte) 11, 7);
    public static final C58942lE A02 = ECF.A0z("callCaptureAttachments", (byte) 15, 8);
    public static final C58942lE A06 = ECK.A0q();
    public static final C58942lE A0E = ECK.A0m();
    public static final C58942lE A0C = ECK.A0r();
    public static final C58942lE A0B = ECK.A0s();
    public static final C58942lE A0A = ECK.A0i();
    public static final C58942lE A07 = ECK.A0o();
    public static final C58942lE A09 = ECK.A0p();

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
            abstractC30253EFc.A0y(A08);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.answered != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.answered);
        }
        if (this.startTime != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.startTime);
        }
        if (this.duration != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.duration);
        }
        if (this.eventType != null) {
            abstractC30253EFc.A0y(A05);
            FPB fpb = this.eventType;
            abstractC30253EFc.A0w(fpb == null ? 0 : fpb.value);
        }
        if (this.acknowledged != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.acknowledged);
        }
        if (this.callId != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.callId);
        }
        if (this.callCaptureAttachments != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.callCaptureAttachments);
            Iterator it = this.callCaptureAttachments.iterator();
            while (it.hasNext()) {
                ECK.A1V(abstractC30253EFc, it);
            }
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A0C);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A0B);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.participants);
            Iterator it2 = this.participants.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it2);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it3 = this.irisTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it4 = this.metaTags.iterator();
            while (it4.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it4);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0E);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35817H3h) {
                    C35817H3h c35817H3h = (C35817H3h) obj;
                    H5E h5e = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(h5e);
                    H5E h5e2 = c35817H3h.messageMetadata;
                    if (GTE.A05(h5e, h5e2, zA1S, AnonymousClass001.A1S(h5e2))) {
                        Boolean bool = this.answered;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c35817H3h.answered;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            Long l = this.startTime;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = c35817H3h.startTime;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.duration;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = c35817H3h.duration;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    FPB fpb = this.eventType;
                                    boolean zA1S5 = AnonymousClass001.A1S(fpb);
                                    FPB fpb2 = c35817H3h.eventType;
                                    if (GTE.A06(fpb, fpb2, zA1S5, AnonymousClass001.A1S(fpb2))) {
                                        Boolean bool3 = this.acknowledged;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool3);
                                        Boolean bool4 = c35817H3h.acknowledged;
                                        if (GTE.A07(bool3, bool4, zA1S6, AnonymousClass001.A1S(bool4))) {
                                            String str = this.callId;
                                            boolean zA1S7 = AnonymousClass001.A1S(str);
                                            String str2 = c35817H3h.callId;
                                            if (GTE.A0D(str, str2, zA1S7, AnonymousClass001.A1S(str2))) {
                                                List list = this.callCaptureAttachments;
                                                boolean zA1S8 = AnonymousClass001.A1S(list);
                                                List list2 = c35817H3h.callCaptureAttachments;
                                                if (GTE.A0E(list, list2, zA1S8, AnonymousClass001.A1S(list2))) {
                                                    Long l5 = this.irisSeqId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l5);
                                                    Long l6 = c35817H3h.irisSeqId;
                                                    if (GTE.A0B(l5, l6, zA1S9, AnonymousClass001.A1S(l6))) {
                                                        Long l7 = this.tqSeqId;
                                                        boolean zA1S10 = AnonymousClass001.A1S(l7);
                                                        Long l8 = c35817H3h.tqSeqId;
                                                        if (GTE.A0B(l7, l8, zA1S10, AnonymousClass001.A1S(l8))) {
                                                            Map map = this.requestContext;
                                                            boolean zA1S11 = AnonymousClass001.A1S(map);
                                                            Map map2 = c35817H3h.requestContext;
                                                            if (GTE.A0G(map, map2, zA1S11, AnonymousClass001.A1S(map2))) {
                                                                Integer num = this.randomNonce;
                                                                boolean zA1S12 = AnonymousClass001.A1S(num);
                                                                Integer num2 = c35817H3h.randomNonce;
                                                                if (GTE.A0A(num, num2, zA1S12, AnonymousClass001.A1S(num2))) {
                                                                    List list3 = this.participants;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list3);
                                                                    List list4 = c35817H3h.participants;
                                                                    if (GTE.A0E(list3, list4, zA1S13, AnonymousClass001.A1S(list4))) {
                                                                        List list5 = this.irisTags;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(list5);
                                                                        List list6 = c35817H3h.irisTags;
                                                                        if (GTE.A0E(list5, list6, zA1S14, AnonymousClass001.A1S(list6))) {
                                                                            List list7 = this.metaTags;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(list7);
                                                                            List list8 = c35817H3h.metaTags;
                                                                            if (!GTE.A0E(list7, list8, zA1S15, AnonymousClass001.A1S(list8))) {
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
        return Arrays.deepHashCode(new Object[]{this.messageMetadata, this.answered, this.startTime, this.duration, this.eventType, this.acknowledged, this.callId, this.callCaptureAttachments, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
