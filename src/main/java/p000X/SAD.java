package p000X;

import android.net.NetworkInfo;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.fury.context.ReqContext;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.File;
import java.io.IOException;
import java.util.Set;

/* loaded from: classes11.dex */
public final class SAD extends AbstractC88424Ab implements C4FV {
    public Handler A00;
    public C4EB A01;
    public C4EB A02;
    public C49Y A03;
    public C49Y A04;
    public SAE A05;
    public TsI A06;
    public C59166TjU A07;
    public C1GO A08;
    public C59202lr A09;
    public InterfaceC879947z A0A;
    public FbDataConnectionManager A0B;
    public C4EN A0C;
    public C56912gl A0D;
    public FbNetworkManager A0E;
    public C0Js A0F;
    public NNS A0G;
    public QuickPerformanceLogger A0H;
    public Integer A0I;
    public Set A0J;
    public boolean A0K;
    public String A0L;

    private void A00() {
        String str;
        C58574TVu c58574TVu;
        FbNetworkManager fbNetworkManager = this.A0E;
        if (fbNetworkManager != null) {
            Integer numA00 = AbstractC57452SnY.A00(fbNetworkManager.A0A());
            Integer num = this.A0I;
            C59202lr c59202lr = this.A09;
            String str2 = this.A0L;
            if (numA00 == num && ((num == C0RG.A0C && C70483Lf.A00(c59202lr).equals(str2)) || num == C0RG.A01 || num == C0RG.A00)) {
                return;
            }
            this.A0I = numA00;
            Integer num2 = C0RG.A0C;
            if (numA00 == num2) {
                NetworkInfo networkInfoA0A = fbNetworkManager.A0A();
                subtype = networkInfoA0A != null ? networkInfoA0A.getSubtype() : 0;
                this.A0L = C70483Lf.A00(c59202lr);
            }
            long jNow = this.A0F.now();
            Integer num3 = this.A0I;
            String strA00 = num3 == num2 ? AbstractC112905Ra.A00(subtype) : null;
            if (this.A0K) {
                SAE sae = this.A05;
                Long lValueOf = Long.valueOf(jNow);
                switch (num3.intValue()) {
                    case 1:
                        str = "WIFI";
                        break;
                    case 2:
                        str = "CELLULAR";
                        break;
                    case 3:
                        str = "OTHER";
                        break;
                    case 4:
                        str = "UNINITIALIZED";
                        break;
                    default:
                        str = "NOCONN";
                        break;
                }
                synchronized (sae) {
                    if (!sae.A0H.isEmpty() && (c58574TVu = sae.A02) != null) {
                        C57274Sk7 c57274Sk7 = c58574TVu.A04;
                        C58439TFm c58439TFm = new C58439TFm();
                        c58439TFm.A00 = lValueOf;
                        c58439TFm.A02 = str;
                        c58439TFm.A01 = strA00;
                        c57274Sk7.A06.A0E.post(new RunnableC59640TuW(c58439TFm, c57274Sk7));
                    }
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.SAD) */
    public static synchronized void A01(SAD sad) {
        synchronized (sad) {
            FbNetworkManager fbNetworkManager = sad.A0E;
            if (fbNetworkManager != null && C86133zg.A04.A03.get()) {
                AbstractC57452SnY.A00(fbNetworkManager.A0A());
                sad.A00();
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.SAD) */
    public static synchronized void A02(SAD sad, EnumC57652i8 enumC57652i8) {
        C58574TVu c58574TVu;
        synchronized (sad) {
            long jNow = sad.A0F.now();
            if (sad.A0K) {
                SAE sae = sad.A05;
                Long lValueOf = Long.valueOf(jNow);
                String strName = enumC57652i8.name();
                synchronized (sae) {
                    if (!sae.A0H.isEmpty() && (c58574TVu = sae.A02) != null) {
                        C57273Sk6 c57273Sk6 = c58574TVu.A03;
                        C58430TFb c58430TFb = new C58430TFb();
                        c58430TFb.A00 = lValueOf;
                        c58430TFb.A01 = strName;
                        c57273Sk6.A05.A0E.post(new TuV(c58430TFb, c57273Sk6));
                    }
                }
            }
        }
    }

    @Override // p000X.C4FV
    public synchronized boolean Bc6(File file) {
        String absolutePath;
        if (file == null) {
            return false;
        }
        Set set = this.A0J;
        try {
            absolutePath = file.getCanonicalPath();
        } catch (IOException unused) {
            absolutePath = file.getAbsolutePath();
        }
        return set.contains(absolutePath);
    }

    @Override // p000X.C4FV
    public synchronized void DBy(File file) {
        String absolutePath;
        String absolutePath2;
        if (file == null) {
            C70483Lf.A01(this.A0H, "NullExtraDataFile", "Failed to start trace");
            C18960nH.A0E("TransientNetworkDataCollector", "Data file is null! not starting data collection!");
        } else {
            try {
                this.A05.A08(file);
                FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
                Set set = this.A0J;
                if (set.isEmpty()) {
                    C4EB c4ebA02 = this.A02;
                    if (c4ebA02 == null) {
                        C1Dq c1Dq = new C1Dq((C4DX) this.A04);
                        c1Dq.A05(new EG5(fbUserSessionA06, this, 0), AnonymousClass000.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS));
                        c1Dq.A04(this.A00);
                        c4ebA02 = c1Dq.A02();
                        this.A02 = c4ebA02;
                    }
                    c4ebA02.Cm1();
                    C4EB c4ebA022 = this.A01;
                    if (c4ebA022 == null) {
                        C1Dq c1Dq2 = new C1Dq((C4DX) this.A04);
                        c1Dq2.A05(new C59164TjS(this, 0), C18M.A00(352));
                        c1Dq2.A04(this.A00);
                        c4ebA022 = c1Dq2.A02();
                        this.A01 = c4ebA022;
                    }
                    c4ebA022.Cm1();
                    InterfaceC879947z c58818TdC = this.A0A;
                    if (c58818TdC == null) {
                        c58818TdC = new C58818TdC(fbUserSessionA06, this);
                        this.A0A = c58818TdC;
                    }
                    C59202lr c59202lr = this.A09;
                    Set set2 = c59202lr.A0B;
                    synchronized (set2) {
                        set2.add(c58818TdC);
                    }
                    C49Y c49y = this.A03;
                    Handler handler = this.A00;
                    FbNetworkManager fbNetworkManager = this.A0E;
                    SAE sae = this.A05;
                    synchronized (sae) {
                    }
                    C0Js c0Js = this.A0F;
                    boolean z = this.A0K;
                    this.A07 = new C59166TjU(handler, c49y, sae, this, fbNetworkManager, c0Js, z);
                    this.A06 = new TsI(sae, this, c59202lr, fbNetworkManager, c0Js, z);
                    C00z.A00();
                    if (TraceEvents.isEnabled(C00z.A04)) {
                        if (this.A0C == null) {
                            this.A0C = new C58831TdP(this);
                        }
                        this.A0D.A00().A0T(this.A0C);
                    }
                }
                this.A0I = C0RG.A0Y;
                this.A0L = null;
                A02(this, this.A0B.A04());
                A00();
                try {
                    absolutePath = file.getCanonicalPath();
                } catch (IOException unused) {
                    absolutePath = file.getAbsolutePath();
                }
                String str = this.A08.A01;
                if (this.A0K) {
                    this.A05.A0B.put(absolutePath, str);
                }
                C59166TjU c59166TjU = this.A07;
                if (c59166TjU != null && c59166TjU.A02 != null) {
                    ReqContext reqContextA04 = C03H.A04("TransientNetworkDataCollector", 0);
                    try {
                        C59166TjU c59166TjU2 = this.A07;
                        C59166TjU.A00(c59166TjU2, c59166TjU2.A02.A08());
                        if (reqContextA04 != null) {
                            reqContextA04.close();
                        }
                    } catch (Throwable th) {
                        if (reqContextA04 == null) {
                            throw th;
                        }
                        try {
                            reqContextA04.close();
                            throw th;
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            throw th;
                        }
                    }
                }
                try {
                    absolutePath2 = file.getCanonicalPath();
                } catch (IOException unused2) {
                    absolutePath2 = file.getAbsolutePath();
                }
                set.add(absolutePath2);
            } catch (Throwable th3) {
            }
        }
    }

    @Override // p000X.C4FV
    public synchronized void DDF(File file) {
        String absolutePath;
        String absolutePath2;
        String absolutePath3;
        if (file != null) {
            Set set = this.A0J;
            try {
                absolutePath = file.getCanonicalPath();
            } catch (IOException unused) {
                absolutePath = file.getAbsolutePath();
            }
            if (set.contains(absolutePath)) {
                try {
                    absolutePath3 = file.getCanonicalPath();
                } catch (IOException unused2) {
                    absolutePath3 = file.getAbsolutePath();
                }
                set.remove(absolutePath3);
                if (set.isEmpty()) {
                    C4EB c4eb = this.A02;
                    if (c4eb != null) {
                        c4eb.DGl();
                    }
                    C4EB c4eb2 = this.A01;
                    if (c4eb2 != null) {
                        c4eb2.DGl();
                    }
                    InterfaceC879947z interfaceC879947z = this.A0A;
                    if (interfaceC879947z != null) {
                        Set set2 = this.A09.A0B;
                        synchronized (set2) {
                            set2.remove(interfaceC879947z);
                        }
                    }
                    C59166TjU c59166TjU = this.A07;
                    if (c59166TjU != null) {
                        c59166TjU.A01.DGl();
                        this.A07 = null;
                    }
                    TsI tsI = this.A06;
                    if (tsI != null) {
                        tsI.close();
                        this.A06 = null;
                    }
                    if (this.A0C != null) {
                        C56982gs c56982gsA00 = this.A0D.A00();
                        c56982gsA00.A0I.remove(this.A0C);
                    }
                }
                this.A05.A09(file);
                synchronized (this.A05) {
                }
            } else {
                try {
                    absolutePath2 = file.getCanonicalPath();
                } catch (IOException unused3) {
                    absolutePath2 = file.getAbsolutePath();
                }
                C70483Lf.A01(this.A0H, "MismatchedTraceEndFile", absolutePath2);
                C18960nH.A0N("TransientNetworkDataCollector", "No-Op: No active tracing record found for %s!", file);
            }
        } else {
            C70483Lf.A01(this.A0H, "NullExtraDataFile", "Failed to start trace");
            C18960nH.A0E("TransientNetworkDataCollector", "Null extraDataFile!");
        }
    }
}
