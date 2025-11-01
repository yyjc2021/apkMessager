package com.facebook.privacy.zone.policy;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC157687aS;
import p000X.AbstractC269016z;
import p000X.C186178pZ;
import p000X.C18N;
import p000X.C23941BRs;
import p000X.C24750yX;
import p000X.C5WE;
import p000X.C5WF;

/* loaded from: classes4.dex */
public final class ZonePolicy extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ZonePolicy[] A01;
    public static final ZonePolicy A02;
    public static final ZonePolicy A03;
    public static final ZonePolicy A04;
    public static final ZonePolicy A05;
    public static final ZonePolicy A06;
    public static final ZonePolicy A07;
    public static final ZonePolicy A08;
    public static final ZonePolicy A09;
    public static final ZonePolicy A0A;
    public static final ZonePolicy A0B;
    public static final ZonePolicy A0C;
    public static final ZonePolicy A0D;
    public static final ZonePolicy A0E;
    public static final ZonePolicy A0F;
    public static final ZonePolicy A0G;
    public static final ZonePolicy A0H;
    public static final Parcelable.Creator CREATOR;
    public final C5WF enforcementMode;
    public final C5WE purposePolicy;

    static {
        C5WE c5we = C5WE.A02;
        C5WF c5wf = C5WF.A03;
        ZonePolicy zonePolicy = new ZonePolicy(c5wf, c5we, "ALLOW_ALL_POLICY", 0);
        A03 = zonePolicy;
        ZonePolicy zonePolicy2 = new ZonePolicy(c5wf, C5WE.A09, "ACCESS_TOKEN_POLICY", 1);
        A02 = zonePolicy2;
        C5WE c5we2 = C5WE.A03;
        ZonePolicy zonePolicy3 = new ZonePolicy(c5wf, c5we2, "DEFAULT_PURPOSES_OPERATIONAL_POLICY", 2);
        A04 = zonePolicy3;
        C5WF c5wf2 = C5WF.A02;
        ZonePolicy zonePolicy4 = new ZonePolicy(c5wf2, c5we2, "DEFAULT_PURPOSES_OPERATIONAL_STRICT_POLICY", 3);
        A05 = zonePolicy4;
        ZonePolicy zonePolicy5 = new ZonePolicy(c5wf, C5WE.A0A, "FAMILY_DEVICE_ID_POLICY", 4);
        A06 = zonePolicy5;
        ZonePolicy zonePolicy6 = new ZonePolicy(c5wf, C5WE.A04, "INFRASTRUCTURE_ANALYTICS_POLICY", 5);
        A07 = zonePolicy6;
        ZonePolicy zonePolicy7 = new ZonePolicy(c5wf, C5WE.A06, "MESSAGING_ARMADILLO_METADATA", 6);
        A09 = zonePolicy7;
        C5WE c5we3 = C5WE.A0D;
        ZonePolicy zonePolicy8 = new ZonePolicy(c5wf, c5we3, "MESSAGING_CONTENT_E2EE_POLICY", 7);
        A0B = zonePolicy8;
        C5WE c5we4 = C5WE.A0E;
        ZonePolicy zonePolicy9 = new ZonePolicy(c5wf, c5we4, "MESSAGING_CONTENT_OPEN_POLICY", 8);
        A0D = zonePolicy9;
        ZonePolicy zonePolicy10 = new ZonePolicy(c5wf, C5WE.A0C, "MESSAGING_CONTENT_DEBUGGING_POLICY", 9);
        A0A = zonePolicy10;
        ZonePolicy zonePolicy11 = new ZonePolicy(c5wf, C5WE.A05, "MESSAGE_CONTENT_DATA_TYPE", 10);
        A08 = zonePolicy11;
        ZonePolicy zonePolicy12 = new ZonePolicy(c5wf2, c5we3, "MESSAGING_CONTENT_E2EE_STRICT_POLICY", 11);
        A0C = zonePolicy12;
        ZonePolicy zonePolicy13 = new ZonePolicy(c5wf2, c5we4, "MESSAGING_CONTENT_OPEN_STRICT_POLICY", 12);
        A0E = zonePolicy13;
        ZonePolicy zonePolicy14 = new ZonePolicy(c5wf, C5WE.A08, "MESSAGING_TRAFFIC_METADATA", 13);
        A0G = zonePolicy14;
        ZonePolicy zonePolicy15 = new ZonePolicy(c5wf, C5WE.A0F, "SENSITIVE_DATA_NO_ADS", 14);
        A0H = zonePolicy15;
        ZonePolicy zonePolicy16 = new ZonePolicy(c5wf, C5WE.A07, "MESSAGING_CONTENT_POLICY", 15);
        A0F = zonePolicy16;
        ZonePolicy[] zonePolicyArr = {zonePolicy, zonePolicy2, zonePolicy3, zonePolicy4, zonePolicy5, zonePolicy6, zonePolicy7, zonePolicy8, zonePolicy9, zonePolicy10, zonePolicy11, zonePolicy12, zonePolicy13, zonePolicy14, zonePolicy15, zonePolicy16};
        A01 = zonePolicyArr;
        A00 = AbstractC269016z.A00(zonePolicyArr);
        CREATOR = new C186178pZ(76);
    }

    public ZonePolicy(C5WF c5wf, C5WE c5we, String str, int i) {
        super(str, i);
        this.purposePolicy = c5we;
        this.enforcementMode = c5wf;
    }

    public static ZonePolicy valueOf(String str) {
        return (ZonePolicy) Enum.valueOf(ZonePolicy.class, str);
    }

    public static ZonePolicy[] values() {
        return (ZonePolicy[]) A01.clone();
    }

    public final String A00() {
        String str;
        C23941BRs c23941BRs = (C23941BRs) AbstractC157687aS.A00.get(this.purposePolicy);
        return (c23941BRs == null || (str = c23941BRs.A01) == null) ? "" : str;
    }

    public final String A01() {
        C23941BRs c23941BRs = (C23941BRs) AbstractC157687aS.A00.get(this.purposePolicy);
        return String.valueOf(c23941BRs != null ? Integer.valueOf(c23941BRs.A00) : null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this);
    }
}
