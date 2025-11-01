package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.messaging.threadview.initparams.metadataprovider.rtc.model.RtcMetadata;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.audio.event.ActivateAudio;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.AllowFocusOnTextFieldShowingEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.thread.event.OnThreadOpenedEvent;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6wY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148756wY implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(OnThreadOpenedEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "RtcRedirectPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        ComposerEvent activateAudio;
        if (composerEvent instanceof OnThreadOpenedEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            OnThreadOpenedEvent onThreadOpenedEvent = (OnThreadOpenedEvent) composerEvent;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0G(onThreadOpenedEvent, 1);
            RtcMetadata rtcMetadata = (RtcMetadata) onThreadOpenedEvent.A00().A00(RtcMetadata.A06);
            if (rtcMetadata != null) {
                boolean z = rtcMetadata.A02;
                boolean z2 = rtcMetadata.A04;
                boolean z3 = rtcMetadata.A03;
                if (z) {
                    activateAudio = new ActivateAudio(EnumC139026fD.A05, new C70K(new C157867al()).getClass(), false);
                } else {
                    if (z2) {
                        long jAkJ = ((long) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C187038r2) AbstractC272018e.A05(66861)).A00.A00.get())).AkJ(37171034981598034L)) * 1000;
                        boolean z4 = rtcMetadata.A01;
                        Handler handler = new Handler(Looper.getMainLooper());
                        RunnableC21564ARo runnableC21564ARo = new RunnableC21564ARo(rtcMetadata, c137236bs);
                        if (z4) {
                            jAkJ = 0;
                        }
                        handler.postDelayed(runnableC21564ARo, jAkJ);
                        return;
                    }
                    if (!z3) {
                        return;
                    }
                    AbstractC167517se.A02(c137236bs, AllowFocusOnTextFieldShowingEvent.A03);
                    activateAudio = FocusTextEvent.A03;
                }
                AbstractC167517se.A02(c137236bs, activateAudio);
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
