package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.profile.ProfilePopoverFragment;
import com.facebook.messaging.profile.bottomsheet.ProfileBottomSheetFragment;
import com.facebook.messaging.profile.common.ProfileBottomSheetFragmentParams;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.User;
import com.facebook.widget.popover.SimplePopoverFragment;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HFD implements Runnable {
    public static final String __redex_internal_original_name = "MessengerProfileFragmentLauncher$launchProfile$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ InterfaceC875145m A03;
    public final /* synthetic */ ProfileFragmentParams A04;
    public final /* synthetic */ C21211ACs A05;

    public HFD(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, ProfileFragmentParams profileFragmentParams, C21211ACs c21211ACs) {
        this.A05 = c21211ACs;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = c0x0;
        this.A03 = interfaceC875145m;
        this.A04 = profileFragmentParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015c  */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean zBaj;
        EnumC28011By enumC28011By;
        EnumC28011By enumC28011By2;
        ProfileBottomSheetFragment profileBottomSheetFragment;
        ThreadKey threadKeyA0T;
        User userA00;
        ProfilePopoverFragment profilePopoverFragment;
        int i;
        ?? r3;
        C21211ACs c21211ACs = this.A05;
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        C0X0 c0x0 = this.A01;
        InterfaceC875145m interfaceC875145m = this.A03;
        ProfileFragmentParams profileFragmentParams = this.A04;
        if (c0x0 == null) {
            if (interfaceC875145m != null) {
                zBaj = interfaceC875145m.Baj();
            }
            enumC28011By = EnumC28011By.A0F;
            enumC28011By2 = profileFragmentParams.A00;
            if (enumC28011By != enumC28011By2 || EnumC28011By.A0E == enumC28011By2) {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                MigColorScheme migColorScheme = profileFragmentParams.A01;
                ParcelableSecondaryData parcelableSecondaryData = profileFragmentParams.A03;
                String str = profileFragmentParams.A05;
                String str2 = profileFragmentParams.A01().A02;
                C2N6.A07(str2, "entryPoint");
                User userA002 = profileFragmentParams.A00();
                HashSet hashSetA0e = AbstractC93764aE.A0e("user", hashSetA0x, hashSetA0x);
                ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams = new ProfileBottomSheetFragmentParams();
                profileBottomSheetFragmentParams.A02 = migColorScheme;
                C2N6.A07(str2, "entryPoint");
                profileBottomSheetFragmentParams.A05 = str2;
                profileBottomSheetFragmentParams.A04 = parcelableSecondaryData;
                profileBottomSheetFragmentParams.A01 = enumC28011By2;
                profileBottomSheetFragmentParams.A00 = null;
                profileBottomSheetFragmentParams.A06 = str;
                profileBottomSheetFragmentParams.A03 = userA002;
                profileBottomSheetFragmentParams.A07 = Collections.unmodifiableSet(hashSetA0e);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (interfaceC875145m == null) {
                    profileBottomSheetFragment = new ProfileBottomSheetFragment();
                    profileBottomSheetFragment.A00 = interfaceC875145m;
                } else {
                    profileBottomSheetFragment = new ProfileBottomSheetFragment();
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("profile_fragment_params", profileBottomSheetFragmentParams);
                profileBottomSheetFragment.setArguments(bundleA0G);
                if (c0x0 != null) {
                    profileBottomSheetFragment.A0x(c0x0, "ProfileBottomSheetFragment");
                }
                AbstractC272018e.A05(147743);
                GAa gAa = new GAa(context, userA002.A0n);
                threadKeyA0T = ECG.A0T(str);
                if (threadKeyA0T == null) {
                    gAa.A00(profileBottomSheetFragment, new C34559GbW(bundleA0G, profileBottomSheetFragment, 9), fbUserSession, threadKeyA0T);
                    return;
                } else {
                    if (c0x0 != null) {
                        profileBottomSheetFragment.A0x(c0x0, "ProfileBottomSheetFragment");
                        return;
                    }
                    return;
                }
            }
            AbstractC272018e.A05(147743);
            if (interfaceC875145m != null) {
                ContextualProfileLoggingData contextualProfileLoggingDataA01 = profileFragmentParams.A01();
                if (contextualProfileLoggingDataA01 == null) {
                    return;
                }
                userA00 = profileFragmentParams.A00();
                String strA1H = ECF.A1H(userA00);
                profilePopoverFragment = new ProfilePopoverFragment();
                i = 2;
                profilePopoverFragment.A0q(2, C01942._name_removed__res_0x7f1f0307);
                r3 = 0;
                ((SimplePopoverFragment) profilePopoverFragment).A06 = false;
                profilePopoverFragment.A02 = contextualProfileLoggingDataA01;
                profilePopoverFragment.A03 = strA1H;
                profilePopoverFragment.A01 = new C206959rl(interfaceC875145m, c21211ACs);
                interfaceC875145m.DA5(profilePopoverFragment, C18M.A00(144));
            } else {
                if (c0x0 == null) {
                    return;
                }
                userA00 = profileFragmentParams.A00();
                String strA1H2 = ECF.A1H(userA00);
                ContextualProfileLoggingData contextualProfileLoggingDataA012 = profileFragmentParams.A01();
                C24750yX.A0C(contextualProfileLoggingDataA012);
                profilePopoverFragment = new ProfilePopoverFragment();
                i = 2;
                profilePopoverFragment.A0q(2, C01942._name_removed__res_0x7f1f0307);
                r3 = 0;
                ((SimplePopoverFragment) profilePopoverFragment).A06 = false;
                profilePopoverFragment.A02 = contextualProfileLoggingDataA012;
                profilePopoverFragment.A03 = strA1H2;
                profilePopoverFragment.A0x(c0x0, C18M.A00(144));
                ((C205879pg) C273418w.A0D(c21211ACs.A01)).A00 = true;
            }
            GAa gAa2 = new GAa(context, userA00.A0n);
            C34563Gba c34563Gba = new C34563Gba(4, profileFragmentParams, fbUserSession, profilePopoverFragment, gAa2);
            LiveData liveDataA00 = ((C30299EHe) C273418w.A0D(gAa2.A01)).A00(gAa2.A02);
            C24750yX.A0G(liveDataA00, i);
            C32877Fdr c32877Fdr = new C32877Fdr();
            c32877Fdr.A01 = fbUserSession;
            c32877Fdr.A00 = liveDataA00;
            c32877Fdr.A02 = new AtomicBoolean(r3);
            C$StoreFenceHelper.DUMMY_VOLATILE = r3;
            c32877Fdr.A00(profilePopoverFragment, c34563Gba);
            return;
        }
        if (C0A0.A00(context) == null || ((C205879pg) C273418w.A0D(c21211ACs.A01)).A00) {
            return;
        } else {
            zBaj = C0A8.A01(c0x0);
        }
        if (!zBaj) {
            return;
        }
        enumC28011By = EnumC28011By.A0F;
        enumC28011By2 = profileFragmentParams.A00;
        if (enumC28011By != enumC28011By2) {
        }
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        MigColorScheme migColorScheme2 = profileFragmentParams.A01;
        ParcelableSecondaryData parcelableSecondaryData2 = profileFragmentParams.A03;
        String str3 = profileFragmentParams.A05;
        String str22 = profileFragmentParams.A01().A02;
        C2N6.A07(str22, "entryPoint");
        User userA0022 = profileFragmentParams.A00();
        HashSet hashSetA0e2 = AbstractC93764aE.A0e("user", hashSetA0x2, hashSetA0x2);
        ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams2 = new ProfileBottomSheetFragmentParams();
        profileBottomSheetFragmentParams2.A02 = migColorScheme2;
        C2N6.A07(str22, "entryPoint");
        profileBottomSheetFragmentParams2.A05 = str22;
        profileBottomSheetFragmentParams2.A04 = parcelableSecondaryData2;
        profileBottomSheetFragmentParams2.A01 = enumC28011By2;
        profileBottomSheetFragmentParams2.A00 = null;
        profileBottomSheetFragmentParams2.A06 = str3;
        profileBottomSheetFragmentParams2.A03 = userA0022;
        profileBottomSheetFragmentParams2.A07 = Collections.unmodifiableSet(hashSetA0e2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (interfaceC875145m == null) {
        }
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putParcelable("profile_fragment_params", profileBottomSheetFragmentParams2);
        profileBottomSheetFragment.setArguments(bundleA0G2);
        if (c0x0 != null) {
        }
        AbstractC272018e.A05(147743);
        GAa gAa3 = new GAa(context, userA0022.A0n);
        threadKeyA0T = ECG.A0T(str3);
        if (threadKeyA0T == null) {
        }
    }
}
