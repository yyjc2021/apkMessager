package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Bn6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24891Bn6 extends C1H4 {
    public final NotePresentationDecoration A00;
    public final FbUserSession A01;

    @NeverInline
    public C24891Bn6(FbUserSession fbUserSession, NotePresentationDecoration notePresentationDecoration) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = notePresentationDecoration;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0e;
        C24750yX.A0G(c479229a, 0);
        NotePresentationDecoration notePresentationDecoration = this.A00;
        Float f = notePresentationDecoration.A06;
        if (f != null) {
            float fFloatValue = f.floatValue();
            Float f2 = notePresentationDecoration.A05;
            if (f2 != null) {
                float fFloatValue2 = f2.floatValue();
                String str = notePresentationDecoration.A0A;
                if (str != null) {
                    Drawable drawable = (Drawable) C2J4.A00(c479229a, new C29108DnH(c479229a, this, str, fFloatValue2), new Object[]{notePresentationDecoration});
                    C29Y c29y = C29X.A02;
                    C29X c29xA00 = C61672qw.A00(C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0J(AbstractC22361AkM.A0J(AbstractC22361AkM.A0L(null, 1), fFloatValue, 0), fFloatValue2, 0), C0RG.A0N, 1, AbstractC22352AkD.A04(notePresentationDecoration.A01)), C0RG.A0u, 1, AbstractC22352AkD.A04(notePresentationDecoration.A00)), C0RG.A01, notePresentationDecoration.A02, 2);
                    int iOrdinal = notePresentationDecoration.A03.ordinal();
                    if (iOrdinal == 0) {
                        Uri uriA04 = C0C4.A04(str);
                        Integer num = notePresentationDecoration.A07;
                        if (num == null) {
                            num = 1;
                        }
                        int iIntValue = num.intValue() - 1;
                        if (iIntValue < -1) {
                            iIntValue = -1;
                        }
                        return new C5LK(null, uriA04, c29xA00, null, null, "NotePresentationDecorationComponent", str, 1.0f, iIntValue, true);
                    }
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            throw C18N.A16();
                        }
                        C53E c53eA06 = C53C.A06(c479229a.A06);
                        c53eA06.A2T("NotePresentationDecorationComponent");
                        AbstractC22354AkF.A1E(c53eA06, str);
                        AbstractC165617oR.A18(c53eA06, AbstractC165627oS.A0P());
                        AbstractC49322Fi.A00(c53eA06, c29xA00);
                        c1gbA0e = AbstractC22352AkD.A0F(c53eA06);
                    } else {
                        if (drawable == null) {
                            C41681s6 c41681s6 = c479229a.A06;
                            return C2H5.A03(c41681s6, AbstractC165627oS.A0V(c41681s6));
                        }
                        c1gbA0e = AbstractC22354AkF.A0e(c29xA00, AbstractC165637oT.A0X(drawable, c479229a.A06));
                    }
                    C24750yX.A0C(c1gbA0e);
                    return c1gbA0e;
                }
            }
        }
        return null;
    }
}
