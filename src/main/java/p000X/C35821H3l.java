package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H3l, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35821H3l implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long customerTagCount;
    public Long eventCount;
    public Boolean fetchUsersSeparately;
    public Long fullScreenHeight;
    public Long fullScreenWidth;
    public Long hashKey;
    public Boolean includeBookingRequests;
    public Boolean includeCustomerData;
    public Boolean includeFullUserInfo;
    public Boolean includeMessageInfo;
    public Long itemCount;
    public Long largePreviewHeight;
    public Long largePreviewWidth;
    public Long managingNeosCount;
    public Long mediumPreviewHeight;
    public Long mediumPreviewWidth;
    public Long msgCount;
    public Long pollVotersCount;
    public Long profilePicLargeSize;
    public Long profilePicMediumSize;
    public Long profilePicSmallSize;
    public Long smallPreviewHeight;
    public Long smallPreviewWidth;
    public String verificationType;
    public static final C58942lE A0D = ECF.A0z("managingNeosCount", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("eventCount", (byte) 10, 2);
    public static final C58942lE A02 = ECK.A0w("fetchUsersSeparately", (byte) 2);
    public static final C58942lE A03 = ECH.A0X("fullScreenHeight", (byte) 10);
    public static final C58942lE A04 = ECH.A0Y("fullScreenWidth", (byte) 10);
    public static final C58942lE A05 = ECH.A0Z("hashKey", (byte) 10);
    public static final C58942lE A08 = ECH.A0a("includeFullUserInfo", (byte) 2);
    public static final C58942lE A09 = ECK.A0x("includeMessageInfo", (byte) 2);
    public static final C58942lE A0A = ECH.A0b("itemCount", (byte) 10);
    public static final C58942lE A0C = new C58942lE("largePreviewWidth", (byte) 10, 10);
    public static final C58942lE A0B = ECF.A0z("largePreviewHeight", (byte) 10, 11);
    public static final C58942lE A0F = ECF.A0z("mediumPreviewWidth", (byte) 10, 12);
    public static final C58942lE A0E = ECH.A0c("mediumPreviewHeight", (byte) 10);
    public static final C58942lE A0G = ECK.A0y("msgCount", (byte) 10);
    public static final C58942lE A0I = ECF.A0z("profilePicLargeSize", (byte) 10, 15);
    public static final C58942lE A0J = ECK.A0z("profilePicMediumSize", (byte) 10);
    public static final C58942lE A0K = ECK.A10("profilePicSmallSize", (byte) 10);
    public static final C58942lE A0M = ECF.A0z("smallPreviewWidth", (byte) 10, 18);
    public static final C58942lE A0L = ECF.A0z("smallPreviewHeight", (byte) 10, 19);
    public static final C58942lE A07 = ECF.A0z("includeCustomerData", (byte) 2, 20);
    public static final C58942lE A00 = ECF.A0z("customerTagCount", (byte) 10, 21);
    public static final C58942lE A06 = ECF.A0z("includeBookingRequests", (byte) 2, 22);
    public static final C58942lE A0H = ECF.A0z("pollVotersCount", (byte) 10, 23);
    public static final C58942lE A0N = ECF.A0z("verificationType", (byte) 11, 24);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.managingNeosCount != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.managingNeosCount);
        }
        if (this.eventCount != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.eventCount);
        }
        if (this.fetchUsersSeparately != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.fetchUsersSeparately);
        }
        if (this.fullScreenHeight != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.fullScreenHeight);
        }
        if (this.fullScreenWidth != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.fullScreenWidth);
        }
        if (this.hashKey != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.hashKey);
        }
        if (this.includeFullUserInfo != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.includeFullUserInfo);
        }
        if (this.includeMessageInfo != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.includeMessageInfo);
        }
        if (this.itemCount != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.itemCount);
        }
        if (this.largePreviewWidth != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.largePreviewWidth);
        }
        if (this.largePreviewHeight != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.largePreviewHeight);
        }
        if (this.mediumPreviewWidth != null) {
            abstractC30253EFc.A0y(A0F);
            C18Q.A0T(abstractC30253EFc, this.mediumPreviewWidth);
        }
        if (this.mediumPreviewHeight != null) {
            abstractC30253EFc.A0y(A0E);
            C18Q.A0T(abstractC30253EFc, this.mediumPreviewHeight);
        }
        if (this.msgCount != null) {
            abstractC30253EFc.A0y(A0G);
            C18Q.A0T(abstractC30253EFc, this.msgCount);
        }
        if (this.profilePicLargeSize != null) {
            abstractC30253EFc.A0y(A0I);
            C18Q.A0T(abstractC30253EFc, this.profilePicLargeSize);
        }
        if (this.profilePicMediumSize != null) {
            abstractC30253EFc.A0y(A0J);
            C18Q.A0T(abstractC30253EFc, this.profilePicMediumSize);
        }
        if (this.profilePicSmallSize != null) {
            abstractC30253EFc.A0y(A0K);
            C18Q.A0T(abstractC30253EFc, this.profilePicSmallSize);
        }
        if (this.smallPreviewWidth != null) {
            abstractC30253EFc.A0y(A0M);
            C18Q.A0T(abstractC30253EFc, this.smallPreviewWidth);
        }
        if (this.smallPreviewHeight != null) {
            abstractC30253EFc.A0y(A0L);
            C18Q.A0T(abstractC30253EFc, this.smallPreviewHeight);
        }
        if (this.includeCustomerData != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.includeCustomerData);
        }
        if (this.customerTagCount != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.customerTagCount);
        }
        if (this.includeBookingRequests != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.includeBookingRequests);
        }
        if (this.pollVotersCount != null) {
            abstractC30253EFc.A0y(A0H);
            C18Q.A0T(abstractC30253EFc, this.pollVotersCount);
        }
        if (this.verificationType != null) {
            abstractC30253EFc.A0y(A0N);
            abstractC30253EFc.A12(this.verificationType);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35821H3l) {
                    C35821H3l c35821H3l = (C35821H3l) obj;
                    Long l = this.managingNeosCount;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35821H3l.managingNeosCount;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.eventCount;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c35821H3l.eventCount;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            Boolean bool = this.fetchUsersSeparately;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = c35821H3l.fetchUsersSeparately;
                            if (GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
                                Long l5 = this.fullScreenHeight;
                                boolean zA1S4 = AnonymousClass001.A1S(l5);
                                Long l6 = c35821H3l.fullScreenHeight;
                                if (GTE.A0B(l5, l6, zA1S4, AnonymousClass001.A1S(l6))) {
                                    Long l7 = this.fullScreenWidth;
                                    boolean zA1S5 = AnonymousClass001.A1S(l7);
                                    Long l8 = c35821H3l.fullScreenWidth;
                                    if (GTE.A0B(l7, l8, zA1S5, AnonymousClass001.A1S(l8))) {
                                        Long l9 = this.hashKey;
                                        boolean zA1S6 = AnonymousClass001.A1S(l9);
                                        Long l10 = c35821H3l.hashKey;
                                        if (GTE.A0B(l9, l10, zA1S6, AnonymousClass001.A1S(l10))) {
                                            Boolean bool3 = this.includeFullUserInfo;
                                            boolean zA1S7 = AnonymousClass001.A1S(bool3);
                                            Boolean bool4 = c35821H3l.includeFullUserInfo;
                                            if (GTE.A07(bool3, bool4, zA1S7, AnonymousClass001.A1S(bool4))) {
                                                Boolean bool5 = this.includeMessageInfo;
                                                boolean zA1S8 = AnonymousClass001.A1S(bool5);
                                                Boolean bool6 = c35821H3l.includeMessageInfo;
                                                if (GTE.A07(bool5, bool6, zA1S8, AnonymousClass001.A1S(bool6))) {
                                                    Long l11 = this.itemCount;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l11);
                                                    Long l12 = c35821H3l.itemCount;
                                                    if (GTE.A0B(l11, l12, zA1S9, AnonymousClass001.A1S(l12))) {
                                                        Long l13 = this.largePreviewWidth;
                                                        boolean zA1S10 = AnonymousClass001.A1S(l13);
                                                        Long l14 = c35821H3l.largePreviewWidth;
                                                        if (GTE.A0B(l13, l14, zA1S10, AnonymousClass001.A1S(l14))) {
                                                            Long l15 = this.largePreviewHeight;
                                                            boolean zA1S11 = AnonymousClass001.A1S(l15);
                                                            Long l16 = c35821H3l.largePreviewHeight;
                                                            if (GTE.A0B(l15, l16, zA1S11, AnonymousClass001.A1S(l16))) {
                                                                Long l17 = this.mediumPreviewWidth;
                                                                boolean zA1S12 = AnonymousClass001.A1S(l17);
                                                                Long l18 = c35821H3l.mediumPreviewWidth;
                                                                if (GTE.A0B(l17, l18, zA1S12, AnonymousClass001.A1S(l18))) {
                                                                    Long l19 = this.mediumPreviewHeight;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(l19);
                                                                    Long l20 = c35821H3l.mediumPreviewHeight;
                                                                    if (GTE.A0B(l19, l20, zA1S13, AnonymousClass001.A1S(l20))) {
                                                                        Long l21 = this.msgCount;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(l21);
                                                                        Long l22 = c35821H3l.msgCount;
                                                                        if (GTE.A0B(l21, l22, zA1S14, AnonymousClass001.A1S(l22))) {
                                                                            Long l23 = this.profilePicLargeSize;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(l23);
                                                                            Long l24 = c35821H3l.profilePicLargeSize;
                                                                            if (GTE.A0B(l23, l24, zA1S15, AnonymousClass001.A1S(l24))) {
                                                                                Long l25 = this.profilePicMediumSize;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(l25);
                                                                                Long l26 = c35821H3l.profilePicMediumSize;
                                                                                if (GTE.A0B(l25, l26, zA1S16, AnonymousClass001.A1S(l26))) {
                                                                                    Long l27 = this.profilePicSmallSize;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(l27);
                                                                                    Long l28 = c35821H3l.profilePicSmallSize;
                                                                                    if (GTE.A0B(l27, l28, zA1S17, AnonymousClass001.A1S(l28))) {
                                                                                        Long l29 = this.smallPreviewWidth;
                                                                                        boolean zA1S18 = AnonymousClass001.A1S(l29);
                                                                                        Long l30 = c35821H3l.smallPreviewWidth;
                                                                                        if (GTE.A0B(l29, l30, zA1S18, AnonymousClass001.A1S(l30))) {
                                                                                            Long l31 = this.smallPreviewHeight;
                                                                                            boolean zA1S19 = AnonymousClass001.A1S(l31);
                                                                                            Long l32 = c35821H3l.smallPreviewHeight;
                                                                                            if (GTE.A0B(l31, l32, zA1S19, AnonymousClass001.A1S(l32))) {
                                                                                                Boolean bool7 = this.includeCustomerData;
                                                                                                boolean zA1S20 = AnonymousClass001.A1S(bool7);
                                                                                                Boolean bool8 = c35821H3l.includeCustomerData;
                                                                                                if (GTE.A07(bool7, bool8, zA1S20, AnonymousClass001.A1S(bool8))) {
                                                                                                    Long l33 = this.customerTagCount;
                                                                                                    boolean zA1S21 = AnonymousClass001.A1S(l33);
                                                                                                    Long l34 = c35821H3l.customerTagCount;
                                                                                                    if (GTE.A0B(l33, l34, zA1S21, AnonymousClass001.A1S(l34))) {
                                                                                                        Boolean bool9 = this.includeBookingRequests;
                                                                                                        boolean zA1S22 = AnonymousClass001.A1S(bool9);
                                                                                                        Boolean bool10 = c35821H3l.includeBookingRequests;
                                                                                                        if (GTE.A07(bool9, bool10, zA1S22, AnonymousClass001.A1S(bool10))) {
                                                                                                            Long l35 = this.pollVotersCount;
                                                                                                            boolean zA1S23 = AnonymousClass001.A1S(l35);
                                                                                                            Long l36 = c35821H3l.pollVotersCount;
                                                                                                            if (GTE.A0B(l35, l36, zA1S23, AnonymousClass001.A1S(l36))) {
                                                                                                                String str = this.verificationType;
                                                                                                                boolean zA1S24 = AnonymousClass001.A1S(str);
                                                                                                                String str2 = c35821H3l.verificationType;
                                                                                                                if (!GTE.A0D(str, str2, zA1S24, AnonymousClass001.A1S(str2))) {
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
        return Arrays.deepHashCode(new Object[]{this.managingNeosCount, this.eventCount, this.fetchUsersSeparately, this.fullScreenHeight, this.fullScreenWidth, this.hashKey, this.includeFullUserInfo, this.includeMessageInfo, this.itemCount, this.largePreviewWidth, this.largePreviewHeight, this.mediumPreviewWidth, this.mediumPreviewHeight, this.msgCount, this.profilePicLargeSize, this.profilePicMediumSize, this.profilePicSmallSize, this.smallPreviewWidth, this.smallPreviewHeight, this.includeCustomerData, this.customerTagCount, this.includeBookingRequests, this.pollVotersCount, this.verificationType});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
