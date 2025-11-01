package com.facebook.bugreporter.imageannotation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC165637oT;
import p000X.AbstractC22351AkC;
import p000X.AbstractC23750vr;
import p000X.AbstractC26051CPu;
import p000X.AbstractC36434HSp;
import p000X.AbstractC36435HSq;
import p000X.AbstractC56225RyY;
import p000X.AbstractC57061SdE;
import p000X.AbstractC57107Sdy;
import p000X.AbstractC57783Sv5;
import p000X.AbstractC81593qX;
import p000X.AbstractC93944aY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass416;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0DX;
import p000X.C0Es;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C19p;
import p000X.C1ZW;
import p000X.C1a4;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C32521aA;
import p000X.C32541aD;
import p000X.C32571aG;
import p000X.C37216HkY;
import p000X.C41681s6;
import p000X.C41791Jne;
import p000X.C41O;
import p000X.C43769Kkr;
import p000X.C43772Kku;
import p000X.C47867Mpc;
import p000X.C48647NEh;
import p000X.C49904O3h;
import p000X.C49906O3o;
import p000X.C55321RfK;
import p000X.C56357S3a;
import p000X.C56484S9w;
import p000X.C56485S9x;
import p000X.C56486S9y;
import p000X.C56695SRy;
import p000X.C57106Sdx;
import p000X.C57132Sfq;
import p000X.C57154Sh7;
import p000X.C57193SiP;
import p000X.C57207Sip;
import p000X.C57286SkK;
import p000X.C58387TCn;
import p000X.C58407TDm;
import p000X.C58425TEt;
import p000X.C58986TgH;
import p000X.C59389TnV;
import p000X.C83;
import p000X.C93914aV;
import p000X.C93934aX;
import p000X.CallableC59787Txe;
import p000X.CallableC59792Txk;
import p000X.D29;
import p000X.DBA;
import p000X.EnumC41571rt;
import p000X.HZR;
import p000X.InterfaceC60212UDr;
import p000X.JRJ;
import p000X.KEB;
import p000X.MMJ;
import p000X.MTD;
import p000X.MXT;
import p000X.N3T;
import p000X.O66;
import p000X.RunnableC59579Tsm;
import p000X.SHW;
import p000X.SSR;
import p000X.SST;
import p000X.SUD;
import p000X.SYP;
import p000X.SYQ;
import p000X.SYR;
import p000X.SYT;
import p000X.SYU;
import p000X.SYW;
import p000X.SYZ;
import p000X.Sfu;
import p000X.T8F;
import p000X.T9t;
import p000X.TDp;
import p000X.TF7;
import p000X.TKB;
import p000X.TS2;
import p000X.TSo;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class BugReportImageAnnotationFragment extends BaseMigBottomSheetDialogFragment {
    public C57207Sip A00;
    public C56357S3a A01;
    public JRJ A02;
    public Uri A03;
    public final PrivacyContext A04;

    public BugReportImageAnnotationFragment() {
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
        this.A04 = privacyContextNewPrivacyContextWithTransportKeyNative;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public View A1R() throws Resources.NotFoundException {
        List listA0t;
        List listA0t2;
        float f;
        EnumC41571rt enumC41571rt;
        float f2;
        SHW shw;
        TDp tDp;
        MMJ mmj;
        AnonymousClass416 anonymousClass416;
        Object c0ak;
        Context contextRequireContext = requireContext();
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        LithoView lithoView = new LithoView(contextRequireContext);
        C41681s6 c41681s6 = lithoView.A0A;
        C24750yX.A0C(c41681s6);
        MigColorScheme migColorSchemeA1U = A1U();
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2c(true);
        c93934aXA05.A2T(migColorSchemeA1U);
        c93934aXA05.A2S(2132019473);
        c93934aXA05.A2b(true);
        c93934aXA05.A2V(new C58986TgH(this, 0));
        c93934aXA05.A2a(false);
        c93934aXA05.A2Z(false);
        String string = requireContext().getResources().getString(2132019472);
        C24750yX.A0C(string);
        int i = AbstractC93944aY.A00;
        DBA dba = new DBA(string);
        dba.A03 = string;
        dba.A0B(migColorSchemeA1U);
        dba.A0A(new KEB(this, 0));
        dba.A05 = true;
        c93934aXA05.A2W(dba.A09());
        lithoView.A10(c93934aXA05.A2N());
        linearLayout.addView(lithoView, -1, -2);
        C57207Sip c57207Sip = new C57207Sip();
        c57207Sip.A00 = contextRequireContext;
        c57207Sip.A06 = C273318u.A01(contextRequireContext, 65552);
        C57106Sdx c57106Sdx = new C57106Sdx();
        C273418w c273418wA01 = C273318u.A01(contextRequireContext, 65552);
        try {
            FbUserSession fbUserSession = C19p.A07;
            C24750yX.A0G(C273418w.A04(c273418wA01), 0);
            if (!AbstractC57783Sv5.A00 || !AbstractC57783Sv5.A00()) {
                try {
                    Context context = contextRequireContext;
                    synchronized (TS2.A02) {
                        C1ZW.A09(AnonymousClass001.A1T(TS2.A01), "MlKitContext is already initialized");
                        TS2 ts2 = new TS2();
                        TS2.A01 = ts2;
                        Context applicationContext = contextRequireContext.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = C1a4.A00(MlKitComponentDiscoveryService.class, context).iterator();
                        while (it.hasNext()) {
                            arrayListA0t.add(new C32521aA(AnonymousClass001.A0h(it)));
                        }
                        Executor executor = C41O.A00;
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        arrayListA0t2.addAll(arrayListA0t);
                        arrayListA0t3.add(C32541aD.A00(Context.class, context, new Class[0]));
                        arrayListA0t3.add(C32541aD.A00(TS2.class, ts2, new Class[0]));
                        C32571aG c32571aG = new C32571aG(arrayListA0t2, arrayListA0t3, executor);
                        ts2.A00 = c32571aG;
                        c32571aG.A06(true);
                    }
                    AbstractC57783Sv5.A00 = true;
                    c0ak = C0Es.A00;
                } catch (Throwable th) {
                    c0ak = new C0AK(th);
                }
                Throwable thA00 = C0AW.A00(c0ak);
                if (thA00 != null) {
                    C18960nH.A0Q("MLKitInitializer", thA00, "MlKit initializer failed");
                }
                AbstractC57783Sv5.A00();
            }
            N3T n3t = N3T.A01;
            Sfu sfu = (Sfu) TS2.A00().A01(Sfu.class);
            SST sst = (SST) sfu.A01.A01(n3t);
            Executor executor2 = (Executor) sfu.A00.A00.get();
            TSo tSoA00 = T8F.A00(n3t.A00());
            O66 o66 = new O66();
            o66.A04 = new AtomicBoolean(false);
            o66.A02 = sst;
            C47867Mpc c47867Mpc = new C47867Mpc();
            o66.A00 = c47867Mpc;
            o66.A03 = executor2;
            ((MXT) sst).A02.incrementAndGet();
            AnonymousClass416 anonymousClass416A01 = sst.A01(c47867Mpc.A00, CallableC59792Txk.A00, executor2);
            anonymousClass416A01.A0B(C49904O3h.A00, C41O.A00);
            o66.A01 = anonymousClass416A01;
            TF7 tf7 = new TF7();
            tf7.A01 = n3t.A01() ? SYU.TYPE_THICK : SYU.TYPE_THIN;
            SYT syt = SYT.LATIN;
            C57286SkK c57286SkK = new C57286SkK();
            c57286SkK.A00 = syt;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C57154Sh7 c57154Sh7 = new C57154Sh7();
            c57154Sh7.A01 = null;
            c57154Sh7.A00 = null;
            c57154Sh7.A02 = c57286SkK;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tf7.A03 = c57154Sh7;
            TSo.A02(SYW.A03, tSoA00, new C58387TCn(tf7, 1), TSo.A01(tSoA00));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c57106Sdx.A00 = o66;
        } catch (Throwable unused) {
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c57207Sip.A05 = c57106Sdx;
        c57207Sip.A04 = SUD.A03;
        c57207Sip.A01 = AbstractC36435HSq.A0W();
        c57207Sip.A02 = new PointF(0.0f, 0.0f);
        SUD sud = SUD.A02;
        Set setA06 = AbstractC23750vr.A06(sud);
        if (c57106Sdx.A00 != null) {
            setA06.add(SUD.A04);
        }
        c57207Sip.A09 = setA06;
        c57207Sip.A07 = AnonymousClass001.A0t();
        c57207Sip.A08 = AnonymousClass001.A0t();
        c57207Sip.A03 = new GestureDetector(contextRequireContext, new C37216HkY(c57207Sip, 0));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c57207Sip;
        T9t t9t = new T9t(this);
        C56357S3a c56357S3a = new C56357S3a(contextRequireContext, null);
        c56357S3a.A06 = AnonymousClass001.A0S();
        c56357S3a.A07 = AnonymousClass001.A0t();
        c56357S3a.A03 = AbstractC36435HSq.A0T();
        c56357S3a.A02 = AbstractC36435HSq.A0T();
        c56357S3a.A08 = true;
        c56357S3a.A04 = t9t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c56357S3a;
        linearLayout.addView(c56357S3a, -1, -2);
        Uri uri = this.A03;
        if (uri != null) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(uri.getPath());
            C24750yX.A0F(bitmapDecodeFile);
            C57207Sip c57207Sip2 = this.A00;
            boolean zContains = c57207Sip2 != null ? c57207Sip2.A09.contains(sud) : false;
            C57207Sip c57207Sip3 = this.A00;
            if (c57207Sip3 == null || (listA0t = c57207Sip3.A07) == null) {
                listA0t = AnonymousClass001.A0t();
            }
            boolean zContains2 = c57207Sip3 != null ? c57207Sip3.A09.contains(sud) : false;
            C57207Sip c57207Sip4 = this.A00;
            if (c57207Sip4 == null || (listA0t2 = c57207Sip4.A08) == null) {
                listA0t2 = AnonymousClass001.A0t();
            }
            AbstractC165637oT.A11(0, bitmapDecodeFile, listA0t, listA0t2);
            int width = bitmapDecodeFile.getWidth();
            int height = bitmapDecodeFile.getHeight();
            synchronized (c56357S3a.A06) {
                c56357S3a.A01 = width;
                c56357S3a.A00 = height;
                c56357S3a.A08 = true;
            }
            c56357S3a.postInvalidate();
            EnumC41571rt enumC41571rt2 = EnumC41571rt.A07;
            int i2 = enumC41571rt2.lightModeFallBackColorInt;
            HZR hzr = new HZR(bitmapDecodeFile);
            hzr.A00 = 24;
            hzr.A01 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
            hzr.A02 = -1;
            hzr.A05.clear();
            C41791Jne c41791Jne = hzr.A00().A01;
            if (c41791Jne != null) {
                i2 = c41791Jne.A05;
            }
            if ((((i2 >> 16) & 255) * 0.299d) + (((i2 >> 8) & 255) * 0.587d) + ((i2 & 255) * 0.114d) > 186.0d) {
                EnumC41571rt enumC41571rt3 = EnumC41571rt.A04;
                f = 2.0f;
                enumC41571rt = EnumC41571rt.A0z;
                f2 = 5.0f;
                shw = new SHW();
                shw.A03 = enumC41571rt3;
                shw.A04 = enumC41571rt3;
            } else {
                f = 2.0f;
                enumC41571rt = EnumC41571rt.A0z;
                f2 = 5.0f;
                shw = new SHW();
                shw.A03 = enumC41571rt2;
                shw.A04 = enumC41571rt2;
            }
            shw.A01 = f;
            shw.A02 = enumC41571rt;
            shw.A00 = f2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c56357S3a.A05 = shw;
            synchronized (c56357S3a.A06) {
                c56357S3a.A07.clear();
            }
            c56357S3a.postInvalidate();
            C56484S9w c56484S9w = new C56484S9w();
            ((AbstractC57107Sdy) c56484S9w).A00 = c56357S3a;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c56484S9w.A00 = bitmapDecodeFile;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c56357S3a.A02(c56484S9w);
            if (zContains2) {
                SHW shw2 = c56357S3a.A05;
                if (shw2 != null) {
                    C56486S9y c56486S9y = new C56486S9y();
                    ((AbstractC57107Sdy) c56486S9y).A00 = c56357S3a;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c56486S9y.A05 = listA0t2;
                    c56486S9y.A04 = shw2;
                    c56486S9y.A00 = AbstractC81593qX.A00(f);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c56357S3a.A01, c56357S3a.A00, Bitmap.Config.ARGB_8888);
                    C24750yX.A0C(bitmapCreateBitmap);
                    c56486S9y.A01 = bitmapCreateBitmap;
                    c56486S9y.A02 = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    AbstractC36435HSq.A1Q(paint);
                    paint.setStrokeWidth(AbstractC81593qX.A00(shw2.A01));
                    paint.setColor(shw2.A03.lightModeFallBackColorInt);
                    c56486S9y.A03 = paint;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c56357S3a.A02(c56486S9y);
                    T9t t9t2 = c56357S3a.A04;
                    if (t9t2 != null) {
                        C55321RfK c55321RfK = new C55321RfK(c56357S3a, 7);
                        C57207Sip c57207Sip5 = t9t2.A00.A00;
                        if (c57207Sip5 != null) {
                            C43769Kkr c43769Kkr = new C43769Kkr(c55321RfK, 18);
                            FbUserSession fbUserSessionA04 = C273418w.A04(c57207Sip5.A06);
                            C57106Sdx c57106Sdx2 = c57207Sip5.A05;
                            C43772Kku c43772Kku = new C43772Kku(48, c57207Sip5, c43769Kkr);
                            C24750yX.A0G(fbUserSessionA04, 0);
                            if (c57106Sdx2.A00 != null) {
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                MTD mtd = new MTD();
                                mtd.A02 = bitmapDecodeFile;
                                mtd.A00 = bitmapDecodeFile.getWidth();
                                mtd.A01 = bitmapDecodeFile.getHeight();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                int height2 = bitmapDecodeFile.getHeight();
                                int width2 = bitmapDecodeFile.getWidth();
                                int allocationByteCount = bitmapDecodeFile.getAllocationByteCount();
                                synchronized (AbstractC57061SdE.class) {
                                    C56695SRy c56695SRy = new C56695SRy();
                                    c56695SRy.A01 = "vision-common";
                                    c56695SRy.A02 = true;
                                    c56695SRy.A00 = 1;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    SSR ssr = AbstractC57061SdE.A00;
                                    if (ssr == null) {
                                        ssr = new SSR();
                                        AbstractC57061SdE.A00 = ssr;
                                    }
                                    tDp = (TDp) ssr.A01(c56695SRy);
                                }
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                SYR syr = SYR.A01;
                                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                Map map = tDp.A08;
                                if (map.get(syr) == null || jElapsedRealtime3 - AbstractC56225RyY.A0T(syr, map) > TimeUnit.SECONDS.toMillis(30L)) {
                                    AnonymousClass001.A1B(syr, jElapsedRealtime3, map);
                                    SYP syp = SYP.BITMAP;
                                    SYQ syq = SYQ.BITMAP;
                                    Integer numValueOf = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
                                    Integer numValueOf2 = Integer.valueOf(height2 & Integer.MAX_VALUE);
                                    Integer numValueOf3 = Integer.valueOf(width2 & Integer.MAX_VALUE);
                                    Long lValueOf = Long.valueOf(jElapsedRealtime2 & Long.MAX_VALUE);
                                    C57193SiP c57193SiP = new C57193SiP();
                                    c57193SiP.A06 = lValueOf;
                                    c57193SiP.A01 = syq;
                                    c57193SiP.A00 = syp;
                                    c57193SiP.A02 = numValueOf;
                                    c57193SiP.A03 = numValueOf3;
                                    c57193SiP.A04 = numValueOf2;
                                    c57193SiP.A05 = 0;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C58425TEt c58425TEt = new C58425TEt();
                                    c58425TEt.A00 = c57193SiP;
                                    C57132Sfq c57132Sfq = new C57132Sfq();
                                    c57132Sfq.A01 = new C58407TDm();
                                    c57132Sfq.A00 = c58425TEt;
                                    TKB.A00();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    AnonymousClass416 anonymousClass4162 = tDp.A02;
                                    String strA00 = anonymousClass4162.A0F() ? (String) anonymousClass4162.A05() : C48647NEh.A01.A00(tDp.A07);
                                    SYZ syz = SYZ.A01;
                                    RunnableC59579Tsm runnableC59579Tsm = new RunnableC59579Tsm();
                                    runnableC59579Tsm.A01 = tDp;
                                    runnableC59579Tsm.A02 = c57132Sfq;
                                    runnableC59579Tsm.A00 = syr;
                                    runnableC59579Tsm.A03 = strA00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    syz.execute(runnableC59579Tsm);
                                }
                                InterfaceC60212UDr interfaceC60212UDr = c57106Sdx2.A00;
                                if (interfaceC60212UDr != null) {
                                    O66 o662 = (O66) interfaceC60212UDr;
                                    synchronized (o662) {
                                        if (o662.A04.get()) {
                                            mmj = new MMJ("This detector is already closed!", 14);
                                            anonymousClass416 = new AnonymousClass416();
                                        } else if (mtd.A00 < 32 || mtd.A01 < 32) {
                                            mmj = new MMJ("InputImage width and height should be at least 32!", 3);
                                            anonymousClass416 = new AnonymousClass416();
                                        } else {
                                            SST sst2 = o662.A02;
                                            Executor executor3 = o662.A03;
                                            CallableC59787Txe callableC59787Txe = new CallableC59787Txe();
                                            callableC59787Txe.A01 = o662;
                                            callableC59787Txe.A00 = mtd;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            anonymousClass416 = sst2.A01(o662.A00.A00, callableC59787Txe, executor3);
                                        }
                                        anonymousClass416.A0C(mmj);
                                    }
                                    anonymousClass416.A03(new C49906O3o(new C43769Kkr(c43772Kku, 19), 0), C41O.A00);
                                    anonymousClass416.A0A(C59389TnV.A00);
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O("options");
                throw C0RU.createAndThrow();
            }
            if (zContains) {
                SHW shw3 = c56357S3a.A05;
                if (shw3 != null) {
                    C56485S9x c56485S9x = new C56485S9x();
                    ((AbstractC57107Sdy) c56485S9x).A00 = c56357S3a;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c56485S9x.A04 = listA0t;
                    c56485S9x.A03 = shw3;
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(c56357S3a.A01, c56357S3a.A00, Bitmap.Config.ARGB_8888);
                    C24750yX.A0C(bitmapCreateBitmap2);
                    c56485S9x.A00 = bitmapCreateBitmap2;
                    c56485S9x.A01 = new Canvas(bitmapCreateBitmap2);
                    Paint paint2 = new Paint();
                    paint2.setAntiAlias(true);
                    AbstractC36435HSq.A1Q(paint2);
                    paint2.setStrokeWidth(AbstractC81593qX.A00(shw3.A00));
                    paint2.setColor(shw3.A02.lightModeFallBackColorInt);
                    c56485S9x.A02 = paint2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c56357S3a.A02(c56485S9x);
                }
                C24750yX.A0O("options");
                throw C0RU.createAndThrow();
            }
        }
        D29.A00(this.A04, AbstractC36434HSp.A00(356), AbstractC22351AkC.A00(197), "impression_annotation_view");
        A1V();
        A1V().A0O = false;
        return linearLayout;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C83();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1660415614);
        super.onCreate(bundle);
        this.A03 = (Uri) requireArguments().getParcelable(AbstractC36434HSp.A00(279));
        C0DX.A08(-805201454, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1381733377);
        super.onDestroy();
        this.A02 = null;
        C0DX.A08(861472353, iA02);
    }
}
