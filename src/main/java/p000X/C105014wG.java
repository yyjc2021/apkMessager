package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.media.AudioManager;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Calendar;

/* renamed from: X.4wG */
/* loaded from: classes4.dex */
public final class C105014wG {
    public static final String A09 = C105014wG.class.getName();
    public AudioManager A00;
    public C28051Cd A01;
    public final C105024wH A02;
    public final C28051Cd A06;
    public final Resources A07;
    public final WindowManager A08;
    public final C273418w A04 = C273518x.A00(65663);
    public final C273418w A03 = C273518x.A00(65727);
    public final C273418w A05 = C273518x.A00(131091);

    public C105014wG() {
        C4JC c4jcA06 = AbstractC28041Cc.A02.A06("sound_toggle_label_shown_times");
        C24750yX.A0C(c4jcA06);
        this.A06 = (C28051Cd) c4jcA06;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (contextA00 == null) {
            C24750yX.A0F(contextA00);
        }
        C24750yX.A0G(contextA00, 1);
        WindowManager windowManager = (WindowManager) C28231Dh.A01(contextA00, 131208);
        ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).Ac4(36312947761485981L);
        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).Ac4(36312947766073520L);
        boolean zAc42 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).Ac4(36312947766007983L);
        boolean zAc43 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).Ac4(2342155956979833009L);
        boolean zAc44 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).Ac4(36312947766204594L);
        ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).Ac4(36312947766270131L);
        boolean zAc45 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).Ac4(36312947766663350L);
        int iAxI = (int) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).AxI(36594422743435472L);
        int iAxI2 = (int) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).AxI(36594422743501009L);
        C105024wH c105024wH = new C105024wH();
        c105024wH.A07 = true;
        c105024wH.A06 = zAc43;
        c105024wH.A03 = true;
        c105024wH.A02 = "v1";
        c105024wH.A04 = zAc42;
        c105024wH.A09 = zAc4;
        c105024wH.A08 = zAc44;
        c105024wH.A05 = zAc45;
        c105024wH.A00 = iAxI;
        c105024wH.A01 = iAxI2;
        this.A02 = c105024wH;
        this.A07 = contextA00.getResources();
        if (!c105024wH.A08) {
            Object systemService = contextA00.getSystemService("audio");
            if (systemService == null) {
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                throw C0RU.createAndThrow();
            }
            this.A00 = (AudioManager) systemService;
        }
        this.A01 = (C28051Cd) this.A06.A06(this.A02.A02);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A04.A00.get();
        C28051Cd c28051Cd = this.A01;
        C24750yX.A0F(c28051Cd);
        fbSharedPreferences.Atr(c28051Cd, 0);
        this.A08 = windowManager;
        windowManager.getDefaultDisplay().getSize(new Point());
    }

    public static final AudioManager A00() {
        try {
            Object systemService = FbInjector.A00().getSystemService("audio");
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            return (AudioManager) systemService;
        } catch (Exception e) {
            String str = A09;
            C24750yX.A0D(str);
            AbstractC19000nL.A04(str, "Failed to obtain AudioManager", e);
            return null;
        }
    }

    public static final void A01(C105014wG c105014wG) {
        C273418w.A06(c105014wG.A03).DBH(new C09D(C09D.A01(A09, "AudioManager is NULL")));
    }

    public final int A02() {
        int streamVolume;
        int streamMaxVolume;
        if (this.A02.A08 && this.A00 == null) {
            this.A00 = A00();
        }
        try {
            AudioManager audioManager = this.A00;
            C24750yX.A0F(audioManager);
            streamVolume = audioManager.getStreamVolume(3);
        } catch (NullPointerException unused) {
            C273418w.A06(this.A03).DBH(new C09D(C09D.A01(A09, "AudioManager throws NPE.")));
            streamVolume = 0;
        }
        AudioManager audioManager2 = this.A00;
        if (audioManager2 == null || (streamMaxVolume = audioManager2.getStreamMaxVolume(3)) == 0) {
            return 0;
        }
        return (streamVolume * 100) / streamMaxVolume;
    }

    public final void A03(EnumC105054wK enumC105054wK, boolean z) {
        EnumC105054wK enumC105054wK2 = EnumC105054wK.A2g;
        if (enumC105054wK == enumC105054wK2) {
            C105024wH c105024wH = this.A02;
            if ((c105024wH.A09 && C18N.A1W(C273418w.A0B(this.A04), AbstractC105044wJ.A03)) || c105024wH.A04) {
                return;
            }
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (enumC105054wK2 == enumC105054wK) {
            C18N.A1I(C273418w.A0A(this.A04), AbstractC105044wJ.A02, z);
        }
    }

    public final boolean A04() {
        AudioManager audioManagerA00 = this.A00;
        if (audioManagerA00 == null) {
            if (!this.A02.A08) {
                C1BN.A09();
                A01(this);
                return false;
            }
            audioManagerA00 = A00();
            this.A00 = audioManagerA00;
            if (audioManagerA00 == null) {
                return false;
            }
        }
        return audioManagerA00.getStreamVolume(3) > 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0011, code lost:
    
        if (r0 != null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A05() {
        AudioManager audioManagerA00 = this.A00;
        if (audioManagerA00 == null) {
            if (this.A02.A08) {
                audioManagerA00 = A00();
                this.A00 = audioManagerA00;
            } else {
                C1BN.A09();
                A01(this);
            }
            return false;
        }
        return audioManagerA00.isMusicActive();
    }

    public final boolean A06() {
        C105024wH c105024wH = this.A02;
        if (c105024wH.A05) {
            int i = c105024wH.A00;
            int i2 = c105024wH.A01;
            int i3 = Calendar.getInstance().get(11);
            if (i3 >= i || i3 <= i2) {
                return false;
            }
        }
        return ((FbSharedPreferences) this.A04.A00.get()).Ac7(AbstractC105044wJ.A02, c105024wH.A06);
    }
}
