package p000X;

import com.google.common.base.Preconditions;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes5.dex */
public final class AFM implements InterfaceC55800Rpu {

    /* renamed from: $t */
    public final int f797$t;
    public final Object A00;

    public AFM(Object obj, int i) {
        this.f797$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55800Rpu
    public void C3H(AbstractC52316PkX abstractC52316PkX) {
        switch (this.f797$t) {
            case 0:
                C53937QjI c53937QjI = (C53937QjI) this.A00;
                InterfaceC56158Rwx interfaceC56158Rwx = c53937QjI.A0J;
                long jA06 = AbstractC165607oQ.A06(c53937QjI);
                Map map = abstractC52316PkX.mExtras;
                interfaceC56158Rwx.BfC(abstractC52316PkX, "audio_pipeline_pause_failed", "low", AbstractC50862Ofx.A00(53), map != null ? AnonymousClass001.A0c("fba_error_code", map) : null, jA06);
                return;
            case 1:
                C21121A9d c21121A9d = (C21121A9d) this.A00;
                C8EH c8eh = (C8EH) c21121A9d.A00;
                c8eh.A0C.A01("aoAPe");
                c8eh.release();
                c8eh.A0F.Bgm(abstractC52316PkX, "start_recording_audio_failed", "AudioRecordingTrack", "", "start", null, AbstractC165607oQ.A06(c8eh));
                ((InterfaceC55800Rpu) c21121A9d.A01).C3H(abstractC52316PkX);
                return;
            default:
                C209439xZ c209439xZ = (C209439xZ) this.A00;
                synchronized (c209439xZ) {
                    c209439xZ.A02 = true;
                    AbstractC53611QSv.A00(c209439xZ.A03, abstractC52316PkX, c209439xZ.A04);
                    while (true) {
                        LinkedList linkedList = c209439xZ.A05;
                        if (!linkedList.isEmpty()) {
                            Runnable runnable = (Runnable) linkedList.pop();
                            Preconditions.checkNotNull(runnable);
                            runnable.run();
                        }
                    }
                }
                return;
        }
    }

    @Override // p000X.InterfaceC55800Rpu
    public void onSuccess() {
        switch (this.f797$t) {
            case 0:
                return;
            case 1:
                C21121A9d c21121A9d = (C21121A9d) this.A00;
                C8EH c8eh = (C8EH) c21121A9d.A00;
                c8eh.A0C.A01("aoAPs");
                InterfaceC22229Ai7 interfaceC22229Ai7 = c8eh.A0F;
                interfaceC22229Ai7.Bgh("recording_start_audio_finished");
                interfaceC22229Ai7.Bgm(null, "start_recording_audio_finished", "AudioRecordingTrack", "", null, null, AbstractC165607oQ.A06(c8eh));
                C8EM c8em = C8EM.AUDIO;
                ((InterfaceC55800Rpu) c21121A9d.A01).onSuccess();
                ((InterfaceC22202Aha) c21121A9d.A02).Cax(c8em);
                return;
            default:
                C209439xZ c209439xZ = (C209439xZ) this.A00;
                synchronized (c209439xZ) {
                    int iAddAndGet = c209439xZ.A06.addAndGet(1);
                    if (!c209439xZ.A02 && c209439xZ.A01 && iAddAndGet == c209439xZ.A00) {
                        AbstractC53611QSv.A01(c209439xZ.A04, c209439xZ.A03);
                    }
                }
                return;
        }
    }
}
