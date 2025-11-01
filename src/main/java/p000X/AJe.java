package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AJe implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{DataSourceComposerEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ComposerVisibilityPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C60X) {
                if (!this.A01) {
                    this.A01 = true;
                }
                C72B c72b = (C72B) InterfaceC1518978u.A00(interfaceC1518978u, C72B.class);
                C60X c60x = (C60X) obj;
                C18P.A1I(c72b, c60x);
                if (c60x.A00().A00(C1515473f.A00) == null || !c72b.A00) {
                    return;
                }
                C72B c72b2 = new C72B();
                c72b2.A00 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC1518978u.Cvj(c72b2);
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
