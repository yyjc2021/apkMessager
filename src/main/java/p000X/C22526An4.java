package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.reactions.model.Reaction;

/* renamed from: X.An4 */
/* loaded from: classes6.dex */
public final class C22526An4 extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Reaction A02;

    public C22526An4() {
        super("SingleStaticReaction");
        this.A00 = 255.0f;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new DJF();
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A01;
        Reaction reaction = this.A02;
        float f = this.A00;
        AbstractC93764aE.A13(c41681s6, fbUserSession, reaction);
        InterfaceC22346Ak7 interfaceC22346Ak7 = (InterfaceC22346Ak7) C1C7.A05(fbUserSession, 66588);
        Context contextA00 = C41681s6.A00(c41681s6);
        Drawable drawableB8a = interfaceC22346Ak7.B8a(contextA00, reaction);
        if (drawableB8a == null) {
            drawableB8a = new C37089HiM(reaction.A01, contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000b));
        }
        drawableB8a.mutate().setAlpha((int) f);
        AnonymousClass260 anonymousClass260A01 = c41681s6.A05;
        if (anonymousClass260A01 == null) {
            anonymousClass260A01 = C1GB.A01(c41681s6);
        }
        ((DJF) anonymousClass260A01.A06).A00 = drawableB8a;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        ((DJF) interfaceC44101Kr7).A00 = ((DJF) interfaceC44101Kr72).A00;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ImageView imageView = (ImageView) obj;
        Drawable drawable = ((DJF) C1GB.A01(c41681s6).A06).A00;
        C24750yX.A0H(imageView, 1, drawable);
        imageView.setLayerType(1, null);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageDrawable(drawable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0026, code lost:
    
        if (r1.equals(r0) == false) goto L39;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C22526An4 c22526An4 = (C22526An4) c1gb;
                if (Float.compare(this.A00, c22526An4.A00) == 0) {
                    FbUserSession fbUserSession = this.A01;
                    FbUserSession fbUserSession2 = c22526An4.A01;
                    if (fbUserSession == null) {
                        if (fbUserSession2 != null) {
                            return false;
                        }
                    }
                    Reaction reaction = this.A02;
                    Reaction reaction2 = c22526An4.A02;
                    if (reaction != null) {
                        if (!reaction.equals(reaction2)) {
                            return false;
                        }
                    } else if (reaction2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return AbstractC22359AkK.A0E(context);
    }
}
