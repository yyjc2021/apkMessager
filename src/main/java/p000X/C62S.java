package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.62S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C62S extends C1H4 {
    public final List A00;
    public final FbUserSession A01;

    public C62S(FbUserSession fbUserSession, List list) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = list;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, Float.valueOf(0.1f));
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C62T.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C62U.A00);
        int iIntValue = ((Number) c2jgA00.A00()).intValue();
        Integer numValueOf = Integer.valueOf(iIntValue);
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C62V(c479229a, this, iIntValue), new Object[]{numValueOf});
        Object objA06 = AbstractC29061Hl.A06(this.A01, 68025);
        C2JI.A00(c479229a, new C186738qX(7, c1075453gA00, this, objA06), new Object[]{objA06});
        C2JI.A00(c479229a, new C186638qM(c2jgA00, 20), new Object[]{this.A00});
        C2JI.A00(c479229a, new C62W(c45441zCA01, c1075453gA00, c2jgA00, this, iIntValue), new Object[]{numValueOf});
        C41681s6 c41681s6 = c479229a.A06;
        if (drawable == null) {
            return C2H5.A0H(c41681s6, null, null, null, null, null, null, null, false);
        }
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(new C29X(null, new C120675mV(c45441zCA01, C0RG.A1G)), new C120675mV(c45441zCA01, C0RG.A1O));
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        C49312Fh c49312FhA05 = C49302Fg.A05(c2h4.A00, 0);
        c49312FhA05.A2S(drawable);
        c49312FhA05.A2T(scaleType);
        c49312FhA05.A2P();
        AbstractC49322Fi.A00(c49312FhA05, c29x);
        c2h4.A00(c49312FhA05.A2N());
        return C2H5.A0H(c41681s6, c2h4, null, null, null, null, null, null, false);
    }
}
