package p000X;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Bii, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24619Bii extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public InterfaceC30080E7r A03;
    public MigColorScheme A04;
    public Integer A05;

    /* JADX WARN: Removed duplicated region for block: B:41:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x026d  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        Resources resources;
        int i;
        Object[] objArr;
        int iA08;
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        AbstractC272018e.A05(67734);
        C27473Cvh c27473Cvh = (C27473Cvh) AbstractC272018e.A05(82786);
        C27335Cst c27335Cst = (C27335Cst) AbstractC272018e.A05(82785);
        C273418w c273418wA00 = C273318u.A00(82784);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A04;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        AbstractC272018e.A05(68481);
        FbUserSession fbUserSession = this.A01;
        boolean zA01 = C113375Tn.A01(fbUserSession);
        InterfaceC30080E7r interfaceC30080E7r = this.A03;
        int i2 = this.A00;
        Integer num = this.A05;
        ThreadKey threadKey = this.A02;
        C27808D5i c27808D5i = new C27808D5i();
        C27808D5i.A00(c27808D5i, interfaceC30080E7r, 3);
        c27808D5i.A01 = new BTF(num, i2, 6);
        String[] strArrA00 = C113305Tg.A00(fbUserSession, threadKey);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        boolean z = false;
        for (String str : strArrA00) {
            if (!AbstractC18130li.A0Q(str)) {
                arrayListA0t.add(str);
            }
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            AnonymousClass001.A1J(arrayListA1S, Integer.parseInt(AbstractC93744aC.A0r(AnonymousClass001.A0h(it))));
        }
        List listA0l = AbstractC12100Xa.A0l(AbstractC12100Xa.A0i(AbstractC12100Xa.A0f(Integer.valueOf(i2), arrayListA1S)));
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0l);
        Iterator it2 = listA0l.iterator();
        while (it2.hasNext()) {
            arrayListA1S2.add(new BTF((Integer) null, C18P.A08(it2), 6));
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        AbstractC12100Xa.A14(arrayListA1S2, arrayListA0t2);
        Iterator itA0z = C18N.A0z(arrayListA0t2);
        while (itA0z.hasNext()) {
            BTF btf = (BTF) C18N.A0o(itA0z);
            int i3 = btf.A00;
            c27808D5i.A06(c27473Cvh.A00((Integer) btf.A01, i3), btf);
            if (i3 == 0) {
                if (zA01) {
                    BTF btf2 = new BTF(Integer.valueOf(AbstractC113385To.A00(C0RG.A0C)), 86400, 6);
                    c27808D5i.A06(c27473Cvh.A00((Integer) btf2.A01, btf2.A00), btf2);
                }
                z = true;
            }
        }
        if (!z) {
            C18960nH.A0E("MessageExpirationComponent", "Missing the off option in EphemeralSetting page");
        }
        DBB.A04(c27808D5i, dbbA00);
        int iAwF = migColorScheme.AwF();
        C24750yX.A0G(fbUserSession, 0);
        SpannableString spannableString = c27335Cst.A01;
        if (spannableString == null || !C24750yX.areEqual(((HT1) C273418w.A0D(c27335Cst.A04)).A00.getConfiguration().locale, c27335Cst.A02) || c27335Cst.A00 != iAwF) {
            int iA03 = C18P.A03(num);
            C0M4 c0m4 = c27335Cst.A04.A00;
            String strA0k = AbstractC93744aC.A0k((Resources) c0m4.get(), 2132027027);
            if (i2 <= 0 || iA03 != AbstractC113385To.A00(C0RG.A0C)) {
                C273418w.A0G(c27335Cst.A06);
                boolean zA00 = C113375Tn.A00();
                resources = (Resources) c0m4.get();
                if (zA00) {
                    i = 2132027052;
                    if (i2 > 0) {
                        i = 2132027053;
                        objArr = new Object[]{((C27473Cvh) C273418w.A0D(c27335Cst.A03)).A00(Integer.valueOf(iA03), i2), ((Resources) c0m4.get()).getString(2132026101), strA0k};
                    }
                    String string = resources.getString(i, objArr);
                    C24750yX.A0F(string);
                    c27335Cst.A02 = ((HT1) c0m4.get()).A00.getConfiguration().locale;
                    c27335Cst.A00 = iAwF;
                    spannableString = new SpannableString(string);
                    CG2 cg2 = new CG2(fbUserSession, c27335Cst, strA0k);
                    cg2.A03 = false;
                    ((C99o) cg2).A00 = iAwF;
                    cg2.A02 = false;
                    Typeface typeface = Typeface.DEFAULT_BOLD;
                    C24750yX.A0D(typeface);
                    ((C99o) cg2).A01 = typeface;
                    iA08 = AbstractC18130li.A08(string, strA0k, 0, false);
                    if (iA08 <= -1) {
                        throw AnonymousClass001.A0P(AbstractC93724aA.A00(631));
                    }
                    spannableString.setSpan(cg2, iA08, strA0k.length() + iA08, 17);
                    c27335Cst.A01 = spannableString;
                } else {
                    i = 2132027054;
                }
                objArr = new Object[]{strA0k};
                String string2 = resources.getString(i, objArr);
                C24750yX.A0F(string2);
                c27335Cst.A02 = ((HT1) c0m4.get()).A00.getConfiguration().locale;
                c27335Cst.A00 = iAwF;
                spannableString = new SpannableString(string2);
                CG2 cg22 = new CG2(fbUserSession, c27335Cst, strA0k);
                cg22.A03 = false;
                ((C99o) cg22).A00 = iAwF;
                cg22.A02 = false;
                Typeface typeface2 = Typeface.DEFAULT_BOLD;
                C24750yX.A0D(typeface2);
                ((C99o) cg22).A01 = typeface2;
                iA08 = AbstractC18130li.A08(string2, strA0k, 0, false);
                if (iA08 <= -1) {
                }
            } else {
                C273418w.A0G(c27335Cst.A06);
                if (C113375Tn.A01(fbUserSession)) {
                    resources = (Resources) c0m4.get();
                    i = 2132027051;
                    objArr = new Object[]{((Resources) c0m4.get()).getString(2132026101), strA0k};
                }
                String string22 = resources.getString(i, objArr);
                C24750yX.A0F(string22);
                c27335Cst.A02 = ((HT1) c0m4.get()).A00.getConfiguration().locale;
                c27335Cst.A00 = iAwF;
                spannableString = new SpannableString(string22);
                CG2 cg222 = new CG2(fbUserSession, c27335Cst, strA0k);
                cg222.A03 = false;
                ((C99o) cg222).A00 = iAwF;
                cg222.A02 = false;
                Typeface typeface22 = Typeface.DEFAULT_BOLD;
                C24750yX.A0D(typeface22);
                ((C99o) cg222).A01 = typeface22;
                iA08 = AbstractC18130li.A08(string22, strA0k, 0, false);
                if (iA08 <= -1) {
                }
            }
        }
        dbbA00.A0L(spannableString);
        if (!C113375Tn.A00()) {
            C27212Cqh c27212Cqh = (C27212Cqh) C273418w.A0D(c273418wA00);
            SpannableString spannableString2 = c27212Cqh.A00;
            if (spannableString2 == null || !C24750yX.areEqual(((HT1) C273418w.A0D(c27212Cqh.A02)).A00.getConfiguration().locale, c27212Cqh.A01)) {
                C0M4 c0m42 = c27212Cqh.A02.A00;
                String strA11 = AbstractC22359AkK.A11((Resources) c0m42.get(), ((Resources) c0m42.get()).getString(2132026101), 2132027050);
                c27212Cqh.A01 = ((HT1) c0m42.get()).A00.getConfiguration().locale;
                spannableString2 = new SpannableString(strA11);
                c27212Cqh.A00 = spannableString2;
            }
            dbbA00.A0L(spannableString2);
        }
        return dbbA00.A0A();
    }
}
