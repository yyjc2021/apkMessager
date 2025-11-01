package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BkG */
/* loaded from: classes6.dex */
public final class C24715BkG extends C1H4 {
    public C29X A00;
    public C41192Jdg A01;
    public CharSequence A02;
    public Integer A03;
    public Integer A04;
    public Function0 A05;
    public boolean A06;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24067BZo c24067BZo;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Object objA0M = c41681s6A0N.A0M(C26209CYq.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0O();
        }
        C26209CYq c26209CYq = (C26209CYq) objA0M;
        CharSequence charSequence = this.A02;
        Integer num = this.A04;
        Integer num2 = this.A03;
        boolean z = this.A06;
        Function0 function0 = this.A05;
        C29X c29x = this.A00;
        if (c29x == null) {
            c29x = C29X.A02;
        }
        boolean zA0Q = C24750yX.A0Q(0, charSequence, num);
        C24750yX.A0G(num2, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(c26209CYq, 2);
        C2GO c2goA00 = C2GL.A00(c41681s6A0N);
        Context context = c41681s6A0N.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        MigColorScheme migColorSchemeA0o = c26209CYq.A00;
        if (migColorSchemeA0o == null) {
            migColorSchemeA0o = AbstractC165627oS.A0o(AbstractC22354AkF.A0U(context));
        }
        ViewOnClickListenerC27913DEm viewOnClickListenerC27913DEm = function0 != null ? new ViewOnClickListenerC27913DEm(function0, 19) : null;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            int iIntValue2 = num2.intValue();
            if (iIntValue2 == 0) {
                C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6A0N);
                c24067BZoA05.A2T(charSequence);
                c24067BZoA05.A2L(charSequence);
                c24067BZoA05.A2R(migColorSchemeA0o);
                c24067BZoA05.A2M(z);
                c24067BZoA05.A2Q(viewOnClickListenerC27913DEm);
                c24067BZo = c24067BZoA05;
            } else {
                if (iIntValue2 != zA0Q) {
                    throw C18N.A16();
                }
                C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6A0N);
                c22824AsIA05.A2T(charSequence);
                c22824AsIA05.A2L(charSequence);
                c22824AsIA05.A2R(migColorSchemeA0o);
                c22824AsIA05.A2M(z);
                c22824AsIA05.A01.A03 = viewOnClickListenerC27913DEm;
                c24067BZo = c22824AsIA05;
            }
        } else if (iIntValue == zA0Q) {
            int iIntValue3 = num2.intValue();
            if (iIntValue3 == 0) {
                C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6A0N);
                c22765ArHA05.A2T(charSequence);
                c22765ArHA05.A2L(charSequence);
                c22765ArHA05.A2R(migColorSchemeA0o);
                c22765ArHA05.A2M(z);
                c22765ArHA05.A2Q(viewOnClickListenerC27913DEm);
                c24067BZo = c22765ArHA05;
            } else {
                if (iIntValue3 != zA0Q) {
                    throw C18N.A16();
                }
                C24068BZp c24068BZpA05 = C25458Bww.A05(c41681s6A0N);
                c24068BZpA05.A2Q(fbUserSessionA0G);
                c24068BZpA05.A2T(charSequence);
                c24068BZpA05.A2L(charSequence);
                c24068BZpA05.A2R(migColorSchemeA0o);
                c24068BZpA05.A2M(z);
                c24068BZpA05.A01.A03 = viewOnClickListenerC27913DEm;
                c24067BZo = c24068BZpA05;
            }
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            int iIntValue4 = num2.intValue();
            if (iIntValue4 != 0 && iIntValue4 != zA0Q) {
                throw C18N.A16();
            }
            C22978Aup c22978AupA05 = C22977Auo.A05(c41681s6A0N);
            c22978AupA05.A2S(charSequence);
            c22978AupA05.A2L(charSequence);
            c22978AupA05.A2Q(migColorSchemeA0o);
            c22978AupA05.A2M(z);
            c22978AupA05.A01.A00 = viewOnClickListenerC27913DEm;
            c24067BZo = c22978AupA05;
        }
        C1GB c1gbA2N = c24067BZo.A2N();
        C24750yX.A0C(c1gbA2N);
        return AbstractC22358AkJ.A0U(c1gbA2N, c29x, c2goA00);
    }
}
