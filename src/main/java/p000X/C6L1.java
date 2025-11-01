package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* renamed from: X.6L1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6L1 extends AbstractC50896Oga implements Handler.Callback {
    public long A00;
    public long A01;
    public C6OY A02;
    public InterfaceC161847hm A03;
    public boolean A04;
    public boolean A05;
    public final Handler A06;
    public final C6L2 A07;
    public final InterfaceC132456Ky A08;
    public final InterfaceC161217gl A09;

    public C6L1(Looper looper, InterfaceC132456Ky interfaceC132456Ky, InterfaceC161217gl interfaceC161217gl) {
        super(5);
        this.A09 = interfaceC161217gl;
        this.A06 = looper == null ? null : new Handler(looper, this);
        this.A08 = interfaceC132456Ky;
        this.A07 = new C6L2(1);
        this.A00 = -9223372036854775807L;
    }

    private void A00(C6OY c6oy) {
        C132446Kx c132446Kx = (C132446Kx) this.A09;
        InterfaceC164057lV[] interfaceC164057lVArr = c6oy.A01;
        if (interfaceC164057lVArr.length > 0) {
            InterfaceC164057lV interfaceC164057lV = interfaceC164057lVArr[0];
            if (!(interfaceC164057lV instanceof C54209QyN)) {
                c132446Kx.A00.BDJ().CFU(c6oy);
                return;
            }
            C54209QyN c54209QyN = (C54209QyN) interfaceC164057lV;
            c132446Kx.A00.BDJ().CBp(c54209QyN.A02, c54209QyN.A04, c54209QyN.A01);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01(C6OY c6oy, List list) {
        int i = 0;
        while (true) {
            InterfaceC164057lV[] interfaceC164057lVArr = c6oy.A01;
            if (i >= interfaceC164057lVArr.length) {
                return;
            }
            C132756Mc c132756McBP3 = interfaceC164057lVArr[i].BP3();
            if (c132756McBP3 != null) {
                InterfaceC132456Ky interfaceC132456Ky = this.A08;
                if (interfaceC132456Ky.DEF(c132756McBP3)) {
                    AbstractC158377bj abstractC158377bjAK1 = interfaceC132456Ky.AK1(c132756McBP3);
                    byte[] bArrBP2 = interfaceC164057lVArr[i].BP2();
                    AbstractC116205dI.A01(bArrBP2);
                    C6L2 c6l2 = this.A07;
                    c6l2.A01();
                    c6l2.A03(bArrBP2.length);
                    c6l2.A01.put(bArrBP2);
                    c6l2.A02();
                    C6OY c6oyAMb = abstractC158377bjAK1.AMb(c6l2);
                    if (c6oyAMb != null) {
                        A01(c6oyAMb, list);
                    }
                } else {
                    list.add(interfaceC164057lVArr[i]);
                }
            }
            i++;
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0f() {
        this.A02 = null;
        this.A03 = null;
        this.A00 = -9223372036854775807L;
    }

    @Override // p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) {
        this.A02 = null;
        this.A04 = false;
        this.A05 = false;
    }

    @Override // p000X.AbstractC50896Oga
    public void A0i(C132756Mc[] c132756McArr, long j, long j2) {
        this.A03 = this.A08.AK1(c132756McArr[0]);
        C6OY c6oy = this.A02;
        if (c6oy != null) {
            long j3 = c6oy.A00;
            long j4 = (j3 + this.A00) - j2;
            if (j3 != j4) {
                c6oy = new C6OY(c6oy.A01, j4);
            }
            this.A02 = c6oy;
        }
        this.A00 = j2;
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BX2() {
        return this.A05;
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BaO() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    @Override // p000X.InterfaceC56110RwA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cpp(long j, long j2) {
        boolean z;
        do {
            if (!this.A04 && this.A02 == null) {
                C6L2 c6l2 = this.A07;
                c6l2.A01();
                C6KH c6kh = this.A0D;
                c6kh.A01 = null;
                c6kh.A00 = null;
                int iA0Y = A0Y(c6l2, c6kh, 0);
                if (iA0Y == -4) {
                    if (c6l2.A00(4)) {
                        this.A04 = true;
                    } else {
                        c6l2.A00 = this.A01;
                        c6l2.A02();
                        C6OY c6oyAMb = this.A03.AMb(c6l2);
                        if (c6oyAMb != null) {
                            ArrayList arrayListA0u = AnonymousClass001.A0u(c6oyAMb.A01.length);
                            A01(c6oyAMb, arrayListA0u);
                            if (!arrayListA0u.isEmpty()) {
                                long j3 = ((C6KI) c6l2).A00;
                                AbstractC116205dI.A06(AnonymousClass001.A1N((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1))));
                                long j4 = this.A00;
                                AbstractC116205dI.A06(j4 != -9223372036854775807L);
                                this.A02 = new C6OY((InterfaceC164057lV[]) arrayListA0u.toArray(new InterfaceC164057lV[0]), j3 - j4);
                            }
                        }
                    }
                } else if (iA0Y == -5) {
                    C132756Mc c132756Mc = c6kh.A00;
                    AbstractC116205dI.A01(c132756Mc);
                    this.A01 = c132756Mc.A0R;
                }
            }
            C6OY c6oy = this.A02;
            if (c6oy != null) {
                long j5 = c6oy.A00;
                AbstractC116205dI.A06(AnonymousClass001.A1N((j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1))));
                long j6 = this.A00;
                AbstractC116205dI.A06(j6 != -9223372036854775807L);
                if (j5 <= j - j6) {
                    UUID uuid = AbstractC51151Ol2.A04;
                    long jA0C = Util.A0C(j - j5);
                    Handler handler = this.A06;
                    if (handler != null) {
                        AbstractC93734aB.A1I(handler, new Object[]{c6oy, Long.valueOf(jA0C)}, 0);
                    } else {
                        A00(c6oy);
                    }
                    c6oy = null;
                    this.A02 = null;
                    z = true;
                } else {
                    z = false;
                }
            }
            if (this.A04 && c6oy == null) {
                this.A05 = true;
            }
        } while (z);
    }

    @Override // p000X.InterfaceC55898Rs0
    public int DED(C132756Mc c132756Mc) {
        int i;
        if (this.A08.DEF(c132756Mc)) {
            i = 2;
            if (c132756Mc.A07 == 0) {
                i = 4;
            }
        } else {
            i = 0;
        }
        return i | 0 | 128;
    }

    @Override // p000X.InterfaceC56110RwA, p000X.InterfaceC55898Rs0
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        A00((C6OY) ((Object[]) message.obj)[0]);
        return true;
    }
}
