package p000X;

import android.media.MediaFormat;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RB7 implements InterfaceC56022RuS {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public InterfaceC56077RvR A05;
    public C51764P1g A06;
    public PfR A07;
    public C54044Qmv A08;
    public C53778Qax A09;
    public RB9 A0A;
    public InterfaceC56022RuS A0B;
    public InterfaceC55877RrW A0C;
    public QSX A0D;
    public Map A0E;
    public boolean A0F;
    public boolean A0G;

    private final void A00() throws P6H, P6G {
        A02("checkAndInitialize", C18N.A1Z());
        if (this.A0G) {
            return;
        }
        this.A03 = 0L;
        try {
            AbstractC54086QoK.A09(AnonymousClass001.A1S(this.A07), "No tracks selected");
            int i = this.A02;
            if (i != -1) {
                this.A00 = i;
            }
            if (!A03()) {
                throw new P6H();
            }
            this.A0G = true;
        } catch (P6H e) {
            A02("checkAndInitialize Exception=%s", e);
            throw new P6G("Cannot checkAndInitialize", e);
        } catch (IllegalArgumentException e2) {
            A02("checkAndInitialize Exception=%s", e2);
            throw new P6G("Cannot checkAndInitialize", e2);
        }
    }

    public static void A01(RB7 rb7, StringBuilder sb) {
        sb.append(" currentSegmentIndex: ");
        sb.append(rb7.A01);
        sb.append(" selectedTrackIndex: ");
        sb.append(rb7.A02);
        sb.append(" selectedTrackType: ");
        sb.append(rb7.A07);
        sb.append(" currentMediaTrack: ");
        sb.append(rb7.A09);
        sb.append(" currentMediaTrackIndex: ");
    }

    public static final void A02(String str, Object... objArr) {
        AbstractC53801QbX.A02("MediaCompositionDemuxer", str, Arrays.copyOf(objArr, objArr.length));
    }

    private final boolean A03() throws P6G {
        this.A01 = -1;
        if (this.A02 == -1) {
            this.A00++;
        }
        C54044Qmv c54044Qmv = this.A08;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        PfR pfR = this.A07;
        if (pfR == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C53778Qax c53778QaxA07 = c54044Qmv.A07(pfR, this.A00);
        this.A09 = c53778QaxA07;
        if (c53778QaxA07 == null) {
            return false;
        }
        if (A04()) {
            return true;
        }
        throw new P6G("No segments are provided in one of the tracks");
    }

    private final boolean A04() throws P6G {
        C52891PvD c52891PvD;
        AbstractC54086QoK.A09(AnonymousClass001.A1S(this.A09), "Cannot move to next Segment without a valid Track");
        InterfaceC56022RuS interfaceC56022RuS = this.A0B;
        if (interfaceC56022RuS != null) {
            this.A03 += interfaceC56022RuS.Aks();
            release();
        }
        this.A01++;
        C53778Qax c53778Qax = this.A09;
        if (c53778Qax == null) {
            throw AnonymousClass001.A0O();
        }
        C54044Qmv c54044Qmv = this.A08;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0O();
        }
        List listA0F = c54044Qmv.A0F(c53778Qax.A01, this.A00);
        if (listA0F == null || this.A01 == listA0F.size()) {
            return false;
        }
        C53778Qax c53778Qax2 = this.A09;
        AbstractC54086QoK.A09(AnonymousClass001.A1S(c53778Qax2), "Not a valid Track");
        if (c53778Qax2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C54044Qmv c54044Qmv2 = this.A08;
        if (c54044Qmv2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        List listA0F2 = c54044Qmv2.A0F(c53778Qax2.A01, this.A00);
        if (listA0F2 == null || (c52891PvD = (C52891PvD) listA0F2.get(this.A01)) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC56022RuS interfaceC56022RuSAJM = this.A0A.AJM(this.A05, this.A0C, this.A0D, this.A02, this.A0F);
        C52857Pud c52857Pud = c52891PvD.A04;
        URL url = c52857Pud.A02;
        if (url != null) {
            ((RB8) interfaceC56022RuSAJM).A0E = url;
        } else {
            File file = c52857Pud.A01;
            if (file == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC56022RuSAJM.CyE(file);
        }
        C51764P1g c51764P1g = this.A06;
        if (c51764P1g == null) {
            c51764P1g = c52891PvD.A03;
        }
        interfaceC56022RuSAJM.D5o(c51764P1g);
        this.A0B = interfaceC56022RuSAJM;
        Map map = this.A0E;
        Integer numValueOf = Integer.valueOf(this.A01);
        Object objA0h = AbstractC93744aC.A0h(interfaceC56022RuSAJM.AyQ(), 0);
        if (objA0h == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        map.put(numValueOf, objA0h);
        PfR pfR = c53778Qax2.A01;
        if (interfaceC56022RuSAJM.BZA(pfR)) {
            interfaceC56022RuSAJM.Cuk(pfR, this.A00);
            return true;
        }
        A02("initAndSetupMediaExtractor: MediaDemuxerException", new Object[0]);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Track not available in the provided source file.\n Track Type: ");
        sbA0k.append(pfR);
        String strA0Z = AnonymousClass001.A0Z(map, " \nMedia Demuxer Stats : ", sbA0k);
        C24750yX.A0G(strA0Z, 1);
        throw new P6G(strA0Z);
    }

    @Override // p000X.InterfaceC56022RuS
    public boolean A80() {
        if (!AnonymousClass001.A1S(this.A09)) {
            return false;
        }
        InterfaceC56022RuS interfaceC56022RuS = this.A0B;
        if (interfaceC56022RuS == null) {
            throw AnonymousClass001.A0O();
        }
        if (!interfaceC56022RuS.A80()) {
            if (!A04()) {
                if (this.A02 == -1 && A03()) {
                    return true;
                }
                this.A09 = null;
                this.A00 = -1;
                return false;
            }
            this.A03++;
        }
        return true;
    }

    @Override // p000X.InterfaceC56022RuS
    public long Aks() throws P6H, P6G {
        A00();
        long j = this.A04;
        if (j != -1) {
            return j;
        }
        try {
            C54044Qmv c54044Qmv = this.A08;
            if (c54044Qmv == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            PfR pfR = this.A07;
            if (pfR == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            long jA03 = AbstractC54082QoB.A03(this.A05, pfR, c54044Qmv, this.A0D.A2I());
            this.A04 = jA03;
            return jA03;
        } catch (IOException e) {
            A02("getDurationUs IOException=%s", e);
            throw new P6G("Cannot calculate duration");
        }
    }

    @Override // p000X.InterfaceC56022RuS
    public synchronized long Aov() {
        InterfaceC56022RuS interfaceC56022RuS;
        interfaceC56022RuS = this.A0B;
        return interfaceC56022RuS != null ? interfaceC56022RuS.Aov() : -1L;
    }

    @Override // p000X.InterfaceC56022RuS
    public Map AyQ() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC56022RuS
    public C53733QZw Aya() throws P6H, P6G {
        A00();
        InterfaceC56022RuS interfaceC56022RuS = this.A0B;
        if (interfaceC56022RuS != null) {
            return interfaceC56022RuS.Aya();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56022RuS
    public int BBZ() {
        if (this.A09 == null) {
            return -1;
        }
        InterfaceC56022RuS interfaceC56022RuS = this.A0B;
        if (interfaceC56022RuS != null) {
            return interfaceC56022RuS.BBZ();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56022RuS
    public MediaFormat BBa() {
        if (this.A09 == null) {
            return null;
        }
        InterfaceC56022RuS interfaceC56022RuS = this.A0B;
        if (interfaceC56022RuS != null) {
            return interfaceC56022RuS.BBa();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56022RuS
    public long BBb() {
        if (this.A09 == null) {
            return -1L;
        }
        try {
            InterfaceC56022RuS interfaceC56022RuS = this.A0B;
            if (interfaceC56022RuS == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            long jBBb = interfaceC56022RuS.BBb();
            return jBBb >= 0 ? jBBb + this.A03 : jBBb;
        } catch (NullPointerException e) {
            Integer numValueOf = Integer.valueOf(this.A01);
            Integer numValueOf2 = Integer.valueOf(this.A02);
            PfR pfR = this.A07;
            if (pfR == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C53778Qax c53778Qax = this.A09;
            if (c53778Qax == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            A02("getSampleTime Exception=%s, mCurrentSegmentIndex=%s, mSelectedTrackIndex=%s, mSelectedTrackType=%s, mCurrentMediaTrack=%s, mCurrentMediaTrackIndex=%s", e, numValueOf, numValueOf2, pfR, c53778Qax, Integer.valueOf(this.A00));
            StringBuilder sbA0o = AbstractC44811L6q.A0o(e);
            A01(this, sbA0o);
            throw AnonymousClass001.A0R(AbstractC93734aB.A1A(sbA0o, this.A00));
        }
    }

    @Override // p000X.InterfaceC56022RuS
    public boolean BRJ(long j, long j2) {
        InterfaceC56022RuS interfaceC56022RuS = this.A0B;
        if (interfaceC56022RuS == null) {
            return false;
        }
        return interfaceC56022RuS.BRJ(j, j2);
    }

    @Override // p000X.InterfaceC56022RuS
    public boolean BZA(PfR pfR) {
        C54044Qmv c54044Qmv = this.A08;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int i = this.A02;
        if (i != -1) {
            return c54044Qmv.A07(pfR, i) != null;
        }
        if (c54044Qmv.A0E(pfR) != null) {
            return !r0.isEmpty();
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    @Override // p000X.InterfaceC56022RuS
    public int Cl2(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        if (this.A09 == null) {
            return -1;
        }
        try {
            InterfaceC56022RuS interfaceC56022RuS = this.A0B;
            if (interfaceC56022RuS != null) {
                return interfaceC56022RuS.Cl2(byteBuffer);
            }
            throw AnonymousClass001.A0P("Required value was null.");
        } catch (NullPointerException e) {
            Integer numValueOf = Integer.valueOf(this.A01);
            Integer numValueOf2 = Integer.valueOf(this.A02);
            PfR pfR = this.A07;
            if (pfR == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C53778Qax c53778Qax = this.A09;
            if (c53778Qax == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            A02("readSampleData Exception=%s, currentSegmentIndex=%s, selectedTrackIndex=%s, selectedTrackType=%s, currentMediaTrack=%s, currentMediaTrackIndex=%s", e, numValueOf, numValueOf2, pfR, c53778Qax, Integer.valueOf(this.A00));
            StringBuilder sbA0o = AbstractC44811L6q.A0o(e);
            A01(this, sbA0o);
            throw AnonymousClass001.A0R(AbstractC93734aB.A1A(sbA0o, this.A00));
        }
    }

    @Override // p000X.InterfaceC56022RuS
    public void CuY(long j) throws P6H, P6G {
        if (this.A09 == null) {
            this.A01 = -1;
            this.A0G = false;
            A00();
        }
        InterfaceC56022RuS interfaceC56022RuS = this.A0B;
        if (interfaceC56022RuS != null) {
            interfaceC56022RuS.CuY(j);
        }
    }

    @Override // p000X.InterfaceC56022RuS
    public void Cuk(PfR pfR, int i) throws P6H, P6G {
        int i2 = i;
        if (i == -1) {
            i2 = 0;
        }
        C54044Qmv c54044Qmv = this.A08;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0O();
        }
        if (c54044Qmv.A07(pfR, i2) != null) {
            this.A07 = pfR;
            this.A02 = i;
            A00();
        }
    }

    @Override // p000X.InterfaceC56022RuS
    public void CyD(C54044Qmv c54044Qmv) {
        this.A08 = c54044Qmv;
    }

    @Override // p000X.InterfaceC56022RuS
    public void CyE(File file) throws P6G {
        try {
            C52891PvD c52891PvDA00 = new C53897QiD(file).A00();
            C53936QjG c53936QjG = new C53936QjG(PfR.A05, 0L);
            c53936QjG.A03(c52891PvDA00);
            C53778Qax c53778Qax = new C53778Qax(c53936QjG);
            C53733QZw c53733QZwA00 = InterfaceC56077RvR.A00(this.A05, file);
            C53763Qaa c53763Qaa = new C53763Qaa();
            c53763Qaa.A04(c53778Qax);
            if (c53733QZwA00.A0M) {
                AbstractC36438HSt.A1U(c53763Qaa, new C53936QjG(PfR.A02, 0L), c52891PvDA00);
            }
            this.A08 = new C54044Qmv(c53763Qaa);
        } catch (IOException e) {
            A02("setDataSource: create media composition from file failed %s", e);
            throw new P6G("create media composition from file failed", e);
        }
    }

    @Override // p000X.InterfaceC56022RuS
    public void D5o(C51764P1g c51764P1g) {
        throw AnonymousClass001.A0L(AnonymousClass000.A00(101));
    }

    @Override // p000X.InterfaceC56022RuS
    public void DJc(C51764P1g c51764P1g) {
        this.A06 = c51764P1g;
        InterfaceC56022RuS interfaceC56022RuS = this.A0B;
        if (interfaceC56022RuS != null) {
            interfaceC56022RuS.D5o(c51764P1g);
            interfaceC56022RuS.DJc(c51764P1g);
        }
    }

    @Override // p000X.InterfaceC56022RuS
    public synchronized void release() {
        Object obj = this.A0B;
        if (obj == null) {
            obj = "androidMediaDemuxer is null";
        }
        A02("release androidMediaDemuxer=%s", obj);
        InterfaceC56022RuS interfaceC56022RuS = this.A0B;
        if (interfaceC56022RuS != null) {
            interfaceC56022RuS.release();
            this.A0B = null;
        }
    }
}
