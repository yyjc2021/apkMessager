package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H3k, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35820H3k implements InterfaceC36431HSl, Serializable, Cloneable {
    public FPH approvalMode;
    public Long attemptId;
    public String backgroundColor;
    public List coCreatorIds;
    public C35821H3l createGroupMutationParams;
    public String description;
    public FPI discoverableMode;
    public String emoji;
    public String entryPoint;
    public Map extra;
    public Long fbGroupId;
    public String incomingBubbleColor;
    public FPJ joinableMode;
    public String name;
    public Long offlineThreadingId;
    public Boolean optInGroupsSync;
    public String outgoingBubbleColor;
    public List participants;
    public Long senderId;
    public Boolean shouldFetchThreadInfo;
    public String themeColor;
    public Boolean useExistingGroup;
    public FPK videoRoomMode;
    public static final C58942lE A0I = ECF.A0z("senderId", (byte) 10, 1);
    public static final C58942lE A0H = ECF.A0z("participants", (byte) 15, 2);
    public static final C58942lE A0A = ECK.A0w("fbGroupId", (byte) 10);
    public static final C58942lE A03 = ECH.A0X("coCreatorIds", (byte) 15);
    public static final C58942lE A0E = ECH.A0Y("offlineThreadingId", (byte) 10);
    public static final C58942lE A0D = ECF.A0z("name", (byte) 11, 6);
    public static final C58942lE A05 = ECH.A0a("description", (byte) 11);
    public static final C58942lE A00 = new C58942lE("approvalMode", (byte) 8, 8);
    public static final C58942lE A0C = ECH.A0b("joinableMode", (byte) 8);
    public static final C58942lE A06 = ECF.A0z("discoverableMode", (byte) 8, 10);
    public static final C58942lE A0M = ECF.A0z("videoRoomMode", (byte) 8, 11);
    public static final C58942lE A07 = ECF.A0z("emoji", (byte) 11, 12);
    public static final C58942lE A02 = ECF.A0z("backgroundColor", (byte) 11, 13);
    public static final C58942lE A0K = ECK.A0y("themeColor", (byte) 11);
    public static final C58942lE A0G = ECF.A0z("outgoingBubbleColor", (byte) 11, 15);
    public static final C58942lE A0B = ECK.A0z("incomingBubbleColor", (byte) 11);
    public static final C58942lE A08 = ECK.A10("entryPoint", (byte) 11);
    public static final C58942lE A0J = ECF.A0z("shouldFetchThreadInfo", (byte) 2, 18);
    public static final C58942lE A04 = ECF.A0z("createGroupMutationParams", (byte) 12, 19);
    public static final C58942lE A0L = ECF.A0z("useExistingGroup", (byte) 2, 20);
    public static final C58942lE A01 = ECF.A0z("attemptId", (byte) 10, 21);
    public static final C58942lE A0F = ECF.A0z("optInGroupsSync", (byte) 2, 22);
    public static final C58942lE A09 = ECF.A0z("extra", DalvikInternals.IOPRIO_CLASS_SHIFT, 99);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.senderId != null) {
            abstractC30253EFc.A0y(A0I);
            C18Q.A0T(abstractC30253EFc, this.senderId);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A0H);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.participants);
            Iterator it = this.participants.iterator();
            while (it.hasNext()) {
                ((H5H) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.fbGroupId != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.fbGroupId);
        }
        if (this.coCreatorIds != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.coCreatorIds, (byte) 11);
            Iterator it2 = this.coCreatorIds.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A0E);
            C18Q.A0T(abstractC30253EFc, this.offlineThreadingId);
        }
        if (this.name != null) {
            abstractC30253EFc.A0y(A0D);
            abstractC30253EFc.A12(this.name);
        }
        if (this.description != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.description);
        }
        if (this.approvalMode != null) {
            abstractC30253EFc.A0y(A00);
            FPH fph = this.approvalMode;
            abstractC30253EFc.A0w(fph == null ? 0 : fph.value);
        }
        if (this.joinableMode != null) {
            abstractC30253EFc.A0y(A0C);
            FPJ fpj = this.joinableMode;
            abstractC30253EFc.A0w(fpj == null ? 0 : fpj.value);
        }
        if (this.discoverableMode != null) {
            abstractC30253EFc.A0y(A06);
            FPI fpi = this.discoverableMode;
            abstractC30253EFc.A0w(fpi == null ? 0 : fpi.value);
        }
        if (this.videoRoomMode != null) {
            abstractC30253EFc.A0y(A0M);
            FPK fpk = this.videoRoomMode;
            abstractC30253EFc.A0w(fpk != null ? fpk.value : 0);
        }
        if (this.emoji != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.emoji);
        }
        if (this.backgroundColor != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.backgroundColor);
        }
        if (this.themeColor != null) {
            abstractC30253EFc.A0y(A0K);
            abstractC30253EFc.A12(this.themeColor);
        }
        if (this.outgoingBubbleColor != null) {
            abstractC30253EFc.A0y(A0G);
            abstractC30253EFc.A12(this.outgoingBubbleColor);
        }
        if (this.incomingBubbleColor != null) {
            abstractC30253EFc.A0y(A0B);
            abstractC30253EFc.A12(this.incomingBubbleColor);
        }
        if (this.entryPoint != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.entryPoint);
        }
        if (this.shouldFetchThreadInfo != null) {
            abstractC30253EFc.A0y(A0J);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldFetchThreadInfo);
        }
        if (this.createGroupMutationParams != null) {
            abstractC30253EFc.A0y(A04);
            this.createGroupMutationParams.DM3(abstractC30253EFc);
        }
        if (this.useExistingGroup != null) {
            abstractC30253EFc.A0y(A0L);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.useExistingGroup);
        }
        if (this.attemptId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.attemptId);
        }
        if (this.optInGroupsSync != null) {
            abstractC30253EFc.A0y(A0F);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.optInGroupsSync);
        }
        if (this.extra != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.extra);
            Iterator itA12 = AnonymousClass001.A12(this.extra);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA12);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35820H3k) {
                    C35820H3k c35820H3k = (C35820H3k) obj;
                    Long l = this.senderId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35820H3k.senderId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        List list = this.participants;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35820H3k.participants;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            Long l3 = this.fbGroupId;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c35820H3k.fbGroupId;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                List list3 = this.coCreatorIds;
                                boolean zA1S4 = AnonymousClass001.A1S(list3);
                                List list4 = c35820H3k.coCreatorIds;
                                if (GTE.A0E(list3, list4, zA1S4, AnonymousClass001.A1S(list4))) {
                                    Long l5 = this.offlineThreadingId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l5);
                                    Long l6 = c35820H3k.offlineThreadingId;
                                    if (GTE.A0B(l5, l6, zA1S5, AnonymousClass001.A1S(l6))) {
                                        String str = this.name;
                                        boolean zA1S6 = AnonymousClass001.A1S(str);
                                        String str2 = c35820H3k.name;
                                        if (GTE.A0D(str, str2, zA1S6, AnonymousClass001.A1S(str2))) {
                                            String str3 = this.description;
                                            boolean zA1S7 = AnonymousClass001.A1S(str3);
                                            String str4 = c35820H3k.description;
                                            if (GTE.A0D(str3, str4, zA1S7, AnonymousClass001.A1S(str4))) {
                                                FPH fph = this.approvalMode;
                                                boolean zA1S8 = AnonymousClass001.A1S(fph);
                                                FPH fph2 = c35820H3k.approvalMode;
                                                if (GTE.A06(fph, fph2, zA1S8, AnonymousClass001.A1S(fph2))) {
                                                    FPJ fpj = this.joinableMode;
                                                    boolean zA1S9 = AnonymousClass001.A1S(fpj);
                                                    FPJ fpj2 = c35820H3k.joinableMode;
                                                    if (GTE.A06(fpj, fpj2, zA1S9, AnonymousClass001.A1S(fpj2))) {
                                                        FPI fpi = this.discoverableMode;
                                                        boolean zA1S10 = AnonymousClass001.A1S(fpi);
                                                        FPI fpi2 = c35820H3k.discoverableMode;
                                                        if (GTE.A06(fpi, fpi2, zA1S10, AnonymousClass001.A1S(fpi2))) {
                                                            FPK fpk = this.videoRoomMode;
                                                            boolean zA1S11 = AnonymousClass001.A1S(fpk);
                                                            FPK fpk2 = c35820H3k.videoRoomMode;
                                                            if (GTE.A06(fpk, fpk2, zA1S11, AnonymousClass001.A1S(fpk2))) {
                                                                String str5 = this.emoji;
                                                                boolean zA1S12 = AnonymousClass001.A1S(str5);
                                                                String str6 = c35820H3k.emoji;
                                                                if (GTE.A0D(str5, str6, zA1S12, AnonymousClass001.A1S(str6))) {
                                                                    String str7 = this.backgroundColor;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(str7);
                                                                    String str8 = c35820H3k.backgroundColor;
                                                                    if (GTE.A0D(str7, str8, zA1S13, AnonymousClass001.A1S(str8))) {
                                                                        String str9 = this.themeColor;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(str9);
                                                                        String str10 = c35820H3k.themeColor;
                                                                        if (GTE.A0D(str9, str10, zA1S14, AnonymousClass001.A1S(str10))) {
                                                                            String str11 = this.outgoingBubbleColor;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(str11);
                                                                            String str12 = c35820H3k.outgoingBubbleColor;
                                                                            if (GTE.A0D(str11, str12, zA1S15, AnonymousClass001.A1S(str12))) {
                                                                                String str13 = this.incomingBubbleColor;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(str13);
                                                                                String str14 = c35820H3k.incomingBubbleColor;
                                                                                if (GTE.A0D(str13, str14, zA1S16, AnonymousClass001.A1S(str14))) {
                                                                                    String str15 = this.entryPoint;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(str15);
                                                                                    String str16 = c35820H3k.entryPoint;
                                                                                    if (GTE.A0D(str15, str16, zA1S17, AnonymousClass001.A1S(str16))) {
                                                                                        Boolean bool = this.shouldFetchThreadInfo;
                                                                                        boolean zA1S18 = AnonymousClass001.A1S(bool);
                                                                                        Boolean bool2 = c35820H3k.shouldFetchThreadInfo;
                                                                                        if (GTE.A07(bool, bool2, zA1S18, AnonymousClass001.A1S(bool2))) {
                                                                                            C35821H3l c35821H3l = this.createGroupMutationParams;
                                                                                            boolean zA1S19 = AnonymousClass001.A1S(c35821H3l);
                                                                                            C35821H3l c35821H3l2 = c35820H3k.createGroupMutationParams;
                                                                                            if (GTE.A05(c35821H3l, c35821H3l2, zA1S19, AnonymousClass001.A1S(c35821H3l2))) {
                                                                                                Boolean bool3 = this.useExistingGroup;
                                                                                                boolean zA1S20 = AnonymousClass001.A1S(bool3);
                                                                                                Boolean bool4 = c35820H3k.useExistingGroup;
                                                                                                if (GTE.A07(bool3, bool4, zA1S20, AnonymousClass001.A1S(bool4))) {
                                                                                                    Long l7 = this.attemptId;
                                                                                                    boolean zA1S21 = AnonymousClass001.A1S(l7);
                                                                                                    Long l8 = c35820H3k.attemptId;
                                                                                                    if (GTE.A0B(l7, l8, zA1S21, AnonymousClass001.A1S(l8))) {
                                                                                                        Boolean bool5 = this.optInGroupsSync;
                                                                                                        boolean zA1S22 = AnonymousClass001.A1S(bool5);
                                                                                                        Boolean bool6 = c35820H3k.optInGroupsSync;
                                                                                                        if (GTE.A07(bool5, bool6, zA1S22, AnonymousClass001.A1S(bool6))) {
                                                                                                            Map map = this.extra;
                                                                                                            boolean zA1S23 = AnonymousClass001.A1S(map);
                                                                                                            Map map2 = c35820H3k.extra;
                                                                                                            if (!GTE.A0F(map, map2, zA1S23, AnonymousClass001.A1S(map2))) {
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
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.senderId, this.participants, this.fbGroupId, this.coCreatorIds, this.offlineThreadingId, this.name, this.description, this.approvalMode, this.joinableMode, this.discoverableMode, this.videoRoomMode, this.emoji, this.backgroundColor, this.themeColor, this.outgoingBubbleColor, this.incomingBubbleColor, this.entryPoint, this.shouldFetchThreadInfo, this.createGroupMutationParams, this.useExistingGroup, this.attemptId, this.optInGroupsSync, this.extra});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
