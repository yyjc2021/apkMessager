package p000X;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;

/* loaded from: classes8.dex */
public final class IR9 extends C1H4 {
    public final ColorStateList A00;
    public final ColorStateList A01;
    public final View A02;
    public final Fragment A03;
    public final C0X0 A04;
    public final LiveData A05;
    public final FbUserSession A06;
    public final EnumC25882CIc A07;
    public final ThreadKey A08;
    public final C146426sY A09;
    public final InterfaceC22548AnS A0A;
    public final C9Y7 A0B;
    public final C4H5 A0C;
    public final InterfaceC30135E9v A0D;
    public final Integer A0E;
    public final List A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;

    public IR9(ColorStateList colorStateList, ColorStateList colorStateList2, View view, Fragment fragment, C0X0 c0x0, LiveData liveData, FbUserSession fbUserSession, EnumC25882CIc enumC25882CIc, ThreadKey threadKey, C146426sY c146426sY, InterfaceC22548AnS interfaceC22548AnS, C9Y7 c9y7, C4H5 c4h5, InterfaceC30135E9v interfaceC30135E9v, Integer num, List list, boolean z, boolean z2, boolean z3) {
        AbstractC93764aE.A0k(1, fbUserSession, interfaceC22548AnS, c4h5);
        AbstractC165617oR.A1W(threadKey, 11, list);
        this.A06 = fbUserSession;
        this.A04 = c0x0;
        this.A0A = interfaceC22548AnS;
        this.A0C = c4h5;
        this.A0I = z;
        this.A09 = c146426sY;
        this.A02 = view;
        this.A03 = fragment;
        this.A0G = z2;
        this.A0D = interfaceC30135E9v;
        this.A08 = threadKey;
        this.A0F = list;
        this.A0B = c9y7;
        this.A05 = liveData;
        this.A07 = enumC25882CIc;
        this.A0H = z3;
        this.A00 = colorStateList;
        this.A01 = colorStateList2;
        this.A0E = num;
    }

    public static final Integer A05(IR9 ir9) {
        int iOrdinal = ir9.A0B.ordinal();
        if (iOrdinal == 0) {
            return C0RG.A01;
        }
        if (iOrdinal == 1) {
            return C0RG.A00;
        }
        throw C18N.A16();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        HTP htp;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43482KgB.A00);
        FbUserSession fbUserSession = this.A06;
        Object objA06 = AbstractC29061Hl.A06(fbUserSession, 115567);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 115568);
        Object objA062 = AbstractC29061Hl.A06(fbUserSession, 115583);
        Object objA063 = AbstractC29061Hl.A06(fbUserSession, 115584);
        Object objA01 = C272118f.A01(115606);
        ThreadKey threadKey = this.A08;
        C9Y7 c9y7 = this.A0B;
        Object objA00 = C2J4.A00(c479229a, new C187438rn(0, c479229a, this), new Object[]{threadKey, c9y7, this.A0E});
        C2JI.A00(c479229a, new HVK(0, c2jgA00, c273418wA02, objA062, objA06, this, objA00, objA063), AbstractC22352AkD.A1a());
        C29Y c29y = C29X.A02;
        C22611AoV c22611AoV = new C22611AoV(objA00, 37);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(AbstractC22361AkM.A0I(AbstractC165627oS.A0Y(null, num, c22611AoV)), num, 0, AbstractC165617oR.A07(AbstractC1732086v.A01(AbstractC480329m.A00(c479229a))));
        int iOrdinal = c9y7.ordinal();
        if (iOrdinal == 0) {
            htp = new HTP(5, objA062, objA06, objA01, this, objA00, c2jgA00.A00());
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            htp = new HTP(4, objA06, objA063, objA01, this, objA00, c2jgA00.A00());
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        htp.invoke(c2h4A0V);
        return C2H5.A0C(c41681s6, c2h4A0V, c29xA00);
    }
}
