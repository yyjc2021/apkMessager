package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hs7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37512Hs7 extends C4K7 {
    public FbUserSession A00;
    public C273418w A01;
    public JDQ A02;
    public C40723JPr A03;
    public J54 A04;
    public C40610JLb A05;
    public KB0 A06;
    public MigColorScheme A07;
    public List A08;
    public List A09;

    @Override // p000X.C4K7
    public void A0E(C44C c44c) {
        JUW juw;
        C24750yX.A0G(c44c, 0);
        if (!(c44c instanceof C37589HtN) || (juw = ((C37589HtN) c44c).A02) == null) {
            return;
        }
        juw.A09 = true;
        C44821y1 c44821y1 = juw.A03;
        c44821y1.A02 = true;
        c44821y1.A01();
        JUW.A00(juw);
        juw.A0A = true;
        JUW.A00(juw);
    }

    @Override // p000X.C4K7
    public void A0H(C44C c44c) {
        C37589HtN c37589HtN;
        JUW juw;
        C24750yX.A0G(c44c, 0);
        if (!(c44c instanceof C37589HtN) || (juw = (c37589HtN = (C37589HtN) c44c).A02) == null) {
            return;
        }
        juw.A09 = false;
        C44821y1 c44821y1 = juw.A03;
        c44821y1.A02 = false;
        c44821y1.A01();
        JUW.A00(juw);
        juw.A0A = false;
        JUW.A00(juw);
        c37589HtN.A02 = null;
    }

    public final void A0J(List list) {
        Object next;
        int iIntValue;
        C273418w.A0G(this.A01);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C180058dK c180058dK = (C180058dK) it.next();
            C24750yX.A0G(c180058dK, 1);
            C42527KAz c42527KAz = new C42527KAz();
            c42527KAz.A00 = c180058dK;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c42527KAz);
        }
        this.A08 = C1C4.A01(builder);
        if (this.A09.isEmpty()) {
            return;
        }
        Iterator it2 = AbstractC16250gj.A1J(this.A09).iterator();
        if (it2.hasNext()) {
            next = it2.next();
            this.A09.get(AnonymousClass001.A01(next));
        } else {
            next = null;
        }
        Number number = (Number) next;
        if (number == null || (iIntValue = number.intValue()) == -1) {
            return;
        }
        A08(iIntValue);
    }

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
        C24750yX.A0G(c44c, 0);
        this.A09.get(i);
        C37589HtN c37589HtN = (C37589HtN) c44c;
        List list = this.A08;
        C24750yX.A0G(list, 0);
        if (list.isEmpty()) {
            c37589HtN.A00.setVisibility(8);
        } else {
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
            if (immutableListCopyOf != null) {
                C37508Hs3 c37508Hs3 = c37589HtN.A03;
                c37508Hs3.A04 = immutableListCopyOf;
                c37508Hs3.A07();
            }
            c37589HtN.A04.A03();
        }
        MigColorScheme migColorScheme = this.A07;
        C24750yX.A0G(migColorScheme, 0);
        C37508Hs3 c37508Hs32 = c37589HtN.A03;
        c37508Hs32.A03 = migColorScheme;
        c37508Hs32.A07();
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        C40723JPr c40723JPr = this.A03;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A07;
        C18O.A1L(fbUserSession, 0, migColorScheme);
        if (i != 0) {
            C273418w.A06(c40723JPr.A01).DBI("MoreDrawerItemViewHolderFactory", "Unknown ViewType");
            throw AnonymousClass001.A0L("Unknown ViewType");
        }
        View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e045f, viewGroup, false);
        AbstractC272018e.A0F(c40723JPr.A00);
        try {
            List list = C44C.A0J;
            C24750yX.A0G(viewInflate, 2);
            C37589HtN c37589HtN = new C37589HtN(viewInflate);
            c37589HtN.A01 = fbUserSession;
            Context contextA00 = FbInjector.A00();
            HTL htlA0H = AbstractC22355AkG.A0H(490);
            c37589HtN.A00 = (RecyclerView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0337);
            c37589HtN.A04 = AbstractC36439HSu.A0f(viewInflate, R.id._name_removed__res_0x7f0b0338);
            AbstractC272018e.A0F(htlA0H);
            try {
                C37508Hs3 c37508Hs3 = new C37508Hs3();
                c37508Hs3.A00 = fbUserSession;
                c37508Hs3.A03 = migColorScheme;
                c37508Hs3.A04 = AnonymousClass001.A0t();
                c37508Hs3.A01 = (C02S) C272118f.A01(131140);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c37589HtN.A03 = c37508Hs3;
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(viewInflate.getContext());
                linearLayoutManager.A0j();
                linearLayoutManager.A1y(0);
                c37589HtN.A00.A1G(linearLayoutManager);
                int iA02 = AbstractC165627oS.A02(contextA00);
                RecyclerView recyclerView = c37589HtN.A00;
                C37532HsR c37532HsR = new C37532HsR();
                c37532HsR.A00 = iA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                recyclerView.A1E(c37532HsR);
                c37589HtN.A00.A19(c37508Hs3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c37589HtN.A03.A02 = new JLZ(this);
                C40610JLb c40610JLb = this.A05;
                KB0 kb0 = this.A06;
                C18O.A1L(c40610JLb, 2, kb0);
                JUW juw = new JUW();
                juw.A02 = fbUserSession;
                juw.A07 = c40610JLb;
                juw.A06 = kb0;
                juw.A03 = new C44821y1(new KRL(juw));
                JLO jlo = new JLO(juw);
                juw.A05 = jlo;
                juw.A00 = new AnonymousClass033(10);
                juw.A01 = new C0SJ(0);
                C0Js c0Js = (C0Js) C272118f.A01(65750);
                C24750yX.A0G(c0Js, 1);
                C40335JAe c40335JAe = new C40335JAe();
                c40335JAe.A03 = c0Js;
                c40335JAe.A04 = jlo;
                c40335JAe.A01 = new AnonymousClass033(10);
                c40335JAe.A05 = c37589HtN;
                RecyclerView recyclerView2 = c37589HtN.A00;
                C36749Hce c36749Hce = new C36749Hce(c40335JAe, 0);
                c40335JAe.A02 = c36749Hce;
                recyclerView2.A1J(c36749Hce);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                juw.A04 = c40335JAe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c37589HtN.A02 = juw;
                return c37589HtN;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        } catch (Throwable th2) {
            AbstractC272018e.A0D();
            throw th2;
        }
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A09.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        this.A09.get(i);
        return 0;
    }
}
