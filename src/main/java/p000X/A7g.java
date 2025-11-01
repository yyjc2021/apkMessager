package p000X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.plugins.composerblock.hintcard.ComposerBlockHintCardImplementation;

/* loaded from: classes5.dex */
public final class A7g implements View.OnClickListener {

    /* renamed from: $t */
    public final int f722$t;
    public final Object A00;

    public A7g(ComposerBlockHintCardImplementation composerBlockHintCardImplementation, int i) {
        this.f722$t = i;
        this.A00 = composerBlockHintCardImplementation;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        ThreadSummary threadSummary2;
        ThreadKey threadKey2;
        ThreadSummary threadSummary3;
        ThreadKey threadKey3;
        switch (this.f722$t) {
            case 0:
                iA05 = C0DX.A05(-729057770);
                ComposerBlockHintCardImplementation composerBlockHintCardImplementation = (ComposerBlockHintCardImplementation) this.A00;
                C271918d c271918dA00 = C271918d.A00(82533);
                C21209ACq c21209ACq = new C21209ACq(composerBlockHintCardImplementation, 4);
                if (composerBlockHintCardImplementation.A05 != null && (threadSummary = composerBlockHintCardImplementation.A04) != null && (threadKey = threadSummary.A0i) != null) {
                    DAU.A01(composerBlockHintCardImplementation.A00, composerBlockHintCardImplementation.A02, c21209ACq, (DAU) c271918dA00.get(), threadKey.A02);
                }
                i = 17830074;
                break;
            case 1:
                iA05 = C0DX.A05(521095819);
                ComposerBlockHintCardImplementation composerBlockHintCardImplementation2 = (ComposerBlockHintCardImplementation) this.A00;
                C271918d c271918dA002 = C271918d.A00(82533);
                C21209ACq c21209ACq2 = new C21209ACq(composerBlockHintCardImplementation2, 2);
                if (composerBlockHintCardImplementation2.A05 != null && (threadSummary2 = composerBlockHintCardImplementation2.A04) != null && (threadKey2 = threadSummary2.A0i) != null) {
                    DAU.A00(composerBlockHintCardImplementation2.A00, composerBlockHintCardImplementation2.A01, composerBlockHintCardImplementation2.A02, c21209ACq2, (DAU) c271918dA002.get(), threadKey2.A02);
                }
                i = 1067896886;
                break;
            default:
                iA05 = C0DX.A05(-607006851);
                ComposerBlockHintCardImplementation composerBlockHintCardImplementation3 = (ComposerBlockHintCardImplementation) this.A00;
                C271918d c271918dA003 = C271918d.A00(82533);
                C21209ACq c21209ACq3 = new C21209ACq(composerBlockHintCardImplementation3, 3);
                if (composerBlockHintCardImplementation3.A05 != null && (threadSummary3 = composerBlockHintCardImplementation3.A04) != null && (threadKey3 = threadSummary3.A0i) != null) {
                    c271918dA003.get();
                    DAU.A02(composerBlockHintCardImplementation3.A01, composerBlockHintCardImplementation3.A02, c21209ACq3, Pj5.A03.toString(), threadKey3.A02);
                }
                i = 669704140;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
