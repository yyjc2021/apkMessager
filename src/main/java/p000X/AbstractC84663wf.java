package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.3wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC84663wf {
    public static final Capabilities A00;
    public static final Capabilities A01;
    public static final Capabilities A02;
    public static final Capabilities A03;
    public static final Capabilities A04;
    public static final Capabilities A05;
    public static final Capabilities A06;
    public static final Capabilities A07;
    public static final Capabilities A08;
    public static final Capabilities A09;
    public static final Capabilities A0A;
    public static final Capabilities A0B;

    static {
        C1DG c1dg = Capabilities.A01;
        A02 = c1dg.A02(27, 199, 180, 246, 182, 181, 183, 187, 239, 240, 258, 242, 243, 244, 283, 64, 162, 111, 14, 10, 16, 119, 29, 131, 12, 1, 89, 72, 136, 6, 115, 112, 121, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, 263, 168, 133, 35, 54, 47, 49, 38, 37, 251, 7, 114, 17, 56, 33, 39, 155, 149, 4, 1401, 5, 247, 164, 165, 92, 32, 205, 141, 179, 123, 22, 28, 31, 245, 80, 71, 2, 26, 66, 43, 76, 103, 102, 42, 21, 122, 13, 172, 156, 19, 9, 30, 53, 0, 154, 73, 269, 106, 36, 87, 158, 159, 59, 18, 139, 138, 85, 55, 200, 24, 25, 99, 34, 11, 140, 20, 58, 270, 84, 96, 15, 40, 3, 167, 195, 206, 63, 81, 23, 74, 41, 8, MinidumpReader.MODULE_FULL_SIZE, 50, 60, 61, 196, 144, 83, 93, 88, 178, 188, 193, 192, 194, 9999, 213, 267, 268, 262);
        A0A = c1dg.A02(27, 14, 10, 16, 1, 89, 72, 6, 49, 7, 4, 28, 31, 2, 26, 103, 102, 42, 19, 73, 25, 15, 3, 23, 74, 60);
        A04 = c1dg.A02(27, 64, 14, 10, 16, 1, 89, 6, 35, 54, 49, 37, 7, 17, 39, 4, 32, 22, 28, 2, 26, 103, 102, 42, 21, 19, 36, 87, 158, 159, 59, 18, 55, 24, 25, 85, 20, 34, 84, 15, 40, 3, 23, 74, 41, 50, 60, 61, 43);
        A07 = c1dg.A02(64, 14, 10, 1, 89, 136, 47, 49, 17, 4, 1401, 28, 31, 2, 103, 102, 42, 21, 156, 19, 53, 18, 139, 200, 24, 25, 34, 140, 20, 3, 23, 74, 8, 188, 267);
        A08 = c1dg.A02(27, 64, 14, 10, 16, 1, 89, 6, 35, 49, 7, 17, 22, 28, 2, 103, 102, 26, 42, 13, 19, 24, 25, 34, 140, 20, 15, 3, 23, 74, 267);
        A00 = c1dg.A02(27, 64, 162, 14, 10, 1, 89, 6, 35, 49, 38, 7, 17, 155, 4, 22, 28, 80, 2, 102, 43, 76, 103, 42, 122, 19, 26, 9, 16, 119, 18, 73, 106, 85, 25, 24, 11, 20, 96, 3, 34, 23, 74, 8, 60, 61, 9999, 267);
        A03 = c1dg.A02(64, 162, 14, 10, 1, 89, 49, 38, 17, 22, 2, 103, 102, 42, 15, 19, 34, 9, 32, 18, 7, 6, 85, 25, 24, 35, 11, 140, 20, 5, 3, 4, 23, 74, 8, 267);
        A06 = c1dg.A02(64, 14, 10, 1, 89, 49, 17, 4, 32, 2, 103, 102, 19, 53, 34, 140, 20, 15, 3, 23, 74, 267);
        A0B = c1dg.A02(27, 64, 14, 10, 1, 89, 6, 35, 49, 7, 17, 4, 5, 32, 141, 28, 31, 2, 26, 43, 103, 102, 42, 21, 19, 36, 87, 158, 159, 18, 24, 25, 34, 20, 15, 3, 23, 74, 8, 60, 61);
        A09 = c1dg.A02(27, 64, 162, 111, 14, 10, 16, 12, 1, 89, 6, 115, 112, 121, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, 133, 54, 47, 49, 38, 37, 7, 39, 17, 4, 32, 22, 28, 31, 80, 2, 26, 43, 103, 102, 42, 21, 156, 19, 9, 0, 154, 36, 87, 158, 159, 59, 18, 139, 55, 24, 25, 140, 20, 34, 15, 40, 3, 23, 74, 41, MinidumpReader.MODULE_FULL_SIZE, 50, 8, 81, 60, 61, 93, 88, 267);
        A01 = c1dg.A02(64, 89, 54, 37, 42, 19, 18, 139, 34, 23, 106, 84, 187, 246, 262);
        A05 = c1dg.A02(14, 10, 1, 37, 17, 56, 22, 2, 19, 23, 74, 27, 16, 28, 26);
    }
}
