package p000X;

import com.facebook.exoplayer.monitor.VpsEventCallback;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R4E implements InterfaceC165187nV {
    public int A00;
    public long A01;
    public long A02;
    public String A03;
    public final InterfaceC55794Rpn A04;
    public final VpsEventCallback A05;
    public final QP8 A06;
    public final C132086Jm A07;

    public R4E(InterfaceC55794Rpn interfaceC55794Rpn, VpsEventCallback vpsEventCallback, C132086Jm c132086Jm, QP8 qp8) {
        this.A01 = 0L;
        this.A05 = vpsEventCallback;
        this.A06 = qp8;
        this.A04 = interfaceC55794Rpn;
        this.A07 = c132086Jm;
    }

    public static void A00(R4E r4e, long[] jArr, int i, long j) {
        String str = r4e.A03;
        if (str != null) {
            int i2 = r4e.A00;
            C52648Pqw c52648Pqw = new C52648Pqw();
            c52648Pqw.A04 = jArr;
            c52648Pqw.A00 = i;
            c52648Pqw.A03 = str;
            c52648Pqw.A01 = i2;
            c52648Pqw.A02 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r4e.A07.CBt(c52648Pqw);
        }
    }

    public void A01(QJM qjm) {
        String str = this.A03;
        if (str != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            VpsEventCallback vpsEventCallback = this.A05;
            C116525do c116525do = qjm.A01;
            int i = qjm.A00;
            long j = this.A01;
            this.A01 = 1 + j;
            int i2 = this.A00;
            boolean z = qjm.A02;
            EnumC132206Jy enumC132206Jy = EnumC132206Jy.A0D;
            C116535dp c116535dp = C116525do.A08;
            vpsEventCallback.ADL(new P5E(c116525do, enumC132206Jy, c116535dp.A00, c116535dp.A03, str, i, i2, j, jCurrentTimeMillis, z));
            A00(this, new long[]{c116525do.A06[i].A01}, 1, jCurrentTimeMillis);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(String str, String str2, int i) {
        boolean z;
        if (str2 != null) {
            z = str2.equals(this.A03) ? false : true;
        }
        C24750yX.A0G(str2, 1);
        this.A03 = str2;
        this.A00 = i;
        if (z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap mapA0w = AnonymousClass001.A0w();
            AbstractMap.SimpleEntry[] simpleEntryArr = C116525do.A0A;
            long jRandom = (long) (Math.random() * 9.223372036854776E18d);
            C52460Pnk c52460Pnk = new C52460Pnk();
            c52460Pnk.A00 = 0L;
            c52460Pnk.A01 = jRandom;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            VpsEventCallback vpsEventCallback = this.A05;
            long j = this.A01;
            this.A01 = 1 + j;
            EnumC132206Jy enumC132206Jy = EnumC132206Jy.A07;
            String str3 = C116525do.A08.A03;
            P5D p5d = new P5D(enumC132206Jy);
            p5d.videoId = str;
            p5d.traceId = new C52460Pnk[]{c52460Pnk}[0].A01;
            p5d.source = str3;
            p5d.parentSource = null;
            p5d.severity = "STREAM_INFO";
            p5d.eventId = j;
            p5d.loapStreamId = str2;
            p5d.loapStreamType = i;
            p5d.creationTime = jCurrentTimeMillis;
            p5d.metadata = mapA0w;
            p5d.isLocallyCached = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            vpsEventCallback.ADL(p5d);
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void BsL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, int i, boolean z) {
    }

    @Override // p000X.InterfaceC165187nV
    public void C64(EnumC139586g8 enumC139586g8, long j, long j2, long j3) {
    }

    @Override // p000X.InterfaceC165187nV
    public void C65(long j, long j2) {
    }

    @Override // p000X.InterfaceC165187nV
    public void CPp() {
    }

    @Override // p000X.InterfaceC165187nV
    public void CbC() {
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbD(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC165187nV
    public void CbE(IOException iOException) {
    }

    @Override // p000X.InterfaceC162857jV
    public void CbH(String str, Object obj) {
        C24750yX.A0I(str, obj);
        if ("live_trace".equals(str)) {
            C116525do c116525do = (C116525do) obj;
            if (this.A03 != null) {
                int i = (int) (c116525do.A00 - this.A02);
                for (int i2 = 0; i2 < c116525do.A06.length; i2++) {
                    VpsEventCallback vpsEventCallback = this.A05;
                    long j = this.A01;
                    this.A01 = 1 + j;
                    String str2 = this.A03;
                    int i3 = this.A00;
                    String str3 = c116525do.A01;
                    P5G p5g = new P5G(c116525do, EnumC132206Jy.A0e, C116525do.A08.A03, c116525do.A02, str2, i2, i3, j, c116525do.A00, false);
                    p5g.latencyMs = i;
                    p5g.hitCache = str3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    vpsEventCallback.ADL(p5g);
                    QP8 qp8 = this.A06;
                    QJM qjm = new QJM();
                    qjm.A01 = c116525do;
                    qjm.A00 = i2;
                    qjm.A02 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    qp8.A01(qjm);
                }
            }
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbI(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC165187nV
    public void CbJ(C6OB c6ob, EnumC139586g8 enumC139586g8) {
        this.A02 = System.currentTimeMillis();
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC165187nV
    public void Cxk(long j) {
    }

    @Override // p000X.InterfaceC165187nV
    public void Cyb(String str) {
    }

    @Override // p000X.InterfaceC165187nV
    public void D5W(int i) {
    }

    public R4E() {
    }
}
