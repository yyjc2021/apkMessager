package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.resources.p103ui.FbFrameLayout;

/* renamed from: X.BPf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23878BPf extends AbstractC36494HVn {

    /* renamed from: $t */
    public final int f1052$t;
    public final Object A00;

    public C23878BPf(Object obj, int i) {
        this.f1052$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC36494HVn, p000X.InterfaceC878547h
    public void Bp1(InterfaceC76573fZ interfaceC76573fZ) {
        int i;
        switch (this.f1052$t) {
            case 0:
                C24750yX.A0G(interfaceC76573fZ, 0);
                C27366CtV c27366CtV = (C27366CtV) this.A00;
                C41681s6 c41681s6 = c27366CtV.A03;
                C32058EyI.A06(c41681s6, 2);
                Drawable drawable = (Drawable) interfaceC76573fZ;
                drawable.mutate();
                FbFrameLayout fbFrameLayout = c27366CtV.A07;
                ImageView imageView = new ImageView(fbFrameLayout.getContext());
                AbstractC22356AkH.A15(imageView, -1);
                fbFrameLayout.addView(imageView);
                imageView.setImageDrawable(drawable);
                GJQ.A00(imageView, c27366CtV.A02, fbFrameLayout.getMeasuredWidth(), fbFrameLayout.getMeasuredHeight());
                InterfaceC76573fZ interfaceC76573fZCqB = interfaceC76573fZ.CqB(1);
                FZL fzl = c27366CtV.A05;
                interfaceC76573fZCqB.A6E(new C32395FEx(imageView, c27366CtV.A01, c41681s6, c27366CtV.A04, fzl, c27366CtV.A06, fbFrameLayout, c27366CtV.A08, c27366CtV.A09, c27366CtV.A0A)).ChI();
                c27366CtV.A00.vibrate(10L);
                return;
            case 1:
                C24750yX.A0G(interfaceC76573fZ, 0);
                i = 11;
                break;
            case 2:
                C24750yX.A0G(interfaceC76573fZ, 0);
                i = 13;
                break;
            case 3:
                interfaceC76573fZ.CqB(1);
                interfaceC76573fZ.ChI();
                return;
            default:
                C24750yX.A0G(interfaceC76573fZ, 0);
                ((C45441zC) this.A00).A00(interfaceC76573fZ);
                interfaceC76573fZ.pause();
                return;
        }
        interfaceC76573fZ.A6E(new HUM(interfaceC76573fZ, i));
        ((C03G) this.A00).element = interfaceC76573fZ;
    }
}
