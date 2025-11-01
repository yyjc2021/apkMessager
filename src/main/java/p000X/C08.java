package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class C08 extends B5K implements C4EI, C4IY {
    public static final C27774D3k A04 = new C27774D3k();
    public static final String __redex_internal_original_name = "UgcAiBotPickerLeftNavFragment";
    public C4CP A00;
    public Function0 A01 = C29180DoR.A00;
    public boolean A02;
    public FbUserSession A03;

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        C272118f.A01(66034);
        if (this.A03 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (!C18N.A1X(C1CO.A03(), 72340211478565364L)) {
            ((C23099Ax6) this.A07.getValue()).A01();
        }
        super.A01 = new C28050DJv(this);
        C02M.A00(1148587928);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A03 = C18P.A0L(this);
    }

    @Override // p000X.B5K
    public C2ON A1X() {
        AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver;
        C2ON c2onA1X = super.A1X();
        if (c2onA1X != null) {
            aiBotPickerEntryPointResolver = new AiBotPickerEntryPointResolver(c2onA1X, null);
        } else {
            Bundle bundle = this.mArguments;
            if (bundle == null || (aiBotPickerEntryPointResolver = (AiBotPickerEntryPointResolver) bundle.getParcelable("entry_point_resolver")) == null) {
                return null;
            }
        }
        return aiBotPickerEntryPointResolver.A01;
    }

    @Override // p000X.B5K
    public C07 A1Y(InterfaceC875145m interfaceC875145m, String str) {
        AbstractC93754aD.A1K(interfaceC875145m, str);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        C2ON c2onA1X = super.A1X();
        AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = null;
        if (c2onA1X != null) {
            aiBotPickerEntryPointResolver = new AiBotPickerEntryPointResolver(c2onA1X, null);
        } else {
            Bundle bundle = this.mArguments;
            if (bundle != null) {
                aiBotPickerEntryPointResolver = (AiBotPickerEntryPointResolver) bundle.getParcelable("entry_point_resolver");
            }
        }
        return new C07(contextRequireContext, c0x0A09, fbUserSession, interfaceC875145m, aiBotPickerEntryPointResolver, super.A01, (D9J) null, "UgcAiBotPickerFragment.listener_key", str);
    }

    @Override // p000X.C4IY
    public DrawerFolderKey Akf() {
        return new AiHomeDrawerFolderKey(EnumC28011By.A08);
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        super.A01 = new C28051DJw(this, c4cp);
        this.A00 = c4cp;
        this.A01 = C29682Dwb.A01(c4cp, 35);
    }
}
