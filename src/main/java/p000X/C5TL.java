package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.5TL, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5TL {
    public static final Capabilities A00;
    public static final Capabilities A01 = AbstractC84663wf.A02;
    public static final Capabilities A02;
    public static final Capabilities A03;
    public static final Capabilities A04;
    public static final Capabilities A05;
    public static final Capabilities A06;
    public static final Capabilities A07;

    static {
        C1DG c1dg = Capabilities.A01;
        A02 = c1dg.A02(27, 89, 72, 14, 10, 1, 6, 49, 7, 4, 28, 31, 2, 26, 103, 102, 42, 19, 25, 15, 3, 23, 74, 60);
        A00 = c1dg.A02(64, 162, 27, 14, 10, 1, 6, 35, 49, 38, 7, 17, 4, 22, 28, 26, 43, 16, 119, 80, 2, 103, 102, 42, 172, 19, 9, 18, 73, 106, 85, 24, 25, 76, 34, 11, 20, 96, 3, 23, 74, 8, 60, 61, 9999, 267);
        A07 = c1dg.A02(17, 1, 10, 2, 14, 42, 19, 18, 74, 23, 27, 16, 28, 26);
        A03 = c1dg.A02(14, 10, 16, 29, 1, 89, 6, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, 133, 35, 47, 49, 37, 7, 17, 39, 4, 22, 28, 2, 26, 43, 42, 172, 156, 19, 30, 36, 59, 154, 18, 139, 34, 140, 20, 15, 40, 3, 167, 63, 81, 23, 74, 41, MinidumpReader.MODULE_FULL_SIZE, 50, 8, 60, 61, 144, 83, 106, 194, 221, 220, 263, 279);
        A06 = c1dg.A02(64, 14, 10, 16, 29, 1, 89, 6, 47, 49, 7, 17, 39, 4, 28, 2, 26, 43, 102, 42, 172, 19, 30, 106, 36, 59, 18, 139, 34, 20, 15, 40, 3, 63, 81, 23, 74, MinidumpReader.MODULE_FULL_SIZE, 50, 60, 61);
        A05 = c1dg.A02(83, 14, 1, 89, 6, 7, 56, 4, 2, 26, 42, 19, 59, 139, 34, 140, 58, 15, 3, 81, 23, 74, MinidumpReader.MODULE_FULL_SIZE, 60);
        A04 = c1dg.A02(89, 17, 28, 26, 19, 139, 34, 140, 15, 23, MinidumpReader.MODULE_FULL_SIZE);
    }
}
