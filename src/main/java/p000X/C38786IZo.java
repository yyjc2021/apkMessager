package p000X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.photos.editing.InteractiveMusicStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveStickerLayer;
import redex.C$StoreFenceHelper;

/* renamed from: X.IZo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38786IZo extends AbstractC38804IaJ {
    public LinearLayout A00;
    public FbUserSession A01;
    public C0M4 A02;
    public LithoView A03;
    public InteractiveMusicStickerLayer A04;
    public C40854JVg A05;

    @Override // p000X.AbstractC38804IaJ
    public void A0O(FbUserSession fbUserSession) {
        ViewGroup viewGroupA0j;
        super.A0O(fbUserSession);
        if (((InteractiveStickerLayer) this.A04).A00 && (viewGroupA0j = AbstractC36435HSq.A0j(((AbstractC38804IaJ) this).A00)) != null) {
            viewGroupA0j.requestLayout();
            viewGroupA0j.bringChildToFront(this.A00);
        }
        InteractiveMusicStickerLayer interactiveMusicStickerLayer = this.A04;
        C4c c4c = interactiveMusicStickerLayer.A00;
        LithoView lithoView = this.A03;
        FbUserSession fbUserSession2 = this.A01;
        C0WF c0wf = c4c.A01;
        boolean z = ((InteractiveStickerLayer) interactiveMusicStickerLayer).A00;
        C18P.A1I(fbUserSession2, c0wf);
        C24252Bcn c24252Bcn = new C24252Bcn();
        c24252Bcn.A00 = fbUserSession2;
        c24252Bcn.A01 = c0wf;
        c24252Bcn.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c24252Bcn);
    }

    public void A0Q(Boolean bool, boolean z) {
        InterfaceC44451Kwt interfaceC44451Kwt;
        boolean zBooleanValue = bool.booleanValue();
        InteractiveMusicStickerLayer interactiveMusicStickerLayer = this.A04;
        if (zBooleanValue != ((InteractiveStickerLayer) interactiveMusicStickerLayer).A00 || z) {
            ((InteractiveStickerLayer) interactiveMusicStickerLayer).A00 = zBooleanValue;
            A0O(this.A01);
            if (!zBooleanValue || (interfaceC44451Kwt = ((AbstractC38804IaJ) this).A01) == null) {
                return;
            }
            interfaceC44451Kwt.CAB(zBooleanValue);
        }
    }
}
