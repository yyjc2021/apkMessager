package p000X;

/* renamed from: X.4dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95624dp extends C0JW {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final boolean A04;
    public final boolean A06 = true;
    public final boolean A05 = true;

    public C95624dp(long j, long j2, long j3, long j4, boolean z) {
        this.A02 = j;
        this.A03 = j2;
        this.A00 = j3;
        this.A01 = j4;
        this.A04 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C95624dp) {
                C95624dp c95624dp = (C95624dp) obj;
                if (this.A02 != c95624dp.A02 || this.A03 != c95624dp.A03 || this.A00 != c95624dp.A00 || this.A01 != c95624dp.A01 || this.A06 != c95624dp.A06 || this.A05 != c95624dp.A05 || this.A04 != c95624dp.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (AnonymousClass002.A01(this.A00, AnonymousClass002.A01(this.A03, AnonymousClass002.A00(this.A02))) + ((int) this.A01)) * 31;
        int iA00 = AbstractC56782gY.A00();
        int i = (int) (0 >>> 32);
        return ((((((AbstractC56782gY.A01((((((AbstractC56782gY.A01(AbstractC56782gY.A01((((((((iA01 + iA00) * 31) + iA00) * 31) + iA00) * 31) + iA00) * 31, this.A06), this.A05) + iA00) * 31) + iA00) * 31) + iA00) * 31, this.A04) + i) * 31) + iA00) * 31) + iA00) * 31) + i;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Config(syncDelaySec=");
        sbA0k.append(this.A02);
        sbA0k.append(", syncRetryDelaySec=");
        sbA0k.append(this.A03);
        sbA0k.append(", lambdaPeriod=");
        sbA0k.append(this.A00);
        sbA0k.append(", storageSyncDelaySec=");
        sbA0k.append(this.A01);
        sbA0k.append(", isStorageSyncEnabled=");
        sbA0k.append(false);
        sbA0k.append(", enableScreentimeSnapshotPayload=");
        sbA0k.append(false);
        sbA0k.append(", shouldIncludeNavChain=");
        sbA0k.append(false);
        sbA0k.append(", shouldIncludeCorrelationId=");
        sbA0k.append(false);
        sbA0k.append(", enableIntervalsTracking=");
        sbA0k.append(this.A06);
        sbA0k.append(", enableForegroundSync=");
        sbA0k.append(this.A05);
        sbA0k.append(", enableAdditionalTiaAppStateCheck=");
        sbA0k.append(false);
        sbA0k.append(", disableBackgroundRegularSyncs=");
        sbA0k.append(false);
        sbA0k.append(", delayStorageSyncOnStartup=");
        sbA0k.append(false);
        sbA0k.append(", delayForegroundSyncOnStartup=");
        sbA0k.append(this.A04);
        sbA0k.append(", periodicRunnerInitialDelaySec=");
        sbA0k.append(0L);
        sbA0k.append(", disableUnlimitedRetrySyncs=");
        sbA0k.append(false);
        sbA0k.append(", disableZeroPayloadSyncs=");
        sbA0k.append(false);
        sbA0k.append(", simulateClientAPICheckerIntervalSeconds=");
        sbA0k.append(0L);
        return C18P.A0o(sbA0k);
    }
}
