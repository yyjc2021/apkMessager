package p000X;

import android.widget.ImageView;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.DbY */
/* loaded from: classes6.dex */
public final class C28482DbY implements InterfaceC22241AiL {
    public C27380Ctw A00;
    public List A01;
    public long A02;
    public boolean A03;

    @Override // p000X.InterfaceC22241AiL
    public void CKV() {
        ImageView imageView;
        C27380Ctw c27380Ctw = this.A00;
        synchronized (c27380Ctw.A08) {
            this.A02 = Long.MAX_VALUE;
            this.A03 = false;
            c27380Ctw.A0E = false;
            c27380Ctw.A0B = false;
            c27380Ctw.A0C = false;
            Map map = c27380Ctw.A09;
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C6F9 c6f9 = ((CSM) entryA13.getValue()).A01;
                if (c6f9 != null) {
                    c6f9.A01();
                }
                if (c27380Ctw.A0F) {
                    ((CSM) entryA13.getValue()).A00.startAnimation(c27380Ctw.A02);
                }
            }
            if (c27380Ctw.A0F && (!C18N.A1X(C1CO.A0B(C1BN.A02(), 0), 2342164654282983159L) || c27380Ctw.A07.A00 == 4)) {
                c27380Ctw.A0D = true;
                CSM csm = (CSM) map.get(CLE.A02);
                if (csm != null && (imageView = csm.A00) != null) {
                    imageView.setAlpha(0.0f);
                }
            }
        }
    }

    @Override // p000X.InterfaceC22241AiL
    public void CKe() {
        C27380Ctw c27380Ctw = this.A00;
        synchronized (c27380Ctw.A08) {
            this.A03 = c27380Ctw.A0B;
            c27380Ctw.A0B = false;
            Iterator itA12 = AnonymousClass001.A12(c27380Ctw.A09);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C6F9 c6f9 = ((CSM) entryA13.getValue()).A01;
                if (c6f9 != null) {
                    c6f9.stop();
                }
                if (c27380Ctw.A0F) {
                    ((CSM) entryA13.getValue()).A00.startAnimation(c27380Ctw.A02);
                }
            }
        }
    }

    @Override // p000X.InterfaceC22241AiL
    public void CKh() {
        synchronized (this.A00.A08) {
            this.A02 = 0L;
        }
    }

    @Override // p000X.InterfaceC22241AiL
    public void CKj() {
        C6F9 c6f9;
        C27380Ctw c27380Ctw = this.A00;
        synchronized (c27380Ctw.A08) {
            c27380Ctw.A0B = this.A03;
            Iterator itA12 = AnonymousClass001.A12(c27380Ctw.A09);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if ((this.A03 || entryA13.getKey() == CLE.A02) && (c6f9 = ((CSM) entryA13.getValue()).A01) != null) {
                    c6f9.start();
                }
                if (c27380Ctw.A0F) {
                    ((CSM) entryA13.getValue()).A00.startAnimation(c27380Ctw.A03);
                }
            }
        }
    }

    @Override // p000X.InterfaceC22241AiL
    public void CKo() {
        C6F9 c6f9;
        ImageView imageView;
        C27380Ctw c27380Ctw = this.A00;
        synchronized (c27380Ctw.A08) {
            this.A02 = 0L;
            c27380Ctw.A0G = true;
            c27380Ctw.A0E = false;
            c27380Ctw.A0B = false;
            c27380Ctw.A0C = true;
            c27380Ctw.A0D = false;
            Map map = c27380Ctw.A09;
            CLE cle = CLE.A02;
            CSM csm = (CSM) map.get(cle);
            if (csm != null && (imageView = csm.A00) != null) {
                imageView.setAlpha(1.0f);
            }
            CSM csm2 = (CSM) map.get(cle);
            if (csm2 != null && (c6f9 = csm2.A01) != null) {
                c6f9.start();
            }
            if (c27380Ctw.A0F) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    ((CSM) C18P.A0g(itA12)).A00.startAnimation(c27380Ctw.A03);
                }
            }
        }
    }

    @Override // p000X.InterfaceC22241AiL
    public void D2y(long j, long j2) {
        boolean z;
        C27380Ctw c27380Ctw = this.A00;
        synchronized (c27380Ctw.A08) {
            if (this.A02 <= j) {
                float size = j * this.A01.size();
                float fMax = Math.max(j2, 1L);
                int iCeil = ((int) Math.ceil(size / fMax)) + 1;
                if (iCeil >= this.A01.size()) {
                    z = false;
                } else if (c27380Ctw.A0B) {
                    if (c27380Ctw.A00 % 12 < 3) {
                        int iA01 = C09670Ly.A01((this.A01.size() / (j2 / 1000.0f)) * 0.25f);
                        List list = this.A01;
                        boolean z2 = c27380Ctw.A0E;
                        float size2 = fMax / list.size();
                        int i = iA01 + iCeil;
                        while (true) {
                            if (iCeil >= i || iCeil >= list.size()) {
                                break;
                            }
                            boolean zA1T = C18O.A1T((((Number) list.get(iCeil)).doubleValue() > 0.11999999731779099d ? 1 : (((Number) list.get(iCeil)).doubleValue() == 0.11999999731779099d ? 0 : -1)));
                            iCeil++;
                            if (z2 != zA1T) {
                                long j3 = (long) (iCeil * size2);
                                if (j3 > 0) {
                                    this.A02 = j3;
                                    z = !c27380Ctw.A0E;
                                }
                            }
                        }
                    }
                } else if (((Number) this.A01.get(iCeil)).doubleValue() > 0.11999999731779099d) {
                    c27380Ctw.A0B = true;
                    c27380Ctw.A0E = true;
                    Iterator itA12 = AnonymousClass001.A12(c27380Ctw.A09);
                    while (itA12.hasNext()) {
                        C6F9 c6f9 = ((CSM) C18P.A0g(itA12)).A01;
                        if (c6f9 != null) {
                            c6f9.start();
                        }
                    }
                }
                c27380Ctw.A0E = z;
            }
        }
    }

    @Override // p000X.InterfaceC22241AiL
    public void D6n(double d) {
        float fA00 = (float) AbstractC1520579m.A00(d);
        C27380Ctw c27380Ctw = this.A00;
        synchronized (c27380Ctw.A08) {
            c27380Ctw.A0E = C18O.A1T((fA00 > 0.12f ? 1 : (fA00 == 0.12f ? 0 : -1)));
            c27380Ctw.A0G = false;
            c27380Ctw.A0B = true;
        }
    }

    @Override // p000X.InterfaceC22241AiL
    public void D6o(WaveformData waveformData) {
        List list;
        if (waveformData == null || (list = waveformData.A01) == null) {
            list = C17700kr.A00;
        }
        this.A01 = list;
    }

    @Override // p000X.InterfaceC22241AiL
    public void DFx(E93 e93) {
        C27380Ctw c27380Ctw = this.A00;
        if (c27380Ctw.A0A.get()) {
            synchronized (c27380Ctw.A08) {
                Iterator itA12 = AnonymousClass001.A12(c27380Ctw.A09);
                while (itA12.hasNext()) {
                    AbstractC1286864n.A02(((CSM) C18P.A0g(itA12)).A00);
                }
            }
            C27380Ctw.A00(c27380Ctw, e93, false);
        }
    }
}
