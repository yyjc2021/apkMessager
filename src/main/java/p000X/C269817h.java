package p000X;

import com.facebook.errorreporting.lacrima.common.asl.aslnative.AppStateLoggerNative;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.17h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C269817h implements C0qG {

    /* renamed from: $t */
    public final int f47$t;

    public C269817h(int i) {
        this.f47$t = i;
    }

    @Override // p000X.C0qG
    public void C6g(boolean z) {
        switch (this.f47$t) {
            case 0:
                AnonymousClass040 anonymousClass040 = C059903x.A0C;
                if (anonymousClass040 != null) {
                    List list = ((AbstractC09290Jw) anonymousClass040).A00;
                    synchronized (list) {
                        if (z) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((C0M3) it.next()).onForeground();
                            }
                            return;
                        } else {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((C0M3) it2.next()).onBackground();
                            }
                            return;
                        }
                    }
                }
                return;
            case 1:
                synchronized (AnonymousClass003.class) {
                    AnonymousClass003.A00 = true;
                    AnonymousClass003.A01 = z;
                    synchronized (AppStateLoggerNative.class) {
                        if (AppStateLoggerNative.sAppStateLoggerNativeInited) {
                            AppStateLoggerNative.appInForeground(z, z);
                        } else {
                            C18960nH.A0F("AppStateLoggerNative", "AppStateLoggerNative.initializeNativeCrashReporting not called.");
                        }
                    }
                }
                return;
            default:
                return;
        }
    }
}
