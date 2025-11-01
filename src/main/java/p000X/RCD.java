package p000X;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class RCD implements InterfaceC55971RtU {
    public final C53920Qiv A00;
    public final /* synthetic */ RC6 A01;

    public RCD(C53920Qiv c53920Qiv, RC6 rc6) {
        this.A01 = rc6;
        this.A00 = c53920Qiv;
    }

    @Override // p000X.InterfaceC55971RtU
    public void BtL(C53926Qj3 c53926Qj3) {
        C24750yX.A0G(c53926Qj3, 0);
        this.A00.A02(c53926Qj3);
        RC6 rc6 = this.A01;
        synchronized (rc6) {
            if (rc6.A0L == C0RG.A01) {
                rc6.A0L = C0RG.A0C;
                C53606QRl c53606QRl = rc6.A05;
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
        RC6 rc6 = this.A01;
        synchronized (rc6) {
            if (rc6.A0L == C0RG.A01) {
                rc6.A0L = C0RG.A0N;
                C53606QRl c53606QRl = rc6.A05;
                if (c53606QRl == null) {
                    throw AnonymousClass001.A0O();
                }
                c53606QRl.A03(c52313PkT);
                rc6.A0G.Cb9(c52313PkT);
                RC6.A04(rc6, c52313PkT);
            }
        }
    }

    @Override // p000X.InterfaceC55971RtU
    public void CSn(PfG pfG, float f) {
        RC6 rc6 = this.A01;
        synchronized (rc6) {
            QXA qxa = rc6.A0C;
            if (pfG != PfG.A02) {
                qxa.A01 = f;
                QXA.A00(qxa);
            }
        }
    }

    @Override // p000X.InterfaceC55971RtU
    public void CSp(PfG pfG, File file, int i, long j) {
        C24750yX.A0G(file, 0);
        C53920Qiv c53920Qiv = this.A00;
        String strName = pfG.name();
        RC6 rc6 = this.A01;
        c53920Qiv.A04(strName, RC6.A01(rc6), i);
        synchronized (rc6) {
            if (rc6.A0L == C0RG.A01) {
                C52882Pv4 c52882Pv4 = new C52882Pv4();
                c52882Pv4.A05 = file;
                c52882Pv4.A02 = -1L;
                c52882Pv4.A04 = pfG;
                c52882Pv4.A06 = "video/mp4";
                c52882Pv4.A03 = -1L;
                c52882Pv4.A00 = i;
                c52882Pv4.A01 = j;
                rc6.A0T.add(c52882Pv4);
                rc6.A0N.put(file, c52882Pv4);
                RC6.A03(rc6);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x00c4 A[Catch: Pk7 | IllegalStateException -> 0x00d6, all -> 0x00e0, TryCatch #2 {Pk7 | IllegalStateException -> 0x00d6, blocks: (B:95:0x00bc, B:98:0x00d0, B:97:0x00c4), top: B:124:0x00bc, outer: #0 }] */
    @Override // p000X.InterfaceC55971RtU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CSr(C53774Qan c53774Qan, PfG pfG, int i) {
        C24750yX.A0G(c53774Qan, 2);
        C53920Qiv c53920Qiv = this.A00;
        String strName = pfG.name();
        RC6 rc6 = this.A01;
        JSONObject jSONObjectA01 = RC6.A01(rc6);
        synchronized (c53920Qiv) {
            C24750yX.A0G(strName, 0);
            C53920Qiv.A00(c53920Qiv, c53774Qan, "media_upload_segmented_transcode_success", strName, jSONObjectA01, i);
        }
        synchronized (rc6) {
            if (rc6.A0L == C0RG.A01) {
                rc6.A0Q.add(c53774Qan);
                HashMap map = rc6.A0N;
                File file = c53774Qan.A0M;
                Object obj = map.get(file);
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                C52882Pv4 c52882Pv4 = (C52882Pv4) obj;
                c52882Pv4.A02 = file.length();
                rc6.A0P.add(c52882Pv4);
                RC6.A02(c53920Qiv, c53774Qan, rc6, c52882Pv4);
                RC6.A03(rc6);
                RC6.A02(c53920Qiv, c53774Qan, rc6, c52882Pv4);
                if (c53774Qan.A0O) {
                    try {
                        rc6.A00++;
                        C53606QRl c53606QRl = rc6.A05;
                        if (c53606QRl == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (rc6.A0R.size() == rc6.A00) {
                            List<C53774Qan> list = rc6.A0Q;
                            boolean z = false;
                            for (C53774Qan c53774Qan2 : list) {
                                if (rc6.A0B == EnumC52195Pfc.A05) {
                                    int i2 = c53774Qan2.A0D;
                                    int i3 = c53774Qan2.A0B;
                                    Map map2 = c53606QRl.A02;
                                    map2.put("target_width", String.valueOf(i2));
                                    map2.put("target_height", String.valueOf(i3));
                                }
                                if (c53774Qan2.A0L == PfR.A05) {
                                    c53606QRl.A04("target_color_space", AbstractC53613QSy.A00(c53774Qan2.A08));
                                    z = true;
                                }
                            }
                            c53606QRl.A01();
                            InterfaceC56004Ru8 interfaceC56004Ru8 = rc6.A0G;
                            QQI qqi = rc6.A0D;
                            interfaceC56004Ru8.CbB(rc6.A0A, qqi, list);
                            if (!z) {
                                try {
                                    if (qqi.A00.A0F()) {
                                        C53905QiL c53905QiL = AbstractC53316QBx.A00;
                                        String str = rc6.A0M;
                                        C52702Pru c52702Pru = rc6.A06;
                                        c53905QiL.A02(c52702Pru, str);
                                        c53905QiL.A03(c52702Pru, str, list);
                                    }
                                    rc6.A0F.A09();
                                } catch (C52293Pk7 | IllegalStateException e) {
                                    RC6.A04(rc6, e);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                synchronized (rc6) {
                    Exception exc = rc6.A0J;
                    if (rc6.A0R.size() == rc6.A00 && exc != null) {
                        rc6.CbG(exc);
                    }
                    RC6.A02(c53920Qiv, c53774Qan, rc6, c52882Pv4);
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
