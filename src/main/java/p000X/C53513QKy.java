package p000X;

import android.R;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QKy */
/* loaded from: classes10.dex */
public final class C53513QKy {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public InterfaceC56073RvN A05;
    public PdG A06;
    public C52415Pmw A07;
    public QO5 A08;
    public QQC A09;
    public WritableByteChannel A0A;
    public List A0B;
    public boolean A0C;
    public boolean A0D;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C53513QKy c53513QKy) throws NumberFormatException, IOException {
        int i;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        int i2 = 0;
        while (true) {
            List list = c53513QKy.A0B;
            if (i2 >= list.size()) {
                break;
            }
            if (!((QQC) list.get(i2)).A05.isEmpty()) {
                int i3 = i2 + 1;
                QQC qqc = (QQC) list.get(i2);
                Deque deque = qqc.A06;
                int size = deque.size();
                Deque deque2 = qqc.A05;
                AbstractC116205dI.A06(AnonymousClass001.A1P(size, deque2.size()));
                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
                C132756Mc c132756Mc = qqc.A04;
                if (AbstractC53809Qbj.A02(c132756Mc)) {
                    while (!deque.isEmpty()) {
                        ByteBuffer byteBufferCj6 = c53513QKy.A05.Cj6(c53513QKy.A07, (ByteBuffer) deque.removeFirst());
                        builderA0x2.add((Object) byteBufferCj6);
                        QJF qjf = (QJF) deque2.removeFirst();
                        builderA0x3.add((Object) new QJF(qjf.A02, byteBufferCj6.remaining(), qjf.A00));
                    }
                } else {
                    builderA0x2.addAll(deque);
                    deque.clear();
                    builderA0x3.addAll(deque2);
                    deque2.clear();
                }
                ImmutableList immutableListBuild = builderA0x3.build();
                ArrayList arrayListA0C = AbstractC54089QoR.A0C(immutableListBuild, qqc.A00(), 1, qqc.A00);
                ArrayList arrayListA0D = AbstractC54089QoR.A0D(immutableListBuild, arrayListA0C, qqc.A00());
                boolean zIsEmpty = arrayListA0D.isEmpty();
                boolean z = !zIsEmpty;
                ImmutableList.Builder builderA0x4 = AbstractC93734aB.A0x();
                int iA0C = 0;
                int i4 = 0;
                while (iA0C < immutableListBuild.size()) {
                    i4 += ((QJF) immutableListBuild.get(iA0C)).A01;
                    int iA0D = AbstractC50864Ofz.A0D(arrayListA0C, iA0C);
                    int i5 = ((QJF) immutableListBuild.get(iA0C)).A01;
                    int i6 = ((QJF) immutableListBuild.get(iA0C)).A00;
                    int iA0D2 = !zIsEmpty ? AbstractC50864Ofz.A0D(arrayListA0D, iA0C) : 0;
                    C52627PqY c52627PqY = new C52627PqY();
                    c52627PqY.A01 = iA0D;
                    c52627PqY.A03 = i5;
                    c52627PqY.A02 = i6;
                    c52627PqY.A00 = iA0D2;
                    iA0C = AbstractC50863Ofy.A0C(builderA0x4, c52627PqY, iA0C);
                }
                ImmutableList immutableListBuild2 = builderA0x2.build();
                ImmutableList immutableListBuild3 = builderA0x4.build();
                C52675PrT c52675PrT = new C52675PrT();
                c52675PrT.A01 = i3;
                c52675PrT.A02 = c132756Mc;
                c52675PrT.A00 = i4;
                c52675PrT.A05 = z;
                c52675PrT.A03 = immutableListBuild2;
                c52675PrT.A04 = immutableListBuild3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) c52675PrT);
            }
            i2++;
        }
        ImmutableList immutableListBuild4 = builderA0x.build();
        long j = c53513QKy.A06.A00;
        ImmutableList.Builder builderA0x5 = AbstractC93734aB.A0x();
        int i7 = 0;
        for (int i8 = 0; i8 < immutableListBuild4.size(); i8++) {
            C52675PrT c52675PrT2 = (C52675PrT) immutableListBuild4.get(i8);
            int size2 = c52675PrT2.A04.size();
            boolean z2 = c52675PrT2.A05;
            ImmutableList immutableList = AbstractC54089QoR.A00;
            int i9 = 3;
            if (z2) {
                i9 = 4;
            }
            i7 += 32 + (i9 * size2 * 4) + 12 + 8;
        }
        int i10 = i7 + 24 + 8;
        for (int i11 = 0; i11 < immutableListBuild4.size(); i11++) {
            C52675PrT c52675PrT3 = (C52675PrT) immutableListBuild4.get(i11);
            int i12 = c52675PrT3.A01;
            ImmutableList immutableList2 = AbstractC54089QoR.A00;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            byteBufferAllocate.putInt(1);
            byteBufferAllocate.putInt(i12);
            byteBufferAllocate.putLong(j);
            byteBufferAllocate.flip();
            ByteBuffer byteBufferA00 = AbstractC53810Qbk.A00("tfhd", byteBufferAllocate);
            C132756Mc c132756Mc2 = c52675PrT3.A02;
            ImmutableList immutableList3 = c52675PrT3.A04;
            boolean z3 = c52675PrT3.A05;
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(((z3 ? 4 : 3) * immutableList3.size() * 4) + 12);
            byteBufferAllocate2.putInt(z3 ? 16781057 : 16779009);
            byteBufferAllocate2.putInt(immutableList3.size());
            byteBufferAllocate2.putInt(i10);
            boolean zA0A = AbstractC116985ea.A0A(c132756Mc2.A0b, c132756Mc2.A0W);
            for (int i13 = 0; i13 < immutableList3.size(); i13++) {
                C52627PqY c52627PqY2 = (C52627PqY) immutableList3.get(i13);
                byteBufferAllocate2.putInt(c52627PqY2.A01);
                byteBufferAllocate2.putInt(c52627PqY2.A03);
                if ((c52627PqY2.A02 & 1) == 0) {
                    i = R.attr.theme;
                    if (zA0A) {
                        i = 33554432;
                    }
                }
                byteBufferAllocate2.putInt(i);
                if (z3) {
                    byteBufferAllocate2.putInt(c52627PqY2.A00);
                }
            }
            byteBufferAllocate2.flip();
            builderA0x5.add((Object) AbstractC53810Qbk.A01("traf", ImmutableList.m412of((Object) byteBufferA00, (Object) AbstractC53810Qbk.A00("trun", byteBufferAllocate2))));
            i10 += c52675PrT3.A00;
        }
        ImmutableList immutableListBuild5 = builderA0x5.build();
        if (immutableListBuild5.isEmpty()) {
            return;
        }
        WritableByteChannel writableByteChannel = c53513QKy.A0A;
        int i14 = c53513QKy.A00;
        ImmutableList immutableList4 = AbstractC54089QoR.A00;
        ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(8);
        byteBufferAllocate3.putInt(0);
        byteBufferAllocate3.putInt(i14);
        byteBufferAllocate3.flip();
        ByteBuffer byteBufferA002 = AbstractC53810Qbk.A00("mfhd", byteBufferAllocate3);
        ImmutableList.Builder builderA0x6 = AbstractC93734aB.A0x();
        builderA0x6.add((Object) byteBufferA002);
        writableByteChannel.write(AbstractC53810Qbk.A01("moof", C1C4.A02(builderA0x6, immutableListBuild5)));
        long jRemaining = 0;
        for (int i15 = 0; i15 < immutableListBuild4.size(); i15++) {
            for (int i16 = 0; i16 < ((C52675PrT) immutableListBuild4.get(i15)).A03.size(); i16++) {
                jRemaining += ((Buffer) r3.A03.get(i16)).remaining();
            }
        }
        ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(8);
        long j2 = 8 + jRemaining;
        AbstractC116205dI.A07(ECH.A1Z((j2 > KeyPairVersion.UINT32MAX ? 1 : (j2 == KeyPairVersion.UINT32MAX ? 0 : -1))), "Only 32-bit long mdat size supported in the fragmented MP4");
        byteBufferAllocate4.putInt((int) j2);
        AbstractC50866Og1.A1R("mdat", byteBufferAllocate4);
        byteBufferAllocate4.flip();
        WritableByteChannel writableByteChannel2 = c53513QKy.A0A;
        writableByteChannel2.write(byteBufferAllocate4);
        for (int i17 = 0; i17 < immutableListBuild4.size(); i17++) {
            C52675PrT c52675PrT4 = (C52675PrT) immutableListBuild4.get(i17);
            for (int i18 = 0; i18 < c52675PrT4.A03.size(); i18++) {
                writableByteChannel2.write((ByteBuffer) c52675PrT4.A03.get(i18));
            }
        }
        c53513QKy.A07.A00.clear();
        c53513QKy.A00++;
        c53513QKy.A03 = 0L;
    }
}
