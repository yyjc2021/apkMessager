package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC22352AkD;
import p000X.AbstractC44809L6o;
import p000X.AbstractC57343Slj;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C09Z;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0TY;
import p000X.C0X0;
import p000X.C46883MUi;
import p000X.C4TB;
import p000X.C56255Rz7;
import p000X.C56355S2k;
import p000X.C56356S2l;
import p000X.C56370S3p;
import p000X.C57118Sel;
import p000X.C57134Sfy;
import p000X.C58516TKm;
import p000X.C58563TSr;
import p000X.C78243kI;
import p000X.ExecutorC59794Txm;
import p000X.ExecutorC59795Txn;
import p000X.N46;
import p000X.N47;
import p000X.RunnableC59570Tsd;
import p000X.RunnableC59571Tse;
import p000X.RunnableC59572Tsf;
import p000X.RunnableC59585Tss;
import p000X.RunnableC59624TuE;
import p000X.S8P;
import p000X.Sg4;
import p000X.TCM;
import p000X.THV;
import p000X.TWS;
import p000X.TvP;
import p000X.TvQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class BiometricFragment extends Fragment {
    public Handler A00 = AnonymousClass001.A09();
    public S8P A01;

    private void A01() {
        this.A01.A0N = false;
        if (isAdded()) {
            C0X0 parentFragmentManager = getParentFragmentManager();
            C09Z c09z = (C09Z) parentFragmentManager.A0a("androidx.biometric.FingerprintDialogFragment");
            if (c09z != null) {
                if (c09z.isAdded()) {
                    c09z.A10();
                    return;
                }
                C0A7 c0a7 = new C0A7(parentFragmentManager);
                c0a7.A0L(c09z);
                c0a7.A07();
            }
        }
    }

    public static void A02(BiometricFragment biometricFragment) throws Resources.NotFoundException {
        String string;
        int i;
        FragmentActivity activity = biometricFragment.getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager keyguardManager = (KeyguardManager) activity.getSystemService(KeyguardManager.class);
        if (keyguardManager == null) {
            string = biometricFragment.getString(2132023196);
            i = 12;
        } else {
            C46883MUi c46883MUi = biometricFragment.A01.A06;
            CharSequence charSequence = c46883MUi != null ? c46883MUi.A04 : null;
            CharSequence charSequence2 = c46883MUi != null ? c46883MUi.A03 : null;
            CharSequence charSequence3 = c46883MUi != null ? c46883MUi.A01 : null;
            if (charSequence2 == null) {
                charSequence2 = charSequence3;
            }
            Intent intentCreateConfirmDeviceCredentialIntent = keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
            if (intentCreateConfirmDeviceCredentialIntent != null) {
                biometricFragment.A01.A0J = true;
                if (A06(biometricFragment)) {
                    biometricFragment.A01();
                }
                intentCreateConfirmDeviceCredentialIntent.setFlags(134742016);
                biometricFragment.startActivityForResult(intentCreateConfirmDeviceCredentialIntent, 1);
                return;
            }
            string = biometricFragment.getString(2132023195);
            i = 14;
        }
        A04(biometricFragment, string, i);
        biometricFragment.A07();
    }

    public static void A03(BiometricFragment biometricFragment, C57118Sel c57118Sel) throws Resources.NotFoundException {
        S8P s8p = biometricFragment.A01;
        if (s8p.A0I) {
            s8p.A0I = false;
            Executor executorC59795Txn = s8p.A0H;
            if (executorC59795Txn == null) {
                executorC59795Txn = new ExecutorC59795Txn();
            }
            executorC59795Txn.execute(new RunnableC59624TuE(biometricFragment, c57118Sel));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        biometricFragment.A07();
    }

    public static void A04(BiometricFragment biometricFragment, CharSequence charSequence, int i) {
        S8P s8p = biometricFragment.A01;
        if (s8p.A0J) {
            return;
        }
        if (!s8p.A0I) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        s8p.A0I = false;
        Executor executorC59795Txn = s8p.A0H;
        if (executorC59795Txn == null) {
            executorC59795Txn = new ExecutorC59795Txn();
        }
        executorC59795Txn.execute(new TvP(biometricFragment, charSequence, i));
    }

    public static boolean A05(Context context, String str) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT != 28 || str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(R.array._name_removed__res_0x7f030022)) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean A06(BiometricFragment biometricFragment) throws Resources.NotFoundException {
        FragmentActivity activity = biometricFragment.getActivity();
        if (activity != null && biometricFragment.A01.A05 != null) {
            String str = Build.MANUFACTURER;
            String str2 = Build.MODEL;
            if (Build.VERSION.SDK_INT == 28) {
                if (str != null) {
                    for (String str3 : activity.getResources().getStringArray(R.array._name_removed__res_0x7f030002)) {
                        if (str.equalsIgnoreCase(str3)) {
                            return true;
                        }
                    }
                }
                if (str2 != null) {
                    for (String str4 : activity.getResources().getStringArray(R.array._name_removed__res_0x7f030001)) {
                        if (str2.startsWith(str4)) {
                            return true;
                        }
                    }
                }
            }
        }
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        Context context = biometricFragment.getContext();
        return context == null || context.getPackageManager() == null || !context.getPackageManager().hasSystemFeature(AbstractC76793hO.A00(367));
    }

    public void A07() throws Resources.NotFoundException {
        this.A01.A0N = false;
        A01();
        if (!this.A01.A0J && isAdded()) {
            C0A7 c0a7 = new C0A7(getParentFragmentManager());
            c0a7.A0L(this);
            c0a7.A07();
        }
        Context context = getContext();
        if (context != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29 || str == null) {
                return;
            }
            for (String str2 : context.getResources().getStringArray(R.array._name_removed__res_0x7f030019)) {
                if (str.equals(str2)) {
                    S8P s8p = this.A01;
                    s8p.A0K = true;
                    Handler handler = this.A00;
                    RunnableC59571Tse runnableC59571Tse = new RunnableC59571Tse();
                    runnableC59571Tse.A00 = AbstractC93734aB.A1C(s8p);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    handler.postDelayed(runnableC59571Tse, 600L);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08() throws Resources.NotFoundException {
        Context context;
        int i;
        String string;
        Sg4 sg4;
        TCM tcm;
        C0TY c0ty;
        C57134Sfy c57134Sfy;
        C58516TKm c58516TKm;
        Object obj;
        if (this.A01.A0N) {
            return;
        }
        if (getContext() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        S8P s8p = this.A01;
        int i2 = 1;
        s8p.A0N = true;
        s8p.A0I = true;
        boolean zA06 = A06(this);
        Context contextRequireContext = requireContext();
        if (zA06) {
            context = contextRequireContext.getApplicationContext();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FingerprintManager fingerprintManagerA00 = C4TB.A00(context);
            if (fingerprintManagerA00 == null || !fingerprintManagerA00.isHardwareDetected()) {
                i2 = 12;
            } else {
                FingerprintManager fingerprintManagerA002 = C4TB.A00(context);
                if (fingerprintManagerA002 == null || !fingerprintManagerA002.hasEnrolledFingerprints()) {
                    i2 = 11;
                } else {
                    if (!isAdded()) {
                        return;
                    }
                    this.A01.A0L = true;
                    if (!A05(context, Build.MODEL)) {
                        this.A00.postDelayed(new RunnableC59585Tss(this), 500L);
                        new FingerprintDialogFragment().A0x(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
                    }
                    S8P s8p2 = this.A01;
                    s8p2.A00 = 0;
                    C58563TSr c58563TSr = s8p2.A05;
                    if (c58563TSr == null) {
                        sg4 = null;
                        S8P s8p3 = this.A01;
                        tcm = s8p3.A07;
                        if (tcm == null) {
                            tcm = new TCM();
                            s8p3.A07 = tcm;
                        }
                        c0ty = tcm.A01;
                        if (c0ty == null) {
                            c0ty = new C0TY();
                            tcm.A01 = c0ty;
                        }
                        c57134Sfy = s8p3.A03;
                        if (c57134Sfy == null) {
                            C56370S3p c56370S3p = new C56370S3p();
                            c56370S3p.A00 = AbstractC93734aB.A1C(s8p3);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c57134Sfy = new C57134Sfy();
                            c57134Sfy.A02 = c56370S3p;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            s8p3.A03 = c57134Sfy;
                        }
                        c58516TKm = c57134Sfy.A01;
                        if (c58516TKm == null) {
                            c58516TKm = new C58516TKm(c57134Sfy);
                            c57134Sfy.A01 = c58516TKm;
                        }
                        try {
                            synchronized (c0ty) {
                                if (c0ty.A00 == null) {
                                    CancellationSignal cancellationSignal = new CancellationSignal();
                                    c0ty.A00 = cancellationSignal;
                                    if (c0ty.A02) {
                                        cancellationSignal.cancel();
                                    }
                                }
                                obj = c0ty.A00;
                            }
                            CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                            FingerprintManager fingerprintManagerA003 = C4TB.A00(context);
                            if (fingerprintManagerA003 != null) {
                                FingerprintManager.CryptoObject cryptoObject = null;
                                if (sg4 != null) {
                                    Cipher cipher = sg4.A01;
                                    if (cipher != null) {
                                        cryptoObject = new FingerprintManager.CryptoObject(cipher);
                                    } else {
                                        Signature signature = sg4.A00;
                                        if (signature != null) {
                                            cryptoObject = new FingerprintManager.CryptoObject(signature);
                                        } else {
                                            Mac mac = sg4.A02;
                                            if (mac != null) {
                                                cryptoObject = new FingerprintManager.CryptoObject(mac);
                                            }
                                        }
                                    }
                                }
                                fingerprintManagerA003.authenticate(cryptoObject, cancellationSignal2, 0, new C56356S2l(c58516TKm), null);
                                return;
                            }
                            return;
                        } catch (NullPointerException e) {
                            Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e);
                            if (context != null) {
                                i = 2132022780;
                            }
                        }
                    } else {
                        Cipher cipher2 = c58563TSr.A01;
                        if (cipher2 != null) {
                            sg4 = new Sg4();
                            sg4.A01 = cipher2;
                            sg4.A00 = null;
                            sg4.A02 = null;
                        } else {
                            Signature signature2 = c58563TSr.A00;
                            if (signature2 != null) {
                                sg4 = new Sg4();
                                sg4.A00 = signature2;
                                sg4.A01 = null;
                                sg4.A02 = null;
                            } else {
                                Mac mac2 = c58563TSr.A02;
                                if (mac2 != null) {
                                    sg4 = new Sg4();
                                    sg4.A02 = mac2;
                                    sg4.A01 = null;
                                    sg4.A00 = null;
                                } else {
                                    if (Build.VERSION.SDK_INT >= 30 && c58563TSr.A00() != null) {
                                        Log.e(AbstractC44809L6o.A00(217), "Identity credential is not supported by FingerprintManager.");
                                    }
                                    sg4 = null;
                                    S8P s8p32 = this.A01;
                                    tcm = s8p32.A07;
                                    if (tcm == null) {
                                    }
                                    c0ty = tcm.A01;
                                    if (c0ty == null) {
                                    }
                                    c57134Sfy = s8p32.A03;
                                    if (c57134Sfy == null) {
                                    }
                                    c58516TKm = c57134Sfy.A01;
                                    if (c58516TKm == null) {
                                    }
                                    synchronized (c0ty) {
                                    }
                                }
                            }
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        S8P s8p322 = this.A01;
                        tcm = s8p322.A07;
                        if (tcm == null) {
                        }
                        c0ty = tcm.A01;
                        if (c0ty == null) {
                        }
                        c57134Sfy = s8p322.A03;
                        if (c57134Sfy == null) {
                        }
                        c58516TKm = c57134Sfy.A01;
                        if (c58516TKm == null) {
                        }
                        synchronized (c0ty) {
                        }
                    }
                }
            }
            if (context != null) {
                i = 11 != i2 ? 2132022781 : 2132022783;
                string = context.getString(i);
            }
            string = "";
        } else {
            BiometricPrompt.Builder builder = new BiometricPrompt.Builder(contextRequireContext.getApplicationContext());
            C46883MUi c46883MUi = this.A01.A06;
            if (c46883MUi != null) {
                CharSequence charSequence = c46883MUi.A04;
                CharSequence charSequence2 = c46883MUi.A03;
                CharSequence charSequence3 = c46883MUi.A01;
                if (charSequence != null) {
                    builder.setTitle(charSequence);
                }
                if (charSequence2 != null) {
                    builder.setSubtitle(charSequence2);
                }
                if (charSequence3 != null) {
                    builder.setDescription(charSequence3);
                }
            }
            S8P s8p4 = this.A01;
            CharSequence charSequence4 = s8p4.A0G;
            if (charSequence4 == null) {
                C46883MUi c46883MUi2 = s8p4.A06;
                if (c46883MUi2 != null) {
                    charSequence4 = c46883MUi2.A02;
                    if (charSequence4 == null) {
                        charSequence4 = "";
                    }
                } else {
                    charSequence4 = null;
                }
            }
            if (!TextUtils.isEmpty(charSequence4)) {
                Executor executorC59795Txn = this.A01.A0H;
                if (executorC59795Txn == null) {
                    executorC59795Txn = new ExecutorC59795Txn();
                }
                S8P s8p5 = this.A01;
                DialogInterface.OnClickListener onClickListener = s8p5.A02;
                DialogInterface.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener == null) {
                    TWS tws = new TWS();
                    tws.A00 = AbstractC93734aB.A1C(s8p5);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    s8p5.A02 = tws;
                    onClickListener2 = tws;
                }
                builder.setNegativeButton(charSequence4, executorC59795Txn, onClickListener2);
            }
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                C46883MUi c46883MUi3 = this.A01.A06;
                if (c46883MUi3 != null) {
                    boolean z = c46883MUi3.A05;
                    THV.A00(builder, z);
                }
            }
            S8P s8p6 = this.A01;
            C46883MUi c46883MUi4 = s8p6.A06;
            int iA00 = c46883MUi4 != null ? N46.A00(s8p6.A05, c46883MUi4) : 0;
            if (i3 >= 30) {
                AbstractC57343Slj.A00(builder, iA00);
            } else if (i3 >= 29) {
                THV.A01(builder, AnonymousClass001.A1N(iA00 & Constants.LOAD_RESULT_PGO));
            }
            BiometricPrompt biometricPromptBuild = builder.build();
            context = getContext();
            BiometricPrompt.CryptoObject cryptoObjectA00 = N47.A00(this.A01.A05);
            S8P s8p7 = this.A01;
            TCM tcm2 = s8p7.A07;
            if (tcm2 == null) {
                tcm2 = new TCM();
                s8p7.A07 = tcm2;
            }
            CancellationSignal cancellationSignal3 = tcm2.A00;
            if (cancellationSignal3 == null) {
                cancellationSignal3 = new CancellationSignal();
                tcm2.A00 = cancellationSignal3;
            }
            ExecutorC59794Txm executorC59794Txm = new ExecutorC59794Txm();
            S8P s8p8 = this.A01;
            C57134Sfy c57134Sfy2 = s8p8.A03;
            if (c57134Sfy2 == null) {
                C56370S3p c56370S3p2 = new C56370S3p();
                c56370S3p2.A00 = AbstractC93734aB.A1C(s8p8);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c57134Sfy2 = new C57134Sfy();
                c57134Sfy2.A02 = c56370S3p2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                s8p8.A03 = c57134Sfy2;
            }
            BiometricPrompt.AuthenticationCallback c56355S2k = c57134Sfy2.A00;
            if (c56355S2k == null) {
                c56355S2k = new C56355S2k(c57134Sfy2.A02);
                c57134Sfy2.A00 = c56355S2k;
            }
            try {
                if (cryptoObjectA00 == null) {
                    biometricPromptBuild.authenticate(cancellationSignal3, executorC59794Txm, c56355S2k);
                    return;
                } else {
                    biometricPromptBuild.authenticate(cryptoObjectA00, cancellationSignal3, executorC59794Txm, c56355S2k);
                    return;
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e2);
                if (context != null) {
                    i = 2132021501;
                }
            }
        }
        A04(this, string, i2);
        A07();
    }

    public void A09(int i) throws Throwable {
        if (i == 3 || !this.A01.A0M) {
            if (A06(this)) {
                this.A01.A00 = i;
                if (i == 1) {
                    Context context = getContext();
                    A04(this, context == null ? "" : context.getString(2132022784), 10);
                }
            }
            S8P s8p = this.A01;
            TCM tcm = s8p.A07;
            if (tcm == null) {
                tcm = new TCM();
                s8p.A07 = tcm;
            }
            CancellationSignal cancellationSignal = tcm.A00;
            if (cancellationSignal != null) {
                try {
                    cancellationSignal.cancel();
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                tcm.A00 = null;
            }
            C0TY c0ty = tcm.A01;
            if (c0ty != null) {
                try {
                    c0ty.A00();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                tcm.A01 = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A(int i, CharSequence charSequence) throws Resources.NotFoundException {
        int i2;
        KeyguardManager keyguardManager;
        S8P s8p;
        C46883MUi c46883MUi;
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 6:
            default:
                i = 8;
                break;
        }
        Context context = getContext();
        if (Build.VERSION.SDK_INT < 29 && ((i == 7 || i == 9) && context != null && (keyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class)) != null && keyguardManager.isDeviceSecure() && (c46883MUi = (s8p = this.A01).A06) != null && (N46.A00(s8p.A05, c46883MUi) & Constants.LOAD_RESULT_PGO) != 0)) {
            A02(this);
            return;
        }
        if (A06(this)) {
            if (charSequence == null) {
                Context context2 = getContext();
                if (context2 == null) {
                    charSequence = "";
                } else {
                    if (i != 1) {
                        if (i != 7) {
                            switch (i) {
                                case 9:
                                    i2 = 2132022782;
                                    break;
                                case 10:
                                    i2 = 2132022784;
                                    break;
                                case 11:
                                    i2 = 2132022783;
                                    break;
                                case 12:
                                    i2 = 2132022781;
                                    break;
                                default:
                                    Log.e("BiometricUtils", AbstractC10760Rg.A0V(AbstractC165597oP.A00(138), i));
                                    i2 = 2132021501;
                                    break;
                            }
                        }
                        A07();
                    }
                    i2 = 2132022780;
                    charSequence = context2.getString(i2);
                }
            }
            S8P s8p2 = this.A01;
            if (i == 5) {
                int i3 = s8p2.A00;
                if (i3 == 0 || i3 == 3) {
                }
                A07();
            }
            if (s8p2.A0L) {
                A04(this, charSequence, i);
                A07();
            } else {
                CharSequence string = charSequence;
                if (charSequence == null) {
                    string = getString(2132021501);
                }
                this.A01.A01(2);
                this.A01.A02(string);
                Handler handler = this.A00;
                TvQ tvQ = new TvQ(this, charSequence, i);
                Context context3 = getContext();
                if (context3 != null) {
                    int i4 = A05(context3, Build.MODEL) ? 0 : 2000;
                    handler.postDelayed(tvQ, i4);
                }
            }
            this.A01.A0L = true;
            return;
        }
        if (charSequence == null) {
            charSequence = AbstractC10760Rg.A0h(getString(2132021501), " ", i);
        }
        A04(this, charSequence, i);
        A07();
    }

    public void A0B(C58563TSr c58563TSr, C46883MUi c46883MUi) throws NoSuchPaddingException, Resources.NotFoundException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        S8P s8p = this.A01;
        s8p.A06 = c46883MUi;
        int iA00 = N46.A00(c58563TSr, c46883MUi);
        if (Build.VERSION.SDK_INT < 30 && iA00 == 15 && c58563TSr == null) {
            c58563TSr = N47.A01();
        }
        s8p.A05 = c58563TSr;
        boolean zA0C = A0C();
        this.A01.A0G = zA0C ? getString(2132020691) : null;
        if (A0C() && C78243kI.A03(activity).A04(255) != 0) {
            this.A01.A0I = true;
            A02(this);
        } else {
            if (!this.A01.A0K) {
                A08();
                return;
            }
            Handler handler = this.A00;
            RunnableC59570Tsd runnableC59570Tsd = new RunnableC59570Tsd();
            runnableC59570Tsd.A00 = AbstractC93734aB.A1C(this);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            handler.postDelayed(runnableC59570Tsd, 600L);
        }
    }

    public boolean A0C() {
        S8P s8p;
        C46883MUi c46883MUi;
        return (Build.VERSION.SDK_INT > 28 || (c46883MUi = (s8p = this.A01).A06) == null || (N46.A00(s8p.A05, c46883MUi) & Constants.LOAD_RESULT_PGO) == 0) ? false : true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) throws Resources.NotFoundException {
        if (i == 1) {
            this.A01.A0J = false;
            if (i2 != -1) {
                A04(this, getString(2132023197), 10);
                A07();
                return;
            }
            C57118Sel c57118Sel = new C57118Sel();
            c57118Sel.A01 = null;
            c57118Sel.A00 = 1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A03(this, c57118Sel);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(-847091015);
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            S8P s8p = (S8P) new ViewModelProvider(activity).get(S8P.class);
            this.A01 = s8p;
            MutableLiveData mutableLiveDataA0A = s8p.A0A;
            if (mutableLiveDataA0A == null) {
                mutableLiveDataA0A = AbstractC22352AkD.A0A();
                s8p.A0A = mutableLiveDataA0A;
            }
            C56255Rz7.A00(this, mutableLiveDataA0A, 0);
            S8P s8p2 = this.A01;
            MutableLiveData mutableLiveDataA0A2 = s8p2.A08;
            if (mutableLiveDataA0A2 == null) {
                mutableLiveDataA0A2 = AbstractC22352AkD.A0A();
                s8p2.A08 = mutableLiveDataA0A2;
            }
            C56255Rz7.A00(this, mutableLiveDataA0A2, 1);
            S8P s8p3 = this.A01;
            MutableLiveData mutableLiveDataA0A3 = s8p3.A09;
            if (mutableLiveDataA0A3 == null) {
                mutableLiveDataA0A3 = AbstractC22352AkD.A0A();
                s8p3.A09 = mutableLiveDataA0A3;
            }
            C56255Rz7.A00(this, mutableLiveDataA0A3, 2);
            S8P s8p4 = this.A01;
            MutableLiveData mutableLiveDataA0A4 = s8p4.A0D;
            if (mutableLiveDataA0A4 == null) {
                mutableLiveDataA0A4 = AbstractC22352AkD.A0A();
                s8p4.A0D = mutableLiveDataA0A4;
            }
            C56255Rz7.A00(this, mutableLiveDataA0A4, 3);
            S8P s8p5 = this.A01;
            MutableLiveData mutableLiveDataA0A5 = s8p5.A0F;
            if (mutableLiveDataA0A5 == null) {
                mutableLiveDataA0A5 = AbstractC22352AkD.A0A();
                s8p5.A0F = mutableLiveDataA0A5;
            }
            C56255Rz7.A00(this, mutableLiveDataA0A5, 4);
            S8P s8p6 = this.A01;
            MutableLiveData mutableLiveDataA0A6 = s8p6.A0E;
            if (mutableLiveDataA0A6 == null) {
                mutableLiveDataA0A6 = AbstractC22352AkD.A0A();
                s8p6.A0E = mutableLiveDataA0A6;
            }
            C56255Rz7.A00(this, mutableLiveDataA0A6, 5);
        }
        C0DX.A08(-1337394849, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        S8P s8p;
        C46883MUi c46883MUi;
        int iA02 = C0DX.A02(-18546844);
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && (c46883MUi = (s8p = this.A01).A06) != null && (N46.A00(s8p.A05, c46883MUi) & Constants.LOAD_RESULT_PGO) != 0) {
            s8p.A0M = true;
            Handler handler = this.A00;
            RunnableC59572Tsf runnableC59572Tsf = new RunnableC59572Tsf();
            runnableC59572Tsf.A00 = AbstractC93734aB.A1C(s8p);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            handler.postDelayed(runnableC59572Tsf, 250L);
        }
        C0DX.A08(-892217803, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() throws Throwable {
        FragmentActivity activity;
        int iA02 = C0DX.A02(-575955297);
        super.onStop();
        if (Build.VERSION.SDK_INT < 29 && !this.A01.A0J && ((activity = getActivity()) == null || !activity.isChangingConfigurations())) {
            A09(0);
        }
        C0DX.A08(-868057281, iA02);
    }
}
