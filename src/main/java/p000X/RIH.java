package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RIH implements InterfaceC55842Rqp {
    public static final C52761Psw A06;
    public static final C52761Psw A07;
    public static final int[] A08 = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC56086Rvb A03 = new C54692RIq();
    public boolean A04 = true;
    public ImmutableList A05;

    static {
        InterfaceC55770Rp5 interfaceC55770Rp5 = new InterfaceC55770Rp5() { // from class: X.RHg
            @Override // p000X.InterfaceC55770Rp5
            public final Constructor Ag7() {
                if (Boolean.TRUE.equals(Class.forName("fb.androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("fb.androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC55963RtL.class).getConstructor(Integer.TYPE);
                }
                return null;
            }
        };
        C52761Psw c52761Psw = new C52761Psw();
        c52761Psw.A00 = interfaceC55770Rp5;
        c52761Psw.A01 = AbstractC36435HSq.A1K(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A06 = c52761Psw;
        InterfaceC55770Rp5 interfaceC55770Rp52 = new InterfaceC55770Rp5() { // from class: X.RHh
            @Override // p000X.InterfaceC55770Rp5
            public final Constructor Ag7() {
                return Class.forName("fb.androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC55963RtL.class).getConstructor(null);
            }
        };
        C52761Psw c52761Psw2 = new C52761Psw();
        c52761Psw2.A00 = interfaceC55770Rp52;
        c52761Psw2.A01 = AbstractC36435HSq.A1K(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A07 = c52761Psw2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.RHk] */
    /* JADX WARN: Type inference failed for: r5v10, types: [X.RI6] */
    /* JADX WARN: Type inference failed for: r5v11, types: [X.RI3] */
    /* JADX WARN: Type inference failed for: r5v12, types: [X.RI5] */
    /* JADX WARN: Type inference failed for: r5v13, types: [X.RI0] */
    /* JADX WARN: Type inference failed for: r5v14, types: [X.RtL] */
    /* JADX WARN: Type inference failed for: r5v15, types: [X.RHy] */
    /* JADX WARN: Type inference failed for: r5v17, types: [X.RI2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18, types: [X.RHx] */
    /* JADX WARN: Type inference failed for: r5v19, types: [X.RHr] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.RHp] */
    /* JADX WARN: Type inference failed for: r5v20, types: [X.RHq] */
    /* JADX WARN: Type inference failed for: r5v21, types: [X.RHo] */
    /* JADX WARN: Type inference failed for: r5v23, types: [X.RtL] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.RHm] */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.RHz] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.RHl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.RHt] */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.RI1] */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.RHv] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    private void A00(List list, int i) {
        C54663RHn c54663RHn;
        C54663RHn c54663RHn2;
        switch (i) {
            case 0:
                c54663RHn2 = new C54666RHq();
                list.add(c54663RHn2);
                break;
            case 1:
                c54663RHn2 = new C54667RHr();
                list.add(c54663RHn2);
                break;
            case 2:
                c54663RHn2 = new C54673RHx(0);
                list.add(c54663RHn2);
                break;
            case 3:
                ?? ri2 = new RI2();
                ri2.A0F = new byte[1];
                ri2.A02 = -1;
                RIY riy = new RIY();
                ri2.A0B = riy;
                ri2.A09 = riy;
                c54663RHn = ri2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54663RHn2 = c54663RHn;
                list.add(c54663RHn2);
                break;
            case 4:
                ?? A00 = A06.A00(AnonymousClass001.A1Z(0));
                c54663RHn2 = A00;
                if (A00 == 0) {
                    c54663RHn2 = new C54674RHy(0);
                }
                list.add(c54663RHn2);
                break;
            case 5:
                c54663RHn2 = new RI0();
                list.add(c54663RHn2);
                break;
            case 6:
                c54663RHn2 = new RI5(this.A03, this.A04 ? 0 : 2);
                list.add(c54663RHn2);
                break;
            case 7:
                c54663RHn2 = new RI3(0);
                list.add(c54663RHn2);
                break;
            case 8:
                InterfaceC56086Rvb interfaceC56086Rvb = this.A03;
                int i2 = this.A00;
                int i3 = (i2 & 1) != 0 ? 64 : 0;
                if ((i2 & 2) != 0) {
                    i3 |= 128;
                }
                int i4 = i3 | (this.A04 ? 0 : 32);
                C132756Mc c132756Mc = RI4.A0c;
                list.add(new RI4(null, interfaceC56086Rvb, ImmutableList.m410of(), i4));
                InterfaceC56086Rvb interfaceC56086Rvb2 = this.A03;
                int i5 = this.A02;
                int i6 = this.A00;
                int i7 = (i6 & 1) != 0 ? 32 : 0;
                if ((i6 & 2) != 0) {
                    i7 |= 128;
                }
                c54663RHn2 = new RI6(interfaceC56086Rvb2, i5 | i7 | (this.A04 ? 0 : 16));
                list.add(c54663RHn2);
                break;
            case 9:
                c54663RHn2 = new C54672RHw();
                list.add(c54663RHn2);
                break;
            case 10:
                c54663RHn2 = new C54671RHv();
                list.add(c54663RHn2);
                break;
            case 11:
                if (this.A05 == null) {
                    this.A05 = ImmutableList.m410of();
                }
                int i8 = !this.A04 ? 1 : 0;
                InterfaceC56086Rvb interfaceC56086Rvb3 = this.A03;
                QS1 qs1 = new QS1(0L);
                ImmutableList immutableList = this.A05;
                C53969Qk6 c53969Qk6 = new C53969Qk6();
                c53969Qk6.A00 = immutableList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54663RHn2 = new RI1(qs1, interfaceC56086Rvb3, c53969Qk6, i8);
                list.add(c54663RHn2);
                break;
            case 12:
                c54663RHn2 = new C54669RHt();
                list.add(c54663RHn2);
                break;
            case 14:
                int i9 = this.A01;
                ?? c54661RHl = new C54661RHl();
                c54661RHl.A00 = (i9 & 1) != 0 ? new C54668RHs(65496, 2, "image/jpeg") : new C54670RHu();
                c54663RHn = c54661RHl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54663RHn2 = c54663RHn;
                list.add(c54663RHn2);
                break;
            case 15:
                ?? A002 = A07.A00(new Object[0]);
                c54663RHn2 = A002;
                if (A002 == 0) {
                }
                list.add(c54663RHn2);
                break;
            case 16:
                c54663RHn2 = new C54675RHz(this.A03, !this.A04 ? 1 : 0);
                list.add(c54663RHn2);
                break;
            case 17:
                c54663RHn2 = new C54662RHm();
                list.add(c54663RHn2);
                break;
            case 18:
                c54663RHn2 = new C54665RHp();
                list.add(c54663RHn2);
                break;
            case 19:
                c54663RHn2 = new C54660RHk();
                list.add(c54663RHn2);
                break;
            case 20:
                int i10 = this.A02;
                if ((i10 & 2) == 0 && (i10 & 4) == 0) {
                    c54663RHn2 = new C54664RHo();
                    list.add(c54663RHn2);
                    break;
                }
                break;
            case 21:
                c54663RHn2 = new C54663RHn();
                list.add(c54663RHn2);
                break;
        }
    }

    @Override // p000X.InterfaceC55842Rqp
    public synchronized InterfaceC55963RtL[] AKL() {
        return AKM(Uri.EMPTY, AnonymousClass001.A0w());
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0027. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b1 A[PHI: r3
      0x02b1: PHI (r3v1 int) = 
      (r3v0 int)
      (r3v4 int)
      (r3v5 int)
      (r3v6 int)
      (r3v7 int)
      (r3v8 int)
      (r3v9 int)
      (r3v10 int)
      (r3v11 int)
      (r3v12 int)
      (r3v13 int)
      (r3v14 int)
      (r3v15 int)
      (r3v16 int)
      (r3v0 int)
      (r3v17 int)
      (r3v18 int)
      (r3v19 int)
      (r3v20 int)
      (r3v21 int)
      (r3v22 int)
      (r3v23 int)
     binds: [B:55:0x012c, B:157:0x02ae, B:156:0x02ac, B:155:0x02a9, B:154:0x02a7, B:153:0x02a4, B:152:0x02a1, B:151:0x029e, B:150:0x029b, B:149:0x0298, B:148:0x0295, B:147:0x0292, B:146:0x028f, B:145:0x028c, B:143:0x0287, B:144:0x0289, B:133:0x025e, B:130:0x0253, B:127:0x0248, B:88:0x01af, B:75:0x0175, B:158:0x02b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02b7 A[Catch: all -> 0x02d6, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0017, B:9:0x001f, B:10:0x0027, B:44:0x00fd, B:53:0x0124, B:54:0x0127, B:56:0x012e, B:58:0x0136, B:60:0x013e, B:163:0x02b7, B:165:0x02bb, B:168:0x02c1, B:169:0x02c4, B:171:0x02c8, B:63:0x0148, B:65:0x0150, B:67:0x0158, B:70:0x0163, B:73:0x016d, B:76:0x0178, B:78:0x0180, B:80:0x0188, B:82:0x0190, B:84:0x019f, B:86:0x01a7, B:89:0x01b2, B:91:0x01ba, B:93:0x01c2, B:95:0x01ca, B:97:0x01d2, B:99:0x01da, B:101:0x01e2, B:103:0x01ea, B:105:0x01f2, B:107:0x01fa, B:109:0x0202, B:111:0x020a, B:113:0x0210, B:115:0x0218, B:117:0x0220, B:119:0x0228, B:121:0x0230, B:123:0x0238, B:125:0x0240, B:128:0x024b, B:131:0x0256, B:134:0x0261, B:136:0x0269, B:138:0x0271, B:140:0x0279, B:142:0x0281, B:14:0x0035, B:15:0x003e, B:16:0x0048, B:48:0x0119, B:42:0x00f4, B:34:0x00c4, B:20:0x005d, B:21:0x0067, B:24:0x0077, B:26:0x0084, B:27:0x008e, B:28:0x0095, B:29:0x009c, B:30:0x00a5, B:31:0x00ae, B:32:0x00b8, B:35:0x00cb, B:36:0x00d4, B:39:0x00e2, B:40:0x00e9, B:45:0x0103, B:46:0x010d), top: B:177:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0124 A[Catch: all -> 0x02d6, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0017, B:9:0x001f, B:10:0x0027, B:44:0x00fd, B:53:0x0124, B:54:0x0127, B:56:0x012e, B:58:0x0136, B:60:0x013e, B:163:0x02b7, B:165:0x02bb, B:168:0x02c1, B:169:0x02c4, B:171:0x02c8, B:63:0x0148, B:65:0x0150, B:67:0x0158, B:70:0x0163, B:73:0x016d, B:76:0x0178, B:78:0x0180, B:80:0x0188, B:82:0x0190, B:84:0x019f, B:86:0x01a7, B:89:0x01b2, B:91:0x01ba, B:93:0x01c2, B:95:0x01ca, B:97:0x01d2, B:99:0x01da, B:101:0x01e2, B:103:0x01ea, B:105:0x01f2, B:107:0x01fa, B:109:0x0202, B:111:0x020a, B:113:0x0210, B:115:0x0218, B:117:0x0220, B:119:0x0228, B:121:0x0230, B:123:0x0238, B:125:0x0240, B:128:0x024b, B:131:0x0256, B:134:0x0261, B:136:0x0269, B:138:0x0271, B:140:0x0279, B:142:0x0281, B:14:0x0035, B:15:0x003e, B:16:0x0048, B:48:0x0119, B:42:0x00f4, B:34:0x00c4, B:20:0x005d, B:21:0x0067, B:24:0x0077, B:26:0x0084, B:27:0x008e, B:28:0x0095, B:29:0x009c, B:30:0x00a5, B:31:0x00ae, B:32:0x00b8, B:35:0x00cb, B:36:0x00d4, B:39:0x00e2, B:40:0x00e9, B:45:0x0103, B:46:0x010d), top: B:177:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012e A[Catch: all -> 0x02d6, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0017, B:9:0x001f, B:10:0x0027, B:44:0x00fd, B:53:0x0124, B:54:0x0127, B:56:0x012e, B:58:0x0136, B:60:0x013e, B:163:0x02b7, B:165:0x02bb, B:168:0x02c1, B:169:0x02c4, B:171:0x02c8, B:63:0x0148, B:65:0x0150, B:67:0x0158, B:70:0x0163, B:73:0x016d, B:76:0x0178, B:78:0x0180, B:80:0x0188, B:82:0x0190, B:84:0x019f, B:86:0x01a7, B:89:0x01b2, B:91:0x01ba, B:93:0x01c2, B:95:0x01ca, B:97:0x01d2, B:99:0x01da, B:101:0x01e2, B:103:0x01ea, B:105:0x01f2, B:107:0x01fa, B:109:0x0202, B:111:0x020a, B:113:0x0210, B:115:0x0218, B:117:0x0220, B:119:0x0228, B:121:0x0230, B:123:0x0238, B:125:0x0240, B:128:0x024b, B:131:0x0256, B:134:0x0261, B:136:0x0269, B:138:0x0271, B:140:0x0279, B:142:0x0281, B:14:0x0035, B:15:0x003e, B:16:0x0048, B:48:0x0119, B:42:0x00f4, B:34:0x00c4, B:20:0x005d, B:21:0x0067, B:24:0x0077, B:26:0x0084, B:27:0x008e, B:28:0x0095, B:29:0x009c, B:30:0x00a5, B:31:0x00ae, B:32:0x00b8, B:35:0x00cb, B:36:0x00d4, B:39:0x00e2, B:40:0x00e9, B:45:0x0103, B:46:0x010d), top: B:177:0x0001 }] */
    @Override // p000X.InterfaceC55842Rqp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized InterfaceC55963RtL[] AKM(Uri uri, Map map) {
        ArrayList arrayListA0u;
        int i;
        String lastPathSegment;
        int i2;
        int i3;
        String str;
        String str2;
        boolean zEquals;
        String strA00;
        String str3;
        String str4;
        String str5;
        int[] iArr = A08;
        arrayListA0u = AnonymousClass001.A0u(21);
        List listA0y = AbstractC44810L6p.A0y("Content-Type", map);
        if (listA0y == null || listA0y.isEmpty() || (str = (String) C18N.A0p(listA0y)) == null) {
            i = -1;
            if (i != -1) {
                A00(arrayListA0u, i);
            }
            lastPathSegment = uri.getLastPathSegment();
            int i4 = -1;
            if (lastPathSegment == null) {
                if (i4 != -1) {
                    if (i4 != i) {
                        A00(arrayListA0u, i4);
                    }
                }
                i2 = 0;
                do {
                    i3 = iArr[i2];
                    if (i3 != i && i3 != i4) {
                        A00(arrayListA0u, i3);
                    }
                    i2++;
                } while (i2 < 21);
            } else {
                if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
                    i4 = 0;
                } else {
                    if (lastPathSegment.endsWith(".ac4")) {
                        i4 = 1;
                    } else if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
                        i4 = 2;
                    } else if (lastPathSegment.endsWith(".amr")) {
                        i4 = 3;
                    } else if (lastPathSegment.endsWith(".flac")) {
                        i4 = 4;
                    } else if (lastPathSegment.endsWith(".flv")) {
                        i4 = 5;
                    } else if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
                        i4 = 15;
                    } else {
                        int length = lastPathSegment.length();
                        int i5 = length - 4;
                        if (lastPathSegment.startsWith(".mk", i5) || lastPathSegment.endsWith(".webm")) {
                            i4 = 6;
                        } else if (lastPathSegment.endsWith(".mp3")) {
                            i4 = 7;
                        } else if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", i5)) {
                            i4 = 8;
                        } else {
                            int i6 = length - 5;
                            if (!lastPathSegment.startsWith(".mp4", i6) && !lastPathSegment.startsWith(".cmf", i6)) {
                                if (lastPathSegment.startsWith(".og", i5) || lastPathSegment.endsWith(".opus")) {
                                    i4 = 9;
                                } else if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
                                    i4 = 10;
                                } else if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", i5)) {
                                    i4 = 11;
                                } else if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
                                    i4 = 12;
                                } else if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
                                    i4 = 13;
                                } else if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
                                    i4 = 14;
                                } else if (lastPathSegment.endsWith(".avi")) {
                                    i4 = 16;
                                } else if (lastPathSegment.endsWith(".png")) {
                                    i4 = 17;
                                } else if (lastPathSegment.endsWith(".webp")) {
                                    i4 = 18;
                                } else if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
                                    i4 = 19;
                                } else if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
                                    i4 = 20;
                                } else if (lastPathSegment.endsWith(".avif")) {
                                    i4 = 21;
                                }
                            }
                        }
                    }
                    if (i4 != i) {
                    }
                    i2 = 0;
                    do {
                        i3 = iArr[i2];
                        if (i3 != i) {
                            A00(arrayListA0u, i3);
                        }
                        i2++;
                    } while (i2 < 21);
                }
                if (i4 != -1) {
                }
                i2 = 0;
                do {
                    i3 = iArr[i2];
                    if (i3 != i) {
                    }
                    i2++;
                } while (i2 < 21);
            }
        } else {
            String strA03 = AbstractC116985ea.A03(str);
            switch (strA03.hashCode()) {
                case -2123537834:
                    str2 = "audio/eac3-joc";
                    zEquals = strA03.equals(str2);
                    i = 0;
                    if (!zEquals) {
                    }
                    break;
                case -1662384011:
                    zEquals = strA03.equals("video/mp2p");
                    i = 10;
                    if (!zEquals) {
                    }
                    break;
                case -1662384007:
                    zEquals = strA03.equals("video/mp2t");
                    i = 11;
                    if (!zEquals) {
                    }
                    break;
                case -1662095187:
                    strA00 = "video/webm";
                    zEquals = strA03.equals(strA00);
                    i = 6;
                    if (!zEquals) {
                    }
                    break;
                case -1606874997:
                    str3 = "audio/amr-wb";
                    zEquals = strA03.equals(str3);
                    i = 3;
                    if (!zEquals) {
                    }
                    break;
                case -1487656890:
                    zEquals = strA03.equals("image/avif");
                    i = 21;
                    if (!zEquals) {
                    }
                    break;
                case -1487464693:
                    str4 = "image/heic";
                    zEquals = strA03.equals(str4);
                    i = 20;
                    if (!zEquals) {
                    }
                    break;
                case -1487464690:
                    str4 = "image/heif";
                    zEquals = strA03.equals(str4);
                    i = 20;
                    if (!zEquals) {
                    }
                    break;
                case -1487394660:
                    zEquals = strA03.equals("image/jpeg");
                    i = 14;
                    if (!zEquals) {
                    }
                    break;
                case -1487018032:
                    zEquals = strA03.equals("image/webp");
                    i = 18;
                    if (!zEquals) {
                    }
                    break;
                case -1248337486:
                    str5 = "application/mp4";
                    zEquals = strA03.equals(str5);
                    i = 8;
                    if (!zEquals) {
                    }
                    break;
                case -1079884372:
                    zEquals = strA03.equals("video/x-msvideo");
                    i = 16;
                    if (!zEquals) {
                    }
                    break;
                case -1004728940:
                    zEquals = strA03.equals("text/vtt");
                    i = 13;
                    if (!zEquals) {
                    }
                    break;
                case -879272239:
                    zEquals = strA03.equals("image/bmp");
                    i = 19;
                    if (!zEquals) {
                    }
                    break;
                case -879258763:
                    zEquals = strA03.equals("image/png");
                    i = 17;
                    if (!zEquals) {
                    }
                    break;
                case -387023398:
                    strA00 = AbstractC93724aA.A00(973);
                    zEquals = strA03.equals(strA00);
                    i = 6;
                    if (!zEquals) {
                    }
                    break;
                case -43467528:
                    strA00 = AbstractC93724aA.A00(961);
                    zEquals = strA03.equals(strA00);
                    i = 6;
                    if (!zEquals) {
                    }
                    break;
                case 13915911:
                    zEquals = strA03.equals("video/x-flv");
                    i = 5;
                    if (!zEquals) {
                    }
                    break;
                case 187078296:
                    str2 = "audio/ac3";
                    zEquals = strA03.equals(str2);
                    i = 0;
                    if (!zEquals) {
                    }
                    break;
                case 187078297:
                    zEquals = strA03.equals("audio/ac4");
                    i = 1;
                    if (!zEquals) {
                    }
                    break;
                case 187078669:
                    str3 = "audio/amr";
                    zEquals = strA03.equals(str3);
                    i = 3;
                    if (!zEquals) {
                    }
                    break;
                case 187090232:
                    str5 = "audio/mp4";
                    zEquals = strA03.equals(str5);
                    i = 8;
                    if (!zEquals) {
                    }
                    break;
                case 187091926:
                    zEquals = strA03.equals("audio/ogg");
                    i = 9;
                    if (!zEquals) {
                    }
                    break;
                case 187099443:
                    zEquals = strA03.equals("audio/wav");
                    i = 12;
                    if (!zEquals) {
                    }
                    break;
                case 1331848029:
                    str5 = "video/mp4";
                    zEquals = strA03.equals(str5);
                    i = 8;
                    if (!zEquals) {
                    }
                    break;
                case 1503095341:
                    str3 = "audio/3gpp";
                    zEquals = strA03.equals(str3);
                    i = 3;
                    if (!zEquals) {
                    }
                    break;
                case 1504578661:
                    str2 = "audio/eac3";
                    zEquals = strA03.equals(str2);
                    i = 0;
                    if (!zEquals) {
                    }
                    break;
                case 1504619009:
                    zEquals = strA03.equals("audio/flac");
                    i = 4;
                    if (!zEquals) {
                    }
                    break;
                case 1504824762:
                    zEquals = strA03.equals("audio/midi");
                    i = 15;
                    if (!zEquals) {
                    }
                    break;
                case 1504831518:
                    zEquals = strA03.equals("audio/mpeg");
                    i = 7;
                    if (!zEquals) {
                    }
                    break;
                case 1505118770:
                    strA00 = "audio/webm";
                    zEquals = strA03.equals(strA00);
                    i = 6;
                    if (!zEquals) {
                    }
                    break;
                case 2039520277:
                    strA00 = "video/x-matroska";
                    zEquals = strA03.equals(strA00);
                    i = 6;
                    if (!zEquals) {
                    }
                    break;
                default:
                    i = -1;
                    break;
            }
            if (i != -1) {
            }
            lastPathSegment = uri.getLastPathSegment();
            int i42 = -1;
            if (lastPathSegment == null) {
            }
        }
        return (InterfaceC55963RtL[]) arrayListA0u.toArray(new InterfaceC55963RtL[arrayListA0u.size()]);
    }
}
