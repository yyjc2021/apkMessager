package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DcI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28528DcI implements C4LW {

    /* renamed from: $t */
    public final int f1392$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public C28528DcI(Object obj, Object obj2, Object obj3, String str, String str2, int i) {
        this.f1392$t = i;
        this.A03 = str;
        this.A04 = str2;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        View view;
        if (this.f1392$t != 0) {
            Fragment fragment = (Fragment) this.A00;
            if (!fragment.isAdded() || (view = fragment.mView) == null) {
                return;
            }
            Context context = ((D4W) this.A02).A00;
            ((C93834aM) C273318u.A05(context, 67082)).A04(view, (MigColorScheme) C273318u.A05(context, 66203), C18N.A0t(context, 2132023215));
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        String strA0t;
        HT4 ht4A0J;
        HT4 ht4;
        HT4 ht4A0J2;
        HT4 ht4A0I;
        HT4 ht4A0J3;
        String str;
        List list;
        if (this.f1392$t == 0) {
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
            String strA0t2 = null;
            if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J2 = C18N.A0J(ht4, B75.class, 1055446423, 663249932)) == null) {
                strA0t = null;
                if (abstractC1519679d != null) {
                }
                ((C2JG) this.A01).A05(new C22373AkZ(strA0t, 6));
                ((C2JG) this.A00).A05(new C22373AkZ(strA0t2, 7));
                ((C2JG) this.A02).A05(new C29708Dx1(strA0t, this.A03, strA0t2, this.A04));
                return;
            }
            strA0t = ht4A0J2.A0t(-651211379);
            HT4 ht42 = (HT4) abstractC1519679d.A03;
            if (ht42 != null && (ht4A0J = C18N.A0J(ht42, B75.class, 1055446423, 663249932)) != null) {
                strA0t2 = ht4A0J.A0t(-390873297);
            }
            ((C2JG) this.A01).A05(new C22373AkZ(strA0t, 6));
            ((C2JG) this.A00).A05(new C22373AkZ(strA0t2, 7));
            ((C2JG) this.A02).A05(new C29708Dx1(strA0t, this.A03, strA0t2, this.A04));
            return;
        }
        InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
        if (interfaceC50532OXf == null || (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) == null || (ht4A0J3 = C18N.A0J(ht4A0I, BL9.class, -303947094, -995253233)) == null) {
            return;
        }
        String strA0t3 = ht4A0J3.A0t(-1221270899);
        if (strA0t3 == null) {
            strA0t3 = "";
        }
        String strA0t4 = ht4A0J3.A0t(1944008642);
        C23959BSw c23959BSw = new C23959BSw(strA0t3, strA0t4 != null ? strA0t4 : "", this.A03, this.A04, AbstractC93764aE.A0R(ht4A0J3, -1636813101), AbstractC93764aE.A0R(ht4A0J3, -1822967846), ht4A0J3.getBooleanValue(-1076377886));
        String str2 = c23959BSw.A05;
        if (str2 == null || str2.length() == 0 || (str = c23959BSw.A03) == null || str.length() == 0 || (list = (List) c23959BSw.A00) == null || list.isEmpty()) {
            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(((D4W) this.A02).A03)).ACl(D4W.A04, 193530301);
            interfaceC09250JqACl.CxF(new Throwable("OnDevice scam safety server results missing recommendations, header or subheading"));
            interfaceC09250JqACl.report();
            return;
        }
        D4W d4w = (D4W) this.A02;
        Context context = d4w.A00;
        HXU.A00(context);
        Cf3.A00(context, c23959BSw);
        boolean z = c23959BSw.A06;
        if (z) {
            C27248CrM c27248CrM = (C27248CrM) this.A01;
            ECa eCa = new ECa(d4w, 13);
            CB5 cb5 = c27248CrM.A01;
            long j = Long.parseLong(c23959BSw.A04);
            Long lA0g = AbstractC18180ln.A0g(c23959BSw.A02);
            Boolean boolValueOf = Boolean.valueOf(z);
            String strA0b = AbstractC12100Xa.A0b("\u001f", "", "", list, null, -1);
            Iterable iterable = (Iterable) c23959BSw.A01;
            C24750yX.A0G(iterable, 0);
            String strA0b2 = AbstractC12100Xa.A0b("\u001f", "", "", iterable, null, -1);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cb5, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59079Ths(mailboxFutureImplA04, cb5, boolValueOf, lA0g, str2, str, strA0b, strA0b2, j), false);
            mailboxFutureImplA04.addResultCallback(new C22388Ako((Function1) eCa, 139));
        }
    }
}
