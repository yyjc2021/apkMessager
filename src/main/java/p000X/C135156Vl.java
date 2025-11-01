package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.environment.hintcard.proactivewarning.ProactiveWarningBottomSheetFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import java.lang.ref.WeakReference;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.6Vl */
/* loaded from: classes4.dex */
public final class C135156Vl extends EDI implements InterfaceC90424Jx {
    public InterfaceC50852OfO A00;
    public EnumC113335Tj A01;
    public ProactiveWarningInfo A02;
    public ThreadSummary A03;
    public C141526ji A04;
    public C141496jf A05;
    public MigColorScheme A06;
    public User A07;
    public WeakReference A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final FbUserSession A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final AtomicReference A0N;
    public final Context A0O;
    public volatile boolean A0P;

    public C135156Vl(Context context) {
        C24750yX.A0G(context, 1);
        this.A0O = context;
        this.A06 = LightColorScheme.A00();
        this.A0H = C273518x.A00(16962);
        this.A0K = C273318u.A00(131615);
        this.A0I = C273318u.A00(67131);
        this.A0G = C273518x.A00(67668);
        this.A0M = C273518x.A00(68374);
        this.A0J = C273518x.A00(67545);
        this.A0N = new AtomicReference(EnumC135166Vm.A04);
        this.A0L = C273318u.A00(67134);
        this.A0C = ((C19p) C272118f.A01(66011)).A02();
        this.A0F = C273318u.A01(context, 66758);
        this.A0D = C273318u.A00(67969);
        this.A0E = C273318u.A01(context, 83191);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, C135156Vl c135156Vl) {
        ProactiveWarningBottomSheetFragment proactiveWarningBottomSheetFragment;
        boolean z;
        ProactiveWarningBottomSheetFragment proactiveWarningBottomSheetFragment2;
        if (!A03(c135156Vl)) {
            C141526ji c141526ji = c135156Vl.A04;
            if (c141526ji != null) {
                c141526ji.A03();
            }
            A02(c135156Vl, false, false);
            return;
        }
        if (c135156Vl.A02 != null) {
            FbUserSession fbUserSession2 = c135156Vl.A0C;
            ThreadSummary threadSummary = c135156Vl.A03;
            if (threadSummary != null) {
                ThreadKey threadKey = threadSummary.A0i;
                C24750yX.A0C(threadKey);
                C118945is c118945is = (C118945is) C273418w.A0D(c135156Vl.A0K);
                String strA14 = AbstractC93734aB.A14(threadKey);
                C24750yX.A0G(fbUserSession2, 2);
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession2;
                if (fbUserSessionImpl.A04 || C273418w.A0B(c118945is.A01).AxM(AbstractC118955it.A01(fbUserSessionImpl.A00, strA14, 1), 0L) <= 0) {
                    ProactiveWarningInfo proactiveWarningInfo = c135156Vl.A02;
                    WeakReference weakReference = c135156Vl.A08;
                    if (((EDI) c135156Vl).A00 != null && proactiveWarningInfo != null && weakReference != null && weakReference.get() != null && !c135156Vl.A0A) {
                        D9C d9c = (D9C) c135156Vl.A0E.get();
                        ThreadSummary threadSummary2 = c135156Vl.A03;
                        ProactiveWarningInfo proactiveWarningInfo2 = c135156Vl.A02;
                        d9c.A05(fbUserSession2, threadSummary2, EnumC113315Th.A0I, proactiveWarningInfo2 != null ? proactiveWarningInfo2.A02 : null);
                        C6SV c6sv = (C6SV) weakReference.get();
                        if (c6sv != null) {
                            c6sv.A00();
                        }
                        c135156Vl.A09 = false;
                        C141526ji c141526ji2 = c135156Vl.A04;
                        if (c141526ji2 != null) {
                            c141526ji2.A02();
                        }
                        C135676Xs c135676Xs = (C135676Xs) c135156Vl.A04();
                        MigColorScheme migColorScheme = c135156Vl.A06;
                        C24750yX.A0G(migColorScheme, 1);
                        C0X0 c0x0 = c135676Xs.A02;
                        Fragment fragmentA0a = c0x0.A0a("proactive_warning_tag");
                        if (fragmentA0a instanceof ProactiveWarningBottomSheetFragment) {
                            proactiveWarningBottomSheetFragment = (ProactiveWarningBottomSheetFragment) fragmentA0a;
                            c135676Xs.A00 = proactiveWarningBottomSheetFragment;
                            z = true;
                            if (proactiveWarningBottomSheetFragment != null) {
                            }
                            proactiveWarningBottomSheetFragment2 = c135676Xs.A00;
                            if (proactiveWarningBottomSheetFragment2 != null) {
                                proactiveWarningBottomSheetFragment2.A00 = c135676Xs.A01;
                            }
                            if (!z && !c0x0.A1S() && proactiveWarningBottomSheetFragment2 != null) {
                                proactiveWarningBottomSheetFragment2.A0t(c0x0, "proactive_warning_tag");
                            }
                            c135156Vl.A0P = true;
                        } else {
                            proactiveWarningBottomSheetFragment = new ProactiveWarningBottomSheetFragment();
                            c135676Xs.A00 = proactiveWarningBottomSheetFragment;
                            z = false;
                        }
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("warning_info_key", proactiveWarningInfo);
                        bundleA0G.putParcelable("color_scheme_key", migColorScheme);
                        proactiveWarningBottomSheetFragment.setArguments(bundleA0G);
                        proactiveWarningBottomSheetFragment2 = c135676Xs.A00;
                        if (proactiveWarningBottomSheetFragment2 != null) {
                        }
                        if (!z) {
                            proactiveWarningBottomSheetFragment2.A0t(c0x0, "proactive_warning_tag");
                        }
                        c135156Vl.A0P = true;
                    }
                }
            }
        }
        if (c135156Vl.A0N.get() == EnumC135166Vm.A04) {
            try {
                C141526ji c141526ji3 = c135156Vl.A04;
                if (c141526ji3 != null) {
                    c141526ji3.A04();
                }
                c135156Vl.A00 = ((C4GA) c135156Vl.A0H.A00.get()).DDr("upsell_report_block_composer_proactive_warning", new AnonymousClass958(c135156Vl, fbUserSession, 4));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    public static final void A01(C135156Vl c135156Vl) {
        FbUserSession fbUserSession = c135156Vl.A0C;
        ThreadSummary threadSummary = c135156Vl.A03;
        if (threadSummary != null && threadSummary.A0i != null && c135156Vl.A02 != null) {
            ((C118945is) C273418w.A0D(c135156Vl.A0K)).A00(fbUserSession, AbstractC93734aB.A14(threadSummary.A0i), 1, true);
        }
        A02(c135156Vl, true, false);
        ThreadSummary threadSummary2 = c135156Vl.A03;
        if (threadSummary2 != null) {
            C273418w.A0G(c135156Vl.A0L);
            if (C18N.A1X(C1CO.A0A(fbUserSession), 36315060885136809L)) {
                try {
                    ((AnonymousClass469) C273418w.A0D(c135156Vl.A0H)).submit(new AnonymousClass958(c135156Vl, threadSummary2, 3));
                } catch (RejectedExecutionException unused) {
                }
            }
        }
    }

    public static final void A02(C135156Vl c135156Vl, boolean z, boolean z2) {
        FragmentActivity activity;
        Object obj = ((EDI) c135156Vl).A00;
        if (obj != null) {
            C135676Xs c135676Xs = (C135676Xs) obj;
            ProactiveWarningBottomSheetFragment proactiveWarningBottomSheetFragment = c135676Xs.A00;
            if (proactiveWarningBottomSheetFragment != null && !proactiveWarningBottomSheetFragment.isStateSaved()) {
                proactiveWarningBottomSheetFragment.A0z();
                if (z2 && (activity = proactiveWarningBottomSheetFragment.getActivity()) != null) {
                    activity.dispatchKeyEvent(new KeyEvent(0, 4));
                    activity.dispatchKeyEvent(new KeyEvent(1, 4));
                }
                c135676Xs.A00 = null;
            }
            WeakReference weakReference = c135156Vl.A08;
            C6SV c6sv = weakReference != null ? (C6SV) weakReference.get() : null;
            if (z && c6sv != null) {
                c6sv.A00();
            }
            c135156Vl.A03 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(C135156Vl c135156Vl) {
        boolean z;
        ThreadKey threadKey;
        User user;
        boolean z2;
        ThreadSummary threadSummary = c135156Vl.A03;
        if (threadSummary == null || threadSummary.A0H == 0) {
            z = false;
        } else {
            C273418w.A0G(c135156Vl.A0L);
            z = true;
            if (!C18N.A1X(C1CO.A0A(c135156Vl.A0C), 36315060885136809L)) {
            }
        }
        if (((EDI) c135156Vl).A00 == null || z || threadSummary == null || (threadKey = threadSummary.A0i) == null) {
            return false;
        }
        if ((!ThreadKey.A0q(threadKey) && !threadKey.A1X()) || (user = c135156Vl.A07) == null || user.A02() != C2MA.NOT_BLOCKED || user.A0D()) {
            return false;
        }
        FbUserSession fbUserSession = c135156Vl.A0C;
        C0M4 c0m4 = c135156Vl.A0K.A00;
        C118945is c118945is = (C118945is) c0m4.get();
        String strA0z = threadKey.A0z();
        C24750yX.A0C(strA0z);
        boolean zA01 = c118945is.A01(fbUserSession, strA0z, 1);
        C118945is c118945is2 = (C118945is) c0m4.get();
        String strA0z2 = threadKey.A0z();
        C24750yX.A0C(strA0z2);
        boolean zA012 = c118945is2.A01(fbUserSession, strA0z2, 0);
        C118945is c118945is3 = (C118945is) c0m4.get();
        String strA0z3 = threadKey.A0z();
        C24750yX.A0C(strA0z3);
        C24750yX.A0G(fbUserSession, 2);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (!fbUserSessionImpl.A04) {
            z2 = ((FbSharedPreferences) c118945is3.A01.A00.get()).AxM(AbstractC118955it.A01(fbUserSessionImpl.A00, strA0z3, 1), 0L) > 0;
        }
        if (zA01 || zA012 || z2) {
            return false;
        }
        c135156Vl.A0I.A00.get();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312595573249368L);
    }

    @Override // p000X.EDI
    public void A05() {
        if (super.A00 != null) {
            ((C476427v) C273418w.A0D(this.A0G)).A02(this);
        }
        InterfaceC50852OfO interfaceC50852OfO = this.A00;
        if (interfaceC50852OfO != null && !interfaceC50852OfO.isCancelled()) {
            interfaceC50852OfO.cancel(true);
        }
        super.A00 = null;
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(39);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        ProactiveWarningBottomSheetFragment proactiveWarningBottomSheetFragment;
        C24750yX.A0G(c4gi, 0);
        if (c4gi.AVp() == 39) {
            DIC dic = (DIC) c4gi;
            C24750yX.A0G(dic, 0);
            if (super.A00 == null || !this.A0B) {
                return;
            }
            ProactiveWarningInfo proactiveWarningInfo = dic.A00;
            int i = proactiveWarningInfo.A00;
            ThreadSummary threadSummary = this.A03;
            if (threadSummary == null || !C24750yX.areEqual(dic.A01, threadSummary.A0i)) {
                return;
            }
            if (!(proactiveWarningInfo.equals(this.A02) && (proactiveWarningBottomSheetFragment = ((C135676Xs) A04()).A00) != null && proactiveWarningBottomSheetFragment.isVisible()) && i == 1) {
                this.A02 = proactiveWarningInfo;
                A00(this.A0C, this);
            }
        }
    }
}
