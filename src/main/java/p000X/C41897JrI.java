package p000X;

import android.content.Context;
import android.media.MediaPlayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JrI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41897JrI {
    public Context A00;
    public EnumC39810IvH A01;
    public C0K4 A02;
    public Function0 A03;
    public Function0 A04;
    public Function1 A05;
    public C4D0 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public static MediaPlayer A00(C41897JrI c41897JrI) {
        return (MediaPlayer) c41897JrI.A02.getValue();
    }

    public static final void A01(C41897JrI c41897JrI) {
        try {
            c41897JrI.A01 = EnumC39810IvH.A05;
            A00(c41897JrI).reset();
        } catch (IllegalStateException e) {
            C18960nH.A0H("ImmersiveAudioPlayer", "reset", e);
        }
    }

    public static final void A02(C41897JrI c41897JrI, Function0 function0) throws IllegalStateException {
        A00(c41897JrI).setOnPreparedListener(new C42115Jvi(function0, c41897JrI, 1));
        try {
            A00(c41897JrI).prepareAsync();
        } catch (IllegalStateException e) {
            C18960nH.A0H("ImmersiveAudioPlayer", "prepareAsync error", e);
        }
    }

    public final void A03() throws IllegalStateException {
        this.A09 = false;
        this.A08 = false;
        try {
            A00(this).stop();
        } catch (IllegalStateException e) {
            C18960nH.A0H("ImmersiveAudioPlayer", "stop error", e);
        }
    }

    public final void A04(boolean z) {
        boolean z2;
        if (this.A07 != (!z)) {
            try {
                if (z) {
                    A00(this).setVolume(1.0f, 1.0f);
                    z2 = false;
                } else {
                    A00(this).setVolume(0.0f, 0.0f);
                    z2 = true;
                }
                this.A07 = z2;
            } catch (IllegalStateException e) {
                C18960nH.A0H("ImmersiveAudioPlayer", AbstractC10760Rg.A1D("Toggle audio failed for audioEnabled: ", z), e);
            }
        }
    }
}
