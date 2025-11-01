package p000X;

import com.facebook.stickers.model.Sticker;

/* renamed from: X.AGm, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21306AGm implements InterfaceC22026AeO {
    public final /* synthetic */ BWS A00;
    public final /* synthetic */ InterfaceC22129AgF A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ C03G A03;

    public C21306AGm(BWS bws, InterfaceC22129AgF interfaceC22129AgF, String str, C03G c03g) {
        this.A01 = interfaceC22129AgF;
        this.A03 = c03g;
        this.A02 = str;
        this.A00 = bws;
    }

    @Override // p000X.InterfaceC22026AeO
    public final void CCt(Sticker sticker, C82W c82w) {
        InterfaceC22129AgF interfaceC22129AgF = this.A01;
        if (interfaceC22129AgF != null) {
            Object obj = this.A03.element;
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            interfaceC22129AgF.CWa((C141146iw) obj, this.A02, this.A00.label);
        }
    }
}
