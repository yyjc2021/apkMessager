package p000X;

import android.os.Handler;
import android.util.Log;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.concurrent.Callable;

/* renamed from: X.5Zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114565Zz implements InterfaceC13200bS, InterfaceC09840My, C0JR {
    public C04O A00;
    public C04O A01;
    public Runnable A02;
    public Callable A03;
    public final C04O A04;
    public final EnumC114595a2 A05;
    public final EnumC114595a2 A06;

    public C114565Zz(InterfaceC90164Io interfaceC90164Io) {
        EnumC114595a2 enumC114595a2;
        C04O c04o;
        C04O c04o2 = C04O.GREEN;
        this.A01 = c04o2;
        this.A00 = c04o2;
        this.A03 = new Callable() { // from class: X.5a0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C18N.A0g();
            }
        };
        this.A02 = new Runnable() { // from class: X.5a1
            public static final String __redex_internal_original_name = "MemoryRedAppDestroyer$Config$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
            }
        };
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164Io;
        this.A06 = !mobileConfigUnsafeContext.Ac4(36316787463368313L) ? EnumC114595a2.DISABLED : EnumC114595a2.IN_DANGER_ZONE;
        if (mobileConfigUnsafeContext.Ac4(36316787463171702L)) {
            enumC114595a2 = EnumC114595a2.IN_DANGER_ZONE;
            this.A05 = enumC114595a2;
            c04o = C04O.YELLOW;
        } else {
            enumC114595a2 = EnumC114595a2.DISABLED;
            this.A05 = enumC114595a2;
            c04o = C04O.RED;
        }
        this.A04 = c04o;
        EnumC114595a2 enumC114595a22 = this.A06;
        EnumC114595a2 enumC114595a23 = EnumC114595a2.DISABLED;
        if (enumC114595a22 == enumC114595a23 && enumC114595a2 == enumC114595a23) {
            return;
        }
        C19510oB.A04(this, false);
    }

    @Override // p000X.InterfaceC09840My
    public void BoP(C04O c04o) {
        this.A00 = c04o;
    }

    @Override // p000X.InterfaceC13200bS
    public void BpL() {
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    @Override // p000X.InterfaceC13200bS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BpQ() {
        boolean z;
        C04O c04o;
        C04O c04o2;
        C04O c04o3;
        C04O c04o4;
        EnumC114595a2 enumC114595a2 = this.A06;
        EnumC114595a2 enumC114595a22 = EnumC114595a2.IN_DANGER_ZONE;
        if (enumC114595a2 == enumC114595a22) {
            z = this.A01 == C04O.RED;
        }
        EnumC114595a2 enumC114595a23 = this.A05;
        boolean z2 = enumC114595a23 == enumC114595a22 && ((c04o = this.A00) != (c04o2 = C04O.RED) ? c04o == (c04o3 = C04O.YELLOW) && this.A04 == c04o3 : (c04o4 = this.A04) == C04O.YELLOW || c04o4 == c04o2);
        if (z || z2) {
            final String str = String.format("Expected application restart due to Memory-Red. JavaMode: %s, SpaceMode: %s, JavaState: %s, SpaceState: %s, SpaceThreshold: %s", enumC114595a2, enumC114595a23, this.A01, this.A00, this.A04);
            final Callable callable = this.A03;
            final Runnable runnable = this.A02;
            C24750yX.A0J(callable, runnable);
            final Handler handlerA09 = AnonymousClass001.A09();
            final Runnable runnable2 = new Runnable() { // from class: X.0mK
                public static final String __redex_internal_original_name = "AppExitUtil$exitWhenNextInBackground$killIfInBackground$1";

                @Override // java.lang.Runnable
                public final void run() {
                    if (C19510oB.A09() || AnonymousClass001.A1U(callable.call())) {
                        return;
                    }
                    Log.e("AppExitUtil", "Killing process in background.");
                    runnable.run();
                    String str2 = str;
                    C24750yX.A0F(str2);
                    C00B.A00(str2);
                }
            };
            if (!C19510oB.A09()) {
                handlerA09.postDelayed(runnable2, LocationComponentOptions.STALE_STATE_DELAY_MS);
            }
            C19510oB.A04(new InterfaceC13200bS() { // from class: X.0mJ
                @Override // p000X.InterfaceC13200bS
                public void BpL() {
                }

                @Override // p000X.InterfaceC13200bS
                public void BpQ() {
                    handlerA09.postDelayed(runnable2, LocationComponentOptions.STALE_STATE_DELAY_MS);
                }
            }, false);
        }
    }

    @Override // p000X.C0JR
    public void CAh(C04O c04o) {
        this.A01 = c04o;
    }
}
