package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.composer.stax.edit.event.InitiateMessageEditingEvent;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.edit.event.CancelMessageEditEvent;
import com.facebook.xapp.messaging.composer.edit.event.SendEditedMessageEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.TextChangedEventInternal;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DZJ implements InterfaceC164527mK {
    public FbUserSession A00;
    public InterfaceC161457h9 A01;
    public EBB A02;
    public A0Q A03;
    public InterfaceC164497mH A04;
    public EBO A05;
    public HashSet A06;
    public boolean A07;

    public static final void A00(EBB ebb, InterfaceC1518978u interfaceC1518978u, EBO ebo) {
        ebo.D5M("");
        ebo.D4U(0, 0);
        DX8 dx8 = new DX8();
        dx8.A02 = false;
        dx8.A00 = null;
        dx8.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC1518978u.Cvj(dx8);
        ebb.BSc("orca_edit_message");
        C136646ar c136646ar = ((C136726b0) ebb).A00;
        c136646ar.A0B.clearFocus();
        c136646ar.A1d();
        ebb.CxW(C0RG.A0N);
        C7n9 c7n9 = c136646ar.A0G;
        if (c7n9 != null) {
            c7n9.DGV();
        }
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A06;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{TextChangedEventInternal.class, InitiateMessageEditingEvent.class, SendEditedMessageEvent.class, BackPressEvent.class, CancelMessageEditEvent.class});
        this.A06 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "OrcaEditMessagePlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        EBO ebo;
        EBB ebb;
        InterfaceC161457h9 interfaceC161457h9;
        A0Q a0q;
        FbUserSession fbUserSession;
        DX8 dx8;
        ParticipantInfo participantInfo;
        if (composerEvent instanceof InitiateMessageEditingEvent) {
            if (!this.A07) {
                this.A07 = true;
            }
            InitiateMessageEditingEvent initiateMessageEditingEvent = (InitiateMessageEditingEvent) composerEvent;
            EBB ebb2 = this.A02;
            AbstractC165637oT.A11(1, initiateMessageEditingEvent, interfaceC1518978u, ebb2);
            Message message = initiateMessageEditingEvent.A00;
            String str = message.A0F().A00;
            ebb2.CxZ(str);
            C136646ar c136646ar = ((C136726b0) ebb2).A00;
            c136646ar.A1h();
            ebb2.Cy2();
            ebb2.CxW(C0RG.A00);
            ebb2.CgE(null, "orca_edit_message");
            C7n9 c7n9 = c136646ar.A0G;
            if (c7n9 != null) {
                c7n9.AVd();
            }
            DX8 dx82 = new DX8();
            dx82.A02 = true;
            dx82.A00 = message;
            dx82.A01 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC1518978u.Cvj(dx82);
            return;
        }
        if (composerEvent instanceof TextChangedEventInternal) {
            if (!this.A07) {
                this.A07 = true;
            }
            EBO ebo2 = this.A05;
            EBB ebb3 = this.A02;
            DX8 dx83 = (DX8) InterfaceC1518978u.A00(interfaceC1518978u, DX8.class);
            AbstractC93764aE.A0k(2, ebo2, ebb3, dx83);
            if (dx83.A02) {
                ebb3.CxW(!AbstractC26585CgA.A00(dx83.A01, ebo2.getText()) ? C0RG.A01 : C0RG.A0C);
                return;
            }
            return;
        }
        if (composerEvent instanceof CancelMessageEditEvent) {
            if (!this.A07) {
                this.A07 = true;
            }
            ebo = this.A05;
            ebb = this.A02;
            interfaceC161457h9 = this.A01;
            a0q = this.A03;
            fbUserSession = this.A00;
            dx8 = (DX8) InterfaceC1518978u.A00(interfaceC1518978u, DX8.class);
            C24750yX.A0G(ebo, 1);
            AbstractC22363AkO.A1V(ebb, interfaceC161457h9, a0q, fbUserSession, dx8);
        } else {
            if (composerEvent instanceof SendEditedMessageEvent) {
                if (!this.A07) {
                    this.A07 = true;
                }
                EBO ebo3 = this.A05;
                InterfaceC164497mH interfaceC164497mH = this.A04;
                EBB ebb4 = this.A02;
                InterfaceC161457h9 interfaceC161457h92 = this.A01;
                A0Q a0q2 = this.A03;
                FbUserSession fbUserSession2 = this.A00;
                DX8 dx84 = (DX8) InterfaceC1518978u.A00(interfaceC1518978u, DX8.class);
                C24750yX.A0G(ebo3, 1);
                AbstractC22363AkO.A1V(interfaceC164497mH, ebb4, interfaceC161457h92, a0q2, fbUserSession2);
                C24750yX.A0G(dx84, 7);
                if (dx84.A02) {
                    Message message2 = dx84.A00;
                    if (message2 != null) {
                        CharSequence text = ebo3.getText();
                        String str2 = message2.A1f;
                        if (str2 != null && AbstractC26585CgA.A00(dx84.A01, text)) {
                            String str3 = message2.A1q;
                            C136646ar c136646ar2 = ((C136726b0) ebb4).A00;
                            if (c136646ar2.A0K == ComposerInitParamsSpec$ComposerLaunchSource.A05 && str3 != null) {
                                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c136646ar2.A1E.get();
                                String string = C5QV.A0T.toString();
                                C180208df c180208df = c136646ar2.A0I;
                                messagingPerformanceLogger.A0d(c180208df != null ? c180208df.A01 : null, str3, "edit", string, C136646ar.A01(c136646ar2), C136646ar.A02(c136646ar2), C136646ar.A06(c136646ar2).longValue(), AbstractC93744aC.A1S(c136646ar2));
                            }
                            interfaceC164497mH.Cuy(str2, text);
                            C180208df c180208dfA00 = C136696ax.A00(interfaceC161457h92);
                            ThreadSummary threadSummary = c180208dfA00 != null ? c180208dfA00.A02 : null;
                            ParticipantInfo participantInfo2 = message2.A0L;
                            if (participantInfo2 != null && participantInfo2.A0G.f3830id != null && threadSummary != null) {
                                A0Q.A00(fbUserSession2, a0q2, message2, threadSummary, AbstractC93724aA.A00(1118), "long_tap");
                            }
                        }
                    }
                    A00(ebb4, interfaceC1518978u, ebo3);
                    return;
                }
                return;
            }
            if (!(composerEvent instanceof BackPressEvent)) {
                return;
            }
            if (!this.A07) {
                this.A07 = true;
            }
            ebo = this.A05;
            ebb = this.A02;
            interfaceC161457h9 = this.A01;
            a0q = this.A03;
            fbUserSession = this.A00;
            dx8 = (DX8) InterfaceC1518978u.A00(interfaceC1518978u, DX8.class);
            C24750yX.A0G(ebo, 1);
            AbstractC22363AkO.A1V(ebb, interfaceC161457h9, a0q, fbUserSession, dx8);
            if (!dx8.A02) {
                return;
            }
        }
        A00(ebb, interfaceC1518978u, ebo);
        Message message3 = dx8.A00;
        if (message3 != null) {
            C180208df c180208dfA002 = C136696ax.A00(interfaceC161457h9);
            ThreadSummary threadSummary2 = c180208dfA002 != null ? c180208dfA002.A02 : null;
            if (message3.A1f == null || (participantInfo = message3.A0L) == null || participantInfo.A0G.f3830id == null || threadSummary2 == null) {
                return;
            }
            A0Q.A00(fbUserSession, a0q, message3, threadSummary2, AbstractC93724aA.A00(1119), "long_tap");
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A07) {
            return;
        }
        this.A07 = true;
    }
}
