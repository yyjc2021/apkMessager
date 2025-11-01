package p000X;

import com.facebook.rsys.audio.gen.AudioOutputRoute;

/* renamed from: X.AFz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21294AFz implements InterfaceC22018AeG {
    public C9U0 A00;
    public C8C9 A01;

    @Override // p000X.InterfaceC22018AeG
    public void CwT(C8C9 c8c9) {
        AudioOutputRoute audioOutputRoute;
        if (c8c9 != this.A01) {
            this.A01 = c8c9;
            C9U0 c9u0 = this.A00;
            if (c8c9 == null) {
                audioOutputRoute = AudioOutputRoute.UNKNOWN;
            } else {
                int iOrdinal = c8c9.ordinal();
                if (iOrdinal == 0) {
                    audioOutputRoute = AudioOutputRoute.EARPIECE;
                } else if (iOrdinal == 3) {
                    audioOutputRoute = AudioOutputRoute.HEADSET;
                } else if (iOrdinal == 2) {
                    audioOutputRoute = AudioOutputRoute.BLUETOOTH;
                } else {
                    if (iOrdinal != 1) {
                        throw AbstractC10760Rg.A04("Unhandled audioOutput: ", c8c9.name());
                    }
                    audioOutputRoute = AudioOutputRoute.SPEAKER;
                }
            }
            C24750yX.A0F(audioOutputRoute);
            C24750yX.A0G(audioOutputRoute, 0);
            InterfaceC22218Ahv interfaceC22218Ahv = c9u0.A03;
            if (interfaceC22218Ahv != null) {
                interfaceC22218Ahv.AMZ("AndroidAudioProxy", AbstractC10760Rg.A0Z("product route update ", audioOutputRoute.name), new Object[0]);
            }
            c9u0.A0I = audioOutputRoute;
            RunnableC21581ASf runnableC21581ASf = new RunnableC21581ASf(audioOutputRoute, c9u0);
            if (c9u0.A01 != null) {
                runnableC21581ASf.run();
            } else {
                c9u0.A07.add(runnableC21581ASf);
            }
        }
    }
}
