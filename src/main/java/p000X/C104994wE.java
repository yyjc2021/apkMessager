package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.4wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C104994wE implements InterfaceC44587Kz7 {
    public final C105014wG A00;
    public volatile boolean A09;
    public volatile boolean A0A;
    public volatile boolean A0B;
    public final C273418w A02 = C273318u.A00(16396);
    public final C273418w A01 = C273518x.A00(16422);
    public final C273418w A03 = C273518x.A00(49274);
    public final AtomicBoolean A05 = new AtomicBoolean(false);
    public final Set A04 = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    public volatile EnumC105004wF A08 = EnumC105004wF.A04;
    public final AtomicReference A07 = new AtomicReference(null);
    public final AtomicInteger A06 = new AtomicInteger(0);

    public C104994wE() {
        C105014wG c105014wG = (C105014wG) C272118f.A01(114727);
        final Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = c105014wG;
        if (contextA00 == null) {
            C24750yX.A0F(contextA00);
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        ((ExecutorService) this.A01.A00.get()).submit(new Runnable() { // from class: X.4wI
            public static final String __redex_internal_original_name = "InlineVideoSoundSettings$1";

            /* JADX WARN: Removed duplicated region for block: B:19:0x0044 A[PHI: r1
              0x0044: PHI (r1v3 android.media.AudioManager) = (r1v2 android.media.AudioManager), (r1v6 android.media.AudioManager) binds: [B:14:0x0036, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z;
                final C104994wE c104994wE = this;
                Context context = contextA00;
                if (context == null) {
                    C24750yX.A0F(context);
                }
                C105014wG c105014wG2 = c104994wE.A00;
                c104994wE.A08 = c105014wG2.A05() ? EnumC105004wF.A03 : EnumC105004wF.A02;
                c104994wE.A0A = c105014wG2.A04();
                C105024wH c105024wH = c105014wG2.A02;
                c104994wE.A0B = c105024wH.A07;
                boolean zA06 = c105014wG2.A06();
                EnumC105054wK enumC105054wK = EnumC105054wK.A24;
                if (c104994wE.A08 == EnumC105004wF.A02 && zA06) {
                    if (!c104994wE.A0A) {
                        AudioManager audioManagerA00 = c105014wG2.A00;
                        if (audioManagerA00 != null) {
                            AudioDeviceInfo[] devices = audioManagerA00.getDevices(2);
                            if (devices != null) {
                                C09U c09u = new C09U(devices);
                                while (c09u.hasNext()) {
                                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) c09u.next();
                                    if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4) {
                                    }
                                }
                            }
                            z = false;
                        } else {
                            if (c105024wH.A08) {
                                audioManagerA00 = C105014wG.A00();
                                c105014wG2.A00 = audioManagerA00;
                                if (audioManagerA00 != null) {
                                }
                            } else {
                                C1BN.A09();
                                C105014wG.A01(c105014wG2);
                            }
                            z = false;
                        }
                    }
                    z = true;
                    break;
                }
                z = false;
                c104994wE.A09 = z;
                c104994wE.A05.set(false);
                C104994wE.A01(c104994wE, enumC105054wK);
                C03Z.A00(new C0OQ(new InterfaceC09600Lq() { // from class: X.4wR
                    @Override // p000X.InterfaceC09600Lq
                    public ArrayList Aty() {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new IntentFilter("android.media.RINGER_MODE_CHANGED"));
                        return arrayList;
                    }

                    @Override // p000X.InterfaceC09600Lq
                    public void CO9(Context context2, Intent intent, C0NL c0nl) {
                        C104994wE c104994wE2 = c104994wE;
                        C104994wE.A00(c104994wE2);
                        ((C52R) C273418w.A0D(c104994wE2.A03)).A0G(new C56264RzG(c104994wE2, 9));
                    }
                }), context, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C104994wE c104994wE) {
        boolean z;
        EnumC105054wK enumC105054wK;
        boolean z2;
        boolean z3;
        AtomicBoolean atomicBoolean;
        EnumC105054wK enumC105054wK2;
        boolean z4;
        C105014wG c105014wG = c104994wE.A00;
        c104994wE.A0A = c105014wG.A04();
        if (c104994wE.A0A || !c104994wE.A0B) {
            z = false;
        } else {
            z = true;
            if (!c104994wE.A09) {
            }
        }
        if ((c105014wG.A06() || c105014wG.A02.A03) && z) {
            enumC105054wK = EnumC105054wK.A08;
            z2 = false;
        } else if (c104994wE.A0A && c104994wE.A0B) {
            z3 = true;
            if (c104994wE.A09) {
            }
            if (c105014wG.A06()) {
            }
            if (c104994wE.A0A) {
                if (c104994wE.A0A) {
                    return;
                } else {
                    return;
                }
            }
            if (atomicBoolean.get() == z4) {
            }
        } else {
            z3 = false;
            if (c105014wG.A06() || !z3) {
                if (c104994wE.A0A && c104994wE.A0B) {
                    atomicBoolean = c104994wE.A05;
                    if (atomicBoolean.get()) {
                        enumC105054wK2 = EnumC105054wK.A08;
                        z4 = false;
                    }
                } else {
                    if (c104994wE.A0A || !c104994wE.A0B) {
                        return;
                    }
                    atomicBoolean = c104994wE.A05;
                    if (atomicBoolean.get()) {
                        return;
                    }
                    enumC105054wK2 = EnumC105054wK.A08;
                    z4 = true;
                }
                if (atomicBoolean.get() == z4) {
                    atomicBoolean.set(z4);
                    C1BN.A09();
                    AbstractC93754aD.A0I(c104994wE.A02).post(new RunnableC105074wQ(c104994wE, enumC105054wK2));
                    return;
                }
                return;
            }
            enumC105054wK = EnumC105054wK.A08;
            z2 = true;
        }
        c104994wE.D4o(enumC105054wK, null, z2);
    }

    public static void A01(C104994wE c104994wE, EnumC105054wK enumC105054wK) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        ((Handler) c104994wE.A02.A00.get()).post(new RunnableC105074wQ(c104994wE, enumC105054wK));
        c104994wE.A00.A03(enumC105054wK, c104994wE.A09);
    }

    @Override // p000X.InterfaceC44587Kz7
    public boolean BbM() {
        return this.A09;
    }

    @Override // p000X.InterfaceC44587Kz7
    public synchronized void Ccw() {
        AtomicReference atomicReference = this.A07;
        EnumC105004wF enumC105004wF = (EnumC105004wF) atomicReference.get();
        if (enumC105004wF != null) {
            this.A08 = enumC105004wF;
            atomicReference.set(null);
        }
        boolean zA04 = this.A00.A04();
        if (this.A0A != zA04) {
            this.A0A = zA04;
            A00(this);
        }
    }

    @Override // p000X.InterfaceC44587Kz7
    public synchronized void Cd4() {
        this.A07.set(this.A08);
        this.A08 = EnumC105004wF.A04;
        this.A0A = this.A00.A04();
    }

    @Override // p000X.InterfaceC44587Kz7
    public void Cm6(JWK jwk) {
        C24750yX.A0G(jwk, 0);
        Set set = this.A04;
        C24750yX.A0B(set);
        synchronized (set) {
            set.add(jwk);
        }
    }

    @Override // p000X.InterfaceC44587Kz7
    public void D4o(EnumC105054wK enumC105054wK, String str, boolean z) {
        C24750yX.A0G(enumC105054wK, 1);
        if (this.A09 != z) {
            if (enumC105054wK == EnumC105054wK.A2g) {
                ((C52R) C273418w.A0D(this.A03)).A0H(new C56264RzG(this, 9), str);
            }
            this.A09 = z;
            A01(this, enumC105054wK);
        }
    }

    @Override // p000X.InterfaceC44587Kz7
    public void DGn(JWK jwk) {
        C24750yX.A0G(jwk, 0);
        Set set = this.A04;
        C24750yX.A0B(set);
        synchronized (set) {
            set.remove(jwk);
        }
    }
}
