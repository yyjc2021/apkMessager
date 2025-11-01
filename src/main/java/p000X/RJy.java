package p000X;

import com.google.common.collect.ImmutableList;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* loaded from: classes10.dex */
public final class RJy implements AutoCloseable {
    public int A00;
    public InterfaceC56073RvN A01;
    public QO5 A02;
    public C54017Qlx A03;
    public FileOutputStream A04;
    public FileChannel A05;
    public List A06;
    public List A07;
    public static final ImmutableList A09 = ImmutableList.m418of((Object) "video/av01", (Object) "video/3gpp", (Object) "video/avc", (Object) "video/hevc", (Object) "video/mp4v-es", (Object) "video/x-vnd.on2.vp9", (Object) "video/apv", (Object) "video/dolby-vision");
    public static final ImmutableList A08 = ImmutableList.m416of((Object) "audio/mp4a-latm", (Object) "audio/3gpp", (Object) "audio/amr-wb", (Object) "audio/opus", (Object) "audio/vorbis", (Object) "audio/raw");

    @Override // java.lang.AutoCloseable
    public void close() throws C52302PkG, IOException {
        C52302PkG c52302PkG;
        List list;
        try {
            new C54208QyM("auxiliary.tracks.offset", C2L7.A02(0L), 0, 78);
            C54017Qlx c54017Qlx = this.A03;
            int i = 0;
            int i2 = 0;
            while (true) {
                List list2 = c54017Qlx.A0E;
                if (i2 >= list2.size()) {
                    break;
                }
                C54017Qlx.A04(c54017Qlx, (QQC) list2.get(i2));
                i2++;
            }
            while (true) {
                list = c54017Qlx.A0D;
                if (i >= list.size()) {
                    break;
                }
                C54017Qlx.A04(c54017Qlx, (QQC) list.get(i));
                i++;
            }
            if (c54017Qlx.A0F.get()) {
                c54017Qlx.A05();
                if (!list.isEmpty()) {
                    C54208QyM c54208QyM = new C54208QyM("auxiliary.tracks.offset", C2L7.A02(0L), 0, 78);
                    QO5 qo5 = c54017Qlx.A0B;
                    qo5.A00(c54208QyM);
                    ByteBuffer byteBufferA04 = AbstractC54089QoR.A04();
                    QO5 qo52 = new QO5();
                    C54202QyG c54202QyG = c54017Qlx.A0B.A02;
                    List list3 = c54017Qlx.A0D;
                    qo52.A00(c54202QyG);
                    qo52.A00(new C54208QyM("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
                    int size = list3.size();
                    byte[] bArr = new byte[size + 2];
                    bArr[0] = 1;
                    bArr[1] = (byte) size;
                    if (0 < size) {
                        list3.get(0);
                        throw AbstractC10760Rg.A03("Unsupported auxiliary track type ", 0);
                    }
                    qo52.A00(new C54208QyM("auxiliary.tracks.map", bArr, 0, 0));
                    ByteBuffer byteBufferA09 = AbstractC54089QoR.A09(qo52, list3, c54017Qlx.A01, false);
                    long jRemaining = byteBufferA04.remaining() + byteBufferA09.remaining();
                    ByteBuffer byteBufferA10 = AbstractC50865Og0.A10(16, 1);
                    AbstractC50866Og1.A1R("axte", byteBufferA10);
                    byteBufferA10.putLong(jRemaining + 16);
                    byteBufferA10.flip();
                    ByteBuffer byteBufferA02 = AbstractC53810Qbk.A02(byteBufferA10, byteBufferA04, byteBufferA09);
                    qo5.A00(new C54208QyM("auxiliary.tracks.length", C2L7.A02(byteBufferA02.remaining()), 0, 78));
                    c54017Qlx.A05();
                    qo5.A03.remove(c54208QyM);
                    FileChannel fileChannel = c54017Qlx.A0C;
                    qo5.A00(new C54208QyM("auxiliary.tracks.offset", C2L7.A02(fileChannel.size()), 0, 78));
                    long size2 = fileChannel.size();
                    c54017Qlx.A05();
                    AbstractC116205dI.A06(AnonymousClass001.A1O((size2 > fileChannel.size() ? 1 : (size2 == fileChannel.size() ? 0 : -1))));
                    fileChannel.position(fileChannel.size());
                    fileChannel.write(byteBufferA02);
                }
            }
            c52302PkG = null;
        } catch (IOException e) {
            c52302PkG = new C52302PkG("Failed to finish writing data", e);
        }
        try {
            this.A04.close();
            if (c52302PkG != null) {
            }
        } catch (IOException e2) {
            if (c52302PkG == null) {
                throw new C52302PkG("Failed to close output stream", e2);
            }
            AbstractC116545dq.A05("Mp4Muxer", "Failed to close output stream", e2);
            throw c52302PkG;
        }
    }
}
