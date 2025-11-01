package p000X;

import com.google.repack.protobuf.CodedOutputStream;

/* renamed from: X.Omg */
/* loaded from: classes10.dex */
public abstract class AbstractC51206Omg {
    public static int A03(int i) {
        return CodedOutputStream.A01(i << 3);
    }

    public static int A04(AbstractC51192OmL abstractC51192OmL) {
        int iA02 = abstractC51192OmL.A02();
        return CodedOutputStream.A01(iA02) + iA02;
    }

    public static void A05(CodedOutputStream codedOutputStream, int i) {
        codedOutputStream.A05((i << 3) | 2);
    }
}
