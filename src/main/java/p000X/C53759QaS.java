package p000X;

import java.io.FileDescriptor;

/* renamed from: X.QaS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53759QaS {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public Boolean A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final C53759QaS A0C;
    public final FileDescriptor A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final String A0H;
    public final boolean A0I;
    public static final QFi A0S = new QFi(0);
    public static final C51804P3k A0L = new C51804P3k(2);
    public static final C51804P3k A0K = new C51804P3k(3);
    public static final C51804P3k A0M = new C51804P3k(4);
    public static final C51804P3k A0J = new C51804P3k(5);
    public static final QFi A0T = new QFi(6);
    public static final QFi A0N = new QFi(7);
    public static final QFi A0a = new QFi(8);
    public static final QFi A0O = new QFi(9);
    public static final QFi A0P = new QFi(10);
    public static final QFi A0Q = new QFi(11);
    public static final QFi A0W = new QFi(12);
    public static final QFi A0X = new QFi(13);
    public static final QFi A0V = new QFi(20);
    public static final QFi A0Y = new QFi(14);
    public static final QFi A0Z = new QFi(15);
    public static final QFi A0R = new C51804P3k(16);
    public static final QFi A0U = new QFi(19);

    public C53759QaS(QZ4 qz4) {
        String str = qz4.A0H;
        if (str == null && qz4.A0C == null) {
            throw AnonymousClass001.A0L("one of file path or FileDescriptor must be set");
        }
        this.A0H = str;
        this.A0D = qz4.A0C;
        this.A09 = qz4.A03;
        this.A08 = qz4.A02;
        this.A0A = qz4.A04;
        this.A07 = qz4.A01;
        this.A0I = qz4.A0I;
        this.A06 = qz4.A00;
        this.A0B = qz4.A05;
        this.A0E = qz4.A0E;
        this.A0F = qz4.A0F;
        this.A0G = qz4.A0G;
        this.A01 = qz4.A07;
        this.A00 = qz4.A06;
        this.A02 = qz4.A08;
        this.A03 = qz4.A09;
        this.A04 = qz4.A0A;
        this.A0C = qz4.A0B;
        this.A05 = qz4.A0D;
    }

    public Integer A00(C51804P3k c51804P3k) {
        int i = c51804P3k.A00;
        return Integer.valueOf(i != 2 ? i != 3 ? i != 4 ? this.A07 : this.A0A : this.A08 : this.A09);
    }

    public Object A01(QFi qFi) {
        long j;
        int i = qFi.A00;
        if (i == 0) {
            return this.A0H;
        }
        if (i == 1) {
            return this.A0D;
        }
        switch (i) {
            case 6:
                return Boolean.valueOf(this.A0I);
            case 7:
                return Integer.valueOf(this.A06);
            case 8:
                return Integer.valueOf(this.A0B);
            case 9:
                return this.A0E;
            case 10:
                return this.A0F;
            case 11:
                return this.A0G;
            case 12:
                j = this.A01;
                break;
            case 13:
                j = this.A02;
                break;
            case 14:
                j = this.A03;
                break;
            case 15:
                j = this.A04;
                break;
            default:
                throw AbstractC50864Ofz.A11("Invalid required video capture result key: ", i);
        }
        return Long.valueOf(j);
    }

    public void A02(QFi qFi, Object obj) {
        String str;
        String str2;
        int i = qFi.A00;
        if (i == 19) {
            this.A05 = (Boolean) obj;
            return;
        }
        if (i != 20) {
            switch (i) {
                case 12:
                    if (this.A01 == -1) {
                        this.A01 = AnonymousClass001.A07(obj);
                        return;
                    } else {
                        str = "VideoCaptureRequest";
                        str2 = "Start request time was already set, cannot set it again";
                        break;
                    }
                case 13:
                    if (this.A02 == -1) {
                        this.A02 = AnonymousClass001.A07(obj);
                        return;
                    } else {
                        str = "VideoCaptureRequest";
                        str2 = "Start time was already set, cannot set it again";
                        break;
                    }
                case 14:
                    if (this.A03 == -1) {
                        this.A03 = AnonymousClass001.A07(obj);
                        return;
                    } else {
                        str = "VideoCaptureRequest";
                        str2 = "Stop request time was already set, cannot set it again";
                        break;
                    }
                case 15:
                    if (this.A04 == -1) {
                        this.A04 = AnonymousClass001.A07(obj);
                        return;
                    } else {
                        str = "VideoCaptureRequest";
                        str2 = "Stop time was already set, cannot set it again";
                        break;
                    }
                default:
                    throw AbstractC50864Ofz.A11("Value is immutable, cannot modify: ", i);
            }
        } else if (this.A00 == -1) {
            this.A00 = AnonymousClass001.A07(obj);
            return;
        } else {
            str = "VideoCaptureRequest";
            str2 = "Start encoding time was already set, cannot set it again";
        }
        AbstractC54007Qlg.A02(str, str2);
    }
}
