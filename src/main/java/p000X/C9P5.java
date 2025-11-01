package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9P5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9P5 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C200189dV A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187018r0 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public C9P5() {
        super("GameLeaderboardComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            View view = ((C4b5) obj).A00;
            Object[] objArr = c89744Gn.A03;
            CallToAction callToAction = (CallToAction) objArr[0];
            InterfaceC187018r0 interfaceC187018r0 = (InterfaceC187018r0) objArr[1];
            if (callToAction != null && interfaceC187018r0 != null) {
                C6ZP c6zp = C6ZO.A09;
                String str = callToAction.A0E;
                if (str == null) {
                    str = "";
                }
                InterfaceC187018r0.A00(c6zp.A00(EnumC32459FLb.A0C, callToAction, str), view, null, interfaceC187018r0);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C9K5 c9k5;
        Integer numValueOf;
        int iMin;
        FbUserSession fbUserSession = this.A01;
        C200189dV c200189dV = this.A02;
        InterfaceC187018r0 interfaceC187018r0 = this.A03;
        int i = this.A00;
        MigColorScheme migColorScheme = this.A04;
        boolean zA0U = C24750yX.A0U(c41681s6, fbUserSession);
        C24750yX.A0G(migColorScheme, 5);
        if (c200189dV == null) {
            return null;
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0f(100.0f);
        String str = c200189dV.A02;
        if (str == null || str.length() == 0) {
            c9k5 = null;
        } else {
            c9k5 = new C9K5();
            c9k5.A01 = str;
            c9k5.A00 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c26uA00.A2P(c9k5);
        ImmutableList immutableList = c200189dV.A01;
        C26u c26uA002 = C26D.A00(c41681s6);
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (true) {
                if (!c4ggA0e.hasNext()) {
                    break;
                }
                C200489ed c200489ed = (C200489ed) c4ggA0e.next();
                C24750yX.A0F(c200489ed);
                if (c200489ed.A04) {
                    int iIndexOf = immutableList.indexOf(c200489ed);
                    if (iIndexOf != -1) {
                        int i2 = i - 1;
                        int size = immutableList.size() - 1;
                        iMin = iIndexOf;
                        while (true) {
                            if ((iIndexOf == 0 && iMin == size) || i2 <= 0) {
                                break;
                            }
                            if (iIndexOf > 0) {
                                iIndexOf--;
                                i2--;
                            }
                            if (iMin < size) {
                                iMin++;
                                i2--;
                            }
                        }
                        numValueOf = Integer.valueOf(iIndexOf);
                    }
                }
            }
            numValueOf = Integer.valueOf(zA0U ? 1 : 0);
            iMin = Math.min(i, immutableList.size() - 1);
            C82663sU c82663sU = new C82663sU(numValueOf, Integer.valueOf(iMin));
            Object obj = c82663sU.A00;
            C24750yX.A0F(obj);
            int iA01 = AnonymousClass001.A01(obj);
            Object obj2 = c82663sU.A01;
            C24750yX.A0F(obj2);
            int iA012 = AnonymousClass001.A01(obj2);
            if (iA01 <= iA012) {
                while (true) {
                    C200489ed c200489ed2 = (C200489ed) immutableList.get(iA01);
                    if (c200489ed2.A02 != null) {
                        String str2 = c200489ed2.A02;
                        String str3 = c200489ed2.A01;
                        String str4 = c200489ed2.A03;
                        String strValueOf = String.valueOf(c200489ed2.A00);
                        if (strValueOf == null) {
                            strValueOf = "";
                        }
                        int i3 = c200489ed2.A00;
                        String str5 = "th";
                        if (i3 < 11 || i3 > 20) {
                            int i4 = i3 % 10;
                            if (i4 == 1) {
                                str5 = "st";
                            } else if (i4 == 2) {
                                str5 = "nd";
                            } else if (i4 == 3) {
                                str5 = "rd";
                            }
                        }
                        String strA0Z = AbstractC10760Rg.A0Z(strValueOf, str5);
                        boolean z = c200489ed2.A04;
                        C24750yX.A0G(str2, 1);
                        C9OE c9oe = new C9OE();
                        c9oe.A02 = str2;
                        c9oe.A01 = str3;
                        c9oe.A03 = str4;
                        c9oe.A04 = strA0Z;
                        c9oe.A00 = migColorScheme;
                        c9oe.A05 = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c26uA002.A2P(c9oe);
                    }
                    if (iA01 == iA012) {
                        break;
                    }
                    iA01++;
                }
            }
        }
        c26uA00.A2P(c26uA002.A00);
        C51542Pz c51542PzA05 = C51532Py.A05(c41681s6);
        c51542PzA05.A2P(8.0f);
        c51542PzA05.A2Q(zA0U ? 1 : 0);
        c51542PzA05.A2R(zA0U ? 1 : 0);
        c26uA00.A2P(c51542PzA05.A2N());
        CallToAction callToAction = c200189dV.A00;
        C9PM c9pm = new C9PM();
        C9J9 c9j9 = new C9J9(c9pm, c41681s6, zA0U ? 1 : 0, zA0U ? 1 : 0);
        c9j9.A03 = new String[]{"callToActions", "fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c9j9.A02 = bitSetA1D;
        c9j9.A01 = c9pm;
        c9j9.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9pm.A00 = fbUserSession;
        bitSetA1D.set(1);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) callToAction);
        C9PM c9pm2 = c9j9.A01;
        c9pm2.A03 = immutableListM411of;
        BitSet bitSet = c9j9.A02;
        bitSet.set(zA0U ? 1 : 0);
        c9pm2.A01 = EnumC32459FLb.A0C;
        c9pm2.A02 = interfaceC187018r0;
        AbstractC88894Cm.A05(bitSet, c9j9.A03, 2);
        c9j9.A0D();
        C1GB c1gb = c9j9.A01;
        C24750yX.A0C(c1gb);
        c26uA00.A2P(c1gb);
        c26uA00.A1a(c41681s6.A0F(C9P5.class, "GameLeaderboardComponent", new Object[]{callToAction, interfaceC187018r0}));
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A04, this.A01, Integer.valueOf(this.A00)};
    }
}
