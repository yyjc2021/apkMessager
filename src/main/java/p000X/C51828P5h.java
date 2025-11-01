package p000X;

import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.P5h, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51828P5h extends S10 {
    public final Queue A00 = new ConcurrentLinkedQueue();

    @Override // p000X.S10, p000X.InterfaceC165067nH
    public void Bzc(long j, String str, boolean z) {
        this.A00.add(new Runnable() { // from class: X.RNy
            public static final String __redex_internal_original_name = "PreloadPlayerListener$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                throw AnonymousClass001.A0R("onDecoderInitialized");
            }
        });
    }

    @Override // p000X.S10, p000X.InterfaceC165067nH
    public void C1p(final C6PD c6pd, String str, final List list, boolean z) {
        this.A00.add(new Runnable() { // from class: X.RTx
            public static final String __redex_internal_original_name = "PreloadPlayerListener$$ExternalSyntheticLambda4";

            @Override // java.lang.Runnable
            public final void run() {
                throw AnonymousClass001.A0R("onDownstreamFormatChanged");
            }
        });
    }

    @Override // p000X.S10, p000X.InterfaceC165067nH
    public void C29() {
        this.A00.add(new Runnable() { // from class: X.RO0
            public static final String __redex_internal_original_name = "PreloadPlayerListener$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                throw AnonymousClass001.A0R("onDrawnToSurface");
            }
        });
    }

    @Override // p000X.S10, p000X.InterfaceC165067nH
    public void C3R(String str, String str2, String str3, String str4, String str5) {
        this.A00.add(new Runnable() { // from class: X.RO1
            public static final String __redex_internal_original_name = "PreloadPlayerListener$$ExternalSyntheticLambda5";

            @Override // java.lang.Runnable
            public final void run() {
                throw AnonymousClass001.A0R("onError");
            }
        });
    }

    @Override // p000X.S10, p000X.InterfaceC165067nH
    public void CJb(String str, String str2) {
        this.A00.add(new Runnable() { // from class: X.RNz
            public static final String __redex_internal_original_name = "PreloadPlayerListener$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                throw AnonymousClass001.A0R("onPerfEvents");
            }
        });
    }

    @Override // p000X.S10, p000X.InterfaceC165067nH
    public void CM2(final C6JP c6jp, String str) {
        this.A00.add(new Runnable() { // from class: X.RRn
            public static final String __redex_internal_original_name = "PreloadPlayerListener$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                throw AnonymousClass001.A0R("onPrepared");
            }
        });
    }

    @Override // p000X.S10, p000X.InterfaceC165067nH
    public void Cdo(int i, int i2, float f) {
        this.A00.add(new Runnable() { // from class: X.RO3
            public static final String __redex_internal_original_name = "PreloadPlayerListener$$ExternalSyntheticLambda7";

            @Override // java.lang.Runnable
            public final void run() {
                throw AnonymousClass001.A0R("onVideoSizeChanged");
            }
        });
    }

    @Override // p000X.S10, p000X.InterfaceC165067nH
    public void Cej(String str, String str2, String str3) {
        this.A00.add(new Runnable() { // from class: X.RO2
            public static final String __redex_internal_original_name = "PreloadPlayerListener$$ExternalSyntheticLambda6";

            @Override // java.lang.Runnable
            public final void run() {
                throw AnonymousClass001.A0R("onWarn");
            }
        });
    }
}
