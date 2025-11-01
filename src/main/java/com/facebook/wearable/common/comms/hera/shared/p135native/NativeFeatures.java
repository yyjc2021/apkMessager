package com.facebook.wearable.common.comms.hera.shared.p135native;

import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import kotlin.jvm.functions.Function0;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RQ;
import p000X.C18P;

/* loaded from: classes10.dex */
public final class NativeFeatures {
    public static final NativeFeatures INSTANCE = new NativeFeatures();
    public static final C0K4 hasAudio$delegate;
    public static final C0K4 hasHostRsys$delegate;
    public static final C0K4 hasLoopbackAudio$delegate;
    public static final C0K4 hasMockAudio$delegate;
    public static final C0K4 hasRsysAdapters$delegate;
    public static final C0K4 hasRsysAudio$delegate;
    public static final C0K4 hasWearablesAudio$delegate;

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.native.NativeFeatures$hasAudio$2 */
    public final class C03472 extends C0RQ implements Function0 {
        public static final C03472 INSTANCE = new C03472();

        public C03472() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            synchronized (HeraNativeLoader.INSTANCE) {
            }
            return Boolean.valueOf(NativeFeatures.INSTANCE.hasAudio());
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.native.NativeFeatures$hasHostRsys$2 */
    public final class C03482 extends C0RQ implements Function0 {
        public static final C03482 INSTANCE = new C03482();

        public C03482() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            synchronized (HeraNativeLoader.INSTANCE) {
            }
            return Boolean.valueOf(NativeFeatures.INSTANCE.hasHostRsys());
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.native.NativeFeatures$hasLoopbackAudio$2 */
    public final class C03492 extends C0RQ implements Function0 {
        public static final C03492 INSTANCE = new C03492();

        public C03492() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            synchronized (HeraNativeLoader.INSTANCE) {
            }
            return Boolean.valueOf(NativeFeatures.INSTANCE.hasLoopbackAudio());
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.native.NativeFeatures$hasMockAudio$2 */
    public final class C03502 extends C0RQ implements Function0 {
        public static final C03502 INSTANCE = new C03502();

        public C03502() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            synchronized (HeraNativeLoader.INSTANCE) {
            }
            return Boolean.valueOf(NativeFeatures.INSTANCE.hasMockAudio());
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.native.NativeFeatures$hasRsysAdapters$2 */
    public final class C03512 extends C0RQ implements Function0 {
        public static final C03512 INSTANCE = new C03512();

        public C03512() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            synchronized (HeraNativeLoader.INSTANCE) {
            }
            return Boolean.valueOf(NativeFeatures.INSTANCE.hasRsysAdapters());
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.native.NativeFeatures$hasRsysAudio$2 */
    public final class C03522 extends C0RQ implements Function0 {
        public static final C03522 INSTANCE = new C03522();

        public C03522() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            synchronized (HeraNativeLoader.INSTANCE) {
            }
            return Boolean.valueOf(NativeFeatures.INSTANCE.hasRsysAudio());
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.native.NativeFeatures$hasWearablesAudio$2 */
    public final class C03532 extends C0RQ implements Function0 {
        public static final C03532 INSTANCE = new C03532();

        public C03532() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            synchronized (HeraNativeLoader.INSTANCE) {
            }
            return Boolean.valueOf(NativeFeatures.INSTANCE.hasWearablesAudio());
        }
    }

    static {
        HeraNativeLoader.load();
        Integer num = C0RG.A0C;
        hasAudio$delegate = AnonymousClass016.A00(num, C03472.INSTANCE);
        hasMockAudio$delegate = AnonymousClass016.A00(num, C03502.INSTANCE);
        hasLoopbackAudio$delegate = AnonymousClass016.A00(num, C03492.INSTANCE);
        hasRsysAudio$delegate = AnonymousClass016.A00(num, C03522.INSTANCE);
        hasWearablesAudio$delegate = AnonymousClass016.A00(num, C03532.INSTANCE);
        hasHostRsys$delegate = AnonymousClass016.A00(num, C03482.INSTANCE);
        hasRsysAdapters$delegate = AnonymousClass016.A00(num, C03512.INSTANCE);
    }

    public static final String getDebugStats() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("audio=");
        sbA0k.append(C18P.A1Z(hasAudio$delegate));
        sbA0k.append(", mockAudio=");
        sbA0k.append(C18P.A1Z(hasMockAudio$delegate));
        sbA0k.append(", loopbackAudio=");
        sbA0k.append(C18P.A1Z(hasLoopbackAudio$delegate));
        sbA0k.append(", hostRsys=");
        sbA0k.append(C18P.A1Z(hasHostRsys$delegate));
        sbA0k.append(", rsysAdapters=");
        sbA0k.append(C18P.A1Z(hasRsysAdapters$delegate));
        return sbA0k.toString();
    }

    public final native boolean hasAudio();

    public final native boolean hasHostRsys();

    public final native boolean hasLoopbackAudio();

    public final native boolean hasMockAudio();

    public final native boolean hasRsysAdapters();

    public final native boolean hasRsysAudio();

    public final native boolean hasWearablesAudio();

    public final boolean getHasAudio() {
        return C18P.A1Z(hasAudio$delegate);
    }

    public final boolean getHasHostRsys() {
        return C18P.A1Z(hasHostRsys$delegate);
    }

    public final boolean getHasLoopbackAudio() {
        return C18P.A1Z(hasLoopbackAudio$delegate);
    }

    public final boolean getHasMockAudio() {
        return C18P.A1Z(hasMockAudio$delegate);
    }

    public final boolean getHasRsysAdapters() {
        return C18P.A1Z(hasRsysAdapters$delegate);
    }

    public final boolean getHasRsysAudio() {
        return C18P.A1Z(hasRsysAudio$delegate);
    }

    public final boolean getHasWearablesAudio() {
        return C18P.A1Z(hasWearablesAudio$delegate);
    }
}
