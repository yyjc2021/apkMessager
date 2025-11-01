package p000X;

import com.facebook.messaging.msys.thread.composer.plugin.replacement.event.ComposerBlockImpressionEvent;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6yx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150196yx implements InterfaceC164527mK {
    public C0M4 A00;
    public HashSet A01 = null;
    public boolean A02;
    public final String A03;

    public C150196yx(C150186yw c150186yw) {
        this.A03 = c150186yw.A00;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(ComposerBlockImpressionEvent.class));
        this.A01 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ComposerReplacementLoggerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        EnumC198489Zf enumC198489ZfA00;
        Long l;
        String str;
        if (composerEvent instanceof ComposerBlockImpressionEvent) {
            if (!this.A02) {
                this.A00 = new C271918d(c137236bs.A00, 68298);
                this.A02 = true;
            }
            ComposerBlockImpressionEvent composerBlockImpressionEvent = (ComposerBlockImpressionEvent) composerEvent;
            A0U a0u = (A0U) this.A00.get();
            String str2 = this.A03;
            boolean zA0V = C24750yX.A0V(composerBlockImpressionEvent, a0u);
            int i = composerBlockImpressionEvent.A00;
            if (i == 12 || AbstractC210309zh.A00.contains(Integer.valueOf(i))) {
                enumC198489ZfA00 = AbstractC210309zh.A00(composerBlockImpressionEvent);
                l = composerBlockImpressionEvent.A03;
                str = composerBlockImpressionEvent.A04;
            } else {
                enumC198489ZfA00 = AbstractC210309zh.A00(composerBlockImpressionEvent);
                l = null;
                str = null;
            }
            A0U.A00(enumC198489ZfA00, a0u, l, str, str2, zA0V ? 1 : 0);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A02) {
            return;
        }
        this.A00 = new C271918d(c137236bs.A00, 68298);
        this.A02 = true;
    }
}
