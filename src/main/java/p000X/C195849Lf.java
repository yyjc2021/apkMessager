package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Lf */
/* loaded from: classes5.dex */
public final class C195849Lf extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public MenuDialogParams A02;
    public C205909pl A03;
    public Function2 A04;
    public boolean A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x025c  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        MigColorScheme migColorSchemeA0o;
        int iBCP;
        C2H1 c2h1;
        int i;
        Bundle bundle;
        C24750yX.A0G(c479229a, 0);
        MenuDialogParams menuDialogParams = this.A02;
        Object obj = menuDialogParams != null ? menuDialogParams.A02 : null;
        Message message = (!(obj instanceof Bundle) || (bundle = (Bundle) obj) == null) ? null : (Message) bundle.getParcelable("rowMessage");
        int i2 = 5;
        if (!AbstractC182408iA.A07(message) && !C7a1.A00(this.A00, message, true)) {
            i2 = 4;
        }
        C141476jd c141476jd = (C141476jd) AbstractC272018e.A05(68347);
        C209249xD c209249xD = (C209249xD) AbstractC272018e.A05(69346);
        Object objA01 = C272118f.A01(68226);
        C84583wT c84583wT = (C84583wT) AbstractC272018e.A05(67372);
        C273418w c273418wA01 = C273318u.A01(AbstractC480329m.A00(c479229a), 66203);
        C126735xu c126735xu = (C126735xu) C273318u.A05(AbstractC480329m.A00(c479229a), 100106);
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        if (interfaceC187048r6 == null || (migColorSchemeA0o = interfaceC187048r6.B0P()) == null) {
            migColorSchemeA0o = AbstractC165627oS.A0o(c273418wA01);
        }
        int iAlR = migColorSchemeA0o.AlR();
        if (interfaceC187048r6 != null) {
            C181768gz c181768gz = new C181768gz(c84583wT, interfaceC187048r6.BIw(), c126735xu, interfaceC187048r6.Af5(), interfaceC187048r6.BIk());
            C84583wT c84583wT2 = c181768gz.A00;
            ThreadThemeInfo threadThemeInfo = c181768gz.A02;
            MigColorScheme migColorScheme = c181768gz.A01.A0E;
            C24750yX.A0C(migColorScheme);
            iBCP = c84583wT2.A03(migColorScheme, threadThemeInfo);
        } else {
            iBCP = migColorSchemeA0o.BCP();
        }
        C2O6 c2o6 = new C2O6(iBCP, iBCP);
        C41681s6 c41681s6 = c479229a.A06;
        int dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190004);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C80U.A00(C61692qy.A01(null, C0RG.A00, AbstractC165607oQ.A0f(iAlR), 2), C0RG.A1O, AbstractC165617oR.A07(dimensionPixelSize)), C0RG.A05, ViewOutlineProvider.BOUNDS, 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z = this.A05;
        if (z) {
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0G(fbUserSession, 0);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC480329m.A00(c2h4A0V);
            O13 o13 = new O13(fbUserSession, null, null, null);
            C9KF c9kf = new C9KF();
            c9kf.A00 = fbUserSession;
            c9kf.A02 = null;
            c9kf.A01 = o13;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c9kf);
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1)), C0RG.A0A, 0, z ? AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190009) : AbstractC480029j.A05(c2h4A0V2, 0));
        C28u c28u = C28u.STRETCH;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        if (menuDialogParams != null) {
            ImmutableList immutableList = menuDialogParams.A01;
            if (AbstractC165607oQ.A1a(immutableList)) {
                c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, EnumC45781zm.A0J, null, C29T.A05, migColorSchemeA0o, null, AbstractC480029j.A08(c2h4A0V3, 2132025844), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    MenuDialogItem menuDialogItem = (MenuDialogItem) next;
                    if (menuDialogItem != null && ((i = menuDialogItem.A02) == FN2.A0K.f1747id || i == FN2.A0f.f1747id)) {
                        arrayListA0t.add(next);
                    }
                }
                ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
                FbUserSession fbUserSession2 = this.A00;
                C24750yX.A0G(fbUserSession2, 0);
                if (C18N.A1X(C273418w.A09(c141476jd.A00), 36325987282672508L) && C141476jd.A00(fbUserSession2, c141476jd)) {
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c209249xD.A00), "msgr_messaging_restrictions_face_recognition_client_events");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A5q(C9ZZ.LONG_PRESS, TraceFieldType.AdhocEventName);
                        c62112rgA0A.A5q(C9ZQ.MSGR_FACE_REC_COMPOSER_BLOCK, "current_module");
                        c62112rgA0A.Beo();
                    }
                } else {
                    immutableListA0d = immutableList;
                }
                C03G c03g = new C03G();
                if (immutableListA0d.size() > i2) {
                    C1518378o c1518378o = new C1518378o();
                    c1518378o.A02 = menuDialogParams.A03;
                    c1518378o.A00 = menuDialogParams.A00;
                    Object obj2 = menuDialogParams.A02;
                    if (obj2 != null) {
                        c1518378o.A01 = obj2;
                    }
                    c1518378o.A03 = immutableListA0d.subList(i2 - 1, immutableListA0d.size());
                    c03g.element = new MenuDialogParams(c1518378o);
                    immutableListA0d = immutableListA0d.subList(0, i2 - 1);
                }
                C24750yX.A0F(immutableListA0d);
                ArrayList<MenuDialogItem> arrayListA0t2 = AnonymousClass001.A0t();
                Iterator<E> it2 = immutableListA0d.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (((MenuDialogItem) next2).A01 != 0) {
                        arrayListA0t2.add(next2);
                    }
                }
                for (MenuDialogItem menuDialogItem2 : arrayListA0t2) {
                    int i3 = menuDialogItem2.A03;
                    CharSequence charSequenceA0P = i3 != 0 ? c2h4A0V3.A00.A0P(i3) : menuDialogItem2.A06;
                    C24750yX.A0F(charSequenceA0P);
                    int i4 = menuDialogItem2.A01;
                    C22472AmC c22472AmC = new C22472AmC(16, objA01, this, menuDialogItem2);
                    C24750yX.A0G(charSequenceA0P, 2);
                    C195839Le c195839Le = new C195839Le();
                    c195839Le.A01 = fbUserSession2;
                    c195839Le.A04 = charSequenceA0P;
                    c195839Le.A00 = i4;
                    c195839Le.A03 = migColorSchemeA0o;
                    c195839Le.A02 = c2o6;
                    c195839Le.A05 = c22472AmC;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V3.A00(c195839Le);
                }
                if (c03g.element != null) {
                    String strA0P = c2h4A0V3.A00.A0P(2132025842);
                    C22472AmC c22472AmC2 = new C22472AmC(17, c03g, this, objA01);
                    C195839Le c195839Le2 = new C195839Le();
                    c195839Le2.A01 = fbUserSession2;
                    c195839Le2.A04 = strA0P;
                    c195839Le2.A00 = C01892.mr_drawer_more;
                    c195839Le2.A03 = migColorSchemeA0o;
                    c195839Le2.A02 = c2o6;
                    c195839Le2.A05 = c22472AmC2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h1 = c195839Le2;
                } else {
                    this.A04.invoke(menuDialogParams, false);
                }
            }
            c2h4A0V3.A00(c2h1);
        }
        c2h4A0V2.A00(C2H5.A0h(c41681s63, c2h4A0V3, c29xA00, c28u));
        c2h4A0V.A00(C2H5.A0V(c41681s62, c2h4A0V2));
        return C2H5.A0C(c41681s6, c2h4A0V, c29xA01);
    }
}
