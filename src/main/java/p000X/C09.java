package p000X;

import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class C09 extends B4J implements C4EI, C4IY {
    public static final String __redex_internal_original_name = "UgcAiBotPickerLeftNavBloksFragment";
    public C4CP A00;
    public Function0 A01 = C29178DoP.A00;
    public final C0K4 A02 = C29682Dwb.A00(C0RG.A0C, this, 32);

    @Override // p000X.C4IY
    public DrawerFolderKey Akf() {
        return new AiHomeDrawerFolderKey(EnumC28011By.A08);
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        this.A00 = c4cp;
        this.A01 = C29682Dwb.A01(c4cp, 33);
    }
}
