package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* renamed from: X.R5u, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54436R5u implements InterfaceC55909RsB {
    public R68 A00;
    public R67 A01;
    public InterfaceC56156Rwv A02;

    private final void A00(P6O p6o) {
        InterfaceC56156Rwv interfaceC56156Rwv = p6o != null ? p6o.A01 : null;
        if (C24750yX.areEqual(this.A02, interfaceC56156Rwv)) {
            return;
        }
        this.A02 = interfaceC56156Rwv;
        R68 r68 = this.A00;
        if (interfaceC56156Rwv == null) {
            InterfaceC55910RsC interfaceC55910RsC = (InterfaceC55910RsC) r68.A02.remove("external_render_effect");
            if (interfaceC55910RsC != null) {
                if (r68.A00 != null) {
                    interfaceC55910RsC.AO1();
                }
                if (r68.A01 != null) {
                    interfaceC55910RsC.release();
                    return;
                }
                return;
            }
            return;
        }
        R67 r67 = this.A01;
        r68.A02.put("external_render_effect", r67);
        QjH qjH = r68.A01;
        if (qjH != null) {
            r67.BTP(qjH);
        }
        InterfaceC55992Rtt interfaceC55992Rtt = r68.A00;
        if (interfaceC55992Rtt != null) {
            r67.AAP(interfaceC55992Rtt);
        }
    }

    @Override // p000X.InterfaceC55909RsB
    public void A5k(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        C24750yX.A0G(mediaEffect, 1);
        if (mediaEffect instanceof P6O) {
            A00((P6O) mediaEffect);
        }
    }

    @Override // p000X.InterfaceC55909RsB
    public void CoV(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        A00(null);
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean DHz(C53912QiU c53912QiU) {
        C24750yX.A0G(c53912QiU, 0);
        return false;
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean isEffectSupported(MediaEffect mediaEffect) {
        C24750yX.A0G(mediaEffect, 0);
        return (mediaEffect instanceof P6O) && ((P6O) mediaEffect).A00 == EnumC52202Pfk.A02;
    }
}
