package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.TkU */
/* loaded from: classes11.dex */
public final class C59226TkU implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long appId;
    public Map assetIDs;
    public Long clientCapabilities;
    public String clientIpAddress;
    public Long clientMqttSessionId;
    public Byte clientStack;
    public String clientType;
    public byte[] connectTokenHash;
    public String deviceId;
    public String deviceSecret;
    public Long endpointCapabilities;
    public Long fbnsConnectionKey;
    public String fbnsConnectionSecret;
    public String fbnsDeviceId;
    public String fbnsDeviceSecret;
    public Boolean isInitiallyForeground;
    public Long luid;
    public Boolean makeUserAvailableInForeground;
    public Integer networkSubtype;
    public Integer networkType;
    public EnumC24480xt networkTypeInfo;
    public Boolean noAutomaticForeground;
    public Boolean overrideNectarLogging;
    public SYA publishFormat;
    public String regionPreference;
    public String sslFingerprint;
    public List subscribeTopics;
    public String tcpFingerprint;
    public String userAgent;
    public Long userId;
    public static final C58942lE A0T = ECF.A0z("userId", (byte) 10, 1);
    public static final C58942lE A0S = ECF.A0z("userAgent", (byte) 11, 2);
    public static final C58942lE A02 = ECF.A0z("clientCapabilities", (byte) 10, 3);
    public static final C58942lE A0A = ECH.A0X("endpointCapabilities", (byte) 10);
    public static final C58942lE A0N = ECF.A0z("publishFormat", (byte) 8, 5);
    public static final C58942lE A0L = ECH.A0Z("noAutomaticForeground", (byte) 2);
    public static final C58942lE A0H = ECH.A0a("makeUserAvailableInForeground", (byte) 2);
    public static final C58942lE A08 = ECF.A0z("deviceId", (byte) 11, 8);
    public static final C58942lE A0F = ECH.A0b("isInitiallyForeground", (byte) 2);
    public static final C58942lE A0J = ECF.A0z("networkType", (byte) 8, 10);
    public static final C58942lE A0I = ECF.A0z("networkSubtype", (byte) 8, 11);
    public static final C58942lE A04 = ECF.A0z("clientMqttSessionId", (byte) 10, 12);
    public static final C58942lE A03 = new C58942lE("clientIpAddress", new HIL(52), (byte) 11, 13);
    public static final C58942lE A0Q = ECF.A0z("subscribeTopics", (byte) 15, 14);
    public static final C58942lE A06 = ECF.A0z("clientType", (byte) 11, 15);
    public static final C58942lE A00 = ECF.A0z("appId", (byte) 10, 16);
    public static final C58942lE A0M = ECF.A0z("overrideNectarLogging", (byte) 2, 17);
    public static final C58942lE A07 = ECF.A0z("connectTokenHash", (byte) 11, 18);
    public static final C58942lE A0O = ECF.A0z("regionPreference", (byte) 11, 19);
    public static final C58942lE A09 = ECF.A0z("deviceSecret", (byte) 11, 20);
    public static final C58942lE A05 = ECF.A0z("clientStack", (byte) 3, 21);
    public static final C58942lE A0B = ECF.A0z("fbnsConnectionKey", (byte) 10, 22);
    public static final C58942lE A0C = ECF.A0z("fbnsConnectionSecret", (byte) 11, 23);
    public static final C58942lE A0D = ECF.A0z("fbnsDeviceId", (byte) 11, 24);
    public static final C58942lE A0E = ECF.A0z("fbnsDeviceSecret", (byte) 11, 25);
    public static final C58942lE A0G = ECF.A0z("luid", (byte) 10, 26);
    public static final C58942lE A0K = ECF.A0z("networkTypeInfo", (byte) 8, 27);
    public static final C58942lE A0P = ECF.A0z("sslFingerprint", (byte) 11, 28);
    public static final C58942lE A0R = ECF.A0z("tcpFingerprint", (byte) 11, 29);
    public static final C58942lE A01 = ECF.A0z("assetIDs", DalvikInternals.IOPRIO_CLASS_SHIFT, 30);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.userId != null) {
            abstractC30253EFc.A0y(A0T);
            C18Q.A0T(abstractC30253EFc, this.userId);
        }
        if (this.userAgent != null) {
            abstractC30253EFc.A0y(A0S);
            abstractC30253EFc.A12(this.userAgent);
        }
        if (this.clientCapabilities != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.clientCapabilities);
        }
        if (this.endpointCapabilities != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.endpointCapabilities);
        }
        if (this.publishFormat != null) {
            abstractC30253EFc.A0y(A0N);
            SYA sya = this.publishFormat;
            abstractC30253EFc.A0w(sya == null ? 0 : sya.value);
        }
        if (this.noAutomaticForeground != null) {
            abstractC30253EFc.A0y(A0L);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.noAutomaticForeground);
        }
        if (this.makeUserAvailableInForeground != null) {
            abstractC30253EFc.A0y(A0H);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.makeUserAvailableInForeground);
        }
        if (this.deviceId != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.deviceId);
        }
        if (this.isInitiallyForeground != null) {
            abstractC30253EFc.A0y(A0F);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isInitiallyForeground);
        }
        if (this.networkType != null) {
            abstractC30253EFc.A0y(A0J);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.networkType);
        }
        if (this.networkSubtype != null) {
            abstractC30253EFc.A0y(A0I);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.networkSubtype);
        }
        if (this.clientMqttSessionId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.clientMqttSessionId);
        }
        if (this.clientIpAddress != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.clientIpAddress);
        }
        if (this.subscribeTopics != null) {
            abstractC30253EFc.A0y(A0Q);
            AbstractC30253EFc.A0U(abstractC30253EFc, this.subscribeTopics);
            for (FQ1 fq1 : this.subscribeTopics) {
                abstractC30253EFc.A0w(fq1 == null ? 0 : fq1.value);
            }
        }
        if (this.clientType != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.clientType);
        }
        if (this.appId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.appId);
        }
        if (this.overrideNectarLogging != null) {
            abstractC30253EFc.A0y(A0M);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.overrideNectarLogging);
        }
        if (this.connectTokenHash != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A15(this.connectTokenHash);
        }
        if (this.regionPreference != null) {
            abstractC30253EFc.A0y(A0O);
            abstractC30253EFc.A12(this.regionPreference);
        }
        if (this.deviceSecret != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.deviceSecret);
        }
        if (this.clientStack != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A0t(this.clientStack.byteValue());
        }
        if (this.fbnsConnectionKey != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.fbnsConnectionKey);
        }
        if (this.fbnsConnectionSecret != null) {
            abstractC30253EFc.A0y(A0C);
            abstractC30253EFc.A12(this.fbnsConnectionSecret);
        }
        if (this.fbnsDeviceId != null) {
            abstractC30253EFc.A0y(A0D);
            abstractC30253EFc.A12(this.fbnsDeviceId);
        }
        if (this.fbnsDeviceSecret != null) {
            abstractC30253EFc.A0y(A0E);
            abstractC30253EFc.A12(this.fbnsDeviceSecret);
        }
        if (this.luid != null) {
            abstractC30253EFc.A0y(A0G);
            C18Q.A0T(abstractC30253EFc, this.luid);
        }
        if (this.networkTypeInfo != null) {
            abstractC30253EFc.A0y(A0K);
            EnumC24480xt enumC24480xt = this.networkTypeInfo;
            abstractC30253EFc.A0w(enumC24480xt != null ? enumC24480xt.value : 0);
        }
        if (this.sslFingerprint != null) {
            abstractC30253EFc.A0y(A0P);
            abstractC30253EFc.A12(this.sslFingerprint);
        }
        if (this.tcpFingerprint != null) {
            abstractC30253EFc.A0y(A0R);
            abstractC30253EFc.A12(this.tcpFingerprint);
        }
        if (this.assetIDs != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A10(new C56341S1p((byte) 11, (byte) 10, this.assetIDs.size()));
            Iterator itA12 = AnonymousClass001.A12(this.assetIDs);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                abstractC30253EFc.A12(AnonymousClass001.A0j(entryA13));
                C18Q.A0T(abstractC30253EFc, (Number) entryA13.getValue());
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59226TkU) {
                    C59226TkU c59226TkU = (C59226TkU) obj;
                    Long l = this.userId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59226TkU.userId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.userAgent;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c59226TkU.userAgent;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l3 = this.clientCapabilities;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c59226TkU.clientCapabilities;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                Long l5 = this.endpointCapabilities;
                                boolean zA1S4 = AnonymousClass001.A1S(l5);
                                Long l6 = c59226TkU.endpointCapabilities;
                                if (GTE.A0B(l5, l6, zA1S4, AnonymousClass001.A1S(l6))) {
                                    SYA sya = this.publishFormat;
                                    boolean zA1S5 = AnonymousClass001.A1S(sya);
                                    SYA sya2 = c59226TkU.publishFormat;
                                    if (GTE.A06(sya, sya2, zA1S5, AnonymousClass001.A1S(sya2))) {
                                        Boolean bool = this.noAutomaticForeground;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool);
                                        Boolean bool2 = c59226TkU.noAutomaticForeground;
                                        if (GTE.A07(bool, bool2, zA1S6, AnonymousClass001.A1S(bool2))) {
                                            Boolean bool3 = this.makeUserAvailableInForeground;
                                            boolean zA1S7 = AnonymousClass001.A1S(bool3);
                                            Boolean bool4 = c59226TkU.makeUserAvailableInForeground;
                                            if (GTE.A07(bool3, bool4, zA1S7, AnonymousClass001.A1S(bool4))) {
                                                String str3 = this.deviceId;
                                                boolean zA1S8 = AnonymousClass001.A1S(str3);
                                                String str4 = c59226TkU.deviceId;
                                                if (GTE.A0D(str3, str4, zA1S8, AnonymousClass001.A1S(str4))) {
                                                    Boolean bool5 = this.isInitiallyForeground;
                                                    boolean zA1S9 = AnonymousClass001.A1S(bool5);
                                                    Boolean bool6 = c59226TkU.isInitiallyForeground;
                                                    if (GTE.A07(bool5, bool6, zA1S9, AnonymousClass001.A1S(bool6))) {
                                                        Integer num = this.networkType;
                                                        boolean zA1S10 = AnonymousClass001.A1S(num);
                                                        Integer num2 = c59226TkU.networkType;
                                                        if (GTE.A0A(num, num2, zA1S10, AnonymousClass001.A1S(num2))) {
                                                            Integer num3 = this.networkSubtype;
                                                            boolean zA1S11 = AnonymousClass001.A1S(num3);
                                                            Integer num4 = c59226TkU.networkSubtype;
                                                            if (GTE.A0A(num3, num4, zA1S11, AnonymousClass001.A1S(num4))) {
                                                                Long l7 = this.clientMqttSessionId;
                                                                boolean zA1S12 = AnonymousClass001.A1S(l7);
                                                                Long l8 = c59226TkU.clientMqttSessionId;
                                                                if (GTE.A0B(l7, l8, zA1S12, AnonymousClass001.A1S(l8))) {
                                                                    String str5 = this.clientIpAddress;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(str5);
                                                                    String str6 = c59226TkU.clientIpAddress;
                                                                    if (GTE.A0D(str5, str6, zA1S13, AnonymousClass001.A1S(str6))) {
                                                                        List list = this.subscribeTopics;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(list);
                                                                        List list2 = c59226TkU.subscribeTopics;
                                                                        if (GTE.A0E(list, list2, zA1S14, AnonymousClass001.A1S(list2))) {
                                                                            String str7 = this.clientType;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(str7);
                                                                            String str8 = c59226TkU.clientType;
                                                                            if (GTE.A0D(str7, str8, zA1S15, AnonymousClass001.A1S(str8))) {
                                                                                Long l9 = this.appId;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(l9);
                                                                                Long l10 = c59226TkU.appId;
                                                                                if (GTE.A0B(l9, l10, zA1S16, AnonymousClass001.A1S(l10))) {
                                                                                    Boolean bool7 = this.overrideNectarLogging;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(bool7);
                                                                                    Boolean bool8 = c59226TkU.overrideNectarLogging;
                                                                                    if (GTE.A07(bool7, bool8, zA1S17, AnonymousClass001.A1S(bool8))) {
                                                                                        byte[] bArr = this.connectTokenHash;
                                                                                        boolean zA1S18 = AnonymousClass001.A1S(bArr);
                                                                                        byte[] bArr2 = c59226TkU.connectTokenHash;
                                                                                        if (!(AnonymousClass001.A1S(bArr2) ^ zA1S18) && (!zA1S18 || Arrays.equals(bArr, bArr2))) {
                                                                                            String str9 = this.regionPreference;
                                                                                            boolean zA1S19 = AnonymousClass001.A1S(str9);
                                                                                            String str10 = c59226TkU.regionPreference;
                                                                                            if (GTE.A0D(str9, str10, zA1S19, AnonymousClass001.A1S(str10))) {
                                                                                                String str11 = this.deviceSecret;
                                                                                                boolean zA1S20 = AnonymousClass001.A1S(str11);
                                                                                                String str12 = c59226TkU.deviceSecret;
                                                                                                if (GTE.A0D(str11, str12, zA1S20, AnonymousClass001.A1S(str12))) {
                                                                                                    Byte b = this.clientStack;
                                                                                                    boolean zA1S21 = AnonymousClass001.A1S(b);
                                                                                                    Byte b2 = c59226TkU.clientStack;
                                                                                                    if (!(AnonymousClass001.A1S(b2) ^ zA1S21)) {
                                                                                                        if (zA1S21) {
                                                                                                            if (b == null) {
                                                                                                                if (b2 == null) {
                                                                                                                }
                                                                                                            } else if (!b.equals(b2)) {
                                                                                                                return false;
                                                                                                            }
                                                                                                        }
                                                                                                        Long l11 = this.fbnsConnectionKey;
                                                                                                        boolean zA1S22 = AnonymousClass001.A1S(l11);
                                                                                                        Long l12 = c59226TkU.fbnsConnectionKey;
                                                                                                        if (GTE.A0B(l11, l12, zA1S22, AnonymousClass001.A1S(l12))) {
                                                                                                            String str13 = this.fbnsConnectionSecret;
                                                                                                            boolean zA1S23 = AnonymousClass001.A1S(str13);
                                                                                                            String str14 = c59226TkU.fbnsConnectionSecret;
                                                                                                            if (GTE.A0D(str13, str14, zA1S23, AnonymousClass001.A1S(str14))) {
                                                                                                                String str15 = this.fbnsDeviceId;
                                                                                                                boolean zA1S24 = AnonymousClass001.A1S(str15);
                                                                                                                String str16 = c59226TkU.fbnsDeviceId;
                                                                                                                if (GTE.A0D(str15, str16, zA1S24, AnonymousClass001.A1S(str16))) {
                                                                                                                    String str17 = this.fbnsDeviceSecret;
                                                                                                                    boolean zA1S25 = AnonymousClass001.A1S(str17);
                                                                                                                    String str18 = c59226TkU.fbnsDeviceSecret;
                                                                                                                    if (GTE.A0D(str17, str18, zA1S25, AnonymousClass001.A1S(str18))) {
                                                                                                                        Long l13 = this.luid;
                                                                                                                        boolean zA1S26 = AnonymousClass001.A1S(l13);
                                                                                                                        Long l14 = c59226TkU.luid;
                                                                                                                        if (GTE.A0B(l13, l14, zA1S26, AnonymousClass001.A1S(l14))) {
                                                                                                                            EnumC24480xt enumC24480xt = this.networkTypeInfo;
                                                                                                                            boolean zA1S27 = AnonymousClass001.A1S(enumC24480xt);
                                                                                                                            EnumC24480xt enumC24480xt2 = c59226TkU.networkTypeInfo;
                                                                                                                            if (GTE.A06(enumC24480xt, enumC24480xt2, zA1S27, AnonymousClass001.A1S(enumC24480xt2))) {
                                                                                                                                String str19 = this.sslFingerprint;
                                                                                                                                boolean zA1S28 = AnonymousClass001.A1S(str19);
                                                                                                                                String str20 = c59226TkU.sslFingerprint;
                                                                                                                                if (GTE.A0D(str19, str20, zA1S28, AnonymousClass001.A1S(str20))) {
                                                                                                                                    String str21 = this.tcpFingerprint;
                                                                                                                                    boolean zA1S29 = AnonymousClass001.A1S(str21);
                                                                                                                                    String str22 = c59226TkU.tcpFingerprint;
                                                                                                                                    if (GTE.A0D(str21, str22, zA1S29, AnonymousClass001.A1S(str22))) {
                                                                                                                                        Map map = this.assetIDs;
                                                                                                                                        boolean zA1S30 = AnonymousClass001.A1S(map);
                                                                                                                                        Map map2 = c59226TkU.assetIDs;
                                                                                                                                        if (!GTE.A0F(map, map2, zA1S30, AnonymousClass001.A1S(map2))) {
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
        Object[] objArr = new Object[30];
        System.arraycopy(new Object[]{this.sslFingerprint, this.tcpFingerprint, this.assetIDs}, C18O.A1X(new Object[]{this.userId, this.userAgent, this.clientCapabilities, this.endpointCapabilities, this.publishFormat, this.noAutomaticForeground, this.makeUserAvailableInForeground, this.deviceId, this.isInitiallyForeground, this.networkType, this.networkSubtype, this.clientMqttSessionId, this.clientIpAddress, this.subscribeTopics, this.clientType, this.appId, this.overrideNectarLogging, this.connectTokenHash, this.regionPreference, this.deviceSecret, this.clientStack, this.fbnsConnectionKey, this.fbnsConnectionSecret, this.fbnsDeviceId, this.fbnsDeviceSecret, this.luid, this.networkTypeInfo}, objArr) ? 1 : 0, objArr, 27, 3);
        return Arrays.deepHashCode(objArr);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
