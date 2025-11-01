package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H3m, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35822H3m implements InterfaceC36431HSl, Serializable, Cloneable {
    public String androidKeyHash;
    public String attemptId;
    public Long attributionAppId;
    public String body;
    public Map broadcastRecipients;
    public Map clientTags;
    public H2F coordinates;
    public String copyAttachmentId;
    public String copyMessageId;
    public String externalAttachmentUrl;
    public String fbTraceMeta;
    public Integer forwardScore;
    public Map genericMetadata;
    public EnumC32541FOr imageType;
    public String iosBundleId;
    public Boolean isDialtone;
    public Boolean isForwarded;
    public Boolean isSelfForwarded;
    public H2H locationAttachment;
    public Map logInfo;
    public Long markReadWatermarkTimestamp;
    public List mediaAttachmentIds;
    public C35733H0b messagePowerUpData;
    public Long msgAttemptId;
    public String navigationChain;
    public String objectAttachment;
    public Long offlineThreadingId;
    public String originalCopyMessageId;
    public Integer refCode;
    public String repliedToMessageId;
    public FPL replyType;
    public Long senderFbid;
    public C35774H1q shareInformTreatment;
    public Boolean skipAndroidHashCheck;
    public Long soundBiteId;

    /* renamed from: to */
    public String f2007to;
    public Integer ttl;
    public static final C58942lE A0Z = ECF.A0z("to", (byte) 11, 1);
    public static final C58942lE A03 = new C58942lE("body", HIL.A00(55), (byte) 11, 2);
    public static final C58942lE A0Q = ECF.A0z("offlineThreadingId", (byte) 10, 3);
    public static final C58942lE A06 = ECF.A0z("coordinates", (byte) 12, 4);
    public static final C58942lE A05 = ECF.A0z("clientTags", DalvikInternals.IOPRIO_CLASS_SHIFT, 5);
    public static final C58942lE A0P = ECH.A0Z("objectAttachment", (byte) 11);
    public static final C58942lE A08 = ECH.A0a("copyMessageId", (byte) 11);
    public static final C58942lE A07 = ECF.A0z("copyAttachmentId", (byte) 11, 8);
    public static final C58942lE A0L = ECF.A0z("mediaAttachmentIds", (byte) 15, 9);
    public static final C58942lE A0A = ECF.A0z("fbTraceMeta", (byte) 11, 10);
    public static final C58942lE A0D = ECF.A0z("imageType", (byte) 8, 11);
    public static final C58942lE A0V = ECF.A0z("senderFbid", (byte) 10, 12);
    public static final C58942lE A04 = new C58942lE("broadcastRecipients", DalvikInternals.IOPRIO_CLASS_SHIFT, 13);
    public static final C58942lE A02 = ECK.A0y("attributionAppId", (byte) 10);
    public static final C58942lE A0E = ECF.A0z("iosBundleId", (byte) 11, 15);
    public static final C58942lE A00 = ECK.A0z("androidKeyHash", (byte) 11);
    public static final C58942lE A0I = ECK.A10("locationAttachment", (byte) 12);
    public static final C58942lE A0a = ECF.A0z("ttl", (byte) 8, 18);
    public static final C58942lE A0S = ECF.A0z("refCode", (byte) 8, 19);
    public static final C58942lE A0C = ECF.A0z("genericMetadata", DalvikInternals.IOPRIO_CLASS_SHIFT, 20);
    public static final C58942lE A0K = ECF.A0z("markReadWatermarkTimestamp", (byte) 10, 21);
    public static final C58942lE A01 = ECF.A0z("attemptId", (byte) 11, 22);
    public static final C58942lE A0F = ECF.A0z("isDialtone", (byte) 2, 23);
    public static final C58942lE A0N = ECF.A0z("msgAttemptId", (byte) 10, 24);
    public static final C58942lE A09 = ECF.A0z("externalAttachmentUrl", (byte) 11, 25);
    public static final C58942lE A0X = ECF.A0z("skipAndroidHashCheck", (byte) 2, 26);
    public static final C58942lE A0R = ECF.A0z("originalCopyMessageId", (byte) 11, 27);
    public static final C58942lE A0T = ECF.A0z("repliedToMessageId", (byte) 11, 28);
    public static final C58942lE A0J = ECF.A0z("logInfo", DalvikInternals.IOPRIO_CLASS_SHIFT, 29);
    public static final C58942lE A0H = ECF.A0z("isSelfForwarded", (byte) 2, 30);
    public static final C58942lE A0M = ECF.A0z("messagePowerUpData", (byte) 12, 31);
    public static final C58942lE A0Y = ECF.A0z("soundBiteId", (byte) 10, 32);
    public static final C58942lE A0B = ECF.A0z("forwardScore", (byte) 8, 33);
    public static final C58942lE A0G = ECF.A0z("isForwarded", (byte) 2, 34);
    public static final C58942lE A0U = ECF.A0z("replyType", (byte) 8, 35);
    public static final C58942lE A0W = ECF.A0z("shareInformTreatment", (byte) 12, 36);
    public static final C58942lE A0O = ECF.A0z("navigationChain", (byte) 11, 37);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.f2007to != null) {
            abstractC30253EFc.A0y(A0Z);
            abstractC30253EFc.A12(this.f2007to);
        }
        if (this.body != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.body);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A0Q);
            C18Q.A0T(abstractC30253EFc, this.offlineThreadingId);
        }
        if (this.coordinates != null) {
            abstractC30253EFc.A0y(A06);
            this.coordinates.DM3(abstractC30253EFc);
        }
        if (this.clientTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.clientTags);
            Iterator itA12 = AnonymousClass001.A12(this.clientTags);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA12);
            }
        }
        if (this.objectAttachment != null) {
            abstractC30253EFc.A0y(A0P);
            abstractC30253EFc.A12(this.objectAttachment);
        }
        if (this.copyMessageId != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.copyMessageId);
        }
        if (this.copyAttachmentId != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.copyAttachmentId);
        }
        if (this.mediaAttachmentIds != null) {
            abstractC30253EFc.A0y(A0L);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.mediaAttachmentIds, (byte) 11);
            Iterator it = this.mediaAttachmentIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.fbTraceMeta != null) {
            abstractC30253EFc.A0y(A0A);
            abstractC30253EFc.A12(this.fbTraceMeta);
        }
        if (this.imageType != null) {
            abstractC30253EFc.A0y(A0D);
            EnumC32541FOr enumC32541FOr = this.imageType;
            abstractC30253EFc.A0w(enumC32541FOr == null ? 0 : enumC32541FOr.value);
        }
        if (this.senderFbid != null) {
            abstractC30253EFc.A0y(A0V);
            C18Q.A0T(abstractC30253EFc, this.senderFbid);
        }
        if (this.broadcastRecipients != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.broadcastRecipients);
            Iterator itA122 = AnonymousClass001.A12(this.broadcastRecipients);
            while (itA122.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA122);
            }
        }
        if (this.attributionAppId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.attributionAppId);
        }
        if (this.iosBundleId != null) {
            abstractC30253EFc.A0y(A0E);
            abstractC30253EFc.A12(this.iosBundleId);
        }
        if (this.androidKeyHash != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.androidKeyHash);
        }
        if (this.locationAttachment != null) {
            abstractC30253EFc.A0y(A0I);
            this.locationAttachment.DM3(abstractC30253EFc);
        }
        if (this.ttl != null) {
            abstractC30253EFc.A0y(A0a);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.ttl);
        }
        if (this.refCode != null) {
            abstractC30253EFc.A0y(A0S);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.refCode);
        }
        if (this.genericMetadata != null) {
            abstractC30253EFc.A0y(A0C);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.genericMetadata);
            Iterator itA123 = AnonymousClass001.A12(this.genericMetadata);
            while (itA123.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA123);
            }
        }
        if (this.markReadWatermarkTimestamp != null) {
            abstractC30253EFc.A0y(A0K);
            C18Q.A0T(abstractC30253EFc, this.markReadWatermarkTimestamp);
        }
        if (this.attemptId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.attemptId);
        }
        if (this.isDialtone != null) {
            abstractC30253EFc.A0y(A0F);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isDialtone);
        }
        if (this.msgAttemptId != null) {
            abstractC30253EFc.A0y(A0N);
            C18Q.A0T(abstractC30253EFc, this.msgAttemptId);
        }
        if (this.externalAttachmentUrl != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.externalAttachmentUrl);
        }
        if (this.skipAndroidHashCheck != null) {
            abstractC30253EFc.A0y(A0X);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.skipAndroidHashCheck);
        }
        if (this.originalCopyMessageId != null) {
            abstractC30253EFc.A0y(A0R);
            abstractC30253EFc.A12(this.originalCopyMessageId);
        }
        if (this.repliedToMessageId != null) {
            abstractC30253EFc.A0y(A0T);
            abstractC30253EFc.A12(this.repliedToMessageId);
        }
        if (this.logInfo != null) {
            abstractC30253EFc.A0y(A0J);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.logInfo);
            Iterator itA124 = AnonymousClass001.A12(this.logInfo);
            while (itA124.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA124);
            }
        }
        if (this.isSelfForwarded != null) {
            abstractC30253EFc.A0y(A0H);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isSelfForwarded);
        }
        if (this.messagePowerUpData != null) {
            abstractC30253EFc.A0y(A0M);
            this.messagePowerUpData.DM3(abstractC30253EFc);
        }
        if (this.soundBiteId != null) {
            abstractC30253EFc.A0y(A0Y);
            C18Q.A0T(abstractC30253EFc, this.soundBiteId);
        }
        if (this.forwardScore != null) {
            abstractC30253EFc.A0y(A0B);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.forwardScore);
        }
        if (this.isForwarded != null) {
            abstractC30253EFc.A0y(A0G);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isForwarded);
        }
        if (this.replyType != null) {
            abstractC30253EFc.A0y(A0U);
            FPL fpl = this.replyType;
            abstractC30253EFc.A0w(fpl != null ? fpl.value : 0);
        }
        if (this.shareInformTreatment != null) {
            abstractC30253EFc.A0y(A0W);
            this.shareInformTreatment.DM3(abstractC30253EFc);
        }
        if (this.navigationChain != null) {
            abstractC30253EFc.A0y(A0O);
            abstractC30253EFc.A12(this.navigationChain);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35822H3m) {
                    C35822H3m c35822H3m = (C35822H3m) obj;
                    String str = this.f2007to;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35822H3m.f2007to;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.body;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c35822H3m.body;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            Long l = this.offlineThreadingId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = c35822H3m.offlineThreadingId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                H2F h2f = this.coordinates;
                                boolean zA1S4 = AnonymousClass001.A1S(h2f);
                                H2F h2f2 = c35822H3m.coordinates;
                                if (GTE.A05(h2f, h2f2, zA1S4, AnonymousClass001.A1S(h2f2))) {
                                    Map map = this.clientTags;
                                    boolean zA1S5 = AnonymousClass001.A1S(map);
                                    Map map2 = c35822H3m.clientTags;
                                    if (GTE.A0F(map, map2, zA1S5, AnonymousClass001.A1S(map2))) {
                                        String str5 = this.objectAttachment;
                                        boolean zA1S6 = AnonymousClass001.A1S(str5);
                                        String str6 = c35822H3m.objectAttachment;
                                        if (GTE.A0D(str5, str6, zA1S6, AnonymousClass001.A1S(str6))) {
                                            String str7 = this.copyMessageId;
                                            boolean zA1S7 = AnonymousClass001.A1S(str7);
                                            String str8 = c35822H3m.copyMessageId;
                                            if (GTE.A0D(str7, str8, zA1S7, AnonymousClass001.A1S(str8))) {
                                                String str9 = this.copyAttachmentId;
                                                boolean zA1S8 = AnonymousClass001.A1S(str9);
                                                String str10 = c35822H3m.copyAttachmentId;
                                                if (GTE.A0D(str9, str10, zA1S8, AnonymousClass001.A1S(str10))) {
                                                    List list = this.mediaAttachmentIds;
                                                    boolean zA1S9 = AnonymousClass001.A1S(list);
                                                    List list2 = c35822H3m.mediaAttachmentIds;
                                                    if (GTE.A0E(list, list2, zA1S9, AnonymousClass001.A1S(list2))) {
                                                        String str11 = this.fbTraceMeta;
                                                        boolean zA1S10 = AnonymousClass001.A1S(str11);
                                                        String str12 = c35822H3m.fbTraceMeta;
                                                        if (GTE.A0D(str11, str12, zA1S10, AnonymousClass001.A1S(str12))) {
                                                            EnumC32541FOr enumC32541FOr = this.imageType;
                                                            boolean zA1S11 = AnonymousClass001.A1S(enumC32541FOr);
                                                            EnumC32541FOr enumC32541FOr2 = c35822H3m.imageType;
                                                            if (GTE.A06(enumC32541FOr, enumC32541FOr2, zA1S11, AnonymousClass001.A1S(enumC32541FOr2))) {
                                                                Long l3 = this.senderFbid;
                                                                boolean zA1S12 = AnonymousClass001.A1S(l3);
                                                                Long l4 = c35822H3m.senderFbid;
                                                                if (GTE.A0B(l3, l4, zA1S12, AnonymousClass001.A1S(l4))) {
                                                                    Map map3 = this.broadcastRecipients;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(map3);
                                                                    Map map4 = c35822H3m.broadcastRecipients;
                                                                    if (GTE.A0F(map3, map4, zA1S13, AnonymousClass001.A1S(map4))) {
                                                                        Long l5 = this.attributionAppId;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(l5);
                                                                        Long l6 = c35822H3m.attributionAppId;
                                                                        if (GTE.A0B(l5, l6, zA1S14, AnonymousClass001.A1S(l6))) {
                                                                            String str13 = this.iosBundleId;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(str13);
                                                                            String str14 = c35822H3m.iosBundleId;
                                                                            if (GTE.A0D(str13, str14, zA1S15, AnonymousClass001.A1S(str14))) {
                                                                                String str15 = this.androidKeyHash;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(str15);
                                                                                String str16 = c35822H3m.androidKeyHash;
                                                                                if (GTE.A0D(str15, str16, zA1S16, AnonymousClass001.A1S(str16))) {
                                                                                    H2H h2h = this.locationAttachment;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(h2h);
                                                                                    H2H h2h2 = c35822H3m.locationAttachment;
                                                                                    if (GTE.A05(h2h, h2h2, zA1S17, AnonymousClass001.A1S(h2h2))) {
                                                                                        Integer num = this.ttl;
                                                                                        boolean zA1S18 = AnonymousClass001.A1S(num);
                                                                                        Integer num2 = c35822H3m.ttl;
                                                                                        if (GTE.A0A(num, num2, zA1S18, AnonymousClass001.A1S(num2))) {
                                                                                            Integer num3 = this.refCode;
                                                                                            boolean zA1S19 = AnonymousClass001.A1S(num3);
                                                                                            Integer num4 = c35822H3m.refCode;
                                                                                            if (GTE.A0A(num3, num4, zA1S19, AnonymousClass001.A1S(num4))) {
                                                                                                Map map5 = this.genericMetadata;
                                                                                                boolean zA1S20 = AnonymousClass001.A1S(map5);
                                                                                                Map map6 = c35822H3m.genericMetadata;
                                                                                                if (GTE.A0F(map5, map6, zA1S20, AnonymousClass001.A1S(map6))) {
                                                                                                    Long l7 = this.markReadWatermarkTimestamp;
                                                                                                    boolean zA1S21 = AnonymousClass001.A1S(l7);
                                                                                                    Long l8 = c35822H3m.markReadWatermarkTimestamp;
                                                                                                    if (GTE.A0B(l7, l8, zA1S21, AnonymousClass001.A1S(l8))) {
                                                                                                        String str17 = this.attemptId;
                                                                                                        boolean zA1S22 = AnonymousClass001.A1S(str17);
                                                                                                        String str18 = c35822H3m.attemptId;
                                                                                                        if (GTE.A0D(str17, str18, zA1S22, AnonymousClass001.A1S(str18))) {
                                                                                                            Boolean bool = this.isDialtone;
                                                                                                            boolean zA1S23 = AnonymousClass001.A1S(bool);
                                                                                                            Boolean bool2 = c35822H3m.isDialtone;
                                                                                                            if (GTE.A07(bool, bool2, zA1S23, AnonymousClass001.A1S(bool2))) {
                                                                                                                Long l9 = this.msgAttemptId;
                                                                                                                boolean zA1S24 = AnonymousClass001.A1S(l9);
                                                                                                                Long l10 = c35822H3m.msgAttemptId;
                                                                                                                if (GTE.A0B(l9, l10, zA1S24, AnonymousClass001.A1S(l10))) {
                                                                                                                    String str19 = this.externalAttachmentUrl;
                                                                                                                    boolean zA1S25 = AnonymousClass001.A1S(str19);
                                                                                                                    String str20 = c35822H3m.externalAttachmentUrl;
                                                                                                                    if (GTE.A0D(str19, str20, zA1S25, AnonymousClass001.A1S(str20))) {
                                                                                                                        Boolean bool3 = this.skipAndroidHashCheck;
                                                                                                                        boolean zA1S26 = AnonymousClass001.A1S(bool3);
                                                                                                                        Boolean bool4 = c35822H3m.skipAndroidHashCheck;
                                                                                                                        if (GTE.A07(bool3, bool4, zA1S26, AnonymousClass001.A1S(bool4))) {
                                                                                                                            String str21 = this.originalCopyMessageId;
                                                                                                                            boolean zA1S27 = AnonymousClass001.A1S(str21);
                                                                                                                            String str22 = c35822H3m.originalCopyMessageId;
                                                                                                                            if (GTE.A0D(str21, str22, zA1S27, AnonymousClass001.A1S(str22))) {
                                                                                                                                String str23 = this.repliedToMessageId;
                                                                                                                                boolean zA1S28 = AnonymousClass001.A1S(str23);
                                                                                                                                String str24 = c35822H3m.repliedToMessageId;
                                                                                                                                if (GTE.A0D(str23, str24, zA1S28, AnonymousClass001.A1S(str24))) {
                                                                                                                                    Map map7 = this.logInfo;
                                                                                                                                    boolean zA1S29 = AnonymousClass001.A1S(map7);
                                                                                                                                    Map map8 = c35822H3m.logInfo;
                                                                                                                                    if (GTE.A0F(map7, map8, zA1S29, AnonymousClass001.A1S(map8))) {
                                                                                                                                        Boolean bool5 = this.isSelfForwarded;
                                                                                                                                        boolean zA1S30 = AnonymousClass001.A1S(bool5);
                                                                                                                                        Boolean bool6 = c35822H3m.isSelfForwarded;
                                                                                                                                        if (GTE.A07(bool5, bool6, zA1S30, AnonymousClass001.A1S(bool6))) {
                                                                                                                                            C35733H0b c35733H0b = this.messagePowerUpData;
                                                                                                                                            boolean zA1S31 = AnonymousClass001.A1S(c35733H0b);
                                                                                                                                            C35733H0b c35733H0b2 = c35822H3m.messagePowerUpData;
                                                                                                                                            if (GTE.A05(c35733H0b, c35733H0b2, zA1S31, AnonymousClass001.A1S(c35733H0b2))) {
                                                                                                                                                Long l11 = this.soundBiteId;
                                                                                                                                                boolean zA1S32 = AnonymousClass001.A1S(l11);
                                                                                                                                                Long l12 = c35822H3m.soundBiteId;
                                                                                                                                                if (GTE.A0B(l11, l12, zA1S32, AnonymousClass001.A1S(l12))) {
                                                                                                                                                    Integer num5 = this.forwardScore;
                                                                                                                                                    boolean zA1S33 = AnonymousClass001.A1S(num5);
                                                                                                                                                    Integer num6 = c35822H3m.forwardScore;
                                                                                                                                                    if (GTE.A0A(num5, num6, zA1S33, AnonymousClass001.A1S(num6))) {
                                                                                                                                                        Boolean bool7 = this.isForwarded;
                                                                                                                                                        boolean zA1S34 = AnonymousClass001.A1S(bool7);
                                                                                                                                                        Boolean bool8 = c35822H3m.isForwarded;
                                                                                                                                                        if (GTE.A07(bool7, bool8, zA1S34, AnonymousClass001.A1S(bool8))) {
                                                                                                                                                            FPL fpl = this.replyType;
                                                                                                                                                            boolean zA1S35 = AnonymousClass001.A1S(fpl);
                                                                                                                                                            FPL fpl2 = c35822H3m.replyType;
                                                                                                                                                            if (GTE.A06(fpl, fpl2, zA1S35, AnonymousClass001.A1S(fpl2))) {
                                                                                                                                                                C35774H1q c35774H1q = this.shareInformTreatment;
                                                                                                                                                                boolean zA1S36 = AnonymousClass001.A1S(c35774H1q);
                                                                                                                                                                C35774H1q c35774H1q2 = c35822H3m.shareInformTreatment;
                                                                                                                                                                if (GTE.A05(c35774H1q, c35774H1q2, zA1S36, AnonymousClass001.A1S(c35774H1q2))) {
                                                                                                                                                                    String str25 = this.navigationChain;
                                                                                                                                                                    boolean zA1S37 = AnonymousClass001.A1S(str25);
                                                                                                                                                                    String str26 = c35822H3m.navigationChain;
                                                                                                                                                                    if (!GTE.A0D(str25, str26, zA1S37, AnonymousClass001.A1S(str26))) {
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
        Object[] objArr = new Object[37];
        System.arraycopy(new Object[]{this.repliedToMessageId, this.logInfo, this.isSelfForwarded, this.messagePowerUpData, this.soundBiteId, this.forwardScore, this.isForwarded, this.replyType, this.shareInformTreatment, this.navigationChain}, C18O.A1X(new Object[]{this.f2007to, this.body, this.offlineThreadingId, this.coordinates, this.clientTags, this.objectAttachment, this.copyMessageId, this.copyAttachmentId, this.mediaAttachmentIds, this.fbTraceMeta, this.imageType, this.senderFbid, this.broadcastRecipients, this.attributionAppId, this.iosBundleId, this.androidKeyHash, this.locationAttachment, this.ttl, this.refCode, this.genericMetadata, this.markReadWatermarkTimestamp, this.attemptId, this.isDialtone, this.msgAttemptId, this.externalAttachmentUrl, this.skipAndroidHashCheck, this.originalCopyMessageId}, objArr) ? 1 : 0, objArr, 27, 10);
        return Arrays.deepHashCode(objArr);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
