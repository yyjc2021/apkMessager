package p000X;

import android.content.Context;
import android.graphics.RectF;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.OjX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51070OjX implements InterfaceC56173RxD, InterfaceC165417nv {
    public InterfaceC56173RxD A00;
    public WeakReference A01;
    public PlayerOrigin A02;
    public final int A03;
    public final WeakReference A04;
    public final C51062OjP A05;

    public C51070OjX(InterfaceC56173RxD interfaceC56173RxD, C51062OjP c51062OjP, WeakReference weakReference, int i) {
        this.A04 = weakReference;
        this.A00 = interfaceC56173RxD;
        this.A05 = c51062OjP;
        this.A03 = i;
        interfaceC56173RxD.hashCode();
        c51062OjP.A00 = AbstractC93734aB.A1C(this);
    }

    public void A00() {
        C51063OjQ c51063OjQ = (C51063OjQ) this.A00;
        C02M.A05("FbHeroPlayer.unload", -1752711501);
        try {
            C51063OjQ.A06(c51063OjQ, "unload", new Object[0]);
            C51073Oja c51073Oja = c51063OjQ.A06;
            if (c51073Oja != null) {
                c51073Oja.A08();
                C51073Oja.A03(c51073Oja);
                c51073Oja.A0q = true;
                c51073Oja.A0n = EnumC105054wK.A24;
            }
            C118835ih c118835ih = c51063OjQ.A08;
            if (c118835ih == null) {
                AbstractC50863Ofy.A1B();
                throw C0RU.createAndThrow();
            }
            c118835ih.A0U(null);
            C51063OjQ.A05(c51063OjQ);
            c51063OjQ.A0v = false;
            c51063OjQ.A03 = null;
            c51063OjQ.A0V.set(1);
            c51063OjQ.A05 = new VideoPlayerParams(new C6J1());
            c51063OjQ.A0C = false;
            c51063OjQ.A0q = -1;
            c51063OjQ.A0s = null;
            c51063OjQ.A0A = null;
            c51063OjQ.A0u = null;
            C02M.A00(533061483);
        } catch (Throwable th) {
            C02M.A00(-1264738024);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public void AC0(VideoPlayerParams videoPlayerParams, C51071OjY c51071OjY) {
        this.A00.AC0(videoPlayerParams, c51071OjY);
    }

    @Override // p000X.InterfaceC56173RxD
    public int AWn() {
        return this.A00.AWn();
    }

    @Override // p000X.InterfaceC56173RxD
    public int AWp() {
        return this.A00.AWp();
    }

    @Override // p000X.InterfaceC56173RxD
    public String AZF() {
        return this.A00.AZF();
    }

    @Override // p000X.InterfaceC56173RxD
    public int AZv() {
        return this.A00.AZv();
    }

    @Override // p000X.InterfaceC56173RxD
    public List Aae() {
        List listAae = this.A00.Aae();
        return listAae == null ? AnonymousClass001.A0t() : listAae;
    }

    @Override // p000X.InterfaceC56173RxD
    public int Acd() {
        return this.A00.Acd();
    }

    @Override // p000X.InterfaceC165417nv
    public C6I4 AeN() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.AeN();
        }
        return null;
    }

    @Override // p000X.InterfaceC56173RxD
    public VideoPlayerParams Ai8() {
        return this.A00.Ai8();
    }

    @Override // p000X.InterfaceC165417nv
    public String Akh() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.Akh();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public boolean AuT() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.AuT();
        }
        return false;
    }

    @Override // p000X.InterfaceC56173RxD
    public int Ava() {
        return this.A00.Ava();
    }

    @Override // p000X.InterfaceC56173RxD
    public long AwU() {
        return this.A00.AwU();
    }

    @Override // p000X.InterfaceC55706Rn7
    public C115415bo Ax4() {
        InterfaceC55706Rn7 interfaceC55706Rn7 = (InterfaceC55706Rn7) this.A00;
        if (interfaceC55706Rn7 != null) {
            return interfaceC55706Rn7.Ax4();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public Integer Ayk() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.Ayk();
        }
        return null;
    }

    @Override // p000X.InterfaceC56173RxD
    public C188798v6 B05() {
        return this.A00.B05();
    }

    @Override // p000X.InterfaceC165417nv
    public String B32() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.B32();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC105054wK B3f() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.B3f();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC105054wK B5w() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.B5w();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public float B65() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.B65();
        }
        return 1.0f;
    }

    @Override // p000X.InterfaceC56173RxD
    public int B6H() {
        return this.A00.hashCode();
    }

    @Override // p000X.InterfaceC56173RxD, p000X.InterfaceC165417nv, p000X.InterfaceC44592KzC
    public PlayerOrigin B6J() {
        return this.A02;
    }

    @Override // p000X.InterfaceC165417nv, p000X.InterfaceC44592KzC
    public C6I3 B6N() {
        C6I3 c6i3B6N;
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        return (interfaceC165417nv == null || (c6i3B6N = interfaceC165417nv.B6N()) == null) ? C6I3.A0N : c6i3B6N;
    }

    @Override // p000X.InterfaceC165417nv
    public C44877L9r B8z() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.B8z();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public int BG5() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.BG5();
        }
        return 0;
    }

    @Override // p000X.InterfaceC165417nv
    public String BIt() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.BIt();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC132026Jf BKy() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.BKy();
        }
        return null;
    }

    @Override // p000X.InterfaceC56173RxD
    public int BN6() {
        return this.A00.BN6();
    }

    @Override // p000X.InterfaceC56173RxD
    public int BNC() {
        return this.A00.BNC();
    }

    @Override // p000X.InterfaceC165417nv, p000X.L6S, p000X.InterfaceC165437nx
    public String BNI() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.BNI();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public String BNJ() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.BNJ();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public VideoPlayerParams BNR() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.BNR();
        }
        return null;
    }

    @Override // p000X.InterfaceC56173RxD
    public Integer BNU() {
        return this.A00.BNU();
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BNW() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.BNW();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BNX() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.BNX();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC131996Jc BNi() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.BNi();
        }
        return null;
    }

    @Override // p000X.InterfaceC56173RxD
    public float BOO() {
        return this.A00.BOO();
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BZL() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.BZL();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BZM() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.BZM();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public boolean Ba2() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.Ba2();
        }
        return false;
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean BaE() {
        return this.A00.BaE();
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean Bbb() {
        return this.A00.Bbb();
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean Bbd() {
        return this.A00.Bbd();
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean Bbf() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.Bbf();
        }
        return null;
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean Bbl() {
        return this.A00.Bbl();
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean Bce() {
        return this.A00.Bce();
    }

    @Override // p000X.InterfaceC56173RxD
    public void Bkt(EnumC105054wK enumC105054wK, boolean z) {
        this.A00.Bkt(enumC105054wK, z);
    }

    @Override // p000X.InterfaceC56173RxD
    public void Cgd(EnumC105054wK enumC105054wK) {
        Object obj = this.A04.get();
        if (obj != null) {
            synchronized (obj) {
                this.A00.Cgd(enumC105054wK);
            }
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public void ChJ(EnumC105054wK enumC105054wK) {
        ChL(C51118OkO.A02, enumC105054wK);
    }

    @Override // p000X.InterfaceC56173RxD
    public void ChL(C51118OkO c51118OkO, EnumC105054wK enumC105054wK) {
        this.A00.ChL(c51118OkO, enumC105054wK);
    }

    @Override // p000X.InterfaceC56173RxD
    public void Cmn() {
        this.A00.Cmn();
    }

    @Override // p000X.InterfaceC56173RxD
    public void Cpj(InterfaceC56019RuP interfaceC56019RuP) {
        C24750yX.A0G(interfaceC56019RuP, 0);
        this.A00.Cpj(interfaceC56019RuP);
    }

    @Override // p000X.InterfaceC56173RxD, p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        C24750yX.A0G(c6g2, 0);
        this.A00.Cqg(c6g2);
    }

    @Override // p000X.InterfaceC56173RxD
    public void Cub(EnumC105054wK enumC105054wK, int i) {
        Object obj = this.A04.get();
        if (obj != null) {
            synchronized (obj) {
                this.A00.Cub(enumC105054wK, i);
            }
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public void CwV(int i) {
        this.A00.CwV(i);
    }

    @Override // p000X.InterfaceC56173RxD
    public void CxH(C6I4 c6i4) {
        this.A00.CxH(c6i4);
    }

    @Override // p000X.InterfaceC56173RxD
    public void D11(C6JZ c6jz) {
        this.A00.D11(c6jz);
    }

    @Override // p000X.InterfaceC56173RxD
    public void D2z(float f) {
        this.A00.D2z(f);
    }

    @Override // p000X.InterfaceC56173RxD
    public void D38(PlayerOrigin playerOrigin) {
        this.A02 = playerOrigin;
        this.A00.D38(playerOrigin);
    }

    @Override // p000X.InterfaceC56173RxD
    public void D3A(C6I3 c6i3) {
        this.A00.D3A(c6i3);
    }

    @Override // p000X.InterfaceC56173RxD
    public void D3x(EnumC105054wK enumC105054wK, int i) {
        Object obj = this.A04.get();
        if (obj != null) {
            synchronized (obj) {
                this.A00.D3x(enumC105054wK, i);
            }
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public void D3z(AbstractC51089Ojq abstractC51089Ojq) {
        this.A00.D3z(abstractC51089Ojq);
        WeakReference weakReference = this.A01;
        if (weakReference != null) {
            WeakReference weakReference2 = this.A04;
            if (weakReference2.get() != null) {
                C51061OjO c51061OjO = (C51061OjO) weakReference2.get();
                if (c51061OjO != null) {
                    C07260Aa.A00(c51061OjO.A0E).remove(weakReference);
                }
                this.A01 = null;
            }
        }
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(abstractC51089Ojq);
        this.A01 = weakReferenceA1C;
        C51061OjO c51061OjO2 = (C51061OjO) this.A04.get();
        if (c51061OjO2 != null) {
            c51061OjO2.A0E.add(weakReferenceA1C);
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public void D6U(EnumC105054wK enumC105054wK, Integer num, String str) {
        this.A00.D6U(enumC105054wK, num, str);
    }

    @Override // p000X.InterfaceC56173RxD
    public void D6l(float f) {
        this.A00.D6l(f);
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean DE8() {
        return this.A00.DE8();
    }

    @Override // p000X.InterfaceC56173RxD
    public void DJY(RectF rectF) {
        this.A00.DJY(rectF);
    }

    @Override // p000X.InterfaceC165417nv
    public Context getContext() {
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A00;
        if (interfaceC165417nv != null) {
            return interfaceC165417nv.getContext();
        }
        return null;
    }

    @Override // p000X.InterfaceC55812Rq8
    public int getCurrentPosition() {
        return this.A00.getCurrentPosition();
    }

    @Override // p000X.InterfaceC55812Rq8
    public boolean isPlaying() {
        return this.A00.isPlaying();
    }
}
