package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.32m */
/* loaded from: classes2.dex */
public final class C671932m extends C0JW {
    public int A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger.NetworkEventRecord");
                C671932m c671932m = (C671932m) obj;
                if (this.A00 != c671932m.A00 || !C24750yX.areEqual(this.A0B, c671932m.A0B) || !C24750yX.areEqual(this.A0A, c671932m.A0A) || !C24750yX.areEqual(this.A03, c671932m.A03) || !C24750yX.areEqual(this.A0E, c671932m.A0E) || !C24750yX.areEqual(this.A0C, c671932m.A0C) || !C24750yX.areEqual(this.A0D, c671932m.A0D) || !C24750yX.areEqual(this.A04, c671932m.A04) || !C24750yX.areEqual(this.A02, c671932m.A02) || !C24750yX.areEqual(this.A09, c671932m.A09) || !C24750yX.areEqual(this.A0F, c671932m.A0F) || !C24750yX.areEqual(this.A0G, c671932m.A0G) || !C24750yX.areEqual(this.A0H, c671932m.A0H) || !C24750yX.areEqual(this.A0I, c671932m.A0I) || !C24750yX.areEqual(this.A05, c671932m.A05) || !C24750yX.areEqual(this.A06, c671932m.A06) || !C24750yX.areEqual(this.A07, c671932m.A07) || !C24750yX.areEqual(this.A08, c671932m.A08) || !C24750yX.areEqual(this.A0J, c671932m.A0J) || !C24750yX.areEqual(this.A0K, c671932m.A0K) || !C24750yX.areEqual(this.A0N, c671932m.A0N) || !C24750yX.areEqual(this.A0M, c671932m.A0M) || !C24750yX.areEqual(this.A0Q, c671932m.A0Q) || !C24750yX.areEqual(this.A0O, c671932m.A0O) || !C24750yX.areEqual(this.A0R, c671932m.A0R) || !C24750yX.areEqual(this.A0P, c671932m.A0P) || !C24750yX.areEqual(this.A0L, c671932m.A0L)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = ((((((((((((((((((((((((((((((((((((((((((((((((((this.A00 * 31) + C18P.A06(this.A0B)) * 31) + C18P.A06(this.A0A)) * 31) + C18P.A06(this.A03)) * 31) + C18P.A06(this.A0E)) * 31) + C18P.A06(this.A0C)) * 31) + C18P.A06(this.A0D)) * 31) + C18P.A06(this.A04)) * 31) + C18P.A06(this.A02)) * 31) + C18P.A06(this.A09)) * 31) + C18P.A06(this.A0F)) * 31) + C18P.A06(this.A0G)) * 31) + C18P.A06(this.A0H)) * 31) + C18P.A06(this.A0I)) * 31) + C18P.A06(this.A05)) * 31) + C18P.A06(this.A06)) * 31) + C18P.A06(this.A07)) * 31) + C18P.A06(this.A08)) * 31) + C18P.A06(this.A0J)) * 31) + C18P.A06(this.A0K)) * 31) + C18P.A06(this.A0N)) * 31) + C18P.A06(this.A0M)) * 31) + C18P.A06(this.A0Q)) * 31) + C18P.A06(this.A0O)) * 31) + C18P.A06(this.A0R)) * 31) + C18P.A06(this.A0P)) * 31;
        String str = this.A0L;
        return iA06 + (str != null ? str.hashCode() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(C8BH.A01(this.A01));
        sbA0k.append(" ");
        int i = this.A00;
        String str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        if (i != 0) {
            if (i != 1) {
                switch (i) {
                    case 8:
                        str2 = "CELLULAR_UNKNOWN";
                        break;
                    case 9:
                        str2 = "CELLULAR_CDMA";
                        break;
                    case 10:
                        str2 = "CELLULAR_GSM";
                        break;
                    case 11:
                        str2 = "CELLULAR_WCDMA";
                        break;
                    case 12:
                        str2 = "CELLULAR_LTE";
                        break;
                    case 13:
                        str2 = "CELLULAR_NRNSA";
                        break;
                    case 14:
                        str2 = "CELLULAR_NR";
                        break;
                }
            } else {
                str2 = "WIFI_UNKNOWN";
            }
        }
        sbA0k.append(str2);
        String str3 = this.A0B;
        if (str3 != null) {
            sbA0k.append(" estimatedQuality:");
            int iHashCode = str3.hashCode();
            if (iHashCode == 48) {
                if (str3.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                    str = "NETWORK_QUALITY_UNAVAILABLE";
                }
                sbA0k.append(str);
            } else if (iHashCode != 49) {
                str = (iHashCode == 51 && str3.equals("3")) ? "NETWORK_QUALITY_FAIR" : "NETWORK_QUALITY_UNKNOWN";
                sbA0k.append(str);
            } else {
                if (str3.equals(ConstantsKt.CAMERA_ID_BACK)) {
                    str = "NETWORK_QUALITY_POOR";
                }
                sbA0k.append(str);
            }
        }
        String str4 = this.A0A;
        if (str4 != null) {
            sbA0k.append(" derived_gen:");
            sbA0k.append(str4);
        }
        String str5 = this.A03;
        if (str5 != null) {
            sbA0k.append(" cell_number:");
            sbA0k.append(str5);
        }
        String str6 = this.A0E;
        if (str6 != null) {
            sbA0k.append(" is_cell_changed:");
            sbA0k.append(str6);
        }
        String str7 = this.A0C;
        if (str7 != null) {
            sbA0k.append(" handover_detected:");
            sbA0k.append(str7);
        }
        String str8 = this.A0D;
        if (str8 != null) {
            sbA0k.append(" handover_predicted:");
            sbA0k.append(str8);
        }
        String str9 = this.A04;
        if (str9 != null) {
            sbA0k.append(" cell_upstream_bandwidth_kbps:");
            sbA0k.append(str9);
        }
        String str10 = this.A02;
        if (str10 != null) {
            sbA0k.append(" cell_downstream_bandwidth_kbps:");
            sbA0k.append(str10);
        }
        String str11 = this.A09;
        if (str11 != null) {
            sbA0k.append(" dbm:");
            sbA0k.append(str11);
        }
        String str12 = this.A0F;
        if (str12 != null) {
            sbA0k.append(" rsrp:");
            sbA0k.append(str12);
        }
        String str13 = this.A0G;
        if (str13 != null) {
            sbA0k.append(" rsrq:");
            sbA0k.append(str13);
        }
        String str14 = this.A0H;
        if (str14 != null) {
            sbA0k.append(" rssi:");
            sbA0k.append(str14);
        }
        String str15 = this.A0I;
        if (str15 != null) {
            sbA0k.append(" rssnr:");
            sbA0k.append(str15);
        }
        String str16 = this.A05;
        if (str16 != null) {
            sbA0k.append(" cqi:");
            sbA0k.append(str16);
        }
        String str17 = this.A06;
        if (str17 != null) {
            sbA0k.append(" csi_rsrp:");
            sbA0k.append(str17);
        }
        String str18 = this.A07;
        if (str18 != null) {
            sbA0k.append(" csi_rsrq:");
            sbA0k.append(str18);
        }
        String str19 = this.A08;
        if (str19 != null) {
            sbA0k.append(" csi_sinr:");
            sbA0k.append(str19);
        }
        String str20 = this.A0J;
        if (str20 != null) {
            sbA0k.append(" ss_rsrp:");
            sbA0k.append(str20);
        }
        String str21 = this.A0K;
        if (str21 != null) {
            sbA0k.append(" ss_rsrq:");
            sbA0k.append(str21);
        }
        String str22 = this.A0N;
        if (str22 != null) {
            sbA0k.append(" wifi_rssi:");
            sbA0k.append(str22);
        }
        String str23 = this.A0M;
        if (str23 != null) {
            sbA0k.append(" wifi_frequency:");
            sbA0k.append(str23);
        }
        String str24 = this.A0Q;
        if (str24 != null) {
            sbA0k.append(" wifi_standard:");
            sbA0k.append(str24);
        }
        String str25 = this.A0O;
        if (str25 != null) {
            sbA0k.append(" wifi_rx_link_speed_mbps:");
            sbA0k.append(str25);
            String str26 = this.A0R;
            if (str26 != null) {
                sbA0k.append(" wifi_tx_link_speed_mbps:");
                sbA0k.append(str26);
            }
            String str27 = this.A0P;
            if (str27 != null) {
                sbA0k.append(" wifi_security_type:");
                sbA0k.append(str27);
            }
            String str28 = this.A0L;
            if (str28 != null) {
                sbA0k.append(" wifi_channel_width:");
                sbA0k.append(str28);
            }
        }
        return C24750yX.A03(sbA0k);
    }
}
