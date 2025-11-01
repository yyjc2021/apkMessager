package com.facebook.pando;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC44814L6t;
import p000X.C17700kr;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC44249KtV;

/* loaded from: classes9.dex */
public final class Summary implements InterfaceC44249KtV {
    public final long additiveThreadHopTimeMs;
    public final List allErrors;
    public final long cacheAge;
    public final long cacheEndTime;
    public final long cacheStartTime;
    public final String connectionErrorMessage;
    public final String connectionFieldName;
    public final boolean connectionHasError;
    public final long connectionUpdateEndIndex;
    public final long connectionUpdateStartIndex;
    public final String fbRequestId;
    public final boolean isFinal;
    public final long networkAttempts;
    public final long networkChunksCount;
    public final long networkEndTime;
    public final long networkResponseStartTime;
    public final long networkResponsesCount;
    public final long networkStartTime;
    public final long parseEndTime;
    public final long parseStartTime;
    public final long parsedBytes;
    public final long parserElapsedMs;
    public final long requestFirstByteFlushedTime;
    public final long requestStartTime;
    public final long serverDuration;
    public final long serverFlushTime;
    public final String source;
    public final Map trackedResponseHeaders;

    public /* synthetic */ Summary(String str, boolean z, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, Map map, long j16, long j17, long j18, String str3, long j19, long j20, boolean z2, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? "" : str2, AbstractC44814L6t.A05(i & 8, j), AbstractC44814L6t.A05(i & 16, j2), AbstractC44814L6t.A05(i & 32, j3), AbstractC44814L6t.A05(i & 64, j4), AbstractC44814L6t.A05(i & 128, j5), AbstractC44814L6t.A05(i & 256, j6), AbstractC44814L6t.A05(i & 512, j7), AbstractC44814L6t.A05(i & 1024, j8), AbstractC44814L6t.A05(i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH, j9), AbstractC44814L6t.A05(i & 4096, j10), AbstractC44814L6t.A05(i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, j11), AbstractC44814L6t.A05(i & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, j12), AbstractC44814L6t.A05(32768 & i, j13), AbstractC44814L6t.A05(65536 & i, j14), AbstractC44814L6t.A05(131072 & i, j15), (262144 & i) != 0 ? null : map, AbstractC44814L6t.A05(524288 & i, j16), AbstractC44814L6t.A05(1048576 & i, j17), AbstractC44814L6t.A05(2097152 & i, j18), (4194304 & i) != 0 ? "" : str3, AbstractC44814L6t.A05(8388608 & i, j19), AbstractC44814L6t.A05(16777216 & i, j20), (33554432 & i) != 0 ? false : z2, (67108864 & i) != 0 ? "" : str4, (i & 134217728) != 0 ? C17700kr.A00 : list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String convertPandoSummarySourceToGSSummarySource(String str) {
        String str2;
        switch (str.hashCode()) {
            case 461569884:
                str2 = "stale_cache";
                return !str.equals(str2) ? "cache" : "";
            case 1561714200:
                if (str.equals("consistency")) {
                    return "consistency";
                }
                break;
            case 1782559025:
                str2 = "fresh_cache";
                if (!str.equals(str2)) {
                }
                break;
            case 1843485230:
                if (str.equals("network")) {
                    return "network";
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean getIsNetworkComplete(String str, boolean z) {
        String str2;
        int iHashCode = str.hashCode();
        if (iHashCode == 461569884) {
            str2 = "stale_cache";
        } else {
            if (iHashCode != 1782559025) {
                if (iHashCode == 1843485230 && str.equals("network")) {
                    return z;
                }
                return true;
            }
            str2 = "fresh_cache";
        }
        if (!str.equals(str2)) {
            return true;
        }
    }

    @Override // p000X.InterfaceC44249KtV
    public boolean isFinal() {
        return this.isFinal;
    }

    public final com.facebook.graphservice.interfaces.Summary toGraphServiceSummary() {
        String str = this.source;
        String strConvertPandoSummarySourceToGSSummarySource = convertPandoSummarySourceToGSSummarySource(str);
        boolean isNetworkComplete = getIsNetworkComplete(str, this.isFinal);
        List listEmptyList = Collections.emptyList();
        boolean z = this.isFinal;
        String str2 = this.fbRequestId;
        long j = this.requestStartTime;
        long j2 = this.parseEndTime;
        long j3 = this.networkStartTime;
        long j4 = this.networkEndTime;
        long j5 = this.parseStartTime;
        int i = (int) this.parsedBytes;
        long j6 = this.networkChunksCount;
        long j7 = this.additiveThreadHopTimeMs;
        return new com.facebook.graphservice.interfaces.Summary(strConvertPandoSummarySourceToGSSummarySource, z, isNetworkComplete, str2, 0, listEmptyList, j, j3, j4, j5, j2, i, this.parserElapsedMs, j6, j7, this.cacheStartTime, this.cacheEndTime, this.cacheAge, C24750yX.areEqual(this.source, "fresh_cache"), 0, 0, "", "", "", false, false, false, "", 0L, 0L, 0L, 0L, false, "", 0L, 0L, false, false, null);
    }

    public Summary(String str, boolean z, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, Map map, long j16, long j17, long j18, String str3, long j19, long j20, boolean z2, String str4, List list) {
        C18P.A1J(str, str2);
        C24750yX.A0G(str3, 23);
        C24750yX.A0G(str4, 27);
        C24750yX.A0G(list, 28);
        this.source = str;
        this.isFinal = z;
        this.fbRequestId = str2;
        this.requestStartTime = j;
        this.requestFirstByteFlushedTime = j2;
        this.networkStartTime = j3;
        this.networkEndTime = j4;
        this.networkResponseStartTime = j5;
        this.parseStartTime = j6;
        this.parseEndTime = j7;
        this.parserElapsedMs = j8;
        this.parsedBytes = j9;
        this.serverDuration = j10;
        this.serverFlushTime = j11;
        this.networkChunksCount = j12;
        this.additiveThreadHopTimeMs = j13;
        this.networkResponsesCount = j14;
        this.networkAttempts = j15;
        this.trackedResponseHeaders = map;
        this.cacheAge = j16;
        this.cacheStartTime = j17;
        this.cacheEndTime = j18;
        this.connectionFieldName = str3;
        this.connectionUpdateStartIndex = j19;
        this.connectionUpdateEndIndex = j20;
        this.connectionHasError = z2;
        this.connectionErrorMessage = str4;
        this.allErrors = list;
    }
}
