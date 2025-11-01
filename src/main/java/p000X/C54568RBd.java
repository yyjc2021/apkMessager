package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* renamed from: X.RBd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54568RBd implements InterfaceC55729RnU {
    public final /* synthetic */ C52890PvC A00;

    public C54568RBd(C52890PvC c52890PvC) {
        this.A00 = c52890PvC;
    }

    @Override // p000X.InterfaceC55729RnU
    public final void CDy(C52606PqD c52606PqD, String str) {
        C24750yX.A0G(c52606PqD, 1);
        C52890PvC c52890PvC = this.A00;
        String str2 = c52606PqD.A03;
        MediaEffect mediaEffect = c52606PqD.A02;
        int i = c52606PqD.A00;
        C18P.A1I(str2, mediaEffect);
        Object objA0h = AbstractC93744aC.A0h(c52890PvC.A0G, 0);
        if (objA0h == null) {
            throw AnonymousClass001.A0O();
        }
        ((InterfaceC56009RuD) objA0h).A5o(mediaEffect, str2, str, i);
    }
}
