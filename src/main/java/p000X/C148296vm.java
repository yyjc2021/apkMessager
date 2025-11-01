package p000X;

import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148296vm implements InterfaceC164527mK {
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
        return "ColorSchemePlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof MigComposerColorTheme) {
                if (!this.A01) {
                    this.A01 = true;
                }
                MigComposerColorTheme migComposerColorTheme = (MigComposerColorTheme) obj;
                C24750yX.A0G(interfaceC1518978u, 0);
                C24750yX.A0G(migComposerColorTheme, 1);
                interfaceC1518978u.Cvj(AbstractC147176tm.A00(migComposerColorTheme));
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
