package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.messaging.composer.ComposerKeyboardManager;

/* renamed from: X.6bM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136946bM extends AbstractC09500La implements InterfaceC09450Kv {
    public final /* synthetic */ C136936bL A00;

    public C136946bM(C136936bL c136936bL) {
        this.A00 = c136936bL;
    }

    @Override // p000X.AbstractC09500La
    public InterfaceC09450Kv A01(String str) {
        if (str.equals("com.facebook.orca.ACTION_AVATAR_STICKER_TRAY")) {
            return this;
        }
        return null;
    }

    @Override // p000X.AbstractC09500La
    public boolean A06(String str) {
        return false;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA00 = C0D8.A00(1376080686);
        C24750yX.A0I(context, intent);
        if (C07950Cz.A03().A04(context, intent, this)) {
            C136936bL c136936bL = this.A00;
            IntentFilter intentFilter = C136936bL.A04;
            C136766b4 c136766b4 = c136936bL.A00;
            if (c136766b4 != null) {
                C136646ar c136646ar = c136766b4.A00;
                if (C136646ar.A0d(c136646ar)) {
                    boolean zA1X = C18N.A1X(C18N.A0N(c136646ar.A1G), 36317483247350356L);
                    ComposerKeyboardManager composerKeyboardManager = c136646ar.A0A;
                    if (zA1X) {
                        ComposerKeyboardManager.A02(composerKeyboardManager, null, "avatar_stickers_ls", null);
                    } else {
                        ComposerKeyboardManager.A02(composerKeyboardManager, AbstractC93764aE.A0Q(new C27797D4s(), C0RG.A01), "stickers_ls", null);
                    }
                }
            }
            i = 895811095;
        } else {
            i = -2068717059;
        }
        C0D8.A01(i, iA00);
    }
}
