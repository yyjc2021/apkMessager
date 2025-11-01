package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H5D implements InterfaceC36431HSl, Serializable, Cloneable {
    public C35823H3n genericMap;
    public Long groupOriginatingOTID;
    public Integer groupThreadSubType;
    public H5F image;
    public Boolean isDisabled;
    public Long lastDisabledTimestamp;
    public C35829H3t migrationCID;
    public String name;
    public Map participants;
    public List previousParticipantFbIds;
    public FPZ promoteState;
    public Long promoteStateTimestampMs;
    public Boolean requiresSync;
    public Long searchRankTimestamp;
    public Long sequenceId;
    public C35827H3r threadKey;
    public EnumC182298hz ttl;
    public static final C58942lE A0F = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A0E = ECF.A0z("sequenceId", (byte) 10, 2);
    public static final C58942lE A07 = ECF.A0z("name", (byte) 11, 3);
    public static final C58942lE A03 = ECH.A0X("image", (byte) 12);
    public static final C58942lE A08 = ECF.A0z("participants", DalvikInternals.IOPRIO_CLASS_SHIFT, 5);
    public static final C58942lE A09 = ECF.A0z("previousParticipantFbIds", (byte) 15, 6);
    public static final C58942lE A0G = ECF.A0z("ttl", (byte) 8, 7);
    public static final C58942lE A0C = ECF.A0z("requiresSync", (byte) 2, 8);
    public static final C58942lE A00 = ECH.A0b("genericMap", (byte) 12);
    public static final C58942lE A06 = ECF.A0z("migrationCID", (byte) 12, 10);
    public static final C58942lE A04 = ECF.A0z("isDisabled", (byte) 2, 11);
    public static final C58942lE A05 = ECF.A0z("lastDisabledTimestamp", (byte) 10, 12);
    public static final C58942lE A0D = ECF.A0z("searchRankTimestamp", (byte) 10, 13);
    public static final C58942lE A02 = ECK.A0y("groupThreadSubType", (byte) 8);
    public static final C58942lE A01 = ECF.A0z("groupOriginatingOTID", (byte) 10, 15);
    public static final C58942lE A0A = ECK.A0z("promoteState", (byte) 8);
    public static final C58942lE A0B = ECK.A10("promoteStateTimestampMs", (byte) 10);

    public static void A00(H5D h5d) {
        if (h5d.threadKey == null) {
            throw FEj.A00(h5d);
        }
        if (h5d.sequenceId == null) {
            throw FEj.A02(h5d, "Required field 'sequenceId' was not present! Struct: ");
        }
        if (h5d.participants == null) {
            throw FEj.A02(h5d, "Required field 'participants' was not present! Struct: ");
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
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0F);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.sequenceId != null) {
            abstractC30253EFc.A0y(A0E);
            C18Q.A0T(abstractC30253EFc, this.sequenceId);
        }
        if (this.name != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.name);
        }
        if (this.image != null) {
            abstractC30253EFc.A0y(A03);
            this.image.DM3(abstractC30253EFc);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0G(abstractC30253EFc, (byte) 10, (byte) 12, this.participants.size());
            Iterator itA12 = AnonymousClass001.A12(this.participants);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C18Q.A0T(abstractC30253EFc, (Number) entryA13.getKey());
                ((H2Y) entryA13.getValue()).DM3(abstractC30253EFc);
            }
        }
        if (this.previousParticipantFbIds != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.previousParticipantFbIds, (byte) 10);
            Iterator it = this.previousParticipantFbIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.ttl != null) {
            abstractC30253EFc.A0y(A0G);
            EnumC182298hz enumC182298hz = this.ttl;
            abstractC30253EFc.A0w(enumC182298hz == null ? 0 : enumC182298hz.value);
        }
        if (this.requiresSync != null) {
            abstractC30253EFc.A0y(A0C);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.requiresSync);
        }
        if (this.genericMap != null) {
            abstractC30253EFc.A0y(A00);
            this.genericMap.DM3(abstractC30253EFc);
        }
        if (this.migrationCID != null) {
            abstractC30253EFc.A0y(A06);
            this.migrationCID.DM3(abstractC30253EFc);
        }
        if (this.isDisabled != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isDisabled);
        }
        if (this.lastDisabledTimestamp != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.lastDisabledTimestamp);
        }
        if (this.searchRankTimestamp != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.searchRankTimestamp);
        }
        if (this.groupThreadSubType != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.groupThreadSubType);
        }
        if (this.groupOriginatingOTID != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.groupOriginatingOTID);
        }
        if (this.promoteState != null) {
            abstractC30253EFc.A0y(A0A);
            FPZ fpz = this.promoteState;
            abstractC30253EFc.A0w(fpz != null ? fpz.value : 0);
        }
        if (this.promoteStateTimestampMs != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.promoteStateTimestampMs);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5D) {
                    H5D h5d = (H5D) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h5d.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.sequenceId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h5d.sequenceId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str = this.name;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h5d.name;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                H5F h5f = this.image;
                                boolean zA1S4 = AnonymousClass001.A1S(h5f);
                                H5F h5f2 = h5d.image;
                                if (GTE.A05(h5f, h5f2, zA1S4, AnonymousClass001.A1S(h5f2))) {
                                    Map map = this.participants;
                                    boolean zA1S5 = AnonymousClass001.A1S(map);
                                    Map map2 = h5d.participants;
                                    if (GTE.A0F(map, map2, zA1S5, AnonymousClass001.A1S(map2))) {
                                        List list = this.previousParticipantFbIds;
                                        boolean zA1S6 = AnonymousClass001.A1S(list);
                                        List list2 = h5d.previousParticipantFbIds;
                                        if (GTE.A0E(list, list2, zA1S6, AnonymousClass001.A1S(list2))) {
                                            EnumC182298hz enumC182298hz = this.ttl;
                                            boolean zA1S7 = AnonymousClass001.A1S(enumC182298hz);
                                            EnumC182298hz enumC182298hz2 = h5d.ttl;
                                            if (GTE.A06(enumC182298hz, enumC182298hz2, zA1S7, AnonymousClass001.A1S(enumC182298hz2))) {
                                                Boolean bool = this.requiresSync;
                                                boolean zA1S8 = AnonymousClass001.A1S(bool);
                                                Boolean bool2 = h5d.requiresSync;
                                                if (GTE.A07(bool, bool2, zA1S8, AnonymousClass001.A1S(bool2))) {
                                                    C35823H3n c35823H3n = this.genericMap;
                                                    boolean zA1S9 = AnonymousClass001.A1S(c35823H3n);
                                                    C35823H3n c35823H3n2 = h5d.genericMap;
                                                    if (GTE.A05(c35823H3n, c35823H3n2, zA1S9, AnonymousClass001.A1S(c35823H3n2))) {
                                                        C35829H3t c35829H3t = this.migrationCID;
                                                        boolean zA1S10 = AnonymousClass001.A1S(c35829H3t);
                                                        C35829H3t c35829H3t2 = h5d.migrationCID;
                                                        if (GTE.A05(c35829H3t, c35829H3t2, zA1S10, AnonymousClass001.A1S(c35829H3t2))) {
                                                            Boolean bool3 = this.isDisabled;
                                                            boolean zA1S11 = AnonymousClass001.A1S(bool3);
                                                            Boolean bool4 = h5d.isDisabled;
                                                            if (GTE.A07(bool3, bool4, zA1S11, AnonymousClass001.A1S(bool4))) {
                                                                Long l3 = this.lastDisabledTimestamp;
                                                                boolean zA1S12 = AnonymousClass001.A1S(l3);
                                                                Long l4 = h5d.lastDisabledTimestamp;
                                                                if (GTE.A0B(l3, l4, zA1S12, AnonymousClass001.A1S(l4))) {
                                                                    Long l5 = this.searchRankTimestamp;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(l5);
                                                                    Long l6 = h5d.searchRankTimestamp;
                                                                    if (GTE.A0B(l5, l6, zA1S13, AnonymousClass001.A1S(l6))) {
                                                                        Integer num = this.groupThreadSubType;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(num);
                                                                        Integer num2 = h5d.groupThreadSubType;
                                                                        if (GTE.A0A(num, num2, zA1S14, AnonymousClass001.A1S(num2))) {
                                                                            Long l7 = this.groupOriginatingOTID;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(l7);
                                                                            Long l8 = h5d.groupOriginatingOTID;
                                                                            if (GTE.A0B(l7, l8, zA1S15, AnonymousClass001.A1S(l8))) {
                                                                                FPZ fpz = this.promoteState;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(fpz);
                                                                                FPZ fpz2 = h5d.promoteState;
                                                                                if (GTE.A06(fpz, fpz2, zA1S16, AnonymousClass001.A1S(fpz2))) {
                                                                                    Long l9 = this.promoteStateTimestampMs;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(l9);
                                                                                    Long l10 = h5d.promoteStateTimestampMs;
                                                                                    if (!GTE.A0B(l9, l10, zA1S17, AnonymousClass001.A1S(l10))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.sequenceId, this.name, this.image, this.participants, this.previousParticipantFbIds, this.ttl, this.requiresSync, this.genericMap, this.migrationCID, this.isDisabled, this.lastDisabledTimestamp, this.searchRankTimestamp, this.groupThreadSubType, this.groupOriginatingOTID, this.promoteState, this.promoteStateTimestampMs});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
