package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.UpdatableAnimationState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C59830TyM;
import p000X.CZV;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60137UAc;
import p000X.S40;
import p000X.U0L;
import p000X.UE2;

/* loaded from: classes11.dex */
public final class UpdatableAnimationState {
    public static final S40 A05 = S40.A00(0.0f);
    public float A00;
    public long A01;
    public S40 A02;
    public InterfaceC60137UAc A03;
    public boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:60:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0071 A[Catch: all -> 0x00d1, PHI: r8 r13 r14
      0x0071: PHI (r8v4 float) = (r8v2 float), (r8v5 float) binds: [B:81:0x006b, B:91:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r13v2 kotlin.jvm.functions.Function0) = (r13v0 kotlin.jvm.functions.Function0), (r13v3 kotlin.jvm.functions.Function0) binds: [B:81:0x006b, B:91:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r14v2 kotlin.jvm.functions.Function1) = (r14v0 kotlin.jvm.functions.Function1), (r14v3 kotlin.jvm.functions.Function1) binds: [B:81:0x006b, B:91:0x009e] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:99:0x00c0, B:100:0x00c3, B:89:0x0096, B:90:0x0099, B:83:0x0071, B:86:0x0082, B:94:0x00a2, B:96:0x00ac), top: B:106:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0082 A[Catch: all -> 0x00d1, TRY_ENTER, TryCatch #0 {all -> 0x00d1, blocks: (B:99:0x00c0, B:100:0x00c3, B:89:0x0096, B:90:0x0099, B:83:0x0071, B:86:0x0082, B:94:0x00a2, B:96:0x00ac), top: B:106:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ac A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:99:0x00c0, B:100:0x00c3, B:89:0x0096, B:90:0x0099, B:83:0x0071, B:86:0x0082, B:94:0x00a2, B:96:0x00ac), top: B:106:0x0029 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x0093 -> B:90:0x0099). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg, Function0 function0, final Function1 function1) {
        boolean z;
        U0L u0l;
        final float fBBl;
        if (interfaceC09350Kg instanceof U0L) {
            z = ((U0L) interfaceC09350Kg).f3460$t == 1;
        }
        if (z) {
            u0l = (U0L) interfaceC09350Kg;
            int i = u0l.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                u0l.A01 = i - Integer.MIN_VALUE;
            } else {
                u0l = new U0L(this, interfaceC09350Kg, 1);
            }
        }
        Object obj = u0l.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = u0l.A01;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                if (this.A04) {
                    throw AnonymousClass001.A0P("animateToZero called while previous animation is running");
                }
                UE2 ue2 = (UE2) u0l.getContext().get(UE2.A00);
                fBBl = ue2 != null ? ue2.BBl() : 1.0f;
                this.A04 = true;
                if (!AbstractC93754aD.A1S((Math.abs(this.A00) > 0.01f ? 1 : (Math.abs(this.A00) == 0.01f ? 0 : -1)))) {
                }
                if (Math.abs(this.A00) != 0.0f) {
                }
                this.A01 = Long.MIN_VALUE;
                this.A02 = A05;
                this.A04 = false;
                return C0Es.A00;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                function0 = (Function0) u0l.A02;
                C0AX.A01(obj);
                function0.invoke();
                this.A01 = Long.MIN_VALUE;
                this.A02 = A05;
                this.A04 = false;
                return C0Es.A00;
            }
            fBBl = u0l.A00;
            function0 = (Function0) u0l.A03;
            function1 = (Function1) u0l.A02;
            C0AX.A01(obj);
            function0.invoke();
            if (fBBl == 0.0f) {
                if (!AbstractC93754aD.A1S((Math.abs(this.A00) > 0.01f ? 1 : (Math.abs(this.A00) == 0.01f ? 0 : -1)))) {
                    Function1 function12 = new Function1() { // from class: X.Tyk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            UpdatableAnimationState updatableAnimationState = this.A01;
                            float f = fBBl;
                            Function1 function13 = function1;
                            long jA07 = AnonymousClass001.A07(obj2);
                            long j = updatableAnimationState.A01;
                            if (j == Long.MIN_VALUE) {
                                updatableAnimationState.A01 = jA07;
                                j = jA07;
                            }
                            float f2 = updatableAnimationState.A00;
                            S40 s40A00 = S40.A00(f2);
                            long jAkp = f == 0.0f ? updatableAnimationState.A03.Akp(S40.A00(f2), UpdatableAnimationState.A05, updatableAnimationState.A02) : C09670Ly.A02((jA07 - j) / f);
                            InterfaceC60137UAc interfaceC60137UAc = updatableAnimationState.A03;
                            S40 s40 = UpdatableAnimationState.A05;
                            float f3 = ((S40) interfaceC60137UAc.BMk(s40A00, s40, updatableAnimationState.A02, jAkp)).A00;
                            updatableAnimationState.A02 = (S40) interfaceC60137UAc.BMv(s40A00, s40, updatableAnimationState.A02, jAkp);
                            updatableAnimationState.A01 = jA07;
                            float f4 = updatableAnimationState.A00 - f3;
                            updatableAnimationState.A00 = f3;
                            function13.invoke(Float.valueOf(f4));
                            return C0Es.A00;
                        }
                    };
                    u0l.A02 = function1;
                    u0l.A03 = function0;
                    u0l.A00 = fBBl;
                    u0l.A01 = 1;
                    if (CZV.A00(u0l, function12) == c0ay) {
                        return c0ay;
                    }
                    function0.invoke();
                    if (fBBl == 0.0f) {
                    }
                }
            }
            if (Math.abs(this.A00) != 0.0f) {
                C59830TyM c59830TyM = new C59830TyM(this, function1, 5);
                u0l.A02 = function0;
                u0l.A03 = null;
                u0l.A01 = 2;
                if (CZV.A00(u0l, c59830TyM) == c0ay) {
                    return c0ay;
                }
                function0.invoke();
            }
            this.A01 = Long.MIN_VALUE;
            this.A02 = A05;
            this.A04 = false;
            return C0Es.A00;
        } catch (Throwable th) {
            this.A01 = Long.MIN_VALUE;
            this.A02 = A05;
            this.A04 = false;
            throw th;
        }
    }
}
