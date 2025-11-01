package p000X;

import android.app.Dialog;
import android.content.res.TypedArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITW extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Dialog A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JSu A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JYO A04;

    public ITW() {
        super("SurveyPageComponent");
        this.A00 = C01882._name_removed__res_0x7f19000e;
        this.A01 = C01882._name_removed__res_0x7f190014;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1414962462) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            InterfaceC44136Krg interfaceC44136Krg = ((IWA) AbstractC165617oR.A0K(c41681s6)).A00;
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC22360AkL.A0S(interfaceC44136Krg), "updateState:SurveyPageComponent.updateCurrentPage");
                return null;
            }
        } else if (i == -1313599071) {
            C41681s6 c41681s62 = c89744Gn.A00.A00;
            Object[] objArr = c89744Gn.A03;
            JYO jyo = (JYO) AbstractC36435HSq.A1I(objArr);
            InterfaceC44136Krg interfaceC44136Krg2 = (InterfaceC44136Krg) objArr[1];
            Dialog dialog = (Dialog) objArr[2];
            try {
                if (jyo.A01(interfaceC44136Krg2)) {
                    InterfaceC44136Krg interfaceC44136Krg3 = jyo.A07;
                    if (c41681s62.A02 != null) {
                        c41681s62.A0T(AbstractC22360AkL.A0S(interfaceC44136Krg3), "updateState:SurveyPageComponent.updateCurrentPage");
                        return null;
                    }
                }
            } catch (C79303mM e) {
                C18960nH.A0M("Survey Remix: ", "%s: Processing the page %s violated the state machine. %s", e, "Survey Remix: ", interfaceC44136Krg2, "PLEASE FIX. Dismissing for user so the user isn't stuck in a bad UI state.");
                dialog.dismiss();
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00af  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb;
        boolean z;
        IWA iwa = (IWA) AbstractC165617oR.A0K(c41681s6);
        JYO jyo = this.A04;
        JSu jSu = this.A03;
        Dialog dialog = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        InterfaceC44136Krg interfaceC44136Krg = iwa.A00;
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        if (!(interfaceC44136Krg instanceof KH3)) {
            if (!(interfaceC44136Krg instanceof KH1)) {
                return null;
            }
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            C28u c28u = C28u.CENTER;
            c26uA01.A2R(c28u);
            c26uA01.A14(EnumC41571rt.A2U.attr);
            C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
            c26uA0h.A2Q(C28u.SPACE_BETWEEN);
            c26uA0h.A1o(C28u.STRETCH);
            c26uA0h.A1L(C01882._name_removed__res_0x7f19000e);
            c26uA0h.A1z(AnonymousClass277.VERTICAL, C01882._name_removed__res_0x7f190014);
            c26uA0h.A14(EnumC41571rt.A0I.attr);
            C38613ISf c38613ISf = new C38613ISf();
            C38367IIq c38367IIq = new C38367IIq(c38613ISf, c41681s6, 0, 0);
            c38367IIq.A03 = new String[]{"dialog", "onSurveyEndListener"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(2);
            c38367IIq.A02 = bitSetA1D;
            c38367IIq.A01 = c38613ISf;
            c38367IIq.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38367IIq.A1o(c28u);
            c38367IIq.A0K();
            c38367IIq.A01.A00 = dialog;
            BitSet bitSet = c38367IIq.A02;
            bitSet.set(0);
            bitSet.set(1);
            AbstractC88894Cm.A05(bitSet, c38367IIq.A03, 2);
            c38367IIq.A0D();
            AbstractC22355AkG.A1C(c26uA0h, c26uA01, c38367IIq.A01);
            return c26uA01.A00;
        }
        KH3 kh3 = (KH3) interfaceC44136Krg;
        int i3 = jSu.A00;
        boolean z2 = jSu.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0p = AbstractC36437HSs.A0p(kh3.A01);
        while (c4ggA0p.hasNext()) {
            AbstractC40188J4c abstractC40188J4c = (AbstractC40188J4c) c4ggA0p.next();
            boolean z3 = true;
            if (!(abstractC40188J4c instanceof C39067Ifd) && ((!(abstractC40188J4c instanceof C39070Ifg) || ((C39070Ifg) abstractC40188J4c).A03) && (!(abstractC40188J4c instanceof C39071Ifh) || (abstractC40188J4c instanceof C39068Ife)))) {
                z3 = false;
            }
            z2 &= z3;
            if (abstractC40188J4c instanceof AbstractC39072Ifi) {
                arrayListA0t.add(abstractC40188J4c);
            }
        }
        C4GG c4ggA0p2 = AbstractC36437HSs.A0p(kh3.A01);
        boolean z4 = true;
        while (c4ggA0p2.hasNext()) {
            if (!(c4ggA0p2.next() instanceof C39067Ifd)) {
                z4 = false;
            }
        }
        boolean z5 = z2 & (!z4);
        if (z5 && !arrayListA0t.isEmpty()) {
            Iterator it = arrayListA0t.iterator();
            boolean z6 = true;
            while (it.hasNext()) {
                AbstractC39072Ifi abstractC39072Ifi = (AbstractC39072Ifi) it.next();
                if (!abstractC39072Ifi.A01().isEmpty()) {
                    z = true;
                    if (abstractC39072Ifi.A01().contains("")) {
                        z = false;
                    }
                }
                z6 &= z;
            }
            if (z6) {
                long j = jSu.A01;
                new CountDownTimerC37143HjN(dialog, c41681s6, kh3, jyo, j, j).start();
            }
        }
        KAE kae = new KAE(c41681s6);
        C2SW c2sw = new C2SW();
        c2sw.A06 = kae;
        c2sw.A02 = Integer.MIN_VALUE;
        C51982Sb c51982SbACS = c2sw.ACS();
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(c41681s6.A0C);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2U();
        c26uA012.A14(EnumC41571rt.A2U.attr);
        C26u c26uA0h2 = AbstractC36436HSr.A0h(c41681s6, null, 0);
        c26uA0h2.A2Q(C28u.SPACE_BETWEEN);
        C28u c28u2 = C28u.STRETCH;
        c26uA0h2.A1o(c28u2);
        c26uA0h2.A1L(i);
        c26uA0h2.A1z(AnonymousClass277.VERTICAL, i2);
        c26uA0h2.A14(EnumC41571rt.A0I.attr);
        IUW iuw = new IUW();
        C38361IIk c38361IIk = new C38361IIk(iuw, c41681s6, 0, i3);
        c38361IIk.A03 = new String[]{"dialog", "enableXOut", "surveyArchitect"};
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(3);
        c38361IIk.A02 = bitSetA1D2;
        c38361IIk.A01 = iuw;
        c38361IIk.A00 = c41681s6;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38361IIk.A1o(c28u2);
        boolean z7 = jSu.A03;
        IUW iuw2 = c38361IIk.A01;
        iuw2.A08 = z7;
        BitSet bitSet2 = c38361IIk.A02;
        bitSet2.set(1);
        iuw2.A07 = jyo;
        bitSet2.set(2);
        iuw2.A06 = dialog;
        bitSet2.set(0);
        AbstractC88894Cm.A05(bitSet2, c38361IIk.A03, 3);
        c38361IIk.A0D();
        c26uA0h2.A2P(c38361IIk.A01);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2Y(c51982SbACS);
        C2SV c2sv = c2SdA05.A01;
        c2sv.A01 = AbstractC22352AkD.A01(c2SdA05, 18.0f);
        c2sv.A0f = true;
        AbstractC22352AkD.A1I(c41681s6);
        IXV ixv = new IXV();
        ixv.A01 = fbUserSessionA0N;
        ixv.A03 = ImmutableList.copyOf((Collection) kh3.A01);
        ixv.A00 = i3;
        ixv.A02 = c41681s6.A0E(ITW.class, "SurveyPageComponent", -1414962462);
        c2SdA05.A2W(ixv);
        c2SdA05.A2a(true);
        c2SdA05.A0K();
        anonymousClass273A01.A2P(c2SdA05.A2N());
        anonymousClass273A01.A0K();
        anonymousClass273A01.A1o(c28u2);
        AbstractC165607oQ.A1K(c26uA0h2, anonymousClass273A01);
        if (z5) {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A0r(8.0f);
            c1gb = anonymousClass273A012.A00;
        } else {
            ISD isd = new ISD();
            C38357IIg c38357IIg = new C38357IIg(isd, c41681s6, 0, 0);
            c38357IIg.A03 = new String[]{"isLastPage", "isSatisfied"};
            BitSet bitSetA1D3 = AbstractC93734aB.A1D(2);
            c38357IIg.A02 = bitSetA1D3;
            c38357IIg.A01 = isd;
            c38357IIg.A00 = c41681s6;
            bitSetA1D3.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bitSetA1D3.set(0);
            C4GG it2 = kh3.A01.iterator();
            boolean zA02 = true;
            while (it2.hasNext()) {
                AbstractC40188J4c abstractC40188J4c2 = (AbstractC40188J4c) it2.next();
                if (abstractC40188J4c2 instanceof AbstractC39072Ifi) {
                    zA02 &= ((AbstractC39072Ifi) abstractC40188J4c2).A02();
                }
            }
            c38357IIg.A01.A00 = zA02;
            c38357IIg.A02.set(1);
            c38357IIg.A1a(c41681s6.A0G(ITW.class, "SurveyPageComponent", new Object[]{jyo, interfaceC44136Krg, dialog}, -1313599071));
            AbstractC88894Cm.A05(c38357IIg.A02, c38357IIg.A03, 2);
            c38357IIg.A0D();
            c1gb = c38357IIg.A01;
        }
        c26uA0h2.A2P(c1gb);
        c26uA012.A2O(c26uA0h2);
        C26T c26t = c26uA012.A00;
        if (quickPerformanceLoggerA0m.isMarkerOn(20774913)) {
            quickPerformanceLoggerA0m.markerPoint(20774913, "Survey Body Shown");
            quickPerformanceLoggerA0m.markerAnnotate(20774913, "Status", "Default UI Rendered");
            quickPerformanceLoggerA0m.markerEnd(20774913, (short) 2);
        }
        return c26t;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWA();
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        Integer numA0a = null;
        Integer numA0a2 = null;
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC43441vY.A21);
        for (int i = 0; i < typedArrayA03.getIndexCount(); i++) {
            int index = typedArrayA03.getIndex(i);
            if (index == 12) {
                numA0a = AbstractC36440HSv.A0a(typedArrayA03, index, C01882._name_removed__res_0x7f19000e);
            } else if (index == 13) {
                numA0a2 = AbstractC36440HSv.A0a(typedArrayA03, index, C01882._name_removed__res_0x7f190014);
            }
        }
        typedArrayA03.recycle();
        if (numA0a != null) {
            this.A00 = numA0a.intValue();
        }
        if (numA0a2 != null) {
            this.A01 = numA0a2.intValue();
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWA iwa = (IWA) abstractC64162vT;
        InterfaceC44136Krg interfaceC44136Krg = this.A04.A07;
        if (interfaceC44136Krg != null) {
            iwa.A00 = interfaceC44136Krg;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, Integer.valueOf(this.A00), this.A04, this.A03, Integer.valueOf(this.A01)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
