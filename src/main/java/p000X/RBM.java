package p000X;

import android.media.MediaFormat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.Cut;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Range;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBM implements InterfaceC55996Rty {
    public C52670PrO A00;
    public MediaFormat A01;
    public MediaFormat A02;
    public C53991Qka A03;
    public Integer A04;
    public Integer A05;
    public Integer A06;
    public String A07;

    public static int A00(MediaFormat mediaFormat, String str) {
        if (mediaFormat.containsKey(str)) {
            return mediaFormat.getInteger(str);
        }
        return -1;
    }

    public static C133286Oe A01(MediaFormat mediaFormat) {
        byte[] bArr;
        int iA00 = A00(mediaFormat, "color-standard");
        int iA002 = A00(mediaFormat, "color-range");
        int iA003 = A00(mediaFormat, "color-transfer");
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
        if (byteBuffer != null) {
            bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
        } else {
            bArr = null;
        }
        if (iA00 != 2 && iA00 != 1 && iA00 != 6 && iA00 != -1) {
            iA00 = -1;
        }
        if (iA002 != 2 && iA002 != 1 && iA002 != -1) {
            iA002 = -1;
        }
        if (iA003 != 1 && iA003 != 3 && iA003 != 6 && iA003 != 7 && iA003 != -1) {
            iA003 = -1;
        }
        if (iA00 == -1 && iA002 == -1 && iA003 == -1 && bArr == null) {
            return null;
        }
        return new C133286Oe(bArr, iA00, iA002, iA003, -1, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb A[PHI: r1
      0x00cb: PHI (r1v22 int) = (r1v21 int), (r1v23 int) binds: [B:24:0x0088, B:36:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b5 A[LOOP:0: B:88:0x018b->B:95:0x01b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C132756Mc A02(MediaFormat mediaFormat) {
        String string;
        Object[] objArrA1b;
        String str;
        float integer;
        int i;
        ImmutableList.Builder builderA0x;
        ByteBuffer byteBuffer;
        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
        c133136NoA0M.A02(mediaFormat.getString("mime"));
        c133136NoA0M.A0Y = mediaFormat.getString("language");
        c133136NoA0M.A0G = A00(mediaFormat, "max-bitrate");
        c133136NoA0M.A03 = A00(mediaFormat, TraceFieldType.Bitrate);
        if (AbstractC57752iI.A00(mediaFormat.getString("mime"), "video/3gpp") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            objArrA1b = AbstractC44813L6s.A1b(mediaFormat.getInteger("profile"), mediaFormat.getInteger("level"));
            str = "s263.%d.%d";
        } else if (AbstractC57752iI.A00(mediaFormat.getString("mime"), "video/dolby-vision") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            int integer2 = mediaFormat.getInteger("profile");
            int i2 = 1;
            if (integer2 != 1) {
                int i3 = 2;
                if (integer2 != 2) {
                    i2 = 4;
                    if (integer2 != 4) {
                        i3 = 8;
                        if (integer2 == 8) {
                            i2 = 3;
                        } else if (integer2 != 16) {
                            if (integer2 == 32) {
                                i2 = 5;
                            } else if (integer2 == 64) {
                                i2 = 6;
                            } else if (integer2 == 128) {
                                i2 = 7;
                            } else if (integer2 == 256) {
                                i2 = i3;
                            } else if (integer2 == 512) {
                                i2 = 9;
                            } else {
                                if (integer2 != 1024) {
                                    throw AbstractC10760Rg.A03("Unknown Dolby Vision profile: ", integer2);
                                }
                                i2 = 10;
                            }
                        }
                    }
                    c133136NoA0M.A0U = string;
                    float integer3 = -1.0f;
                    if (mediaFormat.containsKey("frame-rate")) {
                    }
                    c133136NoA0M.A00 = integer3;
                    c133136NoA0M.A0O = A00(mediaFormat, Property.ICON_TEXT_FIT_WIDTH);
                    c133136NoA0M.A0B = A00(mediaFormat, Property.ICON_TEXT_FIT_HEIGHT);
                    integer = 1.0f;
                    if (mediaFormat.containsKey("sar-width")) {
                        integer = mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height");
                    }
                    c133136NoA0M.A01 = integer;
                    c133136NoA0M.A0C = A00(mediaFormat, "max-input-size");
                    i = 0;
                    c133136NoA0M.A0I = mediaFormat.containsKey("rotation-degrees") ? mediaFormat.getInteger("rotation-degrees") : 0;
                    c133136NoA0M.A0Q = A01(mediaFormat);
                    c133136NoA0M.A0J = A00(mediaFormat, "sample-rate");
                    c133136NoA0M.A04 = A00(mediaFormat, "channel-count");
                    c133136NoA0M.A0F = A00(mediaFormat, "pcm-encoding");
                    builderA0x = AbstractC93734aB.A0x();
                    while (true) {
                        byteBuffer = mediaFormat.getByteBuffer(AbstractC10760Rg.A0V("csd-", i));
                        if (byteBuffer == null) {
                        }
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.rewind();
                        builderA0x.add((Object) bArr);
                        i++;
                    }
                }
            } else {
                i2 = 0;
            }
            int integer4 = mediaFormat.getInteger("level");
            int i4 = 1;
            if (integer4 != 1) {
                i4 = 2;
                if (integer4 != 2) {
                    switch (integer4) {
                        case 4:
                            i4 = 3;
                            break;
                        case 8:
                            i4 = 4;
                            break;
                        case 16:
                            i4 = 5;
                            break;
                        case 32:
                            i4 = 6;
                            break;
                        case 64:
                            i4 = 7;
                            break;
                        case 128:
                            i4 = 8;
                            break;
                        case 256:
                            i4 = 9;
                            break;
                        case 512:
                            i4 = 10;
                            break;
                        case 1024:
                            i4 = 11;
                            break;
                        case EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH /* 2048 */:
                            i4 = 12;
                            break;
                        case 4096:
                            i4 = 13;
                            break;
                        default:
                            throw AbstractC10760Rg.A03("Unknown Dolby Vision level: ", integer4);
                    }
                }
            }
            if (i2 > 9) {
                objArrA1b = AbstractC44813L6s.A1b(i2, i4);
                str = "dvh1.%02d.%02d";
            } else {
                objArrA1b = AbstractC44813L6s.A1b(i2, i4);
                str = i2 > 8 ? "dvav.%02d.%02d" : "dvhe.%02d.%02d";
            }
        } else {
            string = null;
            if (mediaFormat.containsKey("codecs-string")) {
                string = mediaFormat.getString("codecs-string");
            }
            c133136NoA0M.A0U = string;
            float integer32 = -1.0f;
            if (mediaFormat.containsKey("frame-rate")) {
                try {
                    integer32 = mediaFormat.getFloat("frame-rate");
                } catch (ClassCastException unused) {
                    integer32 = mediaFormat.getInteger("frame-rate");
                }
            }
            c133136NoA0M.A00 = integer32;
            c133136NoA0M.A0O = A00(mediaFormat, Property.ICON_TEXT_FIT_WIDTH);
            c133136NoA0M.A0B = A00(mediaFormat, Property.ICON_TEXT_FIT_HEIGHT);
            integer = 1.0f;
            if (mediaFormat.containsKey("sar-width") && mediaFormat.containsKey("sar-height")) {
                integer = mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height");
            }
            c133136NoA0M.A01 = integer;
            c133136NoA0M.A0C = A00(mediaFormat, "max-input-size");
            i = 0;
            c133136NoA0M.A0I = mediaFormat.containsKey("rotation-degrees") ? mediaFormat.getInteger("rotation-degrees") : 0;
            c133136NoA0M.A0Q = A01(mediaFormat);
            c133136NoA0M.A0J = A00(mediaFormat, "sample-rate");
            c133136NoA0M.A04 = A00(mediaFormat, "channel-count");
            c133136NoA0M.A0F = A00(mediaFormat, "pcm-encoding");
            builderA0x = AbstractC93734aB.A0x();
            while (true) {
                byteBuffer = mediaFormat.getByteBuffer(AbstractC10760Rg.A0V("csd-", i));
                if (byteBuffer == null) {
                    c133136NoA0M.A0a = builderA0x.build();
                    if (mediaFormat.containsKey("track-id")) {
                        c133136NoA0M.A0W = Integer.toString(mediaFormat.getInteger("track-id"));
                    }
                    return AbstractC50863Ofy.A0O(c133136NoA0M);
                }
                byte[] bArr2 = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr2);
                byteBuffer.rewind();
                builderA0x.add((Object) bArr2);
                i++;
            }
        }
        string = String.format(Locale.US, str, objArrA1b);
        c133136NoA0M.A0U = string;
        float integer322 = -1.0f;
        if (mediaFormat.containsKey("frame-rate")) {
        }
        c133136NoA0M.A00 = integer322;
        c133136NoA0M.A0O = A00(mediaFormat, Property.ICON_TEXT_FIT_WIDTH);
        c133136NoA0M.A0B = A00(mediaFormat, Property.ICON_TEXT_FIT_HEIGHT);
        integer = 1.0f;
        if (mediaFormat.containsKey("sar-width")) {
        }
        c133136NoA0M.A01 = integer;
        c133136NoA0M.A0C = A00(mediaFormat, "max-input-size");
        i = 0;
        c133136NoA0M.A0I = mediaFormat.containsKey("rotation-degrees") ? mediaFormat.getInteger("rotation-degrees") : 0;
        c133136NoA0M.A0Q = A01(mediaFormat);
        c133136NoA0M.A0J = A00(mediaFormat, "sample-rate");
        c133136NoA0M.A04 = A00(mediaFormat, "channel-count");
        c133136NoA0M.A0F = A00(mediaFormat, "pcm-encoding");
        builderA0x = AbstractC93734aB.A0x();
        while (true) {
            byteBuffer = mediaFormat.getByteBuffer(AbstractC10760Rg.A0V("csd-", i));
            if (byteBuffer == null) {
            }
            byte[] bArr22 = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr22);
            byteBuffer.rewind();
            builderA0x.add((Object) bArr22);
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A03() {
        boolean z;
        if (this.A03 != null) {
            MediaFormat mediaFormat = this.A02;
            if (mediaFormat != null) {
                C132756Mc c132756McA02 = A02(mediaFormat);
                C133286Oe c133286OeA01 = A01(mediaFormat);
                C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756McA02);
                c133136NoA0N.A0Q = c133286OeA01;
                C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0N);
                C53991Qka c53991Qka = this.A03;
                this.A06 = c53991Qka != null ? c53991Qka.A04(c132756McA0O) : null;
            }
            MediaFormat mediaFormat2 = this.A01;
            if (mediaFormat2 != null) {
                C132756Mc c132756McA022 = A02(mediaFormat2);
                C53991Qka c53991Qka2 = this.A03;
                this.A04 = c53991Qka2 != null ? c53991Qka2.A04(c132756McA022) : null;
            }
            Integer num = this.A05;
            if (num != null) {
                int iIntValue = num.intValue();
                C53991Qka c53991Qka3 = this.A03;
                if (c53991Qka3 != null) {
                    Qy8 qy8 = new Qy8();
                    if (iIntValue == 0 || iIntValue == 90 || iIntValue == 180) {
                        z = true;
                        AbstractC116205dI.A07(z, "Unsupported orientation");
                        qy8.A00 = iIntValue;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c53991Qka3.A06(qy8);
                    } else {
                        z = false;
                        if (iIntValue == 270) {
                        }
                        AbstractC116205dI.A07(z, "Unsupported orientation");
                        qy8.A00 = iIntValue;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c53991Qka3.A06(qy8);
                    }
                }
                C52670PrO c52670PrO = this.A00;
                Map map = c52670PrO.A04;
                if (map != null) {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        String strA0i = AnonymousClass001.A0i(entryA13);
                        try {
                            C53991Qka c53991Qka4 = this.A03;
                            if (c53991Qka4 != null) {
                                c53991Qka4.A06(new C54208QyM(strA0j, AbstractC44812L6r.A1Z(strA0i), 0, 1));
                            }
                        } catch (Exception e) {
                            InterfaceC55723RnO interfaceC55723RnO = c52670PrO.A02;
                            if (interfaceC55723RnO != null) {
                                interfaceC55723RnO.Bfe(e, "Media3Muxer", AbstractC10760Rg.A0x("Failed to add metadata for key ", strA0j, " value ", strA0i));
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC55996Rty
    public void AHW(String str) {
        this.A07 = str;
    }

    @Override // p000X.InterfaceC55996Rty
    public String B1T() {
        return "Media3";
    }

    @Override // p000X.InterfaceC55996Rty
    public boolean BbR() {
        return this.A03 != null;
    }

    @Override // p000X.InterfaceC55996Rty
    public void CwS(MediaFormat mediaFormat) {
        this.A01 = mediaFormat;
        A03();
    }

    @Override // p000X.InterfaceC55996Rty
    public void D2I(int i) {
        this.A05 = Integer.valueOf(i);
        A03();
    }

    @Override // p000X.InterfaceC55996Rty
    public void D6N(MediaFormat mediaFormat) {
        this.A02 = mediaFormat;
        A03();
    }

    @Override // p000X.InterfaceC55996Rty
    public void DMC(InterfaceC55876RrV interfaceC55876RrV) throws C52302PkG, IOException, NumberFormatException {
        Integer num = this.A04;
        if (num != null) {
            int iIntValue = num.intValue();
            C53991Qka c53991Qka = this.A03;
            if (c53991Qka != null) {
                ByteBuffer byteBuffer = interfaceC55876RrV.getByteBuffer();
                if (byteBuffer == null) {
                    throw AnonymousClass001.A0O();
                }
                c53991Qka.A05(iIntValue, byteBuffer, interfaceC55876RrV.AcZ());
            }
        }
    }

    @Override // p000X.InterfaceC55996Rty
    public void DMh(InterfaceC55876RrV interfaceC55876RrV) throws C52302PkG, IOException, NumberFormatException {
        C24750yX.A0G(interfaceC55876RrV, 0);
        Integer num = this.A06;
        if (num != null) {
            int iIntValue = num.intValue();
            C53991Qka c53991Qka = this.A03;
            if (c53991Qka != null) {
                ByteBuffer byteBuffer = interfaceC55876RrV.getByteBuffer();
                if (byteBuffer == null) {
                    throw AnonymousClass001.A0O();
                }
                c53991Qka.A05(iIntValue, byteBuffer, interfaceC55876RrV.AcZ());
            }
        }
    }

    @Override // p000X.InterfaceC55996Rty
    public void start() {
        C54715RJw c54715RJw;
        RJy rJy;
        int i;
        FileOutputStream fileOutputStream = new FileOutputStream(this.A07);
        C52670PrO c52670PrO = this.A00;
        if (c52670PrO.A05) {
            String str = c52670PrO.A03;
            long jA07 = str != null ? AbstractC93734aB.A07(Long.parseLong(str)) : 2000L;
            c54715RJw = new C54715RJw();
            QO5 qo5 = new QO5();
            c54715RJw.A02 = qo5;
            InterfaceC56073RvN interfaceC56073RvN = InterfaceC56073RvN.A00;
            C53513QKy c53513QKy = new C53513QKy();
            PdG pdG = new PdG();
            pdG.A01 = fileOutputStream;
            pdG.A00 = 0L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c53513QKy.A06 = pdG;
            c53513QKy.A0A = Channels.newChannel(pdG);
            c53513QKy.A08 = qo5;
            c53513QKy.A05 = interfaceC56073RvN;
            c53513QKy.A02 = jA07 * 1000;
            c53513QKy.A0D = true;
            c53513QKy.A0B = AnonymousClass001.A0t();
            c53513QKy.A04 = Long.MAX_VALUE;
            c53513QKy.A00 = 1;
            C52415Pmw c52415Pmw = new C52415Pmw();
            c52415Pmw.A00 = ByteBuffer.allocateDirect(0);
            c53513QKy.A07 = c52415Pmw;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c54715RJw.A01 = c53513QKy;
            c54715RJw.A00 = AbstractC36435HSq.A0f();
            i = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            rJy = null;
        } else {
            c54715RJw = null;
            InterfaceC56073RvN interfaceC56073RvN2 = InterfaceC56073RvN.A00;
            rJy = new RJy();
            rJy.A04 = fileOutputStream;
            FileChannel channel = fileOutputStream.getChannel();
            rJy.A05 = channel;
            rJy.A01 = interfaceC56073RvN2;
            QO5 qo52 = new QO5();
            rJy.A02 = qo52;
            C54017Qlx c54017Qlx = new C54017Qlx();
            c54017Qlx.A0C = channel;
            c54017Qlx.A0B = qo52;
            c54017Qlx.A09 = interfaceC56073RvN2;
            c54017Qlx.A01 = 1;
            c54017Qlx.A00 = 400000;
            c54017Qlx.A0E = AnonymousClass001.A0t();
            c54017Qlx.A0D = AnonymousClass001.A0t();
            c54017Qlx.A0F = AbstractC36435HSq.A1K(false);
            c54017Qlx.A0G = true;
            Range range = Range.A00;
            c54017Qlx.A08 = new Range(new Cut.BelowValue(0L), new Cut.AboveValue(0L));
            c54017Qlx.A02 = 0L;
            C52415Pmw c52415Pmw2 = new C52415Pmw();
            c52415Pmw2.A00 = ByteBuffer.allocateDirect(0);
            c54017Qlx.A0A = c52415Pmw2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            rJy.A03 = c54017Qlx;
            rJy.A07 = AnonymousClass001.A0t();
            rJy.A06 = AnonymousClass001.A0t();
            i = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C53991Qka c53991Qka = new C53991Qka();
        c53991Qka.A01 = rJy;
        c53991Qka.A00 = c54715RJw;
        C$StoreFenceHelper.DUMMY_VOLATILE = i;
        this.A03 = c53991Qka;
        A03();
    }

    @Override // p000X.InterfaceC55996Rty
    public void stop() throws C52302PkG, IOException {
        C53991Qka c53991Qka = this.A03;
        if (c53991Qka != null) {
            RJy rJy = c53991Qka.A01;
            if (rJy != null) {
                rJy.close();
            }
            C54715RJw c54715RJw = c53991Qka.A00;
            if (c54715RJw != null) {
                c54715RJw.close();
            }
        }
        this.A03 = null;
    }
}
