package p000X;

import android.os.Handler;
import androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.6Mf */
/* loaded from: classes4.dex */
public final class C132786Mf implements InterfaceC56027RuY {
    public long A01;
    public long A02;
    public C6NL A03;
    public final /* synthetic */ C116755eB A06;
    public int A00 = 0;
    public List A04 = null;
    public final C6LW A05 = new C6LW();

    public C132786Mf(C116755eB c116755eB) {
        this.A06 = c116755eB;
    }

    public void A00(int i) {
        C116755eB c116755eB;
        C132016Je c132016Je;
        if (i == 3 && (c132016Je = (c116755eB = this.A06).A09) != null && c132016Je.A0R != null) {
            C116755eB.A07(c116755eB);
        }
        Iterator it = this.A06.A0X.iterator();
        while (it.hasNext()) {
            ((C132776Me) it.next()).A00(i, false);
        }
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void Bqb(C132686Lv c132686Lv) {
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void C0Q(C6MT c6mt) {
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void C0W() {
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void CAD() {
    }

    @Override // p000X.InterfaceC56027RuY
    public void CAE(boolean z) {
        this.A06.A0j = z;
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void CEH(C6LV c6lv) {
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void CEL(C132526Lf c132526Lf) {
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void CKO() {
    }

    @Override // p000X.InterfaceC56027RuY
    public void CKc(C6K1 c6k1) {
        C116755eB c116755eB = this.A06;
        float f = c116755eB.A00;
        float f2 = c6k1.A01;
        if (f != f2) {
            c116755eB.A00 = f2;
            c116755eB.A0S.A13.CKm(f2);
        }
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void CKp(int i) {
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void CKs() {
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0036  */
    @Override // p000X.InterfaceC56027RuY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CKv(C52294Pk8 c52294Pk8) {
        EnumC51121OkR enumC51121OkR;
        C116755eB c116755eB = this.A06;
        if (c52294Pk8 instanceof Ot0) {
            int i = ((Ot0) c52294Pk8).type;
            if (i == 0) {
                enumC51121OkR = EnumC51121OkR.A0E;
            } else if (i == 1) {
                enumC51121OkR = EnumC51121OkR.A0D;
            } else if (i == 2) {
                enumC51121OkR = EnumC51121OkR.A0F;
            }
        } else {
            enumC51121OkR = null;
        }
        c52294Pk8.getCause();
        Iterator it = c116755eB.A0X.iterator();
        while (it.hasNext()) {
            ((C132776Me) it.next()).A00.Cqd(c52294Pk8, enumC51121OkR);
        }
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void CKy(C52294Pk8 c52294Pk8) {
    }

    @Override // p000X.InterfaceC56027RuY
    public void CL2(boolean z, int i) {
        C116755eB c116755eB;
        C132016Je c132016Je;
        if (i == 3 && (c132016Je = (c116755eB = this.A06).A09) != null && c132016Je.A0R != null) {
            C116755eB.A07(c116755eB);
        }
        Iterator it = this.A06.A0X.iterator();
        while (it.hasNext()) {
            ((C132776Me) it.next()).A00(i, z);
        }
    }

    @Override // p000X.InterfaceC56027RuY
    public void CLE(int i) {
        C116755eB c116755eB = this.A06;
        C132016Je c132016Je = c116755eB.A09;
        if (c132016Je != null && c132016Je.A0R != null) {
            C116755eB.A07(c116755eB);
        }
        if (c116755eB.A0V.improveLooping) {
            for (C132776Me c132776Me : c116755eB.A0X) {
                C0T6.A01("HeroServicePlayer.exolistener.onPositionDiscontinuity", 970084672);
                try {
                    C118845ii c118845ii = c132776Me.A00;
                    HeroPlayerSetting heroPlayerSetting = c118845ii.A15;
                    if (heroPlayerSetting != null && heroPlayerSetting.improveLooping && (i == 0 || i == 5)) {
                        C118845ii.A0D(c118845ii.A0B, c118845ii, new Object[]{Integer.valueOf(i), Long.valueOf(C118845ii.A01(c118845ii))}, 38);
                    }
                    C0T6.A00(-717354792);
                } catch (Throwable th) {
                    C0T6.A00(1588799247);
                    throw th;
                }
            }
        }
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void CLF(C7TR c7tr, C7TR c7tr2, int i) {
    }

    @Override // p000X.InterfaceC56027RuY
    public void CPK() {
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void CUp() {
    }

    @Override // p000X.InterfaceC56027RuY
    public /* synthetic */ void CYl() {
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:203:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC56027RuY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CaB(Timeline timeline) throws Throwable {
        C132016Je c132016Je;
        int i;
        C118845ii c118845ii;
        Handler handler;
        int i2;
        C51832P5l c51832P5l;
        C6NL c6nl;
        int i3;
        String strA01;
        LinkedList linkedList;
        QOF qofA00;
        int iA00;
        Object obj = timeline.A02() == 1 ? timeline.A0F(new C6LW(), 0, 0L).A0A : null;
        C116755eB c116755eB = this.A06;
        if (!(obj instanceof C6NL) || timeline.A0D() || (c132016Je = c116755eB.A09) == null || c132016Je.A0R == null || !c132016Je.A01()) {
            return;
        }
        C6LW c6lw = this.A05;
        timeline.A0F(c6lw, 0, 0L);
        long j = c6lw.A05;
        long j2 = j / 1000;
        long j3 = (j + c6lw.A03) / 1000;
        if (j2 == this.A02 && j3 == this.A01) {
            int i4 = this.A00 + 1;
            this.A00 = i4;
            C132076Jl c132076Jl = c116755eB.A0R;
            C0T6.A01("HeroServicePlayer.liveListener.onStaleManifestRetrieved", -1777501135);
            try {
                c118845ii = c132076Jl.A00;
                handler = c118845ii.A0B;
                i2 = 2;
                C118845ii.A0D(handler, c118845ii, new long[]{j3, i4}, 15);
                C0T6.A00(1670101271);
                C6NL c6nl2 = (C6NL) obj;
                this.A03 = c6nl2;
                c51832P5l = c116755eB.A0B;
                if (c51832P5l != null) {
                }
                c6nl = this.A03;
                if (c6nl != null) {
                }
            } catch (Throwable th) {
                th = th;
                i = 1994202797;
            }
        } else {
            this.A02 = j2;
            this.A01 = j3;
            C132076Jl c132076Jl2 = c116755eB.A0R;
            C0T6.A01("HeroServicePlayer.liveListener.onAvailableRangeChanged", -1858708305);
            try {
                c118845ii = c132076Jl2.A00;
                handler = c118845ii.A0B;
                i2 = 2;
                C118845ii.A0D(handler, c118845ii, new long[]{j3, 0}, 15);
                C0T6.A00(1579401715);
                this.A00 = 0;
                C6NL c6nl22 = (C6NL) obj;
                this.A03 = c6nl22;
                c51832P5l = c116755eB.A0B;
                if (c51832P5l != null) {
                    synchronized (c51832P5l) {
                        c51832P5l.A01 = c6nl22;
                    }
                }
                c6nl = this.A03;
                if (c6nl != null) {
                    return;
                }
                List listA09 = null;
                if (c6nl.A0R && c6nl.A0P.size() >= 1 && (iA00 = (qofA00 = C6NL.A00(c6nl, 0)).A00(i2)) != -1) {
                    List list = AbstractC93744aC.A0Q(qofA00, iA00).A0D;
                    if (!list.isEmpty()) {
                        listA09 = ((AbstractC54000QlN) list.get(0)).A09(c6nl.A0A);
                    }
                }
                List list2 = this.A04;
                if (list2 != null ? !(listA09 == null || list2.size() == listA09.size()) : listA09 != null) {
                    if (listA09.size() > c116755eB.A0V.maxNumGapsToNotify) {
                        int size = listA09.size();
                        C0T6.A01("HeroServicePlayer.liveListener.onTooManyGapsReceived", 274788467);
                        try {
                            c118845ii.A13.Cej("MANIFEST", "MANIFEST_GAPS_RECEIVED_MORE_THAN_EXPECTED", String.format("Too many gaps received for videoId %s. NumGaps: %d", c118845ii.A1J == null ? null : c118845ii.A1J.A0R.A0K, Integer.valueOf(size)));
                            i3 = -1153187239;
                            C0T6.A00(i3);
                        } catch (Throwable th2) {
                            th = th2;
                            i = -207958893;
                        }
                    } else {
                        C0T6.A01("HeroServicePlayer.liveListener.onGapsChanged", -1367465214);
                        try {
                            C118845ii.A0D(handler, c118845ii, listA09, 21);
                            i3 = 961404738;
                            C0T6.A00(i3);
                        } catch (Throwable th3) {
                            th = th3;
                            i = -1034160492;
                        }
                    }
                    this.A04 = listA09;
                    long[] jArrA04 = C6N8.A04(this.A03);
                    strA01 = C116755eB.A01(this.A03);
                    linkedList = new LinkedList();
                    if (strA01 != null) {
                        linkedList.add(strA01);
                    }
                    C6NL c6nl3 = this.A03;
                    long j4 = c6nl3.A06;
                    long j5 = c6nl3.A0A;
                    long j6 = c6nl3.A03;
                    long j7 = c6nl3.A07;
                    boolean z = c6nl3.A0V;
                    long j8 = jArrA04[0];
                    long j9 = jArrA04[1];
                    boolean z2 = c6nl3.A0Q;
                    String str = c6nl3.A0M;
                    C0T6.A01("HeroServicePlayer.liveListener.onManifestReceived", -802230226);
                    C118845ii.A0D(handler, c118845ii, new Object[]{Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6), Long.valueOf(j7), Long.valueOf(C118845ii.A01(c118845ii)), Boolean.valueOf(z), Long.valueOf(j8), Long.valueOf(j9), Boolean.valueOf(z2), linkedList, str}, 17);
                    C0T6.A00(-1046954452);
                    return;
                }
                this.A04 = listA09;
                long[] jArrA042 = C6N8.A04(this.A03);
                strA01 = C116755eB.A01(this.A03);
                linkedList = new LinkedList();
                if (strA01 != null && !"default".equals(strA01)) {
                    linkedList.add(strA01);
                }
                C6NL c6nl32 = this.A03;
                long j42 = c6nl32.A06;
                long j52 = c6nl32.A0A;
                long j62 = c6nl32.A03;
                long j72 = c6nl32.A07;
                boolean z3 = c6nl32.A0V;
                long j82 = jArrA042[0];
                long j92 = jArrA042[1];
                boolean z22 = c6nl32.A0Q;
                String str2 = c6nl32.A0M;
                C0T6.A01("HeroServicePlayer.liveListener.onManifestReceived", -802230226);
                try {
                    C118845ii.A0D(handler, c118845ii, new Object[]{Long.valueOf(j42), Long.valueOf(j52), Long.valueOf(j62), Long.valueOf(j72), Long.valueOf(C118845ii.A01(c118845ii)), Boolean.valueOf(z3), Long.valueOf(j82), Long.valueOf(j92), Boolean.valueOf(z22), linkedList, str2}, 17);
                    C0T6.A00(-1046954452);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    i = -1842547773;
                }
            } catch (Throwable th5) {
                th = th5;
                i = -1520614397;
            }
        }
        C0T6.A00(i);
        throw th;
    }

    @Override // p000X.InterfaceC56027RuY
    public void Cb6(C132656Ls c132656Ls) {
        Iterator it = this.A06.A0X.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
