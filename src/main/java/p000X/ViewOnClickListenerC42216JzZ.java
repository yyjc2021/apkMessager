package p000X;

import android.view.View;

/* renamed from: X.JzZ */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42216JzZ implements View.OnClickListener {
    public final /* synthetic */ C39143IhH A00;

    public ViewOnClickListenerC42216JzZ(C39143IhH c39143IhH) {
        this.A00 = c39143IhH;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(1790155697);
        C39143IhH c39143IhH = this.A00;
        C6IC c6ic = ((AbstractC36482HUz) c39143IhH).A06;
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) c39143IhH).A09;
        C6J9 c6j9A0E = c39143IhH.A0E();
        if (c6ic == null || anonymousClass899 == null) {
            L6R l6r = ((AbstractC36482HUz) c39143IhH).A07;
            if (l6r == null) {
                i = 1791737040;
            } else {
                boolean zIsPlaying = l6r.isPlaying();
                EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
                if (zIsPlaying) {
                    l6r.Cgd(enumC105054wK);
                } else {
                    l6r.ChJ(enumC105054wK);
                }
                i = -926741853;
            }
        } else {
            if (c6j9A0E == null) {
                C18960nH.A0E("VideoSeekBarAndControlsPlugin", "richVideoPlayerParams is null");
            } else {
                boolean zA0B = anonymousClass899.A0B(((AbstractC36482HUz) c39143IhH).A03, c6j9A0E.A03());
                EnumC105054wK enumC105054wK2 = EnumC105054wK.A2g;
                c6ic.A0A(zA0B ? new C6IF(enumC105054wK2) : new C6JU(enumC105054wK2, -1));
            }
            i = -989720593;
        }
        C0DX.A0B(i, iA05);
    }
}
