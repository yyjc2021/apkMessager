package p000X;

import com.facebook.rsys.mediastats.gen.MediaStats;
import com.facebook.rsys.mediastats.gen.VideoStreamStats;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.AVm, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21666AVm implements Runnable {
    public static final String __redex_internal_original_name = "StatsOverlayRsysPresenter$updateMediaStats$1";
    public final /* synthetic */ C197289Rb A00;
    public final /* synthetic */ MediaStats A01;
    public final /* synthetic */ MediaStats A02;

    public RunnableC21666AVm(C197289Rb c197289Rb, MediaStats mediaStats, MediaStats mediaStats2) {
        this.A00 = c197289Rb;
        this.A01 = mediaStats;
        this.A02 = mediaStats2;
    }

    public static final String A00(int i) {
        return i != 0 ? i != 10 ? i != 50 ? i != 250 ? i != 500 ? i != 900 ? i != 910 ? i != 980 ? i == 999 ? "Any" : "Unknown" : "Cellular 2G" : "Cellular 3G" : "Cellular" : "Cellular 4G" : "Cellular 5G" : "Unknown" : "WiFi" : "Ethernet";
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x015b A[PHI: r23
      0x015b: PHI (r23v1 java.lang.String) = (r23v0 java.lang.String), (r23v25 java.lang.String) binds: [B:102:0x0157, B:31:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0161 A[PHI: r22 r23
      0x0161: PHI (r22v1 java.lang.String) = (r22v0 java.lang.String), (r22v23 java.lang.String) binds: [B:105:0x015d, B:34:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r23v2 java.lang.String) = (r23v1 java.lang.String), (r23v24 java.lang.String) binds: [B:105:0x015d, B:34:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0167 A[PHI: r21 r22 r23
      0x0167: PHI (r21v1 java.lang.String) = (r21v0 java.lang.String), (r21v21 java.lang.String) binds: [B:108:0x0163, B:37:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0167: PHI (r22v2 java.lang.String) = (r22v1 java.lang.String), (r22v22 java.lang.String) binds: [B:108:0x0163, B:37:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0167: PHI (r23v3 java.lang.String) = (r23v2 java.lang.String), (r23v23 java.lang.String) binds: [B:108:0x0163, B:37:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016d A[PHI: r20 r21 r22 r23
      0x016d: PHI (r20v1 java.lang.String) = (r20v0 java.lang.String), (r20v19 java.lang.String) binds: [B:111:0x0169, B:40:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x016d: PHI (r21v2 java.lang.String) = (r21v1 java.lang.String), (r21v20 java.lang.String) binds: [B:111:0x0169, B:40:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x016d: PHI (r22v3 java.lang.String) = (r22v2 java.lang.String), (r22v21 java.lang.String) binds: [B:111:0x0169, B:40:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x016d: PHI (r23v4 java.lang.String) = (r23v3 java.lang.String), (r23v22 java.lang.String) binds: [B:111:0x0169, B:40:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0173 A[PHI: r19 r20 r21 r22 r23
      0x0173: PHI (r19v1 java.lang.String) = (r19v0 java.lang.String), (r19v17 java.lang.String) binds: [B:114:0x016f, B:43:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r20v2 java.lang.String) = (r20v1 java.lang.String), (r20v18 java.lang.String) binds: [B:114:0x016f, B:43:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r21v3 java.lang.String) = (r21v2 java.lang.String), (r21v19 java.lang.String) binds: [B:114:0x016f, B:43:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r22v4 java.lang.String) = (r22v3 java.lang.String), (r22v20 java.lang.String) binds: [B:114:0x016f, B:43:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r23v5 java.lang.String) = (r23v4 java.lang.String), (r23v21 java.lang.String) binds: [B:114:0x016f, B:43:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0179 A[PHI: r18 r19 r20 r21 r22 r23
      0x0179: PHI (r18v1 java.lang.String) = (r18v0 java.lang.String), (r18v15 java.lang.String) binds: [B:117:0x0175, B:46:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r19v2 java.lang.String) = (r19v1 java.lang.String), (r19v16 java.lang.String) binds: [B:117:0x0175, B:46:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r20v3 java.lang.String) = (r20v2 java.lang.String), (r20v17 java.lang.String) binds: [B:117:0x0175, B:46:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r21v4 java.lang.String) = (r21v3 java.lang.String), (r21v18 java.lang.String) binds: [B:117:0x0175, B:46:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r22v5 java.lang.String) = (r22v4 java.lang.String), (r22v19 java.lang.String) binds: [B:117:0x0175, B:46:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r23v6 java.lang.String) = (r23v5 java.lang.String), (r23v20 java.lang.String) binds: [B:117:0x0175, B:46:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084 A[PHI: r17 r18 r19 r20 r21 r22 r23
      0x0084: PHI (r17v12 java.lang.String) = (r17v0 java.lang.String), (r17v13 java.lang.String) binds: [B:120:0x017b, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r18v13 java.lang.String) = (r18v1 java.lang.String), (r18v14 java.lang.String) binds: [B:120:0x017b, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r19v14 java.lang.String) = (r19v2 java.lang.String), (r19v15 java.lang.String) binds: [B:120:0x017b, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r20v15 java.lang.String) = (r20v3 java.lang.String), (r20v16 java.lang.String) binds: [B:120:0x017b, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r21v16 java.lang.String) = (r21v4 java.lang.String), (r21v17 java.lang.String) binds: [B:120:0x017b, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r22v17 java.lang.String) = (r22v5 java.lang.String), (r22v18 java.lang.String) binds: [B:120:0x017b, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r23v18 java.lang.String) = (r23v6 java.lang.String), (r23v19 java.lang.String) binds: [B:120:0x017b, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087 A[PHI: r14 r17 r18 r19 r20 r21 r22 r23
      0x0087: PHI (r14v0 java.lang.String) = (r14v11 java.lang.String), (r14v12 java.lang.String) binds: [B:51:0x0085, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r17v1 java.lang.String) = (r17v12 java.lang.String), (r17v13 java.lang.String) binds: [B:51:0x0085, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r18v2 java.lang.String) = (r18v13 java.lang.String), (r18v14 java.lang.String) binds: [B:51:0x0085, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r19v3 java.lang.String) = (r19v14 java.lang.String), (r19v15 java.lang.String) binds: [B:51:0x0085, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r20v4 java.lang.String) = (r20v15 java.lang.String), (r20v16 java.lang.String) binds: [B:51:0x0085, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r21v5 java.lang.String) = (r21v16 java.lang.String), (r21v17 java.lang.String) binds: [B:51:0x0085, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r22v6 java.lang.String) = (r22v17 java.lang.String), (r22v18 java.lang.String) binds: [B:51:0x0085, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r23v7 java.lang.String) = (r23v18 java.lang.String), (r23v19 java.lang.String) binds: [B:51:0x0085, B:49:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097 A[PHI: r14 r16 r17 r18 r19 r20 r21 r22 r23
      0x0097: PHI (r14v9 java.lang.String) = (r14v1 java.lang.String), (r14v10 java.lang.String) binds: [B:56:0x0095, B:99:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r16v9 java.lang.String) = (r16v1 java.lang.String), (r16v10 java.lang.String) binds: [B:56:0x0095, B:99:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r17v10 java.lang.String) = (r17v2 java.lang.String), (r17v11 java.lang.String) binds: [B:56:0x0095, B:99:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r18v11 java.lang.String) = (r18v3 java.lang.String), (r18v12 java.lang.String) binds: [B:56:0x0095, B:99:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r19v12 java.lang.String) = (r19v4 java.lang.String), (r19v13 java.lang.String) binds: [B:56:0x0095, B:99:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r20v13 java.lang.String) = (r20v5 java.lang.String), (r20v14 java.lang.String) binds: [B:56:0x0095, B:99:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r21v14 java.lang.String) = (r21v6 java.lang.String), (r21v15 java.lang.String) binds: [B:56:0x0095, B:99:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r22v15 java.lang.String) = (r22v7 java.lang.String), (r22v16 java.lang.String) binds: [B:56:0x0095, B:99:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r23v16 java.lang.String) = (r23v8 java.lang.String), (r23v17 java.lang.String) binds: [B:56:0x0095, B:99:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0139 A[PHI: r11 r13 r14 r16 r17 r18 r19 r20 r21 r22 r23 r24
      0x0139: PHI (r11v1 java.lang.String) = (r11v5 java.lang.String), (r11v6 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r13v2 java.lang.String) = (r13v6 java.lang.String), (r13v7 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r14v3 java.lang.String) = (r14v7 java.lang.String), (r14v8 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r16v3 java.lang.String) = (r16v7 java.lang.String), (r16v8 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r17v4 java.lang.String) = (r17v8 java.lang.String), (r17v9 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r18v5 java.lang.String) = (r18v9 java.lang.String), (r18v10 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r19v6 java.lang.String) = (r19v10 java.lang.String), (r19v11 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r20v7 java.lang.String) = (r20v11 java.lang.String), (r20v12 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r21v8 java.lang.String) = (r21v12 java.lang.String), (r21v13 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r22v9 java.lang.String) = (r22v13 java.lang.String), (r22v14 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r23v10 java.lang.String) = (r23v14 java.lang.String), (r23v15 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r24v1 java.lang.String) = (r24v5 java.lang.String), (r24v6 java.lang.String) binds: [B:63:0x00a1, B:61:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013e A[PHI: r10 r11 r13 r14 r16 r17 r18 r19 r20 r21 r22 r23 r24
      0x013e: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v4 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r13v3 java.lang.String) = (r13v2 java.lang.String), (r13v5 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r14v4 java.lang.String) = (r14v3 java.lang.String), (r14v6 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r16v4 java.lang.String) = (r16v3 java.lang.String), (r16v6 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r17v5 java.lang.String) = (r17v4 java.lang.String), (r17v7 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r18v6 java.lang.String) = (r18v5 java.lang.String), (r18v8 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r19v7 java.lang.String) = (r19v6 java.lang.String), (r19v9 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r20v8 java.lang.String) = (r20v7 java.lang.String), (r20v10 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r21v9 java.lang.String) = (r21v8 java.lang.String), (r21v11 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r22v10 java.lang.String) = (r22v9 java.lang.String), (r22v12 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r23v11 java.lang.String) = (r23v10 java.lang.String), (r23v13 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r24v2 java.lang.String) = (r24v1 java.lang.String), (r24v4 java.lang.String) binds: [B:92:0x013a, B:66:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0141 A[PHI: r13 r14 r16 r17 r18 r19 r20 r21 r22 r23
      0x0141: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v8 java.lang.String) binds: [B:56:0x0095, B:58:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r14v2 java.lang.String) = (r14v1 java.lang.String), (r14v9 java.lang.String) binds: [B:56:0x0095, B:58:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r16v2 java.lang.String) = (r16v1 java.lang.String), (r16v9 java.lang.String) binds: [B:56:0x0095, B:58:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r17v3 java.lang.String) = (r17v2 java.lang.String), (r17v10 java.lang.String) binds: [B:56:0x0095, B:58:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r18v4 java.lang.String) = (r18v3 java.lang.String), (r18v11 java.lang.String) binds: [B:56:0x0095, B:58:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r19v5 java.lang.String) = (r19v4 java.lang.String), (r19v12 java.lang.String) binds: [B:56:0x0095, B:58:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r20v6 java.lang.String) = (r20v5 java.lang.String), (r20v13 java.lang.String) binds: [B:56:0x0095, B:58:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r21v7 java.lang.String) = (r21v6 java.lang.String), (r21v14 java.lang.String) binds: [B:56:0x0095, B:58:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r22v8 java.lang.String) = (r22v7 java.lang.String), (r22v15 java.lang.String) binds: [B:56:0x0095, B:58:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r23v9 java.lang.String) = (r23v8 java.lang.String), (r23v16 java.lang.String) binds: [B:56:0x0095, B:58:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014f A[PHI: r14 r17 r18 r19 r20 r21 r22 r23
      0x014f: PHI (r14v10 java.lang.String) = (r14v0 java.lang.String), (r14v11 java.lang.String) binds: [B:53:0x0089, B:51:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x014f: PHI (r17v11 java.lang.String) = (r17v1 java.lang.String), (r17v12 java.lang.String) binds: [B:53:0x0089, B:51:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x014f: PHI (r18v12 java.lang.String) = (r18v2 java.lang.String), (r18v13 java.lang.String) binds: [B:53:0x0089, B:51:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x014f: PHI (r19v13 java.lang.String) = (r19v3 java.lang.String), (r19v14 java.lang.String) binds: [B:53:0x0089, B:51:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x014f: PHI (r20v14 java.lang.String) = (r20v4 java.lang.String), (r20v15 java.lang.String) binds: [B:53:0x0089, B:51:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x014f: PHI (r21v15 java.lang.String) = (r21v5 java.lang.String), (r21v16 java.lang.String) binds: [B:53:0x0089, B:51:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x014f: PHI (r22v16 java.lang.String) = (r22v6 java.lang.String), (r22v17 java.lang.String) binds: [B:53:0x0089, B:51:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x014f: PHI (r23v17 java.lang.String) = (r23v7 java.lang.String), (r23v18 java.lang.String) binds: [B:53:0x0089, B:51:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String strA00;
        String str;
        String strA002;
        String str2;
        String str3;
        String string7;
        String string8;
        String string9;
        String str4;
        Integer num;
        Float f;
        Long l;
        Integer num2;
        Long l2;
        Long l3;
        Long l4;
        Long l5;
        Long l6;
        UserKey userKey;
        ArrayList arrayList;
        ArrayList arrayList2;
        C197289Rb c197289Rb = this.A00;
        MediaStats mediaStats = this.A01;
        MediaStats mediaStats2 = this.A02;
        VideoStreamStats videoStreamStats = (mediaStats2 == null || (arrayList2 = mediaStats2.videoStreams) == null) ? null : (VideoStreamStats) AbstractC12100Xa.A0V(arrayList2);
        BTN btn = c197289Rb.A00;
        if (btn != null) {
            z = btn.A01;
        }
        if (mediaStats2 == null || (arrayList = mediaStats2.videoStreams) == null) {
            z2 = false;
        } else {
            z2 = true;
            if (!(arrayList instanceof Collection ? !arrayList.isEmpty() : arrayList.iterator().hasNext())) {
            }
        }
        BTN btn2 = c197289Rb.A00;
        String str5 = (btn2 == null || (userKey = (UserKey) btn2.A00) == null) ? null : userKey.f3830id;
        if (mediaStats == null || (l6 = mediaStats.startBitrateKbps) == null) {
            string = null;
            if (mediaStats == null) {
                string2 = null;
                if (mediaStats != null) {
                    l5 = mediaStats.maxBitrateKbps;
                    if (l5 == null) {
                        string3 = l5.toString();
                    } else {
                        string3 = null;
                        if (mediaStats == null) {
                            string4 = null;
                            if (mediaStats != null) {
                                l3 = mediaStats.avgRttMs;
                                if (l3 != null) {
                                    string5 = l3.toString();
                                } else {
                                    string5 = null;
                                    if (mediaStats == null) {
                                        string6 = null;
                                        if (mediaStats != null) {
                                            num2 = mediaStats.localNetworkCost;
                                            if (num2 == null) {
                                                strA00 = A00(num2.intValue());
                                            } else {
                                                strA00 = null;
                                                if (mediaStats == null) {
                                                    str = null;
                                                    if (mediaStats != null) {
                                                        Integer num3 = mediaStats.remoteNetworkCost;
                                                        if (num3 != null) {
                                                            strA002 = A00(num3.intValue());
                                                        } else {
                                                            strA002 = null;
                                                            if (mediaStats == null) {
                                                                str2 = null;
                                                                if (mediaStats == null) {
                                                                    str3 = null;
                                                                } else {
                                                                    str3 = mediaStats.mimeType;
                                                                    Float f2 = mediaStats.audioBitrateKbps;
                                                                    if (f2 != null) {
                                                                        string7 = f2.toString();
                                                                    }
                                                                    l = mediaStats.audioJitterMS;
                                                                    if (l == null) {
                                                                        string8 = l.toString();
                                                                    } else {
                                                                        string8 = null;
                                                                        if (mediaStats == null) {
                                                                            string9 = null;
                                                                        }
                                                                    }
                                                                    f = mediaStats.audioTargetBitrateKbps;
                                                                    if (f == null) {
                                                                        string9 = f.toString();
                                                                    }
                                                                }
                                                                string7 = null;
                                                                if (mediaStats != null) {
                                                                    l = mediaStats.audioJitterMS;
                                                                    if (l == null) {
                                                                    }
                                                                    f = mediaStats.audioTargetBitrateKbps;
                                                                    if (f == null) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        str2 = mediaStats.remoteType;
                                                        if (str2 == null) {
                                                        }
                                                    }
                                                }
                                            }
                                            str = mediaStats.localType;
                                            if (str != null) {
                                            }
                                        }
                                    }
                                }
                                l2 = mediaStats.curRttMs;
                                if (l2 != null) {
                                    string6 = l2.toString();
                                }
                                num2 = mediaStats.localNetworkCost;
                                if (num2 == null) {
                                }
                                str = mediaStats.localType;
                                if (str != null) {
                                }
                            }
                        }
                    }
                    l4 = mediaStats.availableOutgoingBitrate;
                    if (l4 == null) {
                        string4 = l4.toString();
                    }
                    l3 = mediaStats.avgRttMs;
                    if (l3 != null) {
                    }
                    l2 = mediaStats.curRttMs;
                    if (l2 != null) {
                    }
                    num2 = mediaStats.localNetworkCost;
                    if (num2 == null) {
                    }
                    str = mediaStats.localType;
                    if (str != null) {
                    }
                }
            }
            String str6 = mediaStats2 == null ? mediaStats2.mimeType : null;
            if (videoStreamStats == null) {
                str4 = videoStreamStats.codec;
                num = videoStreamStats.frameWidth;
            } else {
                str4 = null;
                num = null;
            }
            String strValueOf = String.valueOf(num);
            String strValueOf2 = String.valueOf(videoStreamStats == null ? videoStreamStats.frameHeight : null);
            String strValueOf3 = String.valueOf(videoStreamStats == null ? videoStreamStats.bitrateKbps : null);
            String strValueOf4 = String.valueOf(videoStreamStats == null ? videoStreamStats.e2eDelayMS : null);
            String strValueOf5 = String.valueOf(videoStreamStats != null ? videoStreamStats.targetBitrateKbps : null);
            C9I3 c9i3 = new C9I3();
            c9i3.A0M = z;
            c9i3.A0N = z2;
            c9i3.A0E = str5;
            c9i3.A02 = string;
            c9i3.A01 = string2;
            c9i3.A00 = string3;
            c9i3.A07 = string4;
            c9i3.A08 = string5;
            c9i3.A09 = string6;
            c9i3.A0A = strA00;
            c9i3.A0B = str;
            c9i3.A0C = strA002;
            c9i3.A0D = str2;
            c9i3.A05 = str3;
            c9i3.A03 = string7;
            c9i3.A04 = string8;
            c9i3.A06 = string9;
            c9i3.A0K = str6;
            c9i3.A0G = str4;
            c9i3.A0J = strValueOf;
            c9i3.A0I = strValueOf2;
            c9i3.A0F = strValueOf3;
            c9i3.A0H = strValueOf4;
            c9i3.A0L = strValueOf5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c197289Rb.A0a(c9i3);
        }
        string = l6.toString();
        Long l7 = mediaStats.minBitrateKbps;
        if (l7 != null) {
            string2 = l7.toString();
        }
        l5 = mediaStats.maxBitrateKbps;
        if (l5 == null) {
        }
        l4 = mediaStats.availableOutgoingBitrate;
        if (l4 == null) {
        }
        l3 = mediaStats.avgRttMs;
        if (l3 != null) {
        }
        l2 = mediaStats.curRttMs;
        if (l2 != null) {
        }
        num2 = mediaStats.localNetworkCost;
        if (num2 == null) {
        }
        str = mediaStats.localType;
        if (str != null) {
        }
        if (mediaStats2 == null) {
        }
        if (videoStreamStats == null) {
        }
        String strValueOf6 = String.valueOf(num);
        String strValueOf22 = String.valueOf(videoStreamStats == null ? videoStreamStats.frameHeight : null);
        String strValueOf32 = String.valueOf(videoStreamStats == null ? videoStreamStats.bitrateKbps : null);
        String strValueOf42 = String.valueOf(videoStreamStats == null ? videoStreamStats.e2eDelayMS : null);
        String strValueOf52 = String.valueOf(videoStreamStats != null ? videoStreamStats.targetBitrateKbps : null);
        C9I3 c9i32 = new C9I3();
        c9i32.A0M = z;
        c9i32.A0N = z2;
        c9i32.A0E = str5;
        c9i32.A02 = string;
        c9i32.A01 = string2;
        c9i32.A00 = string3;
        c9i32.A07 = string4;
        c9i32.A08 = string5;
        c9i32.A09 = string6;
        c9i32.A0A = strA00;
        c9i32.A0B = str;
        c9i32.A0C = strA002;
        c9i32.A0D = str2;
        c9i32.A05 = str3;
        c9i32.A03 = string7;
        c9i32.A04 = string8;
        c9i32.A06 = string9;
        c9i32.A0K = str6;
        c9i32.A0G = str4;
        c9i32.A0J = strValueOf6;
        c9i32.A0I = strValueOf22;
        c9i32.A0F = strValueOf32;
        c9i32.A0H = strValueOf42;
        c9i32.A0L = strValueOf52;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c197289Rb.A0a(c9i32);
    }
}
