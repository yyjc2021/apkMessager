package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.BoV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24978BoV extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("AvatarQuickReactionsItemComponent");
    public Drawable A00;
    public Drawable A01;
    public InterfaceC30099E8l A02;
    public BWR A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Drawable drawableNewDrawable;
        C24750yX.A0G(c479229a, 0);
        BWR bwr = this.A03;
        BWS bws = bwr.sticker;
        if (bwr.active) {
            drawableNewDrawable = this.A00;
        } else {
            Drawable.ConstantState constantState = this.A01.getConstantState();
            if (constantState != null) {
                drawableNewDrawable = constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    drawableNewDrawable.mutate();
                }
            } else {
                drawableNewDrawable = null;
            }
        }
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A1G, new C22393Akt(0, bws, this), 2);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(AbstractC22362AkN.A0P(AbstractC165637oT.A0P(c29xA01, num, 0), 6.0d, 0), AbstractC165607oQ.A0t(num, drawableNewDrawable, 2));
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
        String str = bwr.urlWithFallback;
        if (str == null) {
            str = bws.url;
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA0L.A2P(uriA04);
        c53eA0L.A2O(1.0f);
        c53eA0L.A2L(bws.label);
        c53eA0L.A2T(A04);
        AbstractC22356AkH.A1B(c53eA0L, c2h4A0V);
        return C2H5.A0k(c41681s6, c2h4A0V, c29xA0d, c28u, c28u, null);
    }
}
