package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.common.dextricks.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RHV implements InterfaceC56196Rxx {
    public C132756Mc A00;
    public Rl0 A01;
    public C53414QGf A02;
    public Rl1 A03;
    public final InterfaceC55766Rp1 A04;

    public RHV(InterfaceC55766Rp1 interfaceC55766Rp1, InterfaceC55842Rqp interfaceC55842Rqp) {
        C53414QGf c53414QGf = new C53414QGf(interfaceC55842Rqp);
        RHI rhi = new RHI();
        RHY rhy = new RHY();
        this.A04 = interfaceC55766Rp1;
        this.A02 = c53414QGf;
        this.A01 = rhi;
        this.A03 = rhy;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    @Override // p000X.InterfaceC56092Rvh
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C52124Pby AL2(C6LV c6lv) {
        InterfaceC56091Rvg interfaceC56091Rvg;
        C132496Lc c132496Lc = c6lv.A03;
        AbstractC116205dI.A01(c132496Lc);
        InterfaceC55766Rp1 interfaceC55766Rp1 = this.A04;
        C53414QGf c53414QGf = this.A02;
        RHI rhi = (RHI) this.A01;
        AbstractC116205dI.A01(c132496Lc);
        QQA qqa = c132496Lc.A02;
        if (qqa == null) {
            interfaceC56091Rvg = InterfaceC56091Rvg.A00;
        } else {
            synchronized (rhi.A02) {
                if (!AbstractC57752iI.A00(qqa, rhi.A00)) {
                    rhi.A00 = qqa;
                    RH6 rh6 = new RH6();
                    Uri uri = qqa.A00;
                    String string = uri == null ? null : uri.toString();
                    boolean z = qqa.A07;
                    C52618PqP c52618PqP = new C52618PqP();
                    if (z) {
                        boolean z2 = TextUtils.isEmpty(string) ? false : true;
                        AbstractC116205dI.A05(z2);
                        c52618PqP.A00 = rh6;
                        c52618PqP.A01 = string;
                        c52618PqP.A03 = z;
                        c52618PqP.A02 = AnonymousClass001.A0w();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C4GG it = qqa.A03.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(it);
                            String strA0j = AnonymousClass001.A0j(entryA13);
                            String strA0i = AnonymousClass001.A0i(entryA13);
                            AbstractC116205dI.A01(strA0j);
                            AbstractC116205dI.A01(strA0i);
                            Map map = c52618PqP.A02;
                            synchronized (map) {
                                map.put(strA0j, strA0i);
                            }
                        }
                        QOS qos = new QOS();
                        UUID uuid = qqa.A05;
                        C53279QAg c53279QAg = RHK.A03;
                        AbstractC116205dI.A01(uuid);
                        qos.A02 = uuid;
                        AbstractC116205dI.A01(c53279QAg);
                        qos.A00 = c53279QAg;
                        qos.A03 = qqa.A08;
                        qos.A04 = qqa.A09;
                        qos.A00(C1TD.A04(qqa.A01));
                        UUID uuid2 = qos.A02;
                        C53279QAg c53279QAg2 = qos.A00;
                        HashMap map2 = qos.A06;
                        boolean z3 = qos.A03;
                        int[] iArr = qos.A05;
                        boolean z4 = qos.A04;
                        Rl1 rl1 = qos.A01;
                        RHH rhh = new RHH();
                        AbstractC116205dI.A01(uuid2);
                        AbstractC116205dI.A07(!AbstractC51151Ol2.A01.equals(uuid2), "Use C.CLEARKEY_UUID instead");
                        rhh.A0G = uuid2;
                        rhh.A09 = c53279QAg2;
                        rhh.A0A = c52618PqP;
                        rhh.A0C = map2;
                        rhh.A0H = z3;
                        rhh.A0K = iArr;
                        rhh.A0I = z4;
                        rhh.A0B = rl1;
                        rhh.A06 = new C53544QNj(rhh);
                        rhh.A07 = new C53413QGe(rhh);
                        rhh.A0D = AnonymousClass001.A0t();
                        rhh.A0F = Collections.newSetFromMap(new IdentityHashMap());
                        rhh.A0E = Collections.newSetFromMap(new IdentityHashMap());
                        rhh.A01 = 300000L;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        byte[] bArr = qqa.A0A;
                        byte[] bArrCopyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                        AbstractC116205dI.A06(rhh.A0D.isEmpty());
                        rhh.A0J = bArrCopyOf;
                        rhi.A01 = rhh;
                    }
                }
                interfaceC56091Rvg = rhi.A01;
                AbstractC116205dI.A01(interfaceC56091Rvg);
            }
        }
        Rl1 rl12 = this.A03;
        C132756Mc c132756Mc = this.A00;
        C52124Pby c52124Pby = new C52124Pby();
        c52124Pby.A03 = c6lv;
        c52124Pby.A04 = interfaceC55766Rp1;
        c52124Pby.A06 = c53414QGf;
        c52124Pby.A05 = interfaceC56091Rvg;
        c52124Pby.A07 = rl12;
        c52124Pby.A00 = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
        c52124Pby.A02 = c132756Mc;
        c52124Pby.A08 = true;
        c52124Pby.A01 = -9223372036854775807L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52124Pby;
    }

    @Override // p000X.InterfaceC56092Rvh
    public /* synthetic */ void ASu(boolean z) {
    }

    @Override // p000X.InterfaceC56092Rvh
    public /* synthetic */ void ASv(int i) {
    }

    @Override // p000X.InterfaceC56092Rvh
    public /* bridge */ /* synthetic */ void CyZ(Rl0 rl0) {
        AbstractC116205dI.A03(rl0, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.A01 = rl0;
    }

    @Override // p000X.InterfaceC56092Rvh
    public /* bridge */ /* synthetic */ void D0w(Rl1 rl1) {
        AbstractC116205dI.A03(rl1, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.A03 = rl1;
    }

    @Override // p000X.InterfaceC56092Rvh
    public /* synthetic */ void D50(InterfaceC56086Rvb interfaceC56086Rvb) {
    }
}
