package p000X;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SST extends MXT {
    public static boolean A04 = true;
    public TSo A00;
    public C57133Sfr A01;
    public InterfaceC50545OXv A02;
    public N3T A03;
    public static final C48597NBn A06 = C48597NBn.A00;
    public static final C53893Qi9 A05 = new C53893Qi9();

    public static final void A00(SYV syv, MTD mtd, SST sst, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        TSo tSo = sst.A00;
        SYW syw = SYW.A02;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        Map map = tSo.A08;
        if (map.get(syw) == null || jElapsedRealtime2 - AbstractC56225RyY.A0T(syw, map) > TimeUnit.SECONDS.toMillis(30L)) {
            AnonymousClass001.A1B(syw, jElapsedRealtime2, tSo.A08);
            Long lValueOf = Long.valueOf(jElapsedRealtime & Long.MAX_VALUE);
            Boolean boolValueOf = Boolean.valueOf(A04);
            Boolean boolA0K = AnonymousClass001.A0K();
            C57174Shw c57174Shw = new C57174Shw();
            c57174Shw.A04 = lValueOf;
            c57174Shw.A00 = syv;
            c57174Shw.A01 = boolValueOf;
            c57174Shw.A02 = boolA0K;
            c57174Shw.A03 = boolA0K;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Bitmap bitmap = mtd.A02;
            C1ZW.A02(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            SYS sys = SYS.BITMAP;
            Integer numValueOf = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            SkP skP = new SkP();
            skP.A00 = sys;
            skP.A01 = numValueOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            N3T n3t = sst.A03;
            SYT syt = SYT.LATIN;
            C57286SkK c57286SkK = new C57286SkK();
            c57286SkK.A00 = syt;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C57154Sh7 c57154Sh7 = new C57154Sh7();
            c57154Sh7.A01 = c57174Shw;
            c57154Sh7.A00 = skP;
            c57154Sh7.A02 = c57286SkK;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            TF7 tf7 = new TF7();
            tf7.A01 = n3t.A01() ? SYU.TYPE_THICK : SYU.TYPE_THIN;
            tf7.A03 = c57154Sh7;
            TSo.A02(syw, tSo, new C58387TCn(tf7, 0), TSo.A01(tSo));
        }
        Boolean boolValueOf2 = Boolean.valueOf(A04);
        N3T n3t2 = sst.A03;
        SYT syt2 = SYT.LATIN;
        C57286SkK c57286SkK2 = new C57286SkK();
        c57286SkK2.A00 = syt2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57289SkT c57289SkT = new C57289SkT();
        c57289SkT.A00 = syv;
        c57289SkT.A02 = boolValueOf2;
        c57289SkT.A01 = c57286SkK2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57113Seg c57113Seg = new C57113Seg();
        c57113Seg.A00 = sst;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        SYW syw2 = SYW.A01;
        SYZ syz = SYZ.A01;
        RunnableC59581Tso runnableC59581Tso = new RunnableC59581Tso();
        runnableC59581Tso.A02 = tSo;
        runnableC59581Tso.A01 = syw2;
        runnableC59581Tso.A04 = c57289SkT;
        runnableC59581Tso.A00 = jElapsedRealtime;
        runnableC59581Tso.A03 = c57113Seg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        syz.execute(runnableC59581Tso);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C57133Sfr c57133Sfr = sst.A01;
        int i = n3t2.A01() ? 24317 : 24306;
        int i2 = syv.zzX;
        long j2 = jCurrentTimeMillis - jElapsedRealtime;
        synchronized (c57133Sfr) {
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            AtomicLong atomicLong = c57133Sfr.A01;
            if (atomicLong.get() == -1 || jElapsedRealtime3 - atomicLong.get() > TimeUnit.MINUTES.toMillis(30L)) {
                OVM ovm = c57133Sfr.A00;
                MethodInvocation methodInvocation = new MethodInvocation();
                methodInvocation.A00 = i;
                methodInvocation.A01 = i2;
                methodInvocation.A02 = 0;
                methodInvocation.A05 = j2;
                methodInvocation.A06 = jCurrentTimeMillis;
                methodInvocation.A07 = null;
                methodInvocation.A08 = null;
                methodInvocation.A03 = 0;
                methodInvocation.A04 = -1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass416 anonymousClass416Bey = ovm.Bey(new TelemetryData(Arrays.asList(methodInvocation), 0));
                TnU tnU = new TnU();
                tnU.A01 = c57133Sfr;
                tnU.A00 = jElapsedRealtime3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass416Bey.A0A(tnU);
            }
        }
    }
}
