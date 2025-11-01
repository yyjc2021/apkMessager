package p000X;

import com.facebook.rsys.audio.gen.AudioOutputRoute;

/* loaded from: classes5.dex */
public final class AUB implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioProxy$setAudioOutputRoute$runnable$1";
    public final /* synthetic */ AudioOutputRoute A00;
    public final /* synthetic */ C9U0 A01;
    public final /* synthetic */ boolean A02;

    public AUB(AudioOutputRoute audioOutputRoute, C9U0 c9u0, boolean z) {
        this.A00 = audioOutputRoute;
        this.A01 = c9u0;
        this.A02 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        C8C9 c8c9;
        InterfaceC22218Ahv interfaceC22218Ahv;
        AudioOutputRoute audioOutputRoute = this.A00;
        C9U0 c9u0 = this.A01;
        boolean z2 = this.A02;
        AbstractC12320Yq.A01("AndroidAudioProxy.setAudioOutputRoute");
        try {
            if (c9u0.A0D) {
                z = true;
                if (c9u0.A09) {
                    z = false;
                } else if (C24750yX.areEqual(audioOutputRoute, AudioOutputRoute.SPEAKER)) {
                    c9u0.A09 = true;
                }
            }
            if (!c9u0.A0E || c9u0.A0I == null || C24750yX.areEqual(audioOutputRoute, c9u0.A0I)) {
                if ((z || z2) && C24750yX.areEqual(audioOutputRoute.identifier, AudioOutputRoute.EARPIECE.identifier)) {
                    InterfaceC22218Ahv interfaceC22218Ahv2 = c9u0.A03;
                    if (interfaceC22218Ahv2 != null) {
                        interfaceC22218Ahv2.AMZ("AndroidAudioProxy", "overwriting audio output to speaker", new Object[0]);
                    }
                    audioOutputRoute = AudioOutputRoute.SPEAKER;
                }
                if (!C24750yX.areEqual(c9u0.A06, audioOutputRoute.identifier)) {
                    if (!audioOutputRoute.identifier.equals(AudioOutputRoute.UNKNOWN.identifier)) {
                        InterfaceC22218Ahv interfaceC22218Ahv3 = c9u0.A03;
                        if (interfaceC22218Ahv3 != null) {
                            interfaceC22218Ahv3.AMZ("AndroidAudioProxy", AbstractC10760Rg.A0Z("change audio ", audioOutputRoute.name), new Object[0]);
                        }
                        if (C8N8.A01(audioOutputRoute)) {
                            c8c9 = C8C9.A02;
                        } else if (audioOutputRoute.equals(AudioOutputRoute.SPEAKER)) {
                            c8c9 = C8C9.A05;
                        } else if (audioOutputRoute.equals(AudioOutputRoute.EARPIECE)) {
                            c8c9 = C8C9.A03;
                        } else {
                            if (!audioOutputRoute.equals(AudioOutputRoute.HEADSET)) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("audioOutput = ");
                                sbA0k.append(audioOutputRoute);
                                throw AnonymousClass001.A0L(AnonymousClass001.A0e(" is not convertible", sbA0k));
                            }
                            c8c9 = C8C9.A04;
                        }
                        c9u0.A02.A00.AES(c8c9);
                    }
                    c9u0.A06 = audioOutputRoute.identifier;
                }
                if (c9u0.A0B && z2 != c9u0.A0C) {
                    C201509hJ c201509hJ = c9u0.A02;
                    InterfaceC186898qn interfaceC186898qn = c201509hJ.A00;
                    if (interfaceC186898qn.BWE() || interfaceC186898qn.BWD()) {
                        c201509hJ.A00.D4q(z2 ? true : c201509hJ.A03);
                    }
                    ((AbstractC190368xq) interfaceC186898qn).aomShouldSpeakerOnHeadsetUnplug = z2;
                    c9u0.A0C = z2;
                }
                c9u0.A02.A00.D0P(z2);
            } else if (!C24750yX.areEqual(audioOutputRoute, AudioOutputRoute.UNKNOWN) && (interfaceC22218Ahv = c9u0.A03) != null) {
                AudioOutputRoute audioOutputRoute2 = c9u0.A0I;
                interfaceC22218Ahv.AMZ("AndroidAudioProxy", AbstractC10760Rg.A0y("rsys<->product audio route mismatch. Last product route [", audioOutputRoute2 != null ? audioOutputRoute2.name : null, "] rsys route [", audioOutputRoute.name, ']'), new Object[0]);
            }
        } finally {
            AbstractC12330Yr.A00();
        }
    }
}
