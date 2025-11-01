package p000X;

import android.app.Application;
import android.graphics.drawable.GradientDrawable;
import androidx.lifecycle.ViewModelKt;
import com.facebook.graphql.enums.EnumHelper;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DnM */
/* loaded from: classes6.dex */
public final class C29113DnM extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1489$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29113DnM(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.f1489$t = i;
        this.A03 = obj;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A02 = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalStateException {
        CZI czi;
        switch (this.f1489$t) {
            case 0:
                GradientDrawable gradientDrawable = new GradientDrawable();
                IR7 ir7 = (IR7) this.A03;
                C479229a c479229a = (C479229a) this.A02;
                InterfaceC44637Kzw interfaceC44637Kzw = (InterfaceC44637Kzw) this.A01;
                InterfaceC44222Kt4 interfaceC44222Kt4 = (InterfaceC44222Kt4) this.A00;
                C29X c29x = IR7.A0F;
                EnumC39949IxW enumC39949IxW = ir7.A06;
                int iOrdinal = enumC39949IxW.itemConfig.A03.ordinal();
                int i = 1;
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    i = 0;
                }
                gradientDrawable.setShape(i);
                gradientDrawable.setCornerRadius(AbstractC165637oT.A05(c479229a, 8.0d));
                gradientDrawable.setColor(interfaceC44637Kzw.AGo(enumC39949IxW.iconBackgroundColor, interfaceC44222Kt4.BWM()));
                return gradientDrawable;
            case 1:
                C25859CHf c25859CHf = new C25859CHf();
                c25859CHf.setArguments(AbstractC41938Js5.A00((C28545DcZ) this.A02, (KL4) this.A01, ((C42778KKz) this.A00).A00));
                Function1 function1 = (Function1) this.A03;
                CIF cif = new CIF();
                cif.A00 = c25859CHf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C25875CHv.A00(cif, function1);
                return c25859CHf;
            case 2:
                return AbstractC42038JuL.A09((C479229a) this.A03, (EnumC40032Iyw) this.A00, (EnumC40032Iyw) this.A02, (Integer) this.A01);
            default:
                C23146Axx c23146Axx = ((IOO) this.A03).A00;
                List list = ((C27631Cyx) this.A02).A01;
                String str = null;
                CZI czi2 = list != null ? (CZI) list.get(AnonymousClass001.A01(((C45441zC) this.A01).A00)) : null;
                C23146Axx.A00(c23146Axx);
                AbstractC22352AkD.A1W(c23146Axx.A09, null, czi2 == null ? EnumC25908CJg.A03 : EnumC25908CJg.A02);
                if (czi2 != null) {
                    String str2 = c23146Axx.A06;
                    Application application = c23146Axx.A00;
                    AnonymousClass473 anonymousClass473 = c23146Axx.A03;
                    C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23146Axx);
                    if (!str2.equals("IMPLEMENTATION")) {
                        if (str2.equals("NOOP")) {
                            throw new C25040zi(AnonymousClass000.A00(278));
                        }
                        throw C18O.A0T("No implementation bound to key: %s", new Object[]{str2});
                    }
                    C24750yX.A0I(application, anonymousClass473);
                    C26198CYe c26198CYe = (C26198CYe) AbstractC29061Hl.A06(anonymousClass473, 82584);
                    Integer num = czi2.A00;
                    CMH cmh = num == null ? null : (CMH) EnumHelper.A00(AbstractC26620Cgk.A00(num), CMH.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    String str3 = czi2.A02;
                    String str4 = czi2.A03;
                    String str5 = czi2.A05;
                    String str6 = czi2.A06;
                    String str7 = czi2.A07;
                    String str8 = czi2.A01;
                    String str9 = czi2.A04;
                    BQM bqm = new BQM();
                    bqm.A00 = cmh;
                    bqm.A02 = str3;
                    bqm.A03 = str4;
                    bqm.A05 = str5;
                    bqm.A06 = str6;
                    bqm.A07 = str7;
                    bqm.A01 = str8;
                    bqm.A04 = str9;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c26198CYe.A00(application, bqm, viewModelScope);
                }
                C41803Jns c41803Jns = (C41803Jns) this.A00;
                if (list != null && (czi = (CZI) list.get(AnonymousClass001.A01(((C45441zC) this.A01).A00))) != null) {
                    str = czi.A03;
                }
                EnumC77263iL enumC77263iL = EnumC77263iL.A01;
                C23261Azt c23261Azt = new C23261Azt();
                c23261Azt.A07(C18M.A00(571), str);
                C41803Jns.A00(null, enumC77263iL, c23261Azt, c41803Jns, "select", null, 0, 76, 7);
                return C0Es.A00;
        }
    }
}
