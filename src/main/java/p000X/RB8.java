package p000X;

import android.media.MediaCodecList;
import android.media.MediaFormat;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class RB8 implements InterfaceC56022RuS {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public QR4 A05;
    public InterfaceC56077RvR A06;
    public C51764P1g A07;
    public PfR A08;
    public InterfaceC55877RrW A09;
    public InterfaceC56002Ru5 A0A;
    public InterfaceC56002Ru5 A0B;
    public QSX A0C;
    public File A0D;
    public URL A0E;
    public HashMap A0F;
    public TreeSet A0G;
    public boolean A0H;
    public long A0I;
    public C53733QZw A0J;
    public boolean A0K;

    private final long A00(long j) {
        return this.A0C.A1y() ? Math.max(j - this.A02, 0L) : j;
    }

    public static final C52552PpL A01(List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C52552PpL c52552PpL = (C52552PpL) next;
            C24750yX.A0G(c52552PpL, 0);
            if (new MediaCodecList(1).findDecoderForFormat(c52552PpL.A01) != null) {
                break;
            }
        }
        return (C52552PpL) next;
    }

    public static final JSONObject A02(InterfaceC56002Ru5 interfaceC56002Ru5) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("sample-track-index", interfaceC56002Ru5.BBc());
            jSONObjectA15.put("track-count", interfaceC56002Ru5.BKb());
            int iBKb = interfaceC56002Ru5.BKb();
            for (int i = 0; i < iBKb; i++) {
                jSONObjectA15.put(C18N.A0x(Locale.ROOT, "track-%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)), String.valueOf(interfaceC56002Ru5.BKc(i)));
            }
        } catch (Exception unused) {
        }
        return jSONObjectA15;
    }

    private final void A03() {
        InterfaceC56002Ru5 interfaceC56002Ru5 = this.A0A;
        if (interfaceC56002Ru5 == null) {
            throw AnonymousClass001.A0O();
        }
        long j = this.A04;
        interfaceC56002Ru5.CuZ(j, j == 0 ? 2 : 0);
        if (A08(interfaceC56002Ru5.BBb())) {
            this.A03 = 0L;
            return;
        }
        int i = 0;
        do {
            if (this.A07.A05(TimeUnit.MICROSECONDS, interfaceC56002Ru5.BBb(), !this.A0H)) {
                this.A03 = (long) Math.min(interfaceC56002Ru5.BBb() - this.A04, this.A03);
                interfaceC56002Ru5.BBb();
                i++;
            }
            long j2 = i;
            if (this.A0C.A1T()) {
                if (j2 > 4 || this.A08 != PfR.A05) {
                    return;
                }
            } else if (this.A03 != Long.MAX_VALUE) {
                return;
            }
        } while (A80());
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0017 A[Catch: IOException -> 0x0167, TryCatch #0 {IOException -> 0x0167, blocks: (B:109:0x0011, B:115:0x0021, B:117:0x0034, B:118:0x003a, B:123:0x0050, B:125:0x0058, B:127:0x0062, B:133:0x007e, B:137:0x0093, B:139:0x009b, B:141:0x009f, B:156:0x00dc, B:158:0x00e4, B:160:0x00e8, B:163:0x00fb, B:177:0x0140, B:179:0x014b, B:180:0x0154, B:165:0x0101, B:166:0x0108, B:172:0x0133, B:171:0x012f, B:167:0x0121, B:169:0x0125, B:170:0x012a, B:174:0x0135, B:145:0x00b3, B:147:0x00b9, B:148:0x00c0, B:153:0x00d2, B:149:0x00c5, B:151:0x00c9, B:152:0x00ce, B:155:0x00d4, B:135:0x0089, B:114:0x0020, B:136:0x008e, B:128:0x0066, B:130:0x006a, B:132:0x0075, B:134:0x0084, B:111:0x0017, B:113:0x001b), top: B:197:0x0011, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A04() throws P6I, P6G, FileNotFoundException {
        C52552PpL c52552PpLA00;
        C52552PpL c52552PpLA01;
        A07("checkAndInitialize", new Object[0]);
        if (this.A0K) {
            return;
        }
        File file = this.A0D;
        if (file != null) {
            try {
                if (!file.exists()) {
                    if (this.A0E == null) {
                        throw new FileNotFoundException();
                    }
                }
            } catch (IOException e) {
                A07("checkAndInitialize MediaDemuxerException=%s", e);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Failed to initialize. path = ");
                URL url = this.A0E;
                sbA0k.append(url != null ? String.valueOf(url) : file != null ? file.getAbsolutePath() : "");
                sbA0k.append(" file length = ");
                String strA0b = AnonymousClass001.A0b(file != null ? Long.valueOf(file.length()) : null, sbA0k);
                C24750yX.A0G(strA0b, 1);
                throw new P6G(strA0b, e);
            }
        }
        A06();
        InterfaceC55877RrW interfaceC55877RrW = this.A09;
        this.A0A = interfaceC55877RrW.AJ6();
        if (this.A0C.A1y()) {
            this.A0B = interfaceC55877RrW.AJ6();
        }
        A07("EnableOnDemandKeyFrameCheck is: %s", false);
        URL url2 = this.A0E;
        if (url2 != null) {
            InterfaceC56002Ru5 interfaceC56002Ru5 = this.A0A;
            if (interfaceC56002Ru5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC56002Ru5.CyG(String.valueOf(url2));
            InterfaceC56002Ru5 interfaceC56002Ru52 = this.A0B;
            if (interfaceC56002Ru52 != null) {
                interfaceC56002Ru52.CyG(String.valueOf(this.A0E));
            }
        } else {
            if (file == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String absolutePath = file.getAbsolutePath();
            InterfaceC56002Ru5 interfaceC56002Ru53 = this.A0A;
            if (interfaceC56002Ru53 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C24750yX.A0F(absolutePath);
            interfaceC56002Ru53.CyG(absolutePath);
            InterfaceC56002Ru5 interfaceC56002Ru54 = this.A0B;
            if (interfaceC56002Ru54 != null) {
                interfaceC56002Ru54.CyG(absolutePath);
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C52552PpL c52552PpL = null;
        try {
            QSX qsx = this.A0C;
            if (qsx.A28()) {
                InterfaceC56002Ru5 interfaceC56002Ru55 = this.A0A;
                if (interfaceC56002Ru55 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean zA26 = qsx.A26();
                ArrayList arrayListA03 = AbstractC53951Qji.A03(interfaceC56002Ru55, "audio/");
                if (arrayListA03.isEmpty()) {
                    c52552PpLA00 = null;
                } else if (!zA26 || (c52552PpLA00 = A01(arrayListA03)) == null) {
                    c52552PpLA00 = (C52552PpL) arrayListA03.get(0);
                }
            } else {
                InterfaceC56002Ru5 interfaceC56002Ru56 = this.A0A;
                if (interfaceC56002Ru56 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c52552PpLA00 = AbstractC53951Qji.A00(interfaceC56002Ru56);
            }
        } catch (P6E e2) {
            arrayListA0t.add(e2.toString());
            c52552PpLA00 = null;
        }
        try {
            QSX qsx2 = this.A0C;
            if (qsx2.A28()) {
                InterfaceC56002Ru5 interfaceC56002Ru57 = this.A0A;
                if (interfaceC56002Ru57 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean zA27 = qsx2.A27();
                ArrayList arrayListA032 = AbstractC53951Qji.A03(interfaceC56002Ru57, "video/");
                if (arrayListA032.isEmpty()) {
                    String strA0Z = AbstractC10760Rg.A0Z("No video track exception. Track Info List: ", AbstractC53951Qji.A02(AbstractC53951Qji.A03(interfaceC56002Ru57, "")));
                    C24750yX.A0G(strA0Z, 1);
                    throw new P6I(strA0Z);
                }
                if (!zA27 || (c52552PpLA01 = A01(arrayListA032)) == null) {
                    c52552PpLA01 = (C52552PpL) arrayListA032.get(0);
                }
            } else {
                InterfaceC56002Ru5 interfaceC56002Ru58 = this.A0A;
                if (interfaceC56002Ru58 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c52552PpLA01 = AbstractC53951Qji.A01(interfaceC56002Ru58);
            }
            c52552PpL = c52552PpLA01;
        } catch (P6E | P6I e3) {
            arrayListA0t.add(e3.toString());
        }
        if (c52552PpLA00 != null) {
            AnonymousClass001.A1E(PfR.A02, this.A0F, c52552PpLA00.A00);
        }
        if (c52552PpL != null) {
            AnonymousClass001.A1E(PfR.A05, this.A0F, c52552PpL.A00);
        }
        QR4 qr4 = this.A05;
        qr4.A04 = arrayListA0t.toString();
        qr4.A05 = this.A0F.toString();
        this.A0K = true;
    }

    private final void A05() {
        InterfaceC56002Ru5 interfaceC56002Ru5;
        InterfaceC56002Ru5 interfaceC56002Ru52 = this.A0B;
        if (interfaceC56002Ru52 != null) {
            InterfaceC56002Ru5 interfaceC56002Ru53 = this.A0A;
            if (interfaceC56002Ru53 == null) {
                throw AnonymousClass001.A0O();
            }
            if (interfaceC56002Ru53.BBb() != interfaceC56002Ru52.BBb() || (interfaceC56002Ru5 = this.A0B) == null) {
                return;
            }
            interfaceC56002Ru5.A80();
        }
    }

    private final void A06() throws P6G {
        C51764P1g c51764P1g = this.A07;
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        this.A04 = c51764P1g.A02(timeUnit);
        long jA01 = this.A07.A01(timeUnit);
        this.A0I = jA01;
        long j = this.A04;
        if (j < 0) {
            j = 0;
        }
        this.A04 = j;
        if (jA01 <= 0) {
            jA01 = TimeUnit.MILLISECONDS.toMicros(Aya().A07);
            this.A0I = jA01;
        }
        long j2 = this.A04;
        if (jA01 > j2) {
            return;
        }
        A07("setStartAndEndTime: MediaDemuxerException mEndTimeUs=%s, mStartTimeUs=%s", Long.valueOf(jA01), Long.valueOf(j2));
        String strA0j = AbstractC10760Rg.A0j("End time is lesser than the start time. StartTimeUs : ", ", EndTimeUs = ", this.A04, this.A0I);
        C24750yX.A0G(strA0j, 1);
        throw new P6G(strA0j);
    }

    public static final void A07(String str, Object... objArr) {
        AbstractC53801QbX.A02("BaseMediaDemuxer", str, Arrays.copyOf(objArr, objArr.length));
    }

    private final boolean A08(long j) {
        return j == this.A02 && this.A07.A01(TimeUnit.MICROSECONDS) <= this.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0039  */
    @Override // p000X.InterfaceC56022RuS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A80() {
        InterfaceC56002Ru5 interfaceC56002Ru5 = this.A0A;
        if (interfaceC56002Ru5 == null) {
            throw AnonymousClass001.A0O();
        }
        A05();
        if (!interfaceC56002Ru5.A80()) {
            return false;
        }
        C51764P1g c51764P1g = this.A07;
        long jA00 = A00(interfaceC56002Ru5.BBb());
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        boolean z = !this.A0H;
        if (jA00 != -1) {
            long jA01 = c51764P1g.A01(timeUnit);
            if (jA01 >= 0 && (!z ? jA00 > jA01 : jA00 >= jA01)) {
                int i = this.A00 + 1;
                this.A00 = i;
                long j = i;
                if (!this.A0C.A1T() || j > 4 || this.A08 != PfR.A05) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC56022RuS
    public long Aks() throws P6I, P6G, FileNotFoundException {
        A04();
        return this.A0I - this.A04;
    }

    @Override // p000X.InterfaceC56022RuS
    public long Aov() {
        return this.A02;
    }

    @Override // p000X.InterfaceC56022RuS
    public Map AyQ() {
        return new LGT(this);
    }

    @Override // p000X.InterfaceC56022RuS
    public C53733QZw Aya() throws P6G {
        C53733QZw c53733QZwA00 = this.A0J;
        if (c53733QZwA00 == null) {
            URL url = this.A0E;
            try {
                if (url != null) {
                    c53733QZwA00 = this.A06.AT3(url);
                } else {
                    InterfaceC56077RvR interfaceC56077RvR = this.A06;
                    File file = this.A0D;
                    if (file == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c53733QZwA00 = InterfaceC56077RvR.A00(interfaceC56077RvR, file);
                }
                this.A0J = c53733QZwA00;
                if (c53733QZwA00 == null) {
                    A07("getMediaMetadata: Media metadata is null", new Object[0]);
                    throw new P6G("Media metadata is null");
                }
            } catch (IOException e) {
                A07("getMediaMetadata: IOException=%s", e);
                throw new P6G("Cannot extract metadata", e);
            }
        }
        return c53733QZwA00;
    }

    @Override // p000X.InterfaceC56022RuS
    public int BBZ() {
        InterfaceC56002Ru5 interfaceC56002Ru5 = this.A0A;
        if (interfaceC56002Ru5 != null) {
            return interfaceC56002Ru5.BBZ();
        }
        return -1;
    }

    @Override // p000X.InterfaceC56022RuS
    public MediaFormat BBa() {
        PfR pfR;
        InterfaceC56002Ru5 interfaceC56002Ru5 = this.A0A;
        if (interfaceC56002Ru5 == null) {
            return null;
        }
        try {
            if (!this.A0C.A0r() || (pfR = this.A08) == null) {
                return interfaceC56002Ru5.BKc(interfaceC56002Ru5.BBc());
            }
            Object obj = this.A0F.get(pfR);
            if (obj != null) {
                return interfaceC56002Ru5.BKc(AnonymousClass001.A01(obj));
            }
            throw AnonymousClass001.A0P("Required value was null.");
        } catch (Exception e) {
            A07("getSampleMediaFormat: IllegalStateException=%s, getTrackInfos=%s", e, A02(interfaceC56002Ru5).toString());
            throw AbstractC50863Ofy.A0h(C18N.A0x(Locale.ROOT, "getSampleMediaFormat failed: %s, MediaDemuxerStats: %s", Arrays.copyOf(new Object[]{A02(interfaceC56002Ru5), this.A05}, 2)), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x004a, code lost:
    
        if (r11.A07.A05(r10, A00(r0.BBb()), !r11.A0H) != false) goto L49;
     */
    @Override // p000X.InterfaceC56022RuS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long BBb() {
        InterfaceC56002Ru5 interfaceC56002Ru5 = this.A0A;
        if (interfaceC56002Ru5 == null) {
            return -1L;
        }
        long jBBb = interfaceC56002Ru5.BBb();
        long jA00 = A00(jBBb);
        if (A08(jBBb)) {
            return 0L;
        }
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        if (!this.A07.A05(timeUnit, jA00, !this.A0H)) {
            if (this.A04 != 0 && this.A0C.A1y()) {
                A05();
                InterfaceC56002Ru5 interfaceC56002Ru52 = this.A0B;
                if (interfaceC56002Ru52 == null) {
                    throw AnonymousClass001.A0O();
                }
            }
            if (jA00 < 0) {
                return jA00;
            }
            return -2L;
        }
        boolean zA1y = this.A0C.A1y();
        long j = this.A04;
        return !zA1y ? (jBBb - j) - this.A03 : Math.max(jA00 - j, 0L);
    }

    @Override // p000X.InterfaceC56022RuS
    public boolean BRJ(long j, long j2) {
        TreeSet treeSet = this.A0G;
        if (treeSet == null) {
            return true;
        }
        Object objFloor = treeSet.floor(Long.valueOf(j + this.A04 + (this.A0C.A1y() ? this.A02 : this.A03)));
        TreeSet treeSet2 = this.A0G;
        if (treeSet2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object objFloor2 = treeSet2.floor(Long.valueOf(j2 + this.A04 + (this.A0C.A1y() ? this.A02 : this.A03)));
        return objFloor == null || objFloor2 == null || !objFloor.equals(objFloor2);
    }

    @Override // p000X.InterfaceC56022RuS
    public boolean BZA(PfR pfR) throws P6I, P6G, FileNotFoundException {
        A04();
        return this.A0F.containsKey(pfR);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0069  */
    @Override // p000X.InterfaceC56022RuS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Cl2(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        InterfaceC56002Ru5 interfaceC56002Ru5 = this.A0A;
        if (interfaceC56002Ru5 != null) {
            long jBBb = interfaceC56002Ru5.BBb();
            long jA00 = A00(jBBb);
            C51764P1g c51764P1g = this.A07;
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            boolean z = true;
            boolean z2 = !this.A0H;
            if (jA00 != -1) {
                long jA01 = c51764P1g.A01(timeUnit);
                if (jA01 >= 0 && (!z2 ? jA00 > jA01 : jA00 >= jA01)) {
                    long j = this.A00;
                    if ((!this.A0C.A1T() || j > 4 || this.A08 != PfR.A05) && !A08(jBBb)) {
                        z = false;
                    }
                }
                if (z) {
                    if (this.A07.A05(timeUnit, jA00, !this.A0H) || A08(jBBb)) {
                        QR4 qr4 = this.A05;
                        if (qr4.A03 == -1) {
                            qr4.A03 = jA00;
                        }
                        qr4.A00 = jA00;
                    } else if (jA00 < this.A07.A02(timeUnit)) {
                        this.A05.A02 = jA00;
                    }
                    return interfaceC56002Ru5.Cl3(byteBuffer);
                }
                QR4 qr42 = this.A05;
                if (qr42.A01 == -1) {
                    qr42.A01 = jA00;
                }
            }
        }
        return -1;
    }

    @Override // p000X.InterfaceC56022RuS
    public void CuY(long j) {
        boolean zA1y = this.A0C.A1y();
        long j2 = j + this.A04;
        long j3 = j2 + (zA1y ? this.A02 : this.A03);
        if (!this.A0C.A1E()) {
            j2 = j3;
        }
        if (this.A0A != null) {
            if (this.A07.A05(TimeUnit.MICROSECONDS, j2, !this.A0H)) {
                InterfaceC56002Ru5 interfaceC56002Ru5 = this.A0A;
                if (interfaceC56002Ru5 != null) {
                    interfaceC56002Ru5.CuZ(j3, j3 == 0 ? 2 : 0);
                }
                InterfaceC56002Ru5 interfaceC56002Ru52 = this.A0B;
                if (interfaceC56002Ru52 != null) {
                    interfaceC56002Ru52.CuZ(j3, j3 == 0 ? 2 : 0);
                }
            }
        }
    }

    @Override // p000X.InterfaceC56022RuS
    public void Cuk(PfR pfR, int i) throws P6I, P6G, FileNotFoundException {
        File file;
        String path;
        A04();
        HashMap map = this.A0F;
        if (map.containsKey(pfR)) {
            this.A08 = pfR;
            int iA01 = AnonymousClass001.A01(C0NO.A0H(pfR, map));
            InterfaceC56002Ru5 interfaceC56002Ru5 = this.A0A;
            if (interfaceC56002Ru5 == null) {
                throw AnonymousClass001.A0O();
            }
            interfaceC56002Ru5.Cuj(iA01);
            InterfaceC56002Ru5 interfaceC56002Ru52 = this.A0B;
            if (interfaceC56002Ru52 != null) {
                interfaceC56002Ru52.Cuj(iA01);
            }
            this.A02 = interfaceC56002Ru5.BBb();
            A03();
            this.A00 = 0;
            if (pfR == PfR.A05 && this.A0C.A0U() && (file = this.A0D) != null && (path = file.getPath()) != null) {
                QVC qvc = QVC.A00;
                ConcurrentHashMap concurrentHashMap = QVC.A01;
                TreeSet treeSet = (TreeSet) concurrentHashMap.get(path);
                this.A0G = treeSet;
                if (treeSet == null) {
                    InterfaceC56002Ru5 interfaceC56002Ru53 = this.A0A;
                    if (interfaceC56002Ru53 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    TreeSet treeSet2 = new TreeSet();
                    interfaceC56002Ru53.CuZ(0L, 2);
                    long jBBb = interfaceC56002Ru53.BBb();
                    while (true) {
                        C18N.A1R(treeSet2, jBBb);
                        interfaceC56002Ru53.CuZ(1 + jBBb, 1);
                        long jBBb2 = interfaceC56002Ru53.BBb();
                        if (interfaceC56002Ru53.BBZ() != 1 || jBBb2 <= jBBb || !interfaceC56002Ru53.A80()) {
                            break;
                        } else {
                            jBBb = jBBb2;
                        }
                    }
                    synchronized (qvc) {
                        concurrentHashMap.put(path, treeSet2);
                    }
                    this.A0G = treeSet2;
                }
            }
            long j = this.A04;
            int i2 = j == 0 ? 2 : 0;
            interfaceC56002Ru5.CuZ(j, i2);
            InterfaceC56002Ru5 interfaceC56002Ru54 = this.A0B;
            if (interfaceC56002Ru54 != null) {
                interfaceC56002Ru54.CuZ(j, i2);
            }
        }
    }

    @Override // p000X.InterfaceC56022RuS
    public void CyD(C54044Qmv c54044Qmv) {
        C53778Qax c53778QaxA07 = c54044Qmv.A07(PfR.A02, 0);
        if (c53778QaxA07 == null) {
            throw AnonymousClass001.A0P("get null audio track when setting data source from MediaComposition");
        }
        List list = c53778QaxA07.A04;
        this.A0D = AbstractC50864Ofz.A0e(list, 0).A04.A01;
        this.A0E = AbstractC50864Ofz.A0e(list, 0).A04.A02;
        this.A07 = AbstractC50864Ofz.A0e(list, 0).A03;
    }

    @Override // p000X.InterfaceC56022RuS
    public void CyE(File file) {
        this.A0D = file;
    }

    @Override // p000X.InterfaceC56022RuS
    public void D5o(C51764P1g c51764P1g) {
        C24750yX.A0G(c51764P1g, 0);
        this.A07 = c51764P1g;
    }

    @Override // p000X.InterfaceC56022RuS
    public void DJc(C51764P1g c51764P1g) throws P6G {
        this.A07 = c51764P1g;
        A06();
        this.A03 = Long.MAX_VALUE;
        A03();
    }

    @Override // p000X.InterfaceC56022RuS
    public void release() {
        Object obj = this.A0A;
        if (obj == null) {
            obj = StrictModeDI.empty;
        }
        A07("release: mMediaExtractor=%s", obj);
        InterfaceC56002Ru5 interfaceC56002Ru5 = this.A0A;
        if (interfaceC56002Ru5 != null) {
            interfaceC56002Ru5.release();
            this.A0A = null;
        }
        InterfaceC56002Ru5 interfaceC56002Ru52 = this.A0B;
        if (interfaceC56002Ru52 != null) {
            interfaceC56002Ru52.release();
        }
        this.A0B = null;
    }
}
