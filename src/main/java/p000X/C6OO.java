package p000X;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.util.Util;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.nio.charset.StandardCharsets;
import redex.C$StoreFenceHelper;

/* renamed from: X.6OO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6OO implements InterfaceC55965RtN {
    public Uri A01;
    public final C133216Nw A03;
    public final /* synthetic */ C54135Qpy A05;
    public final C6KH A02 = new C6KH();
    public final C6L2 A04 = new C6L2(1);
    public long A00 = -9223372036854775807L;

    public C6OO(InterfaceC163387kN interfaceC163387kN, C54135Qpy c54135Qpy) {
        this.A05 = c54135Qpy;
        this.A03 = new C133216Nw(null, null, interfaceC163387kN);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(R0D r0d, boolean z) {
        boolean z2;
        long j = this.A00;
        if (j != -9223372036854775807L) {
            z2 = j < r0d.A03;
        }
        C54135Qpy c54135Qpy = this.A05;
        if (!c54135Qpy.A04.A0Q) {
            return false;
        }
        if (c54135Qpy.A07) {
            return true;
        }
        if (!z2 && !z) {
            return false;
        }
        C54135Qpy.A00(c54135Qpy, "forward_seek_forced");
        return true;
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ void AQB(long j) {
    }

    @Override // p000X.InterfaceC55965RtN
    public void AVT(C132756Mc c132756Mc) {
        this.A03.AVT(c132756Mc);
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ int CtI(InterfaceC55595RlI interfaceC55595RlI, int i, boolean z) {
        return this.A03.CtO(interfaceC55595RlI, i, 0, z);
    }

    @Override // p000X.InterfaceC55965RtN
    public void CtJ(C6OJ c6oj, int i) {
        this.A03.CtJ(c6oj, i);
    }

    @Override // p000X.InterfaceC55965RtN
    public void CtK(C6OJ c6oj, int i, int i2) {
        this.A03.CtJ(c6oj, i);
    }

    @Override // p000X.InterfaceC55965RtN
    public int CtO(InterfaceC55595RlI interfaceC55595RlI, int i, int i2, boolean z) {
        return this.A03.CtO(interfaceC55595RlI, i, 0, z);
    }

    @Override // p000X.InterfaceC55965RtN
    public void CtS(C133386Oo c133386Oo, int i, int i2, int i3, long j) {
        long jA02;
        byte[] bArr;
        C133216Nw c133216Nw = this.A03;
        c133216Nw.CtS(c133386Oo, i, i2, i3, j);
        while (c133216Nw.A0G(false)) {
            C6L2 c6l2 = this.A04;
            c6l2.A01();
            if (c133216Nw.A05(c6l2, this.A02, 0, false) == -4) {
                c6l2.A02();
                long j2 = ((C6KI) c6l2).A00;
                C54135Qpy c54135Qpy = this.A05;
                C6OY c6oyAMb = c54135Qpy.A02.AMb(c6l2);
                if (c6oyAMb != null) {
                    C54209QyN c54209QyN = (C54209QyN) c6oyAMb.A01[0];
                    String str = c54209QyN.A02;
                    String str2 = c54209QyN.A03;
                    if ("urn:mpeg:dash:event:2012".equals(str) && (ConstantsKt.CAMERA_ID_BACK.equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            long jA0E = Util.A0E(new String(c54209QyN.A04, StandardCharsets.UTF_8));
                            if (jA0E != -9223372036854775807L) {
                                C52484Po9 c52484Po9 = new C52484Po9();
                                c52484Po9.A00 = j2;
                                c52484Po9.A01 = jA0E;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C18N.A1C(c54135Qpy.A00, c52484Po9, 1);
                            }
                        } catch (C152217Ae unused) {
                        }
                    } else if ("livedash:trace:f0e6005d-acc5-4de5-b754-00301ef34c80".equals(str)) {
                        Uri uri = this.A01;
                        if (c54209QyN.A01 == 1 && (bArr = c54209QyN.A04) != null && uri != null) {
                            String str3 = new String(bArr);
                            Handler handler = c54135Qpy.A00;
                            C52483Po8 c52483Po8 = new C52483Po8();
                            c52483Po8.A00 = uri;
                            c52483Po8.A01 = str3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C18N.A1C(handler, c52483Po8, 1001);
                        }
                    } else if (!str.contains("urn:fb:metadata")) {
                        C18N.A1C(c54135Qpy.A00, new Object[]{c54209QyN.A04, c54209QyN.A02, Long.valueOf(c54209QyN.A01)}, 1004);
                    }
                }
            }
        }
        C133356Ol c133356Ol = c133216Nw.A0S;
        synchronized (c133216Nw) {
            int i4 = c133216Nw.A03;
            jA02 = i4 == 0 ? -1L : C133216Nw.A02(c133216Nw, i4);
        }
        c133356Ol.A05(jA02);
    }
}
