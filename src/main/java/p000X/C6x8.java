package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6x8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6x8 implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AboveComposerBannerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C142566lf) {
                if (!this.A01) {
                    this.A01 = true;
                }
                C70O c70o = (C70O) interfaceC1518978u.AW9(C70O.class);
                C142566lf c142566lf = (C142566lf) obj;
                C24750yX.A0G(c70o, 1);
                C24750yX.A0G(c142566lf, 2);
                C142566lf c142566lf2 = c70o.A00;
                if (c142566lf.equals(c142566lf2)) {
                    return;
                }
                C142566lf c142566lf3 = InterfaceC187508ru.A00;
                if (c142566lf.equals(c142566lf3) && c142566lf2 == null) {
                    return;
                }
                if (c142566lf.equals(c142566lf3)) {
                    c142566lf = null;
                }
                interfaceC1518978u.Cvj(new C70O(c142566lf));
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
