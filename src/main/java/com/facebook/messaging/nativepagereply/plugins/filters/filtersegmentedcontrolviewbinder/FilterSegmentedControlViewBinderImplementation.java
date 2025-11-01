package com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolviewbinder;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolviewbinder.FilterSegmentedControlViewBinderImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC37051iq;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BZY;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C120695mX;
import p000X.C120705mY;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C4;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24623Bim;
import p000X.C24750yX;
import p000X.C25498Bxa;
import p000X.C26T;
import p000X.C26u;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27502CwF;
import p000X.C2N6;
import p000X.C35331fn;
import p000X.C41681s6;
import p000X.C57162hE;
import p000X.DSP;
import p000X.E8T;
import p000X.EnumC120715ma;
import p000X.EnumC28201Db;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class FilterSegmentedControlViewBinderImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C41681s6 A05;
    public C57162hE A06;
    public C0K4 A07;

    public static final ArrayList A00(FilterSegmentedControlViewBinderImplementation filterSegmentedControlViewBinderImplementation) {
        EnumC28201Db[] enumC28201DbArrValues = EnumC28201Db.values();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (EnumC28201Db enumC28201Db : enumC28201DbArrValues) {
            if (((C35331fn) C273418w.A0D(filterSegmentedControlViewBinderImplementation.A03)).A02(enumC28201Db, C18M.A00(1415))) {
                arrayListA0t.add(enumC28201Db);
            }
        }
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayListA0t);
        arrayListA0g.add(0, EnumC28201Db.A02);
        return arrayListA0g;
    }

    public final C26T A01(MigColorScheme migColorScheme) {
        C41681s6 c41681s6 = this.A05;
        Context contextA00 = C41681s6.A00(c41681s6);
        final ArrayList arrayListA00 = A00(this);
        ArrayList<CharSequence> arrayListA1R = AnonymousClass177.A1R(arrayListA00);
        Iterator it = arrayListA00.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(AbstractC37051iq.A00(contextA00, this.A01, (EnumC28201Db) it.next()));
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        for (CharSequence charSequence : arrayListA1R) {
            if (charSequence == null) {
                C2N6.A07(charSequence, "title");
                throw C0RU.createAndThrow();
            }
            builder.add((Object) new C120705mY(null, new C120695mX(null, charSequence)));
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        final C273418w c273418wA00 = C273318u.A00(69162);
        FbUserSession fbUserSession = this.A01;
        final String str = ((FbUserSessionImpl) fbUserSession).A00;
        final C35331fn c35331fn = (C35331fn) C1C7.A02(null, fbUserSession, 69567);
        BZY bzyA05 = C25498Bxa.A05(c41681s6);
        bzyA05.A2Q(immutableListA01);
        int iIndexOf = arrayListA00.indexOf(c35331fn.A00);
        C25498Bxa c25498Bxa = bzyA05.A01;
        c25498Bxa.A00 = iIndexOf;
        bzyA05.A2P(migColorScheme);
        bzyA05.A0M();
        c25498Bxa.A04 = EnumC120715ma.A03;
        bzyA05.A1m(this.A06);
        c25498Bxa.A05 = new E8T() { // from class: X.3SO
            @Override // p000X.E8T
            public void CZ9(int i) {
                EnumC28201Db enumC28201Db = (EnumC28201Db) arrayListA00.get(i);
                c35331fn.A00(enumC28201Db);
                FilterSegmentedControlViewBinderImplementation filterSegmentedControlViewBinderImplementation = this;
                C25498Bxa.A06(filterSegmentedControlViewBinderImplementation.A05, filterSegmentedControlViewBinderImplementation.A06, i);
                C273418w.A0G(c273418wA00);
                FbUserSession fbUserSession2 = filterSegmentedControlViewBinderImplementation.A01;
                String str2 = str;
                C24750yX.A0H(fbUserSession2, 0, enumC28201Db);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_inbox_filter_tab_click");
                String strA00 = C3MG.A00(enumC28201Db);
                if (strA00 == null || !c62112rgA0A.isSampled()) {
                    return;
                }
                C62112rg.A06(c62112rgA0A, "business_inbox_filter");
                C66532zh c66532zh = new C66532zh();
                c66532zh.A07("filter_type", strA00);
                C62112rg.A04(c66532zh, c62112rgA0A, str2);
            }
        };
        C25498Bxa c25498BxaA2N = bzyA05.A2N();
        C24750yX.A0C(c25498BxaA2N);
        C273418w.A0G(this.A02);
        FbUserSession fbUserSession2 = this.A01;
        String strA0l = C18O.A0l(C1CO.A0B(fbUserSession2, 0), C18N.A0t(this.A05.A0C, 2132019160), 1189800782461141952L);
        C273418w.A0G(this.A02);
        FbUserSession fbUserSession3 = this.A01;
        String strA0l2 = C18O.A0l(C1CO.A0B(fbUserSession3, 0), C18N.A0t(this.A05.A0C, 2132019159), 1189800782461207489L);
        DSP dsp = new DSP(this, 8);
        C24750yX.A0G(fbUserSession, 1);
        C24623Bim c24623Bim = new C24623Bim();
        c24623Bim.A01 = fbUserSession;
        c24623Bim.A03 = migColorScheme;
        c24623Bim.A00 = C01903.messenger_qps_messenger_chat_bubbles_qp;
        c24623Bim.A05 = strA0l;
        c24623Bim.A04 = strA0l2;
        c24623Bim.A02 = dsp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C26u c26uA0W = AbstractC165607oQ.A0W(c25498BxaA2N, c41681s6);
        if (!((C27502CwF) C273418w.A0D(this.A04)).A00(fbUserSession)) {
            c24623Bim = null;
        }
        return AbstractC165607oQ.A0X(c26uA0W, c24623Bim);
    }
}
