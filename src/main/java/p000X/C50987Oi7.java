package p000X;

import android.media.AudioManager;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Oi7 */
/* loaded from: classes10.dex */
public final class C50987Oi7 implements AudioManager.OnAudioFocusChangeListener {
    public final C50905Ogl A00;
    public final AtomicReference A01;

    public C50987Oi7(C50905Ogl c50905Ogl, AtomicReference atomicReference) {
        this.A00 = c50905Ogl;
        this.A01 = atomicReference;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x002a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0049  */
    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAudioFocusChange(int i) {
        AtomicReference atomicReference;
        EnumC51010OiU enumC51010OiU;
        C132016Je c132016Je;
        C6J6 c6j6;
        C6J6 c6j62;
        int iOrdinal;
        if (i == -3) {
            atomicReference = this.A01;
            enumC51010OiU = EnumC51010OiU.A07;
        } else {
            if (i != -2) {
                if (i == -1) {
                    atomicReference = this.A01;
                    enumC51010OiU = EnumC51010OiU.A05;
                }
                C50905Ogl c50905Ogl = this.A00;
                c132016Je = c50905Ogl.A0D;
                if (c132016Je == null) {
                    AudioFocusLossSettings audioFocusLossSettings = c132016Je.A0O;
                    if (i == -3 || i == -2) {
                        c6j6 = audioFocusLossSettings.A02;
                    } else if (i == -1) {
                        c6j6 = audioFocusLossSettings.A01;
                    } else {
                        if (i != 1 && i != 2 && i != 3) {
                            return;
                        }
                        C24750yX.A0F(audioFocusLossSettings);
                        int iOrdinal2 = c50905Ogl.Aa1().ordinal();
                        if (iOrdinal2 == 4) {
                            c6j62 = audioFocusLossSettings.A01;
                        } else {
                            if (iOrdinal2 != 5 && iOrdinal2 != 6) {
                                c6j62 = C6J6.NONE;
                                iOrdinal = c6j62.ordinal();
                                if (iOrdinal != 1) {
                                    c50905Ogl.A0B.A0V(XplatRemoteAsset.UNKNOWN, 1.0f);
                                    return;
                                } else {
                                    if (iOrdinal == 2) {
                                        c50905Ogl.ChI();
                                        return;
                                    }
                                    return;
                                }
                            }
                            c6j62 = audioFocusLossSettings.A02;
                        }
                        if (c6j62 == null) {
                            return;
                        }
                        iOrdinal = c6j62.ordinal();
                        if (iOrdinal != 1) {
                        }
                    }
                    C24750yX.A0F(c6j6);
                    float f = audioFocusLossSettings.A00;
                    int iOrdinal3 = c6j6.ordinal();
                    if (iOrdinal3 == 1) {
                        if (f == -1.0f) {
                            f = 0.0f;
                        }
                        c50905Ogl.A0B.A0V(XplatRemoteAsset.UNKNOWN, f);
                    } else if (iOrdinal3 == 2) {
                        C50905Ogl.A03(c50905Ogl, null, false);
                    }
                    c50905Ogl.A0Q.BqD(c6j6, i);
                    return;
                }
                return;
            }
            atomicReference = this.A01;
            enumC51010OiU = EnumC51010OiU.A06;
        }
        atomicReference.set(enumC51010OiU);
        C50905Ogl c50905Ogl2 = this.A00;
        c132016Je = c50905Ogl2.A0D;
        if (c132016Je == null) {
        }
    }
}
