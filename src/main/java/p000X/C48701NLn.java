package p000X;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import androidx.biometric.BiometricFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.common.dextricks.Constants;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.concurrent.Executor;
import javax.crypto.NoSuchPaddingException;
import redex.C$StoreFenceHelper;

/* renamed from: X.NLn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48701NLn {
    public C0X0 A00;

    public C48701NLn(AbstractC57294Skh abstractC57294Skh, Fragment fragment, Executor executor) {
        S8P s8p;
        if (executor == null) {
            throw AnonymousClass001.A0L("Executor must not be null.");
        }
        if (abstractC57294Skh == null) {
            throw AnonymousClass001.A0L("AuthenticationCallback must not be null.");
        }
        FragmentActivity activity = fragment.getActivity();
        C0X0 childFragmentManager = fragment.getChildFragmentManager();
        if (activity != null) {
            s8p = (S8P) new ViewModelProvider(activity).get(S8P.class);
            if (s8p != null) {
                Lifecycle lifecycle = fragment.getLifecycle();
                C48880Ncb c48880Ncb = new C48880Ncb();
                c48880Ncb.A00 = AbstractC93734aB.A1C(s8p);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lifecycle.addObserver(c48880Ncb);
            }
        } else {
            s8p = null;
        }
        this.A00 = childFragmentManager;
        if (s8p != null) {
            s8p.A0H = executor;
            s8p.A04 = abstractC57294Skh;
        }
    }

    public static void A00(C58563TSr c58563TSr, C46883MUi c46883MUi, C48701NLn c48701NLn) throws NoSuchPaddingException, Resources.NotFoundException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String str;
        C0X0 c0x0 = c48701NLn.A00;
        if (c0x0 == null) {
            str = "Unable to start authentication. Client fragment manager was null.";
        } else {
            if (!c0x0.A1S()) {
                BiometricFragment biometricFragment = (BiometricFragment) c0x0.A0a("androidx.biometric.BiometricFragment");
                if (biometricFragment == null) {
                    biometricFragment = new BiometricFragment();
                    C0A7 c0a7A0F = ECF.A0F(c0x0);
                    c0a7A0F.A0R(biometricFragment, "androidx.biometric.BiometricFragment");
                    c0a7A0F.A07();
                    c0x0.A0s();
                }
                biometricFragment.A0B(c58563TSr, c46883MUi);
                return;
            }
            str = "Unable to start authentication. Called after onSaveInstanceState().";
        }
        Log.e("BiometricPromptCompat", str);
    }

    public void A01() throws Throwable {
        String str;
        C0X0 c0x0 = this.A00;
        if (c0x0 == null) {
            str = "Unable to start authentication. Client fragment manager was null.";
        } else {
            BiometricFragment biometricFragment = (BiometricFragment) c0x0.A0a("androidx.biometric.BiometricFragment");
            if (biometricFragment != null) {
                biometricFragment.A09(3);
                return;
            }
            str = "Unable to cancel authentication. BiometricFragment not found.";
        }
        Log.e("BiometricPromptCompat", str);
    }

    public void A02(C58563TSr c58563TSr, C46883MUi c46883MUi) {
        if (c58563TSr == null) {
            throw AnonymousClass001.A0L("CryptoObject cannot be null.");
        }
        int i = c46883MUi.A00;
        if (i == 0) {
            i = 15;
        } else if ((i & 255) == 255) {
            throw AnonymousClass001.A0L("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
        }
        if (Build.VERSION.SDK_INT < 30 && (i & Constants.LOAD_RESULT_PGO) != 0) {
            throw AnonymousClass001.A0L("Crypto-based authentication is not supported for device credential prior to API 30.");
        }
        A00(c58563TSr, c46883MUi, this);
    }

    public void A03(C46883MUi c46883MUi) {
        A00(null, c46883MUi, this);
    }

    public C48701NLn(AbstractC57294Skh abstractC57294Skh, FragmentActivity fragmentActivity, Executor executor) {
        if (fragmentActivity != null) {
            if (executor != null) {
                if (abstractC57294Skh != null) {
                    C0X0 c0x0BH4 = fragmentActivity.BH4();
                    S8P s8p = (S8P) new ViewModelProvider(fragmentActivity).get(S8P.class);
                    this.A00 = c0x0BH4;
                    if (s8p != null) {
                        s8p.A0H = executor;
                        s8p.A04 = abstractC57294Skh;
                        return;
                    }
                    return;
                }
                throw AnonymousClass001.A0L("AuthenticationCallback must not be null.");
            }
            throw AnonymousClass001.A0L("Executor must not be null.");
        }
        throw AnonymousClass001.A0L("FragmentActivity must not be null.");
    }
}
