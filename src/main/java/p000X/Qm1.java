package p000X;

import com.google.repack.protobuf.CodedOutputStream;
import com.google.repack.protobuf.MessageLite;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Qm1 {
    public static final Qm1 A03;
    public C55225Rcp A00 = new Pa5(16);
    public boolean A01;
    public boolean A02;

    static {
        Pa5 pa5 = new Pa5(0);
        Qm1 qm1 = new Qm1();
        qm1.A00 = pa5;
        qm1.A01();
        qm1.A01();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = qm1;
    }

    public Qm1() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(EnumC52207Pfw enumC52207Pfw, Object obj) {
        int iA02;
        int length;
        int iA01;
        boolean z = CodedOutputStream.A02;
        int i = enumC52207Pfw == EnumC52207Pfw.A04 ? 2 : 1;
        switch (QCM.A00[enumC52207Pfw.ordinal()]) {
            case 1:
            case 6:
            case 15:
                iA02 = 8;
                return i + iA02;
            case 2:
            case 7:
            case 14:
                iA02 = 4;
                return i + iA02;
            case 3:
            case 4:
                iA02 = CodedOutputStream.A02(AnonymousClass001.A07(obj));
                return i + iA02;
            case 5:
                iA01 = AnonymousClass001.A01(obj);
                iA02 = iA01 < 0 ? CodedOutputStream.A01(iA01) : 10;
                return i + iA02;
            case 8:
                iA02 = 1;
                return i + iA02;
            case 9:
                iA02 = ((MessageLite) obj).getSerializedSize();
                return i + iA02;
            case 10:
                int serializedSize = ((MessageLite) obj).getSerializedSize();
                iA02 = CodedOutputStream.A01(serializedSize) + serializedSize;
                return i + iA02;
            case 11:
                if (obj instanceof AbstractC51192OmL) {
                    iA02 = AbstractC51206Omg.A04((AbstractC51192OmL) obj);
                } else {
                    String str = (String) obj;
                    try {
                        length = AbstractC51203Omc.A00(str);
                    } catch (C52321Pkc unused) {
                        length = str.getBytes(AbstractC53355QDl.A04).length;
                    }
                    iA02 = CodedOutputStream.A01(length) + length;
                }
                return i + iA02;
            case 12:
                if (!(obj instanceof AbstractC51192OmL)) {
                    int length2 = ((byte[]) obj).length;
                    iA02 = CodedOutputStream.A01(length2) + length2;
                }
                return i + iA02;
            case 13:
                iA02 = CodedOutputStream.A01(AnonymousClass001.A01(obj));
                return i + iA02;
            case 16:
                int iA012 = AnonymousClass001.A01(obj);
                iA02 = CodedOutputStream.A01((iA012 >> 31) ^ (iA012 << 1));
                return i + iA02;
            case 17:
                iA02 = CodedOutputStream.A02(AbstractC50864Ofz.A0L(AnonymousClass001.A07(obj)));
                return i + iA02;
            case 18:
                if (obj instanceof InterfaceC55761Ro5) {
                    iA01 = ((InterfaceC55761Ro5) obj).getNumber();
                }
                if (iA01 < 0) {
                }
                return i + iA02;
            default:
                throw AnonymousClass001.A0T("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private void A01() {
        if (this.A02) {
            return;
        }
        int i = 0;
        while (true) {
            C55225Rcp c55225Rcp = this.A00;
            if (i >= c55225Rcp.A00.size()) {
                c55225Rcp.A05();
                this.A02 = true;
                return;
            } else {
                Map.Entry entry = (Map.Entry) c55225Rcp.A00.get(i);
                if (entry.getValue() instanceof AbstractC51181Om7) {
                    ((AbstractC51181Om7) entry.getValue()).A0B();
                }
                i++;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(CodedOutputStream codedOutputStream, EnumC52207Pfw enumC52207Pfw, Object obj, int i) throws IOException {
        MessageLite messageLite;
        int iA01;
        long jA07;
        int iA012;
        long jA0L;
        if (enumC52207Pfw != EnumC52207Pfw.A04) {
            codedOutputStream.A05((i << 3) | enumC52207Pfw.wireType);
            switch (QCM.A00[enumC52207Pfw.ordinal()]) {
                case 1:
                    jA07 = Double.doubleToRawLongBits(AbstractC50863Ofy.A01(obj));
                    codedOutputStream.A0E(jA07);
                    break;
                case 2:
                    iA01 = Float.floatToRawIntBits(C18N.A00(obj));
                    codedOutputStream.A04(iA01);
                    break;
                case 3:
                case 4:
                    jA0L = AnonymousClass001.A07(obj);
                    codedOutputStream.A0F(jA0L);
                    break;
                case 5:
                    iA012 = AnonymousClass001.A01(obj);
                    if (iA012 < 0) {
                        jA0L = iA012;
                        codedOutputStream.A0F(jA0L);
                        break;
                    }
                    break;
                case 6:
                case 15:
                    jA07 = AnonymousClass001.A07(obj);
                    codedOutputStream.A0E(jA07);
                    break;
                case 7:
                case 14:
                    iA01 = AnonymousClass001.A01(obj);
                    codedOutputStream.A04(iA01);
                    break;
                case 8:
                    codedOutputStream.A03(AnonymousClass001.A1U(obj) ? (byte) 1 : (byte) 0);
                    break;
                case 9:
                    messageLite = (MessageLite) obj;
                    messageLite.writeTo(codedOutputStream);
                    break;
                case 10:
                    messageLite = (MessageLite) obj;
                    codedOutputStream.A05(messageLite.getSerializedSize());
                    messageLite.writeTo(codedOutputStream);
                    break;
                case 11:
                    if (!(obj instanceof AbstractC51192OmL)) {
                        codedOutputStream.A0H((String) obj);
                        break;
                    }
                    codedOutputStream.A0G((AbstractC51192OmL) obj);
                    break;
                case 12:
                    if (!(obj instanceof AbstractC51192OmL)) {
                        byte[] bArr = (byte[]) obj;
                        int length = bArr.length;
                        if (!(codedOutputStream instanceof PTR)) {
                            C51204Omd c51204Omd = (C51204Omd) codedOutputStream;
                            c51204Omd.A05(length);
                            C51204Omd.A00(c51204Omd, bArr, 0, length);
                            break;
                        } else {
                            PTR ptr = (PTR) codedOutputStream;
                            ptr.A05(length);
                            PTR.A07(ptr, bArr, 0, length);
                            break;
                        }
                    }
                    codedOutputStream.A0G((AbstractC51192OmL) obj);
                    break;
                case 13:
                    iA012 = AnonymousClass001.A01(obj);
                    break;
                case 16:
                    int iA013 = AnonymousClass001.A01(obj);
                    iA012 = (iA013 >> 31) ^ (iA013 << 1);
                    break;
                case 17:
                    jA0L = AbstractC50864Ofz.A0L(AnonymousClass001.A07(obj));
                    codedOutputStream.A0F(jA0L);
                    break;
                case 18:
                    if (obj instanceof InterfaceC55761Ro5) {
                        iA012 = ((InterfaceC55761Ro5) obj).getNumber();
                    }
                    if (iA012 < 0) {
                    }
                    break;
            }
        }
        int i2 = i << 3;
        codedOutputStream.A05(i2 | 3);
        ((MessageLite) obj).writeTo(codedOutputStream);
        iA012 = i2 | 4;
        codedOutputStream.A05(iA012);
    }

    public /* bridge */ /* synthetic */ Object clone() {
        Map.Entry entryA13;
        Qm1 qm1 = new Qm1();
        C55225Rcp c55225Rcp = this.A00;
        if (0 < c55225Rcp.A00.size()) {
            entryA13 = (Map.Entry) c55225Rcp.A00.get(0);
        } else {
            Iterator it = (c55225Rcp.A01.isEmpty() ? T98.A00 : c55225Rcp.A01.entrySet()).iterator();
            if (!it.hasNext()) {
                qm1.A01 = this.A01;
                return qm1;
            }
            entryA13 = AnonymousClass001.A13(it);
        }
        entryA13.getKey();
        entryA13.getValue();
        throw AnonymousClass001.A0R("isRepeated");
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof Qm1) {
            return this.A00.equals(((Qm1) o).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
