package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.8pQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186088pQ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass277 A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C186088pQ() {
        super("MultipleSeenHeadsComponent");
    }

    public static C186098pR A05(C41681s6 c41681s6) {
        C186088pQ c186088pQ = new C186088pQ();
        C186098pR c186098pR = new C186098pR(c186088pQ, c41681s6, 0, 0);
        c186098pR.A03 = new String[]{"fbUserSession", "horizontalMarginDirection", "participants", "renderedMessage"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c186098pR.A02 = bitSetA1D;
        c186098pR.A01 = c186088pQ;
        c186098pR.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c186098pR;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        FbUserSession fbUserSession = this.A00;
        C1GB c1gb = this.A01;
        List list = this.A03;
        AnonymousClass277 anonymousClass277 = this.A02;
        boolean z = this.A04;
        String strA0O = c41681s6.A0O();
        List list2 = this.A03;
        C186108pS c186108pS = new C186108pS();
        c186108pS.A00 = strA0O;
        c186108pS.A01 = list2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Object objA0N = c41681s6.A0N(c186108pS, strA0O, 0);
        if (objA0N == null) {
            List list3 = this.A03;
            C24750yX.A0G(list3, 0);
            objA0N = C18O.A0j(", ", list3, C186118pT.A00);
            c41681s6.A0U(c186108pS, objA0N, strA0O, 0);
        }
        AbstractC93764aE.A0k(2, fbUserSession, c1gb, list);
        C18O.A1P(anonymousClass277, 5, objA0N);
        CallerContext callerContextA05 = CallerContext.A05(contextChain, "MultipleSeenHeadsComponentSpec");
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0K();
        c26uA00.A29("MULTIPLE_SEEN_HEADS_COMPONENT");
        c26uA00.A2P(c1gb);
        C186128pU c186128pU = new C186128pU();
        C186138pV c186138pV = new C186138pV(c186128pU, c41681s6, 0, 0);
        c186138pV.A00 = c186128pU;
        c186138pV.A01 = c41681s6;
        c186138pV.A0H();
        C186128pU c186128pU2 = c186138pV.A00;
        c186128pU2.A00 = 0;
        c186128pU2.A01 = 0;
        c186128pU2.A07 = callerContextA05;
        C41731sB c41731sB = c186138pV.A02;
        c186128pU2.A02 = c41731sB.A05(2132344837);
        c186138pV.A00.A03 = c41731sB.A06(R.integer._name_removed__res_0x7f0c0020);
        c186138pV.A00.A04 = c41731sB.A05(C01882._name_removed__res_0x7f19000e);
        c186138pV.A00.A05 = c41731sB.A05(C01882._name_removed__res_0x7f190008);
        int i = C01882._name_removed__res_0x7f190004;
        if (z) {
            i = C01882._name_removed__res_0x7f19000e;
        }
        c186138pV.A1z(anonymousClass277, i);
        c186138pV.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f190004);
        c186138pV.A00.A0B = true;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                Uri uriA04 = C0C4.A04(((C5W0) it.next()).A09);
                if (uriA04 != null) {
                    C186128pU c186128pU3 = c186138pV.A00;
                    List listA0t = c186128pU3.A09;
                    if (listA0t == null || listA0t == C186128pU.A0E) {
                        listA0t = AnonymousClass001.A0t();
                        c186128pU3.A09 = listA0t;
                    }
                    listA0t.add(uriA04);
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        if (C18N.A1X(C1CO.A08(), 36315833979251003L)) {
            long jA08 = AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f19000e);
            C41731sB c41731sB2 = c41681s6.A0E;
            C24750yX.A0C(c41731sB2);
            c186138pV.A00.A06 = C2H6.A00(c41731sB2, jA08) * 2;
        }
        c186138pV.A28("android.widget.ImageView");
        c186138pV.A2L(AbstractC165617oR.A0u(c41681s6, objA0N, 2132032758));
        c186138pV.A2H(true);
        c186138pV.A0D();
        return AbstractC165607oQ.A0X(c26uA00, c186138pV.A00);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A03, this.A01, Boolean.valueOf(this.A04)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C186088pQ c186088pQ = (C186088pQ) super.makeShallowCopy();
        c186088pQ.A01 = AbstractC93754aD.A0R(c186088pQ.A01);
        return c186088pQ;
    }
}
