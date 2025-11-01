package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.generatedstickers.plugins.contextmenu.generatesticker.GeneratedStickerGenerateStickerMenuItemPluginImplementation;
import com.facebook.stickers.model.Sticker;

/* loaded from: classes9.dex */
public final class O0C implements HOP {

    /* renamed from: $t */
    public final int f2962$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public O0C(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2962$t = i;
        this.A00 = obj4;
        this.A01 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
    }

    @Override // p000X.HOP
    public void C7b(Sticker sticker, String str, int i, boolean z) {
        N0N n0n;
        FbUserSession fbUserSession;
        O0E o0e;
        if (this.f2962$t != 0) {
            ((InterfaceC141096ir) this.A00).CvZ(sticker, C5VY.A0R);
            n0n = (N0N) AbstractC165617oR.A0o(this.A02);
            GeneratedStickerGenerateStickerMenuItemPluginImplementation generatedStickerGenerateStickerMenuItemPluginImplementation = (GeneratedStickerGenerateStickerMenuItemPluginImplementation) this.A03;
            fbUserSession = generatedStickerGenerateStickerMenuItemPluginImplementation.A01;
            o0e = new O0E(this.A01, generatedStickerGenerateStickerMenuItemPluginImplementation, 1);
        } else {
            ((InterfaceC141096ir) this.A00).CvZ(sticker, C5VY.A0R);
            n0n = (N0N) AbstractC165617oR.A0o(this.A03);
            fbUserSession = (FbUserSession) this.A01;
            o0e = new O0E(fbUserSession, this.A02, 0);
        }
        n0n.A00(fbUserSession, sticker, o0e);
    }
}
