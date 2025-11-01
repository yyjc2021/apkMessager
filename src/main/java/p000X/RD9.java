package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.ResumeActivityEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class RD9 implements InterfaceC164527mK {
    public C52794PtU A00;
    public HashSet A01;
    public boolean A02;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{PauseActivityEvent.class, ResumeActivityEvent.class, ComposeMessageUserFlowEvent.class});
        this.A01 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AIBotEmbodimentTriggersPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        EnumC52199Pfh enumC52199Pfh;
        C54037Qmk c54037Qmk;
        C54037Qmk c54037Qmk2;
        if (composerEvent instanceof PauseActivityEvent) {
            if (!this.A02) {
                this.A02 = true;
            }
            Preconditions.checkNotNull(interfaceC1518978u.AW9(AnonymousClass705.class));
            C52794PtU c52794PtU = this.A00;
            C24750yX.A0G(c52794PtU, 1);
            if (!c52794PtU.A08 || (c54037Qmk2 = c52794PtU.A04.A06) == null) {
                return;
            }
            C54037Qmk.A00(c54037Qmk2).A0U(null);
            return;
        }
        if (composerEvent instanceof ResumeActivityEvent) {
            if (!this.A02) {
                this.A02 = true;
            }
            Preconditions.checkNotNull(interfaceC1518978u.AW9(AnonymousClass705.class));
            C52794PtU c52794PtU2 = this.A00;
            C24750yX.A0G(c52794PtU2, 1);
            if (!c52794PtU2.A08 || (c54037Qmk = c52794PtU2.A04.A06) == null) {
                return;
            }
            C54037Qmk.A00(c54037Qmk).A0J();
            return;
        }
        if (composerEvent instanceof ComposeMessageUserFlowEvent) {
            if (!this.A02) {
                this.A02 = true;
            }
            ComposeMessageUserFlowEvent composeMessageUserFlowEvent = (ComposeMessageUserFlowEvent) composerEvent;
            C52794PtU c52794PtU3 = this.A00;
            boolean zA0Q = C24750yX.A0Q(0, composeMessageUserFlowEvent, c52794PtU3);
            if (composeMessageUserFlowEvent.A00 == C80L.A08) {
                int iIntValue = composeMessageUserFlowEvent.A01.intValue();
                if (iIntValue == 0) {
                    enumC52199Pfh = EnumC52199Pfh.A06;
                } else if (iIntValue != 2) {
                    return;
                } else {
                    enumC52199Pfh = EnumC52199Pfh.A05;
                }
                if (!c52794PtU3.A07 && enumC52199Pfh == EnumC52199Pfh.A05) {
                    c52794PtU3.A07 = zA0Q;
                }
                if (c52794PtU3.A02 == enumC52199Pfh && enumC52199Pfh == EnumC52199Pfh.A06) {
                    InterfaceC880948m interfaceC880948m = c52794PtU3.A06;
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(null);
                    }
                    c52794PtU3.A06 = AbstractC42681u7.A02(null, null, new C36563HYq(c52794PtU3, null, 5), c52794PtU3.A05, 3);
                } else {
                    c52794PtU3.A03.A03(enumC52199Pfh);
                }
                c52794PtU3.A02 = enumC52199Pfh;
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A02) {
            return;
        }
        this.A02 = true;
    }
}
