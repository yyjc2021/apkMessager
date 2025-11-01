package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.writewithai.viewmodel.WriteWithAiViewModel$1;
import java.util.List;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27959DGh implements ViewModelProvider.Factory {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public C70z A03;
    public String A04;
    public boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:20:0x01c3  */
    @Override // androidx.lifecycle.ViewModelProvider.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewModel create(Class cls) {
        Object value;
        boolean z;
        CJV cjv;
        boolean z2;
        boolean z3;
        List list;
        List list2;
        String str;
        boolean z4;
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23149Ay1.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Context context = this.A00;
        FbUserSession fbUserSession = this.A01;
        String str2 = this.A04;
        boolean z5 = this.A05;
        C70z c70z = this.A03;
        ThreadKey threadKey = this.A02;
        C18P.A1I(context, fbUserSession);
        int iA03 = AbstractC22357AkI.A03(str2, c70z, 3);
        C23149Ay1 c23149Ay1 = new C23149Ay1();
        c23149Ay1.A00 = fbUserSession;
        c23149Ay1.A0D = str2;
        c23149Ay1.A0J = z5;
        c23149Ay1.A09 = c70z;
        c23149Ay1.A08 = threadKey;
        c23149Ay1.A04 = C273518x.A00(68070);
        C273418w c273418wA00 = C273318u.A00(83002);
        c23149Ay1.A05 = c273418wA00;
        c23149Ay1.A06 = C273318u.A00(83272);
        c23149Ay1.A03 = C273518x.A00(65995);
        C27460CvU c27460CvU = (C27460CvU) C273418w.A0D(c273418wA00);
        EnumEntries enumEntries = COD.A00;
        FbUserSession fbUserSession2 = c23149Ay1.A00;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C23937BRo(CJV.A02, null, null, C17700kr.A00, c27460CvU.A00(fbUserSession2, AbstractC26462Cdw.A00(fbUserSession2)), false, false, false, true));
        c23149Ay1.A0F = c0vwA10;
        C0VW c0vwA102 = AbstractC22352AkD.A10(new BT0(3, null, false, 6, null));
        c23149Ay1.A0E = c0vwA102;
        AbstractC272018e.A05(147893);
        CU2 cu2 = new CU2();
        cu2.A00 = fbUserSession;
        C0VW c0vwA103 = AbstractC22352AkD.A10(new BTN(C24750yX.A07(new BTO(new BRD(null, null, "", str2, "", false), str2)), 1, 12));
        cu2.A02 = c0vwA103;
        cu2.A03 = c0vwA103;
        cu2.A01 = C273318u.A00(83272);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c23149Ay1.A0B = cu2;
        c23149Ay1.A07 = AbstractC22358AkJ.A0Y(context);
        c23149Ay1.A01 = AbstractC22354AkF.A0G();
        c23149Ay1.A02 = C273318u.A00(83266);
        c23149Ay1.A0C = (C6SQ) C272118f.A01(68533);
        C0VW c0vwA104 = AbstractC22352AkD.A10(0);
        c23149Ay1.A0G = c0vwA104;
        c23149Ay1.A0I = c0vwA10;
        c23149Ay1.A0H = c0vwA102;
        C143036mS c143036mS = c23149Ay1.A07;
        FbUserSession fbUserSession3 = c23149Ay1.A00;
        C23947BRy c23947BRyA0G = c143036mS.A0G(context, fbUserSession3);
        AbstractC165617oR.A19(c23149Ay1.A01, fbUserSession3, 0);
        if (!C18N.A1V(C1DO.A0A, C1CO.A08(), 36321052385232079L) && (!c23947BRyA0G.A03 || c23149Ay1.A0J)) {
            CharSequence charSequence = (CharSequence) c23947BRyA0G.A00;
            if (!AbstractC18130li.A0Q(charSequence)) {
                C0WC c0wc = c23149Ay1.A0F;
                do {
                    value = c0wc.getValue();
                    C23937BRo c23937BRo = (C23937BRo) value;
                    z = c23937BRo.A08;
                    cjv = c23937BRo.A00;
                    z2 = c23937BRo.A06;
                    z3 = c23937BRo.A07;
                    list = c23937BRo.A04;
                    list2 = c23937BRo.A03;
                    str = c23937BRo.A02;
                    z4 = c23937BRo.A05;
                    C24750yX.A0G(cjv, 1);
                    C24750yX.A0G(list, 4);
                    C24750yX.A0G(list2, iA03);
                } while (!c0wc.AH4(value, new C23937BRo(cjv, charSequence, str, list, list2, z, z2, z3, z4)));
            }
        } else if (c23149Ay1.A09 != C70z.A07 && C18N.A1X(C273418w.A09(c23149Ay1.A04), 36322976510070352L)) {
            COD cod = COD.A08;
            C23149Ay1.A00(context, new BRD(AbstractC22359AkK.A0v(C273418w.A09(c23149Ay1.A04), 36604451486833842L), cod.type, cod.B7x(context), c23149Ay1.A0D, cod.promptTextForLogging, true), c23149Ay1);
        }
        C0B1.A03(ViewModelKt.getViewModelScope(c23149Ay1), C0BB.A01(new WriteWithAiViewModel$1(c23149Ay1, null), cu2.A03, c0vwA104));
        C273418w.A0G(c23149Ay1.A04);
        if (C146706t0.A00(fbUserSession)) {
            Object objA0D = C273418w.A0D(c23149Ay1.A06);
            AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22684Apk(fbUserSession, objA0D, new C187458rp(c23149Ay1, 25), context, (InterfaceC09350Kg) null, 23, 42), ViewModelKt.getViewModelScope(c23149Ay1), 2);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23149Ay1;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }
}
