package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.DlM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29017DlM extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1437$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final int A03;
    public final int A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29017DlM(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, int i2, int i3) {
        super(2, interfaceC09350Kg);
        this.f1437$t = i3;
        this.A05 = obj;
        this.A03 = i;
        this.A04 = i2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C29017DlM c29017DlM = new C29017DlM(this.A05, interfaceC09350Kg, this.A03, this.A04, AbstractC22358AkJ.A1Z(this.f1437$t) ? 1 : 0);
        c29017DlM.A01 = obj;
        return c29017DlM;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29017DlM) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0246  */
    /* JADX WARN: Type inference failed for: r4v10, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        BTR btr;
        B5H b5h;
        List list;
        Object objA1R;
        BTR btr2;
        B5I b5i;
        List list2;
        int i = this.f1437$t;
        C0AY c0ay = C0AY.A02;
        int i2 = this.A00;
        if (i != 0) {
            if (i2 != 0) {
                b5i = (B5I) this.A02;
                btr2 = (BTR) this.A01;
                C0AX.A01(obj);
            } else {
                C0AX.A01(obj);
                btr2 = (BTR) this.A01;
                b5i = (B5I) this.A05;
                int i3 = this.A03;
                int i4 = this.A04;
                LithoView lithoView = b5i.A00;
                if (lithoView != null) {
                    CallerContext callerContext = BsJ.A0N;
                    C0K4 c0k4 = b5i.A06;
                    FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5i.A03);
                    AbstractC27651CzM abstractC27651CzM = b5i.A01;
                    if (abstractC27651CzM == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    BTD btd = (BTD) btr2.A00;
                    BSa bSa = btd != null ? (BSa) btd.A00 : null;
                    Context context = b5i.getContext();
                    if (context == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA0s = AbstractC165617oR.A0s(context, AbstractC22352AkD.A0k(i3), AbstractC22352AkD.A0k(i4), 2132018351);
                    C24750yX.A0C(strA0s);
                    Context context2 = b5i.getContext();
                    if (context2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA0t = C18N.A0t(context2, 2132018441);
                    String str = btr2.A01;
                    Context context3 = b5i.getContext();
                    if (context3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA0t2 = C18N.A0t(context3, 2132018440);
                    C0M4 c0m4 = b5i.A02.A00;
                    int iA08 = C18N.A08(C34781ei.A03(AbstractC22355AkG.A0R(c0m4), AbstractC165607oQ.A0C(c0k4)), 72623125267023122L);
                    C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(b5i, 15);
                    List list3 = btd != null ? (List) btd.A01 : null;
                    EnumC25960CLg enumC25960CLg = EnumC25960CLg.A05;
                    String strA07 = AiBotCreationViewModel.A07(b5i.A07);
                    C45441zC c45441zC = b5i.A05;
                    if (btd != null) {
                        boolean z = btd.A03;
                        boolean zA1b = AbstractC22362AkN.A1b(c0k4);
                        boolean zA1X = AbstractC22362AkN.A1X(c0m4, c0k4);
                        boolean zA1Y = AbstractC22362AkN.A1Y(c0m4, c0k4);
                        c0m4.get();
                        lithoView.A11(new BsJ(null, fbUserSessionA0C, c45441zC, enumC25960CLg, bSa, abstractC27651CzM, migColorSchemeA0o, strA0s, strA0t, str, strA0t2, strA07, list3, c22615AoZA0w, iA08, 1, i3, i4, z, zA1b, zA1X, zA1Y, C34781ei.A0f(AbstractC165607oQ.A0C(c0k4))));
                    }
                }
                BTD btd2 = (BTD) btr2.A00;
                if (btd2 != null && (list2 = (List) btd2.A01) != null && !list2.isEmpty()) {
                    DA3 da3A0X = AbstractC22358AkJ.A0X(b5i.A04);
                    C0K4 c0k42 = b5i.A07;
                    String strA08 = AiBotCreationViewModel.A08(c0k42);
                    C2ON c2onA01 = AiBotCreationViewModel.A01(c0k42);
                    String strA072 = AiBotCreationViewModel.A07(c0k42);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        String str2 = ((C23962BSz) it.next()).A00;
                        if (str2 == null) {
                            str2 = "";
                        }
                        arrayListA1R.add(str2);
                    }
                    C62112rg c62112rgA02 = DA3.A02(da3A0X);
                    if (c62112rgA02.isSampled()) {
                        AbstractC22362AkN.A1J(c62112rgA02, "suggestions", arrayListA1R.toString(), AbstractC22360AkL.A0v(c62112rgA02, strA072, "ai_name_screen_suggestions_shown"));
                        AbstractC22363AkO.A18(c2onA01, c62112rgA02, strA08);
                    }
                }
            }
            do {
                BTD btd3 = (BTD) btr2.A00;
                if (btd3 != null && btd3.A03) {
                    AbstractC22360AkL.A1G(b5i.A05);
                    this.A01 = btr2;
                    this.A02 = b5i;
                    this.A00 = 1;
                }
            } while (AbstractC22357AkI.A0l(this) != c0ay);
            return c0ay;
        }
        if (i2 != 0) {
            b5h = (B5H) this.A02;
            btr = (BTR) this.A01;
            C0AX.A01(obj);
        } else {
            C0AX.A01(obj);
            btr = (BTR) this.A01;
            b5h = (B5H) this.A05;
            int i5 = this.A03;
            int i6 = this.A04;
            LithoView lithoView2 = b5h.A00;
            if (lithoView2 != null) {
                CallerContext callerContext2 = BsJ.A0N;
                C0K4 c0k43 = b5h.A06;
                FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c0k43);
                MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(b5h.A03);
                AbstractC27651CzM abstractC27651CzM2 = b5h.A01;
                if (abstractC27651CzM2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Context context4 = b5h.getContext();
                if (context4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0s2 = AbstractC165617oR.A0s(context4, AbstractC22352AkD.A0k(i5), AbstractC22352AkD.A0k(i6), 2132018351);
                C24750yX.A0C(strA0s2);
                Context context5 = b5h.getContext();
                if (context5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0t3 = C18N.A0t(context5, 2132018431);
                String str3 = btr.A01;
                Context context6 = b5h.getContext();
                if (context6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0t4 = C18N.A0t(context6, 2132018430);
                C0M4 c0m42 = b5h.A02.A00;
                int iA082 = C18N.A08(C34781ei.A03(AbstractC22355AkG.A0R(c0m42), AbstractC165607oQ.A0C(c0k43)), 72623125267088659L);
                C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(b5h, 14);
                BTD btd4 = (BTD) btr.A00;
                if (btd4 == null || (list = (List) btd4.A01) == null) {
                    list = C17700kr.A00;
                }
                EnumC25960CLg enumC25960CLg2 = EnumC25960CLg.A04;
                String strA073 = AiBotCreationViewModel.A07(b5h.A07);
                C45441zC c45441zC2 = b5h.A05;
                if (btd4 != null) {
                    boolean z2 = btd4.A03;
                    boolean zA1b2 = AbstractC22362AkN.A1b(c0k43);
                    boolean zA1X2 = AbstractC22362AkN.A1X(c0m42, c0k43);
                    boolean zA1Y2 = AbstractC22362AkN.A1Y(c0m42, c0k43);
                    c0m42.get();
                    lithoView2.A11(new BsJ(null, fbUserSessionA0C2, c45441zC2, enumC25960CLg2, null, abstractC27651CzM2, migColorSchemeA0o2, strA0s2, strA0t3, str3, strA0t4, strA073, list, c22615AoZA0w2, iA082, 6, i5, i6, z2, zA1b2, zA1X2, zA1Y2, C34781ei.A0f(AbstractC165607oQ.A0C(c0k43))));
                }
            }
        }
        do {
            BTD btd5 = (BTD) btr.A00;
            if (btd5 != null) {
                boolean z3 = btd5.A03;
                if (z3) {
                    AbstractC22360AkL.A1G(b5h.A05);
                    this.A01 = btr;
                    this.A02 = b5h;
                    this.A00 = 1;
                } else if (!z3) {
                    DA3 da3A0X2 = AbstractC22358AkJ.A0X(b5h.A04);
                    b5h.A06.getValue();
                    C0K4 c0k44 = b5h.A07;
                    String strA082 = AiBotCreationViewModel.A08(c0k44);
                    C2ON c2onA012 = AiBotCreationViewModel.A01(c0k44);
                    String strA074 = AiBotCreationViewModel.A07(c0k44);
                    List list4 = (List) btd5.A01;
                    if (list4 != null) {
                        objA1R = AnonymousClass177.A1R(list4);
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            String str4 = ((C23962BSz) it2.next()).A00;
                            if (str4 == null) {
                                str4 = "";
                            }
                            objA1R.add(str4);
                        }
                    } else {
                        objA1R = C17700kr.A00;
                    }
                    C24750yX.A0G(objA1R, 4);
                    C62112rg c62112rgA022 = DA3.A02(da3A0X2);
                    if (c62112rgA022.isSampled()) {
                        AbstractC22362AkN.A1J(c62112rgA022, "suggestions", objA1R.toString(), AbstractC22360AkL.A0v(c62112rgA022, strA074, "enhanced_creation_introduction_suggestions_shown"));
                        AbstractC22363AkO.A18(c2onA012, c62112rgA022, strA082);
                    }
                }
            }
        } while (AbstractC22357AkI.A0l(this) != c0ay);
        return c0ay;
        return C0Es.A00;
    }
}
