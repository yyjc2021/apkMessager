package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.reactions.model.Reaction;

/* renamed from: X.7oW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC165667oW {
    public static final void A00(InterfaceC22133AgJ interfaceC22133AgJ, C140626hx c140626hx, int i, boolean z, boolean z2, boolean z3) {
        InterfaceC22133AgJ interfaceC22133AgJ2 = interfaceC22133AgJ;
        AbstractC272018e.A05(69014);
        ThreadKey threadKeyBIw = c140626hx.BIw();
        C112155Ng c112155Ng = new C112155Ng(threadKeyBIw);
        C149536xs c149536xs = new C149536xs(new C186578qG(c140626hx, 13));
        C149536xs c149536xs2 = new C149536xs(new C186698qT(7, c112155Ng, c140626hx));
        C149536xs c149536xs3 = new C149536xs(new C186578qG(c140626hx, 15));
        C149536xs c149536xs4 = new C149536xs(new C186578qG(c140626hx, 17));
        C149536xs c149536xs5 = new C149536xs(C165687oY.A00);
        C149536xs c149536xs6 = new C149536xs(new C186578qG(c140626hx, 16));
        C149536xs c149536xs7 = new C149536xs(new C186578qG(c140626hx, 14));
        FbUserSession fbUserSessionAo4 = c140626hx.Ao4();
        C149536xs c149536xs8 = new C149536xs(new C165707oa((C165697oZ) AbstractC29061Hl.A06(fbUserSessionAo4, 68154), c140626hx, c149536xs4, c149536xs5, c149536xs6, c149536xs7));
        C272118f.A01(68489);
        boolean zA00 = C165767og.A00(fbUserSessionAo4, false);
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        C0K4 c0k4A00 = c149256xQ.A00();
        C149536xs c149536xs9 = new C149536xs(new C186578qG(c140626hx, 12));
        C149536xs c149536xs10 = new C149536xs(new C186738qX(11, c149536xs2, c140626hx, c149536xs8));
        AbstractC272018e.A05(68536);
        final InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
        InterfaceC22184AhD interfaceC22184AhD = new InterfaceC22184AhD(interfaceC22348Ak9Af7) { // from class: X.7oj
            public final C273418w A00;
            public final C45761zk A01;
            public final InterfaceC22208Ahj A02;
            public final /* synthetic */ C165807ok A03;

            {
                C24750yX.A0G(interfaceC22348Ak9Af7, 1);
                this.A03 = (C165807ok) AbstractC272018e.A05(68580);
                this.A02 = interfaceC22348Ak9Af7;
                this.A01 = (C45761zk) C272118f.A01(16710);
                this.A00 = C273518x.A00(66287);
            }

            @Override // p000X.InterfaceC22184AhD
            public Drawable AXm(Context context) {
                return this.A01.A0B(EnumC34131dQ.A4Y, EnumC45771zl.SIZE_32, this.A02.B8j(context));
            }

            @Override // p000X.InterfaceC22184AhD
            public Drawable B3u(Context context) {
                return this.A01.A0A(EnumC34131dQ.A1s, this.A02.B8j(context));
            }

            @Override // p000X.InterfaceC22184AhD
            public Drawable B8Z(Context context, FbUserSession fbUserSession, Reaction reaction) {
                C24750yX.A0G(context, 1);
                C24750yX.A0G(reaction, 2);
                Drawable drawableB8a = ((InterfaceC22346Ak7) C1C7.A02(null, fbUserSession, 66588)).B8a(context, reaction);
                if (drawableB8a != null) {
                    return drawableB8a;
                }
                return ((C2IP) AbstractC165627oS.A0y(this.A00)).Alc(reaction.A01, AbstractC143086mX.A00);
            }
        };
        boolean z4 = c149256xQ.A0O;
        C165817ol c165817ol = new C165817ol(threadKeyBIw);
        C165817ol c165817ol2 = new C165817ol(threadKeyBIw);
        C165817ol c165817ol3 = new C165817ol(threadKeyBIw);
        C165827om c165827om = C165827om.A00;
        boolean z5 = c149256xQ.A0Q;
        if (interfaceC22133AgJ == null) {
            interfaceC22133AgJ2 = C147256tw.A00;
        }
        C24750yX.A0G(c0k4A00, 9);
        C24750yX.A0G(c165827om, 23);
        C187238rR c187238rR = new C187238rR(c140626hx, 22);
        C149336xY c149336xYA01 = C186848qi.A01(EnumC149266xR.A0u, C149366xb.A00, new C165837on(c165817ol, c165817ol2, c165817ol3, c165827om, interfaceC22184AhD, c140626hx, c149536xs10, c149536xs3, c149536xs8, c149536xs2, c187238rR, z3));
        C149336xY c149336xYA012 = C186848qi.A01(EnumC149266xR.A0c, C165847oo.A00, new C165867oq(interfaceC22133AgJ2, c140626hx, c149536xs2, c0k4A00, c149536xs, c149536xs8, c149536xs9, c149536xs6, i, zA00, z, z4, z5));
        c140626hx.A09(new C187258rT(c149336xYA01, 16));
        if (z2) {
            c140626hx.A09(new C187258rT(c149336xYA012, 17));
        }
    }

    public static final void A01(C140626hx c140626hx) {
        C272118f.A01(68133);
        ThreadKey threadKeyBIw = c140626hx.BIw();
        if (C51682Qq.A01(String.valueOf(threadKeyBIw.A0w()))) {
            return;
        }
        A00((C165677oX) ((C149256xQ) c140626hx.A07).A0I.getValue(), c140626hx, R.id._name_removed__res_0x7f0b0efe, true, true, threadKeyBIw.A18());
    }

    public static final void A02(C140626hx c140626hx, boolean z) {
        A00((C165677oX) ((C149256xQ) c140626hx.A07).A0I.getValue(), c140626hx, R.id._name_removed__res_0x7f0b0efe, ((MobileConfigUnsafeContext) c140626hx.A06()).Ac4(36315739494230189L), z, false);
    }
}
