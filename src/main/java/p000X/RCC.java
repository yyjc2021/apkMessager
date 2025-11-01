package p000X;

import java.io.File;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class RCC implements InterfaceC55971RtU {
    public final C53920Qiv A00;
    public final /* synthetic */ RC5 A01;

    public RCC(C53920Qiv c53920Qiv, RC5 rc5) {
        this.A01 = rc5;
        this.A00 = c53920Qiv;
    }

    @Override // p000X.InterfaceC55971RtU
    public void BtL(C53926Qj3 c53926Qj3) {
        C24750yX.A0G(c53926Qj3, 0);
        this.A00.A02(c53926Qj3);
        RC5 rc5 = this.A01;
        synchronized (rc5) {
            if (rc5.A0D == C0RG.A01) {
                rc5.A0D = C0RG.A0C;
                C53606QRl c53606QRl = rc5.A04;
                if (c53606QRl != null) {
                    c53606QRl.A00();
                }
            }
        }
    }

    @Override // p000X.InterfaceC55971RtU
    public void C3n(C52313PkT c52313PkT, C53926Qj3 c53926Qj3) {
        C24750yX.A0I(c52313PkT, c53926Qj3);
        this.A00.A03(c53926Qj3, c52313PkT);
        RC5 rc5 = this.A01;
        synchronized (rc5) {
            if (rc5.A0D == C0RG.A01) {
                rc5.A0D = C0RG.A0N;
                C53606QRl c53606QRl = rc5.A04;
                if (c53606QRl != null) {
                    c53606QRl.A03(c52313PkT);
                }
                rc5.A0B.Cb9(c52313PkT);
                RC5.A01(rc5, c52313PkT);
            }
        }
    }

    @Override // p000X.InterfaceC55971RtU
    public void CSn(PfG pfG, float f) {
        synchronized (this) {
            QXA qxa = this.A01.A08;
            if (pfG != PfG.A02) {
                qxa.A01 = f;
                QXA.A00(qxa);
            }
        }
    }

    @Override // p000X.InterfaceC55971RtU
    public void CSp(PfG pfG, File file, int i, long j) {
        this.A00.A04(pfG.name(), RC5.A00(this.A01), i);
    }

    @Override // p000X.InterfaceC55971RtU
    public void CSr(C53774Qan c53774Qan, PfG pfG, int i) {
        C24750yX.A0G(c53774Qan, 2);
        C53920Qiv c53920Qiv = this.A00;
        String strName = pfG.name();
        RC5 rc5 = this.A01;
        JSONObject jSONObjectA00 = RC5.A00(rc5);
        synchronized (c53920Qiv) {
            C24750yX.A0G(strName, 0);
            C53920Qiv.A00(c53920Qiv, c53774Qan, "media_upload_segmented_transcode_success", strName, jSONObjectA00, i);
        }
        synchronized (rc5) {
            if (rc5.A0D == C0RG.A01) {
                rc5.A00++;
                rc5.A0G.add(c53774Qan);
                try {
                    QQI qqi = rc5.A09;
                    if (qqi.A00.A06()) {
                        C53905QiL c53905QiL = AbstractC53316QBx.A00;
                        String str = rc5.A0F;
                        C52702Pru c52702Pru = rc5.A05;
                        c53905QiL.A02(c52702Pru, str);
                        c53905QiL.A03(c52702Pru, str, AbstractC16250gj.A1E(c53774Qan));
                    }
                    File file = c53774Qan.A0M;
                    String strA00 = C7VD.A00(file.getPath(), "video/mp4", false);
                    long length = file.length();
                    C53769Qah c53769Qah = new C53769Qah(PfG.A03, file, strA00, 0, length, 0L, length);
                    C54066QnY c54066QnY = rc5.A0A;
                    c54066QnY.A0B(c53769Qah);
                    C53606QRl c53606QRl = rc5.A04;
                    if (c53606QRl != null && qqi.A0X != null) {
                        int i2 = c53774Qan.A0D;
                        int i3 = c53774Qan.A0B;
                        Map map = c53606QRl.A02;
                        map.put("target_width", String.valueOf(i2));
                        map.put("target_height", String.valueOf(i3));
                        c53606QRl.A01();
                    }
                    c54066QnY.A09();
                } catch (C52293Pk7 e) {
                    RC5.A01(rc5, e);
                }
            }
        }
    }

    @Override // p000X.InterfaceC55971RtU
    public void onStart() {
    }

    @Override // p000X.InterfaceC55971RtU
    public void onSuccess() {
    }
}
