package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.ALh */
/* loaded from: classes5.dex */
public final class C21401ALh implements InterfaceC22145AgV {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C141146iw A01;
    public final /* synthetic */ C82W A02;

    public C21401ALh(FbUserSession fbUserSession, C141146iw c141146iw, C82W c82w) {
        this.A01 = c141146iw;
        this.A00 = fbUserSession;
        this.A02 = c82w;
    }

    @Override // p000X.InterfaceC22145AgV
    public void C5M(Sticker sticker) {
        C141146iw c141146iw = this.A01;
        InterfaceC84623wX interfaceC84623wX = C141146iw.A0F;
        C143076mW c143076mW = c141146iw.A06;
        FbUserSession fbUserSession = this.A00;
        C82W c82w = this.A02;
        C141146iw.A00(fbUserSession, c141146iw, c82w, c143076mW.A07(fbUserSession, sticker, c82w));
    }

    @Override // p000X.InterfaceC22145AgV
    public void C5N() {
        C141146iw c141146iw = this.A01;
        InterfaceC84623wX interfaceC84623wX = C141146iw.A0F;
        C18960nH.A0N("StickerDrawable", "Error loading sticker %s", c141146iw.A08);
    }
}
