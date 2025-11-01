package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.facebook.advancedcryptotransport.backgroundsync.daemon.BackgroundSyncDaemon;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.RecentTabsActivity;
import com.facebook.browser.lite.crossapp.BrowserMobileConfigFactory;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R;
import com.fbpay.w3c.CardDetails;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.C0424R;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class L72 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2628$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L72(Object obj, int i) {
        super(0);
        this.f2628$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:298:0x0011 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0069 A[PHI: r0
      0x0069: PHI (r0v205 java.lang.Object) = (r0v183 java.lang.Object), (r0v206 java.lang.Object) binds: [B:313:0x0060, B:297:0x000f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws PackageManager.NameNotFoundException {
        Function0 function0;
        NGS ngs;
        boolean z;
        C46099LqA c46099LqA;
        String str;
        String str2;
        Context context;
        int i;
        Bundle bundleA0G;
        C77933ji c77933ji;
        PackageInfo packageInfo;
        Object objAnO;
        switch (this.f2628$t) {
            case 0:
                return ((HTZ) this.A00).AnO(45);
            case 1:
                objAnO = ((HTZ) this.A00).AnO(41);
                if (objAnO == null) {
                    throw AnonymousClass001.A0L("Server should have ensured that the Tooltip Container always has on-visibility-update.");
                }
            case 2:
                return Boolean.valueOf(((AnonymousClass223) this.A00).A07());
            case 3:
                InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) this.A00).A06();
                C1DO c1do = C1DO.A07;
                C24750yX.A0D(c1do);
                return Boolean.valueOf(C18N.A1V(c1do, interfaceC90164IoA06, 36315726618044476L));
            case 4:
                InterfaceC90164Io interfaceC90164IoA062 = ((AnonymousClass223) this.A00).A06();
                C1DO c1do2 = C1DO.A07;
                C24750yX.A0D(c1do2);
                return Boolean.valueOf(C18N.A1V(c1do2, interfaceC90164IoA062, 36315726618110013L));
            case 5:
                InterfaceC90164Io interfaceC90164IoA063 = ((AnonymousClass223) this.A00).A06();
                C1DO c1do3 = C1DO.A07;
                C24750yX.A0D(c1do3);
                return Boolean.valueOf(C18N.A1V(c1do3, interfaceC90164IoA063, 36315726618306624L));
            case 6:
                InterfaceC90164Io interfaceC90164IoA064 = ((AnonymousClass223) this.A00).A06();
                C1DO c1do4 = C1DO.A07;
                C24750yX.A0D(c1do4);
                return Boolean.valueOf(C18N.A1V(c1do4, interfaceC90164IoA064, 36315726618241087L));
            case 7:
                InterfaceC90164Io interfaceC90164IoA065 = ((AnonymousClass223) this.A00).A06();
                C1DO c1do5 = C1DO.A07;
                C24750yX.A0D(c1do5);
                return Integer.valueOf((int) C18N.A0A(c1do5, interfaceC90164IoA065, 36597201595272919L));
            case 8:
                InterfaceC90164Io interfaceC90164IoA066 = ((AnonymousClass223) this.A00).A06();
                C1DO c1do6 = C1DO.A07;
                C24750yX.A0D(c1do6);
                return Integer.valueOf((int) C18N.A0A(c1do6, interfaceC90164IoA066, 36597201595338456L));
            case 9:
                ((BackgroundSyncDaemon.CompleteLogoutCallback) this.A00).completeLogout();
                return C0Es.A00;
            case 10:
                return Boolean.valueOf(((C4JX) ((C273418w) this.A00).A00.get()).Ani().length() > 0);
            case 11:
                FbUserSession fbUserSession = C19p.A07;
                return C273418w.A04((C273418w) this.A00);
            case 12:
                C48997Nei c48997Nei = (C48997Nei) this.A00;
                MUA mua = c48997Nei.A00;
                return new C48129MuH(mua.A02, c48997Nei, mua.A03, mua.A00);
            case 13:
                C114185Xm c114185Xm = (C114185Xm) this.A00;
                InterfaceC17960lN interfaceC17960lN = c114185Xm.A03;
                long jNow = interfaceC17960lN.now();
                try {
                    packageInfo = c114185Xm.A02.getPackageInfo("com.google.android.art", Build.VERSION.SDK_INT >= 29 ? Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING : 0);
                } catch (PackageManager.NameNotFoundException unused) {
                    packageInfo = null;
                }
                c114185Xm.A00 = interfaceC17960lN.now() - jNow;
                return Long.valueOf(packageInfo == null ? -1L : packageInfo.getLongVersionCode());
            case 14:
                return ((C056302e) C273418w.A0D(((C34002Fzp) this.A00).A00)).A00("ALTERNATE_PERSONA_PREFS_KEY");
            case 15:
                C271818c c271818c = new C271818c(16385);
                Context contextA00 = FbInjector.A00();
                C24750yX.A0G(contextA00, 0);
                C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
                C16390h0 c16390h0A012 = C16320gt.A01(contextA00);
                if (c16390h0A01.A3Q || c16390h0A012.A4c) {
                    Object obj = c271818c.get();
                    Preconditions.checkNotNull(obj);
                    c77933ji = (C77933ji) obj;
                } else {
                    c77933ji = null;
                }
                AbstractC056702i.A00();
                C273819b c273819b = new C273819b();
                c273819b.A05 = 4;
                c273819b.A02 = 20;
                c273819b.A04 = 15;
                c273819b.A00 = 10;
                c273819b.A07 = c77933ji;
                c273819b.A08 = true;
                c273819b.A03 = c16390h0A01.A0O;
                c273819b.A01 = c16390h0A01.A0N;
                c273819b.A06 = c16390h0A01.A1t;
                c273819b.A0B = c16390h0A01.A5Q;
                c273819b.A0A = c16390h0A012.A5P;
                c273819b.A0C = c16390h0A012.A6Q;
                c273819b.A0F = c16390h0A012.ABA;
                boolean z2 = c16390h0A012.AAz;
                c273819b.A0E = z2;
                c273819b.A0D = c16390h0A012.A8g;
                c273819b.A00 = c16390h0A012.A0R;
                c273819b.A05 = c16390h0A012.A1l;
                c273819b.A02 = c16390h0A012.A1O;
                c273819b.A09 = c16390h0A012.A3z;
                Object c3oi = z2 ? new InterfaceC89034De(c273819b) { // from class: X.3OI
                    public final Map A00 = AnonymousClass001.A0w();

                    public C3OI(C273819b c273819b2) {
                        EnumC275319x[] enumC275319xArr = (EnumC275319x[]) EnumC275319x.values().clone();
                        Arrays.sort(enumC275319xArr, new C50194OGc(12));
                        for (EnumC275319x enumC275319x : enumC275319xArr) {
                            C19e c19e = new C19e(c273819b2.A02);
                            BlockingQueueC274319i blockingQueueC274319i = new BlockingQueueC274319i(c273819b2, c19e);
                            String strName = enumC275319x.name();
                            C275019s c275019s = new C275019s(blockingQueueC274319i, c273819b2, c273819b2.A07, new ThreadFactoryC274919r(blockingQueueC274319i, new C19q(AbstractC10760Rg.A0k("CombinedTP_", strName, "_"), enumC275319x.A02())));
                            if (c273819b2.A0D) {
                                c275019s.prestartAllCoreThreads();
                            }
                            this.A00.put(enumC275319x, new C3IJ(blockingQueueC274319i, c275019s, this, c19e, c273819b2.A03));
                            C1AL c1alAKI = AKI(null, EnumC275319x.A01, AbstractC10760Rg.A0Z("CtpPrivateExecutor", strName), Integer.MAX_VALUE);
                            C274819n c274819n = blockingQueueC274319i.A06;
                            c274819n.A00();
                            try {
                                blockingQueueC274319i.A03 = c275019s;
                                blockingQueueC274319i.A0C = c1alAKI;
                                c274819n.A02();
                            } catch (Throwable th) {
                                c274819n.A02();
                                throw th;
                            }
                        }
                    }

                    private C1AL A00(InterfaceC75573dH interfaceC75573dH, EnumC275319x enumC275319x, C3K3 c3k3, String str3, int i2) {
                        Preconditions.checkArgument(C18O.A1T(i2));
                        C3IJ c3ij = (C3IJ) this.A00.get(enumC275319x);
                        if (c3ij == null) {
                            throw C18O.A0W("No thread pool info exists for priority ", enumC275319x.name());
                        }
                        C275519z c275519z = new C275519z(c3k3, c3ij.A03, str3, i2, c3ij.A00);
                        C275019s c275019s = c3ij.A02;
                        BlockingQueueC274319i blockingQueueC274319i = c3ij.A01;
                        return i2 == 1 ? new C1JL(interfaceC75573dH, this, enumC275319x, blockingQueueC274319i, c275019s, c275519z) : new C1AL(interfaceC75573dH, this, enumC275319x, blockingQueueC274319i, c275019s, c275519z);
                    }

                    @Override // p000X.InterfaceC89034De
                    public C1AL AKI(InterfaceC75573dH interfaceC75573dH, EnumC275319x enumC275319x, String str3, int i2) {
                        Preconditions.checkArgument(C18O.A1T(i2));
                        C3IJ c3ij = (C3IJ) this.A00.get(enumC275319x);
                        if (c3ij != null) {
                            return A00(interfaceC75573dH, enumC275319x, c3ij.A03, str3, i2);
                        }
                        throw C18O.A0W("No thread pool info exists for priority ", enumC275319x.name());
                    }

                    @Override // p000X.InterfaceC89034De
                    public C1AL AKJ(EnumC275319x enumC275319x, String str3, int i2) {
                        return AKI(null, enumC275319x, str3, i2);
                    }

                    @Override // p000X.InterfaceC89034De
                    public /* bridge */ /* synthetic */ C1JL ALn(InterfaceC75573dH interfaceC75573dH, EnumC275319x enumC275319x, String str3) {
                        return (C1JL) AKI(interfaceC75573dH, enumC275319x, str3, 1);
                    }

                    @Override // p000X.InterfaceC89034De
                    public C1JL Cvf(C4H7 c4h7) {
                        return (C1JL) DM1(c4h7, "SerialExecutor", 1);
                    }

                    @Override // p000X.InterfaceC89034De
                    public C1AL DM1(C4H7 c4h7, String str3, int i2) {
                        Preconditions.checkArgument(c4h7 instanceof C1AL, "executor must be created by CombinedThreadPool");
                        Preconditions.checkArgument(C18O.A1T(i2));
                        C1AL c1al = (C1AL) c4h7;
                        C275519z c275519z = c1al.A05;
                        Preconditions.checkState(c275519z instanceof C3K3);
                        return A00(c1al.A01, c1al.A03, c275519z, str3, i2);
                    }
                } : new InterfaceC89034De(c273819b2) { // from class: X.19c
                    public final int A00;
                    public final BlockingQueueC274319i A01;
                    public final C275019s A02;
                    public final C19e A03;

                    public C273919c(C273819b c273819b2) {
                        C19e c19e = new C19e(c273819b2.A02);
                        this.A03 = c19e;
                        BlockingQueueC274319i blockingQueueC274319i = new BlockingQueueC274319i(c273819b2, c19e);
                        this.A01 = blockingQueueC274319i;
                        C275019s c275019s = new C275019s(blockingQueueC274319i, c273819b2, c273819b2.A07, new ThreadFactoryC274919r(blockingQueueC274319i, new C19q("CombinedTP", c273819b2.A00)));
                        this.A02 = c275019s;
                        if (c273819b2.A0D) {
                            c275019s.prestartAllCoreThreads();
                        }
                        this.A00 = c273819b2.A03;
                        C1AL c1alAKI = AKI(null, EnumC275319x.A01, "CtpPrivateExecutor", Integer.MAX_VALUE);
                        C274819n c274819n = blockingQueueC274319i.A06;
                        c274819n.A00();
                        try {
                            blockingQueueC274319i.A03 = c275019s;
                            blockingQueueC274319i.A0C = c1alAKI;
                        } finally {
                            c274819n.A02();
                        }
                    }

                    private C1AL A00(InterfaceC75573dH interfaceC75573dH, EnumC275319x enumC275319x, C3K3 c3k3, String str3, int i2) {
                        C275519z c275519z = new C275519z(c3k3, this.A03, str3, i2, this.A00);
                        C275019s c275019s = this.A02;
                        BlockingQueueC274319i blockingQueueC274319i = this.A01;
                        return i2 == 1 ? new C1JL(interfaceC75573dH, this, enumC275319x, blockingQueueC274319i, c275019s, c275519z) : new C1AL(interfaceC75573dH, this, enumC275319x, blockingQueueC274319i, c275019s, c275519z);
                    }

                    @Override // p000X.InterfaceC89034De
                    public C1AL AKI(InterfaceC75573dH interfaceC75573dH, EnumC275319x enumC275319x, String str3, int i2) {
                        if (i2 > 0) {
                            return A00(interfaceC75573dH, enumC275319x, this.A03, str3, i2);
                        }
                        Preconditions.checkArgument(false);
                        throw C0RU.createAndThrow();
                    }

                    @Override // p000X.InterfaceC89034De
                    public C1AL AKJ(EnumC275319x enumC275319x, String str3, int i2) {
                        return AKI(null, enumC275319x, str3, i2);
                    }

                    @Override // p000X.InterfaceC89034De
                    public /* bridge */ /* synthetic */ C1JL ALn(InterfaceC75573dH interfaceC75573dH, EnumC275319x enumC275319x, String str3) {
                        return (C1JL) AKI(interfaceC75573dH, enumC275319x, str3, 1);
                    }

                    @Override // p000X.InterfaceC89034De
                    public C1JL Cvf(C4H7 c4h7) {
                        return (C1JL) DM1(c4h7, "SerialExecutor", 1);
                    }

                    @Override // p000X.InterfaceC89034De
                    public C1AL DM1(C4H7 c4h7, String str3, int i2) {
                        boolean z3 = c4h7 instanceof C1AL;
                        if (!z3) {
                            Preconditions.checkArgument(z3, "executor must be created by CombinedThreadPool");
                        } else if (i2 > 0) {
                            C1AL c1al = (C1AL) c4h7;
                            C275519z c275519z = c1al.A05;
                            boolean z4 = c275519z instanceof C3K3;
                            if (z4) {
                                return A00(c1al.A01, c1al.A03, c275519z, str3, i2);
                            }
                            Preconditions.checkState(z4);
                        } else {
                            Preconditions.checkArgument(false);
                        }
                        throw C0RU.createAndThrow();
                    }
                };
                synchronized (C1AR.class) {
                    C1AR.A00.put(c3oi, null);
                }
                return c3oi;
            case 16:
                HXU.A00(AbstractC480329m.A00((C479229a) this.A00));
                return C0Es.A00;
            case 17:
                C104284ub c104284ub = (C104284ub) AbstractC272018e.A05(49419);
                String str3 = ((HXW) this.A00).A01;
                C24750yX.A0G(c104284ub, 1);
                return AbstractC36531HXi.A00(c104284ub, str3);
            case 18:
                ((C09Z) this.A00).A10();
                return C0Es.A00;
            case 19:
                return C273318u.A01((Context) this.A00, 98368);
            case 20:
                return C273318u.A05((Context) this.A00, 65552);
            case 21:
                return new C46436M0x(((File) this.A00).getCanonicalPath(), 0);
            case 22:
                return Boolean.valueOf(O03.A00((O03) this.A00).Ac4(2324143701654119860L));
            case 23:
                context = (Context) this.A00;
                i = 2132025332;
                AbstractC165627oS.A0N().A06(new OAC(context, C18N.A0t(context, i)));
                return C0Es.A00;
            case 24:
                context = (Context) this.A00;
                i = 2132025331;
                AbstractC165627oS.A0N().A06(new OAC(context, C18N.A0t(context, i)));
                return C0Es.A00;
            case 25:
                context = (Context) this.A00;
                i = 2132025330;
                AbstractC165627oS.A0N().A06(new OAC(context, C18N.A0t(context, i)));
                return C0Es.A00;
            case 26:
                return new C46436M0x(((File) this.A00).getCanonicalPath(), 1);
            case 27:
                function0 = (Function0) this.A00;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 28:
                RecentTabsActivity recentTabsActivity = (RecentTabsActivity) this.A00;
                ngs = recentTabsActivity.A06;
                int iA00 = InterfaceC50569OZe.A00();
                String strA1B = RecentTabsActivity.A1B(recentTabsActivity, null);
                z = true;
                C24750yX.A0G(strA1B, 1);
                c46099LqA = new C46099LqA(null, null, null, null, null, "", strA1B, null, null, iA00);
                str = "ACTION_NEW_TABS_CONTEXTUAL_MESSAGE_CLICK";
                str2 = "CALL_EXTENSION_BROWSER_NEW_TABS_CONTEXTUAL_MESSAGE_CLICK";
                NGS.A00(c46099LqA, ngs, str, str2, z);
                return C0Es.A00;
            case 29:
                RecentTabsActivity recentTabsActivity2 = (RecentTabsActivity) this.A00;
                AbstractC93754aD.A17(recentTabsActivity2.findViewById(R.id._name_removed__res_0x7f0b12b7));
                ngs = recentTabsActivity2.A06;
                int iA002 = InterfaceC50569OZe.A00();
                String strA1B2 = RecentTabsActivity.A1B(recentTabsActivity2, null);
                z = true;
                C24750yX.A0G(strA1B2, 1);
                c46099LqA = new C46099LqA(null, null, null, null, null, "", strA1B2, null, null, iA002);
                str = "ACTION_NEW_TABS_CONTEXTUAL_MESSAGE_CLOSED";
                str2 = "CALL_EXTENSION_BROWSER_NEW_TABS_CONTEXTUAL_MESSAGE_CLOSED";
                NGS.A00(c46099LqA, ngs, str, str2, z);
                return C0Es.A00;
            case 30:
                C45045LLn c45045LLn = ((RecentTabsActivity) this.A00).A02;
                if (c45045LLn == null) {
                    C24750yX.A0O("viewModel");
                    throw C0RU.createAndThrow();
                }
                MFW mfw = MFW.A03;
                c45045LLn.A05.D60(mfw);
                AbstractC42681u7.A02(null, null, new L74(c45045LLn, mfw, null, 48), ViewModelKt.getViewModelScope(c45045LLn), 3);
                return C0Es.A00;
            case 31:
                N2a n2a = (N2a) this.A00;
                return new C48333MzT(n2a.A05, n2a.A0A);
            case 32:
                Intent intent = ((C48088MtQ) this.A00).A01.A01;
                if (intent == null || (bundleA0G = intent.getExtras()) == null) {
                    bundleA0G = C18N.A0G();
                }
                new BrowserMobileConfigFactory(bundleA0G);
                return new C47661Mm7();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                N4X.A00(EnumC99524kr.A03, null, (NG9) this.A00, C0RG.A00);
                return C0Es.A00;
            case 34:
                NG9 ng9 = (NG9) this.A00;
                C24750yX.A0G(ng9, 0);
                C48213Mw2 c48213Mw2 = ng9.A07;
                Integer num = c48213Mw2.A07.A01;
                if (num != null) {
                    Mb9.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, null, AbstractC44813L6s.A0m("save_type", 1 - num.intValue() != 0 ? "Update" : "Overwrite", N4V.A01(c48213Mw2)), false), ng9, "DISPLAYED_AUTOSAVE_TOAST", MHW.A03.value);
                }
                N4X.A01(EnumC99524kr.A03, null, ng9, C0RG.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                function0 = ((C46138Lrs) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 36:
                function0 = ((C46138Lrs) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C45160LUc c45160LUc = (C45160LUc) this.A00;
                List list = c45160LUc.A04;
                if (!list.isEmpty()) {
                    NG9 ng92 = c45160LUc.A01;
                    C48213Mw2 c48213Mw22 = ng92.A07;
                    BT0 bt0 = c48213Mw22.A0N;
                    bt0.A01 = AbstractC22358AkJ.A1a((Boolean) c45160LUc.A00.getValue());
                    CardDetails cardDetails = (CardDetails) AbstractC12100Xa.A0U(list);
                    bt0.A00 = cardDetails.A0B;
                    Mb6.A00(ng92, c48213Mw22.A0A.A01, C24750yX.A07(cardDetails), false);
                    BTK btk = c45160LUc.A02;
                    C24750yX.A0G(btk, 1);
                    C99414kg c99414kg = ng92.A0C;
                    c99414kg.A01.A04(new C45158LUa(c99414kg, 0), "RESET", "PAYMENT_AUTOFILL", true);
                    AbstractC48723NNk.A01(ng92, btk, false, C0RG.A00, cardDetails.A0B);
                }
                c45160LUc.A05();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((AbstractC48413N3w) this.A00).A08(C0RG.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                function0 = null;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                throw AnonymousClass001.A0R("getValue");
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                throw AnonymousClass001.A0R("getValue");
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                throw AnonymousClass001.A0R("onDecline");
            case 44:
                new C45166LUi(null, C0RG.A01);
                throw AnonymousClass001.A0R("updateBottomsheetContents");
            case 45:
                C45167LUj c45167LUj = (C45167LUj) this.A00;
                NG9 ng93 = c45167LUj.A02;
                NHF.A02(ng93, ng93.A07.A08.A00, C0RG.A15);
                c45167LUj.A06();
                return C0Es.A00;
            case 46:
                function0 = ((C46145Lrz) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 47:
                objAnO = ((ContactEntryModel) this.A00).A00.A07;
                return objAnO == null ? "" : objAnO;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                objAnO = ((ContactEntryModel) this.A00).A00.A08;
                if (objAnO == null) {
                }
                break;
            default:
                objAnO = ((ContactEntryModel) this.A00).A00.A04;
                if (objAnO == null) {
                }
                break;
        }
    }
}
