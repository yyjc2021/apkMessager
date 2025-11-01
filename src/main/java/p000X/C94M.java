package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.94M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C94M extends C1H4 {
    public static final long A0F = AbstractC165627oS.A0B();
    public final int A00;
    public final int A01;
    public final InterfaceC22058Aeu A02;
    public final InterfaceC22142AgS A03;
    public final InterfaceC22208Ahj A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final C29X A0D;
    public final InterfaceC22184AhD A0E;

    public C94M(C29X c29x, InterfaceC22058Aeu interfaceC22058Aeu, InterfaceC22142AgS interfaceC22142AgS, InterfaceC22208Ahj interfaceC22208Ahj, InterfaceC22184AhD interfaceC22184AhD, String str, String str2, String str3, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(str2, 4);
        AbstractC93764aE.A14(interfaceC22208Ahj, interfaceC22184AhD, interfaceC22058Aeu);
        this.A06 = str;
        this.A00 = i;
        this.A0A = z;
        this.A05 = str2;
        this.A04 = interfaceC22208Ahj;
        this.A0E = interfaceC22184AhD;
        this.A02 = interfaceC22058Aeu;
        this.A03 = interfaceC22142AgS;
        this.A0B = z2;
        this.A0C = true;
        this.A0D = c29x;
        this.A01 = i2;
        this.A08 = z3;
        this.A09 = z4;
        this.A07 = str3;
    }

    public static final C170797yC A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C94M c94m) {
        C170807yD c170807yD = new C170807yD(interfaceC881248q.AgU(), new C170797yC());
        C170797yC c170797yC = c170807yD.A01;
        c170797yC.A01 = fbUserSession;
        BitSet bitSet = c170807yD.A02;
        bitSet.set(1);
        c170797yC.A00 = 0;
        bitSet.set(2);
        Reaction reaction = new Reaction(c94m.A06, C0RG.A00);
        List listA0t = c170797yC.A04;
        if (listA0t == Collections.EMPTY_LIST) {
            listA0t = AnonymousClass001.A0t();
            c170797yC.A04 = listA0t;
        }
        listA0t.add(reaction);
        c170797yC.A02 = c94m.A0E;
        bitSet.set(0);
        return c170807yD.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Float fValueOf = Float.valueOf(1.0f);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, fValueOf);
        C45441zC c45441zCA012 = AbstractC120625mK.A01(c479229a, fValueOf);
        Float fValueOf2 = Float.valueOf(0.0f);
        C45441zC c45441zCA013 = AbstractC120625mK.A01(c479229a, fValueOf2);
        C45441zC c45441zCA014 = AbstractC120625mK.A01(c479229a, fValueOf);
        C45441zC c45441zCA015 = AbstractC120625mK.A01(c479229a, fValueOf2);
        C45441zC c45441zCA016 = AbstractC120625mK.A01(c479229a, fValueOf2);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C94P.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C94O.A00);
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, new HVK(2, c45441zCA014, c45441zCA013, AbstractC76923hg.A00(c479229a, new C188018sx(14, c1075453gA00, c2jgA00)), c45441zCA015, c45441zCA012, c45441zCA01, c45441zCA016));
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C187128rE.A00(c45441zCA012, c45441zCA01, 13));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, C187128rE.A00(c479229a, c45441zCA013, 14));
        Function1 function1A013 = AbstractC76923hg.A01(c479229a, C187118rD.A00(c45441zCA014, 7));
        Function1 function1A014 = AbstractC76923hg.A01(c479229a, C187118rD.A00(c45441zCA015, 8));
        Function1 function1A015 = AbstractC76923hg.A01(c479229a, C187118rD.A00(c45441zCA016, 9));
        Function0 function0A002 = AbstractC76923hg.A00(c479229a, new C22462Am2(c1075453gA00, 31));
        Function0 function0A003 = AbstractC76923hg.A00(c479229a, new HU8(1, function0A002, function1A01, function0A00));
        Function0 function0A004 = AbstractC76923hg.A00(c479229a, new HXQ(5, c2jgA00, function1A01, function0A002, function1A013, function0A00, function1A015, function1A014, function1A012));
        C1075453g c1075453gA002 = C5EN.A00(c479229a, new C22462Am2(this, 33));
        C1075453g c1075453gA003 = C5EN.A00(c479229a, new C22462Am2(this, 32));
        C1075453g c1075453gA004 = C5EN.A00(c479229a, C94Q.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C94R.A00);
        boolean z = this.A0A;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean z2 = this.A09;
        C2JI.A00(c479229a, new HXQ(4, function0A004, function0A003, c2jgA002, c1075453gA004, this, function0A00, c1075453gA002, c1075453gA003), new Object[]{boolValueOf, Boolean.valueOf(z2), false});
        C2JI.A00(c479229a, new C22462Am2(function0A00, 30), new Object[]{C0Es.A00});
        C22726AqW c22726AqW = new C22726AqW(c45441zCA01, c45441zCA012, c45441zCA013, c45441zCA014, c45441zCA015, c45441zCA016, function0A00, AbstractC165627oS.A1Y(c2jgA00), !AbstractC165627oS.A1Y(c2jgA002) && this.A08 && z2 && z);
        String str = this.A06;
        if (str.length() == 0) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        InterfaceC22208Ahj interfaceC22208Ahj = this.A04;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new HU8(0, fbUserSessionA0G, c479229a, this), new Object[]{interfaceC22208Ahj, boolValueOf});
        Integer numValueOf = Integer.valueOf(this.A00);
        String str2 = (String) C2J4.A00(c479229a, new C22462Am2(this, 28), new Object[]{str, numValueOf, boolValueOf});
        Object objA01 = C188018sx.A01(c479229a, this, new Object[]{interfaceC22208Ahj, c41681s6, boolValueOf}, 13);
        C29Y c29y = C29X.A02;
        InterfaceC22142AgS interfaceC22142AgS = this.A03;
        boolean zA1S = AnonymousClass001.A1S(interfaceC22142AgS);
        C22394Aku c22394Aku = new C22394Aku(35, c22726AqW, this, c479229a);
        Integer num = C0RG.A1G;
        if (!zA1S) {
            c22394Aku = null;
        }
        C29X c29xA01 = C61692qy.A01(null, num, c22394Aku, 2);
        boolean zA1S2 = AnonymousClass001.A1S(interfaceC22142AgS);
        C187128rE c187128rEA00 = C187128rE.A00(this, c479229a, 12);
        Integer num2 = C0RG.A03;
        if (!zA1S2) {
            c187128rEA00 = null;
        }
        C29X c29xA00 = C61692qy.A01(c29xA01, num2, c187128rEA00, 2).A00(this.A0D);
        C29X c29xA002 = C61682qx.A00(null, num, 0, AbstractC480029j.A05(c479229a, C8t6.A01(C0RG.A0Y)));
        C45441zC c45441zC = c22726AqW.A05;
        C29X c29xA0d = AbstractC165607oQ.A0d(AbstractC165607oQ.A0d(c29xA002, new C120675mV(c45441zC, num)), new C120675mV(c45441zC, C0RG.A1O));
        return new C170747y7(drawable, c29xA00, c22726AqW.A08 ? AbstractC120875mq.A00(c29xA0d, 0.0f) : AbstractC165607oQ.A0d(c29xA0d, new C120675mV(c22726AqW.A04, C0RG.A00)), str2, (String) C188018sx.A01(c479229a, this, new Object[]{numValueOf, AbstractC480329m.A00(c479229a)}, 12), new C22534AnD(31, c22726AqW, fbUserSessionA0G, c479229a, this, objA01), interfaceC22208Ahj.B8p(context, fbUserSessionA0G, C0RG.A01, z));
    }
}
