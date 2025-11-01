package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* loaded from: classes10.dex */
public final class RBY implements InterfaceC55728RnT {
    public final /* synthetic */ C54557RAs A00;

    public RBY(C54557RAs c54557RAs) {
        this.A00 = c54557RAs;
    }

    @Override // p000X.InterfaceC55728RnT
    public final void CDx(C52606PqD c52606PqD, String str) {
        C24750yX.A0G(c52606PqD, 1);
        C52890PvC c52890PvC = this.A00.A05;
        if (c52890PvC == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str2 = c52606PqD.A03;
        MediaEffect mediaEffect = c52606PqD.A02;
        C18P.A1I(str2, mediaEffect);
        Object objA0h = AbstractC93744aC.A0h(c52890PvC.A0G, 0);
        if (objA0h == null) {
            throw AnonymousClass001.A0O();
        }
        ((InterfaceC56009RuD) objA0h).Coc(mediaEffect, str2, str);
    }
}
