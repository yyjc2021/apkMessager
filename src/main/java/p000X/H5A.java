package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class H5A implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean canStopSendingLocation;
    public C35848H4m coordinate;
    public H26 destination;
    public String deviceId;
    public Long expirationTime;
    public String fullAddress;

    /* renamed from: id */
    public Long f2010id;
    public Boolean isActive;
    public String locationTitle;
    public String messageId;
    public String offlineThreadingId;
    public Long senderId;
    public String senderName;
    public Boolean shouldShowEta;
    public FPW stopReason;
    public static final C58942lE A06 = ECF.A0z("id", (byte) 10, 1);
    public static final C58942lE A0B = ECF.A0z("senderId", (byte) 10, 2);
    public static final C58942lE A01 = ECF.A0z("coordinate", (byte) 12, 3);
    public static final C58942lE A04 = ECH.A0X("expirationTime", (byte) 10);
    public static final C58942lE A00 = ECH.A0Y("canStopSendingLocation", (byte) 2);
    public static final C58942lE A0D = ECH.A0Z("shouldShowEta", (byte) 2);
    public static final C58942lE A0A = ECF.A0z("offlineThreadingId", (byte) 11, 7);
    public static final C58942lE A09 = ECF.A0z("messageId", (byte) 11, 8);
    public static final C58942lE A08 = new C58942lE("locationTitle", HIL.A00(14), (byte) 11, 9);
    public static final C58942lE A07 = ECF.A0z("isActive", (byte) 2, 10);
    public static final C58942lE A0E = ECF.A0z("stopReason", (byte) 8, 11);
    public static final C58942lE A02 = new C58942lE("destination", (byte) 12, 12);
    public static final C58942lE A03 = new C58942lE("deviceId", HIL.A00(15), (byte) 11, 13);
    public static final C58942lE A05 = new C58942lE("fullAddress", HIL.A00(16), (byte) 11, 14);
    public static final C58942lE A0C = new C58942lE("senderName", HIL.A00(17), (byte) 11, 15);

    public static void A00(H5A h5a) {
        if (h5a.f2010id == null) {
            throw FEj.A02(h5a, "Required field 'id' was not present! Struct: ");
        }
        if (h5a.senderId == null) {
            throw FEj.A02(h5a, "Required field 'senderId' was not present! Struct: ");
        }
        if (h5a.expirationTime == null) {
            throw FEj.A02(h5a, "Required field 'expirationTime' was not present! Struct: ");
        }
        if (h5a.canStopSendingLocation == null) {
            throw FEj.A02(h5a, "Required field 'canStopSendingLocation' was not present! Struct: ");
        }
        if (h5a.shouldShowEta == null) {
            throw FEj.A02(h5a, "Required field 'shouldShowEta' was not present! Struct: ");
        }
        if (h5a.messageId == null) {
            throw FEj.A02(h5a, "Required field 'messageId' was not present! Struct: ");
        }
        if (h5a.isActive == null) {
            throw FEj.A02(h5a, "Required field 'isActive' was not present! Struct: ");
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
        if (this.f2010id != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.f2010id);
        }
        if (this.senderId != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.senderId);
        }
        if (this.coordinate != null) {
            abstractC30253EFc.A0y(A01);
            this.coordinate.DM3(abstractC30253EFc);
        }
        if (this.expirationTime != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.expirationTime);
        }
        if (this.canStopSendingLocation != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.canStopSendingLocation);
        }
        if (this.shouldShowEta != null) {
            abstractC30253EFc.A0y(A0D);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldShowEta);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A0A);
            abstractC30253EFc.A12(this.offlineThreadingId);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.locationTitle != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.locationTitle);
        }
        if (this.isActive != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isActive);
        }
        if (this.stopReason != null) {
            abstractC30253EFc.A0y(A0E);
            FPW fpw = this.stopReason;
            abstractC30253EFc.A0w(fpw == null ? 0 : fpw.value);
        }
        if (this.destination != null) {
            abstractC30253EFc.A0y(A02);
            this.destination.DM3(abstractC30253EFc);
        }
        if (this.deviceId != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.deviceId);
        }
        if (this.fullAddress != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.fullAddress);
        }
        if (this.senderName != null) {
            abstractC30253EFc.A0y(A0C);
            abstractC30253EFc.A12(this.senderName);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5A) {
                    H5A h5a = (H5A) obj;
                    Long l = this.f2010id;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h5a.f2010id;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.senderId;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = h5a.senderId;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            C35848H4m c35848H4m = this.coordinate;
                            boolean zA1S3 = AnonymousClass001.A1S(c35848H4m);
                            C35848H4m c35848H4m2 = h5a.coordinate;
                            if (GTE.A05(c35848H4m, c35848H4m2, zA1S3, AnonymousClass001.A1S(c35848H4m2))) {
                                Long l5 = this.expirationTime;
                                boolean zA1S4 = AnonymousClass001.A1S(l5);
                                Long l6 = h5a.expirationTime;
                                if (GTE.A0B(l5, l6, zA1S4, AnonymousClass001.A1S(l6))) {
                                    Boolean bool = this.canStopSendingLocation;
                                    boolean zA1S5 = AnonymousClass001.A1S(bool);
                                    Boolean bool2 = h5a.canStopSendingLocation;
                                    if (GTE.A07(bool, bool2, zA1S5, AnonymousClass001.A1S(bool2))) {
                                        Boolean bool3 = this.shouldShowEta;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool3);
                                        Boolean bool4 = h5a.shouldShowEta;
                                        if (GTE.A07(bool3, bool4, zA1S6, AnonymousClass001.A1S(bool4))) {
                                            String str = this.offlineThreadingId;
                                            boolean zA1S7 = AnonymousClass001.A1S(str);
                                            String str2 = h5a.offlineThreadingId;
                                            if (GTE.A0D(str, str2, zA1S7, AnonymousClass001.A1S(str2))) {
                                                String str3 = this.messageId;
                                                boolean zA1S8 = AnonymousClass001.A1S(str3);
                                                String str4 = h5a.messageId;
                                                if (GTE.A0D(str3, str4, zA1S8, AnonymousClass001.A1S(str4))) {
                                                    String str5 = this.locationTitle;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str5);
                                                    String str6 = h5a.locationTitle;
                                                    if (GTE.A0D(str5, str6, zA1S9, AnonymousClass001.A1S(str6))) {
                                                        Boolean bool5 = this.isActive;
                                                        boolean zA1S10 = AnonymousClass001.A1S(bool5);
                                                        Boolean bool6 = h5a.isActive;
                                                        if (GTE.A07(bool5, bool6, zA1S10, AnonymousClass001.A1S(bool6))) {
                                                            FPW fpw = this.stopReason;
                                                            boolean zA1S11 = AnonymousClass001.A1S(fpw);
                                                            FPW fpw2 = h5a.stopReason;
                                                            if (GTE.A06(fpw, fpw2, zA1S11, AnonymousClass001.A1S(fpw2))) {
                                                                H26 h26 = this.destination;
                                                                boolean zA1S12 = AnonymousClass001.A1S(h26);
                                                                H26 h262 = h5a.destination;
                                                                if (GTE.A05(h26, h262, zA1S12, AnonymousClass001.A1S(h262))) {
                                                                    String str7 = this.deviceId;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(str7);
                                                                    String str8 = h5a.deviceId;
                                                                    if (GTE.A0D(str7, str8, zA1S13, AnonymousClass001.A1S(str8))) {
                                                                        String str9 = this.fullAddress;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(str9);
                                                                        String str10 = h5a.fullAddress;
                                                                        if (GTE.A0D(str9, str10, zA1S14, AnonymousClass001.A1S(str10))) {
                                                                            String str11 = this.senderName;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(str11);
                                                                            String str12 = h5a.senderName;
                                                                            if (!GTE.A0D(str11, str12, zA1S15, AnonymousClass001.A1S(str12))) {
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
        return Arrays.deepHashCode(new Object[]{this.f2010id, this.senderId, this.coordinate, this.expirationTime, this.canStopSendingLocation, this.shouldShowEta, this.offlineThreadingId, this.messageId, this.locationTitle, this.isActive, this.stopReason, this.destination, this.deviceId, this.fullAddress, this.senderName});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
