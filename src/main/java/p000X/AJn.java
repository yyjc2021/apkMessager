package p000X;

import android.content.Context;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.magicchat.blokssheet.composer.event.ActivateMagicExpressionsEvent;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJn implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final ThreadKey A02;
    public final InterfaceC90084Ig A03;

    @NeverInline
    public AJn(C206849rY c206849rY) {
        ThreadKey threadKey = c206849rY.A00;
        Preconditions.checkNotNull(threadKey);
        this.A02 = threadKey;
        InterfaceC90084Ig interfaceC90084Ig = c206849rY.A01;
        Preconditions.checkNotNull(interfaceC90084Ig);
        this.A03 = interfaceC90084Ig;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{ActivateMagicExpressionsEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "MagicExpressionsPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof ActivateMagicExpressionsEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            ThreadKey threadKey = this.A02;
            InterfaceC90084Ig interfaceC90084Ig = this.A03;
            AbstractC93764aE.A13(c137236bs, threadKey, interfaceC90084Ig);
            String strA0n = AbstractC93744aC.A0n(threadKey);
            String strValueOf = String.valueOf(AbstractC165627oS.A00(ThreadKey.A0q(threadKey) ? 1 : 0));
            C0X0 c0x0BjJ = interfaceC90084Ig.BjJ();
            if (c0x0BjJ != null) {
                Context context = c137236bs.A00;
                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.magical.messenger.ai.creation.screen");
                n3iA0D.A02("thread_id", strA0n);
                n3iA0D.A02("thread_type", strValueOf);
                ((C44827L7j) C273418w.A0D(AbstractC204499n8.A00)).A0A(context, c0x0BjJ, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 90, 90);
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
