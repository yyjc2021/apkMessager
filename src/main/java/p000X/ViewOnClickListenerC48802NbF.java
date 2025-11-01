package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.NbF */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48802NbF implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2828$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public ViewOnClickListenerC48802NbF(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f2828$t = i2;
        this.A03 = obj3;
        this.A00 = i;
        this.A02 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x029b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int iA05;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        QuickPerformanceLogger quickPerformanceLoggerA00;
        int i2;
        QuickPerformanceLogger quickPerformanceLoggerA002;
        int i3;
        boolean z;
        int iA04;
        QuickPerformanceLogger quickPerformanceLoggerA003;
        int i4;
        int i5;
        C208749vw c208749vw;
        AnonymousClass416 anonymousClass416;
        int length;
        String strA0m;
        List list;
        if (this.f2828$t != 0) {
            iA05 = C0DX.A05(804265740);
            AbstractC40249J6m abstractC40249J6m = (AbstractC40249J6m) this.A02;
            if (abstractC40249J6m != null && (list = (List) this.A03) != null) {
                int size = list.size();
                int i6 = this.A00;
                if (size > i6) {
                    TitleBarButtonSpec titleBarButtonSpec = (TitleBarButtonSpec) list.get(i6);
                    if (titleBarButtonSpec.A0I) {
                        C24750yX.A0F(view);
                        abstractC40249J6m.A00(titleBarButtonSpec);
                    }
                }
            }
            i5 = 520398273;
        } else {
            iA05 = C0DX.A05(-107775193);
            AnonymousClass994 anonymousClass994 = (AnonymousClass994) this.A03;
            if (anonymousClass994.isAdded()) {
                int i7 = this.A00;
                if (i7 == 5) {
                    boolean z2 = false;
                    if (AbstractC44810L6p.A00(anonymousClass994.requireContext(), GoogleApiAvailability.A00) == 0) {
                        long jAxM = C273418w.A0B(anonymousClass994.A0C).AxM(AbstractC103204s7.A0J, 0L);
                        if (jAxM == 0 || System.currentTimeMillis() - jAxM >= 10368000000L) {
                            z2 = true;
                        }
                    }
                    anonymousClass994.A09 = z2;
                    if (z2) {
                        Context applicationContext = anonymousClass994.requireContext().getApplicationContext();
                        Context applicationContext2 = applicationContext.getApplicationContext();
                        if (applicationContext2 != null) {
                            applicationContext = applicationContext2;
                        }
                        C48000Mrr c48000Mrr = new C48000Mrr();
                        c48000Mrr.A01 = applicationContext.getPackageName();
                        try {
                            if (applicationContext.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                                Signature[] signatureArr = applicationContext.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
                                if (signatureArr != null && (length = signatureArr.length) != 0) {
                                    int i8 = 0;
                                    do {
                                        try {
                                            strA0m = AbstractC44811L6q.A0m(AbstractC44813L6s.A1a(signatureArr[i8].toByteArray()));
                                        } catch (NoSuchAlgorithmException unused) {
                                            strA0m = "";
                                        }
                                        if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strA0m)) {
                                            String str = Build.TAGS;
                                            if ((!str.contains("dev-keys") && !str.contains("test-keys")) || !C18M.A00(134).equals(strA0m)) {
                                                i8++;
                                            }
                                        }
                                        Intent intent = AnonymousClass001.A08("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending");
                                        C48297Myp c48297Myp = C48000Mrr.A02;
                                        NBC nbc = NBC.A00;
                                        NFT nft = new NFT();
                                        nft.A09 = AnonymousClass001.A0t();
                                        nft.A0A = AnonymousClass001.A0x();
                                        nft.A07 = AnonymousClass001.A0S();
                                        NRT nrt = new NRT();
                                        nrt.A00 = nft;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        nft.A03 = nrt;
                                        nft.A0B = new AtomicInteger(0);
                                        nft.A00 = applicationContext;
                                        nft.A05 = c48297Myp;
                                        nft.A01 = intent;
                                        nft.A06 = nbc;
                                        nft.A08 = AbstractC93734aB.A1C(null);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c48000Mrr.A00 = nft;
                                        break;
                                    } while (i8 < length);
                                }
                                C48297Myp c48297Myp2 = AbstractC47540Mk6.A00;
                                if (Log.isLoggable("PlayCore", 5)) {
                                    AbstractC44811L6q.A1P(c48297Myp2.A00, " : ", "Phonesky package is not signed -- possibly self-built package. Could not verify.", "PlayCore");
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        O3x o3x = new O3x();
                        o3x.A00 = AnonymousClass001.A09();
                        o3x.A01 = c48000Mrr;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C48297Myp c48297Myp3 = C48000Mrr.A02;
                        c48297Myp3.A00("requestInAppReview (%s)", c48000Mrr.A01);
                        NFT nft2 = c48000Mrr.A00;
                        if (nft2 == null) {
                            if (Log.isLoggable("PlayCore", 6)) {
                                Log.e("PlayCore", AbstractC10760Rg.A0k(c48297Myp3.A00, " : ", "Play Store app is either not installed or not the official version"));
                            }
                            Locale locale = Locale.getDefault();
                            Map map = AbstractC47603Ml7.A00;
                            C46485M7z c46485M7z = new C46485M7z(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, !map.containsKey(-1) ? "" : AbstractC10760Rg.A0x(AnonymousClass001.A0c(-1, map), " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#", AnonymousClass001.A0c(-1, AbstractC47603Ml7.A01), ")"))));
                            anonymousClass416 = new AnonymousClass416();
                            anonymousClass416.A0C(c46485M7z);
                        } else {
                            AnonymousClass415 anonymousClass415 = new AnonymousClass415();
                            MDl mDl = new MDl(anonymousClass415, anonymousClass415, c48000Mrr);
                            Object obj = nft2.A07;
                            synchronized (obj) {
                                nft2.A0A.add(anonymousClass415);
                                anonymousClass416 = anonymousClass415.A00;
                                O3Q o3q = new O3Q();
                                o3q.A01 = nft2;
                                o3q.A00 = anonymousClass415;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                anonymousClass416.A08(o3q);
                            }
                            synchronized (obj) {
                                if (nft2.A0B.getAndIncrement() > 0) {
                                    C48297Myp c48297Myp4 = nft2.A05;
                                    if (Log.isLoggable("PlayCore", 3)) {
                                        AbstractC10760Rg.A0k(c48297Myp4.A00, " : ", "Already connected to the service.");
                                    }
                                }
                            }
                            nft2.A01().post(new MDj(((O9L) mDl).A00, mDl, nft2));
                        }
                        anonymousClass416.A08(new O3T(anonymousClass994, o3x));
                    }
                    C186958qt c186958qt = anonymousClass994.A03;
                    if (c186958qt == null) {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i = -45705469;
                        C0DX.A0B(i, iA05);
                        throw illegalStateExceptionA0P;
                    }
                    quickPerformanceLoggerA00 = C186958qt.A00(c186958qt);
                    i2 = 658910172;
                    quickPerformanceLoggerA00.markerStart(i2);
                } else if (i7 == 1) {
                    C186958qt c186958qt2 = anonymousClass994.A03;
                    if (c186958qt2 == null) {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i = 151979454;
                        C0DX.A0B(i, iA05);
                        throw illegalStateExceptionA0P;
                    }
                    quickPerformanceLoggerA00 = C186958qt.A00(c186958qt2);
                    i2 = 658915213;
                    quickPerformanceLoggerA00.markerStart(i2);
                }
                int iA042 = AbstractC22358AkJ.A04(anonymousClass994.requireContext());
                C186958qt c186958qt3 = anonymousClass994.A03;
                if (iA042 == 1) {
                    if (c186958qt3 != null) {
                        quickPerformanceLoggerA002 = C186958qt.A00(c186958qt3);
                        i3 = 658905107;
                        quickPerformanceLoggerA002.markerStart(i3);
                    }
                    z = anonymousClass994.A09;
                    InterfaceC22204Ahd interfaceC22204Ahd = anonymousClass994.A04;
                    if (z) {
                        if (interfaceC22204Ahd != null) {
                            interfaceC22204Ahd.Cd9(C0RG.A01);
                        }
                    } else if (interfaceC22204Ahd != null) {
                        interfaceC22204Ahd.BpS();
                    }
                    View view2 = (View) this.A02;
                    View view3 = (View) this.A01;
                    if (!anonymousClass994.A08) {
                        anonymousClass994.A08 = true;
                        if (i7 >= 3) {
                            TextView textViewA0D = ECF.A0D(view3, R.id._name_removed__res_0x7f0b1289);
                            if (!anonymousClass994.A09) {
                                textViewA0D.setAccessibilityHeading(true);
                                textViewA0D.setText(2132034001);
                            }
                            InterfaceC22204Ahd interfaceC22204Ahd2 = anonymousClass994.A04;
                            if (interfaceC22204Ahd2 != null) {
                                interfaceC22204Ahd2.CYu(anonymousClass994.getContext(), null, null, null, i7);
                            }
                            view2.setVisibility(4);
                            if (!anonymousClass994.A09 && (c208749vw = anonymousClass994.A02) != null) {
                                C8G2.A04(c208749vw.A00);
                            }
                        } else {
                            boolean z3 = anonymousClass994.A07;
                            Bundle bundleA0G = C18N.A0G();
                            LT2 lt2 = new LT2();
                            lt2.setArguments(bundleA0G);
                            lt2.A0C = z3;
                            lt2.A05 = new C47776Mo0(anonymousClass994);
                            lt2.A00 = i7;
                            view3.postDelayed(new RunnableC50071OBj(lt2, anonymousClass994), 800L);
                        }
                    }
                    iA04 = AbstractC22358AkJ.A04(anonymousClass994.requireContext());
                    C186958qt c186958qt4 = anonymousClass994.A03;
                    if (iA04 != 1) {
                        if (c186958qt4 != null) {
                            quickPerformanceLoggerA003 = C186958qt.A00(c186958qt4);
                            i4 = 658905107;
                            quickPerformanceLoggerA003.markerEnd(i4, (short) 2);
                        }
                        i5 = 394111179;
                    } else {
                        if (c186958qt4 != null) {
                            quickPerformanceLoggerA003 = C186958qt.A00(c186958qt4);
                            i4 = 658906685;
                            quickPerformanceLoggerA003.markerEnd(i4, (short) 2);
                        }
                        i5 = 394111179;
                    }
                } else {
                    if (c186958qt3 != null) {
                        quickPerformanceLoggerA002 = C186958qt.A00(c186958qt3);
                        i3 = 658906685;
                        quickPerformanceLoggerA002.markerStart(i3);
                    }
                    z = anonymousClass994.A09;
                    InterfaceC22204Ahd interfaceC22204Ahd3 = anonymousClass994.A04;
                    if (z) {
                    }
                    View view22 = (View) this.A02;
                    View view32 = (View) this.A01;
                    if (!anonymousClass994.A08) {
                    }
                    iA04 = AbstractC22358AkJ.A04(anonymousClass994.requireContext());
                    C186958qt c186958qt42 = anonymousClass994.A03;
                    if (iA04 != 1) {
                    }
                }
            } else {
                i5 = -1768267494;
            }
        }
        C0DX.A0B(i5, iA05);
    }
}
