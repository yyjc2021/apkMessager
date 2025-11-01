package p000X;

import android.content.Context;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.IXg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38743IXg extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C37975I2u A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A04;

    public C38743IXg() {
        super("DogfoodingAssistantVariantSection");
    }

    public static final C45141yZ A00(C44101wk c44101wk, @Prop FbUserSession fbUserSession, @Prop C37975I2u c37975I2u, @Prop List list) {
        boolean zA0Q = C24750yX.A0Q(0, c44101wk, fbUserSession);
        C24750yX.A0G(list, 3);
        C45141yZ c45141yZ = new C45141yZ();
        if (c37975I2u != null) {
            if (AbstractC165607oQ.A1b(AbstractC165607oQ.A0x(c37975I2u, C38101I7q.class, 1418903588, -905460666)) == zA0Q) {
                C2Pu c2Pu = new C2Pu();
                Integer num = C0RG.A00;
                JWT jwt = new JWT(AnonymousClass000.A00(181), null, num);
                EnumC39869IwE enumC39869IwE = EnumC39869IwE.A03;
                c2Pu.A00 = new C38565IQg(CallerContext.A08, EnumC41571rt.A29, null, enumC39869IwE, null, null, null, jwt, null, null, num, num, num, num, null, null, zA0Q).makeShallowCopy();
                List list2 = c45141yZ.A00;
                list2.add(c2Pu);
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c37975I2u, C38101I7q.class, 1418903588, -905460666);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator<E> it = immutableListA0x.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    ((List) AbstractC22361AkM.A0n(AbstractC36437HSs.A13(((C38101I7q) next).A0w(), -907987551), linkedHashMapA10)).add(next);
                }
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    List<C38101I7q> list3 = (List) entryA13.getValue();
                    C2Pu c2Pu2 = new C2Pu();
                    EnumC39792Iuz enumC39792Iuz = EnumC39792Iuz.A04;
                    JW1 jw1 = new JW1(strA0j, null);
                    HTO htoA02 = HTO.A02(HTO.A00, AbstractC22352AkD.A0f(AbstractC165627oS.A0G()), null, null, AbstractC22352AkD.A0f(AbstractC165627oS.A0B()));
                    c2Pu2.A00 = new C38564IQf(Layout.Alignment.ALIGN_NORMAL, EnumC41571rt.A1X, null, EnumC41571rt.A20, htoA02, jw1, null, enumC39792Iuz, EnumC39824IvV.A07, null, null, null, null, false).makeShallowCopy();
                    list2.add(c2Pu2);
                    for (C38101I7q c38101I7q : list3) {
                        C2Pu c2Pu3 = new C2Pu();
                        String strA13 = AbstractC36437HSs.A13(c38101I7q.A0w(), -907987551);
                        String strA132 = AbstractC36437HSs.A13(c38101I7q.A0w(), 106436749);
                        String strValueOf = String.valueOf(c38101I7q.A0w().A0r());
                        Context contextA00 = C41681s6.A00(c44101wk);
                        C24750yX.A0H(strA13, zA0Q ? 1 : 0, strA132);
                        C24750yX.A0G(strValueOf, 3);
                        C38480IMz c38480IMz = new C38480IMz();
                        c38480IMz.A03 = strA13;
                        c38480IMz.A02 = strA132;
                        c38480IMz.A04 = strValueOf;
                        c38480IMz.A00 = contextA00;
                        c38480IMz.A05 = list;
                        c38480IMz.A01 = C27791Ba.A00(contextA00, 147610);
                        AbstractC36440HSv.A15(c38480IMz, c2Pu3, list2);
                    }
                }
            }
            if (AbstractC165607oQ.A1b(AbstractC165607oQ.A0x(c37975I2u, C37973I2s.class, 1023250802, -384234491)) == zA0Q) {
                C2Pu c2Pu4 = new C2Pu();
                Integer num2 = C0RG.A00;
                JWT jwt2 = new JWT("GateKeeper", null, num2);
                EnumC39869IwE enumC39869IwE2 = EnumC39869IwE.A03;
                c2Pu4.A00 = new C38565IQg(CallerContext.A08, EnumC41571rt.A29, null, enumC39869IwE2, null, null, null, jwt2, null, null, num2, num2, num2, num2, null, null, zA0Q).makeShallowCopy();
                List list4 = c45141yZ.A00;
                list4.add(c2Pu4);
                Iterator<E> it2 = AbstractC165607oQ.A0x(c37975I2u, C37973I2s.class, 1023250802, -384234491).iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                    C2Pu c2Pu5 = new C2Pu();
                    String strA133 = AbstractC36437HSs.A13(AbstractC165647oU.A0K(ht4A0V, C37978I2x.class, 500582377, -1139867453), 78025990);
                    String strValueOf2 = String.valueOf(AbstractC165607oQ.A0H(ht4A0V, C37978I2x.class, 500582377, -1139867453).getBooleanValue(111972721));
                    Context contextA002 = C41681s6.A00(c44101wk);
                    C24750yX.A0G(strA133, 2);
                    C38460IMf c38460IMf = new C38460IMf();
                    c38460IMf.A01 = fbUserSession;
                    c38460IMf.A03 = strA133;
                    c38460IMf.A04 = strValueOf2;
                    c38460IMf.A00 = contextA002;
                    c38460IMf.A02 = C27791Ba.A00(contextA002, 147610);
                    AbstractC36440HSv.A15(c38460IMf, c2Pu5, list4);
                }
            }
            if (AbstractC165607oQ.A1b(AbstractC165607oQ.A0x(c37975I2u, C37974I2t.class, 1312907938, 1827728909)) == zA0Q) {
                C2Pu c2Pu6 = new C2Pu();
                Integer num3 = C0RG.A00;
                JWT jwt3 = new JWT("Quick Experiment", null, num3);
                EnumC39869IwE enumC39869IwE3 = EnumC39869IwE.A03;
                c2Pu6.A00 = new C38565IQg(CallerContext.A08, EnumC41571rt.A29, null, enumC39869IwE3, null, null, null, jwt3, null, null, num3, num3, num3, num3, null, null, zA0Q).makeShallowCopy();
                List list5 = c45141yZ.A00;
                list5.add(c2Pu6);
                Iterator<E> it3 = AbstractC165607oQ.A0x(c37975I2u, C37974I2t.class, 1312907938, 1827728909).iterator();
                while (it3.hasNext()) {
                    HT4 ht4A0V2 = AbstractC93734aB.A0V(it3);
                    C2Pu c2Pu7 = new C2Pu();
                    String strA134 = AbstractC36437HSs.A13(AbstractC165647oU.A0K(ht4A0V2, I30.class, -265332546, -1016443905), 844663877);
                    String strA135 = AbstractC36437HSs.A13(AbstractC165647oU.A0K(ht4A0V2, I30.class, -265332546, -1016443905), -651211379);
                    String strA136 = AbstractC36437HSs.A13(AbstractC165647oU.A0K(ht4A0V2, I30.class, -265332546, -1016443905), -390873297);
                    Context contextA003 = C41681s6.A00(c44101wk);
                    C24750yX.A0G(strA134, 2);
                    C18O.A1M(strA135, 3, strA136);
                    INJ inj = new INJ();
                    inj.A01 = fbUserSession;
                    inj.A05 = strA134;
                    inj.A03 = strA135;
                    inj.A06 = strA136;
                    inj.A00 = contextA003;
                    inj.A02 = C27791Ba.A00(contextA003, 147610);
                    inj.A04 = AbstractC10760Rg.A0k("Dogfooding_Assistant_QE_", strA134, strA135);
                    AbstractC36440HSv.A15(inj, c2Pu7, list5);
                }
            }
            if (AbstractC165607oQ.A1b(AbstractC165607oQ.A0x(c37975I2u, C37972I2r.class, 1109244276, 1697469441)) == zA0Q) {
                C2Pu c2Pu8 = new C2Pu();
                Integer num4 = C0RG.A00;
                JWT jwt4 = new JWT("Deeplink", null, num4);
                EnumC39869IwE enumC39869IwE4 = EnumC39869IwE.A03;
                c2Pu8.A00 = new C38565IQg(CallerContext.A08, EnumC41571rt.A29, null, enumC39869IwE4, null, null, null, jwt4, null, null, num4, num4, num4, num4, null, null, zA0Q).makeShallowCopy();
                List list6 = c45141yZ.A00;
                list6.add(c2Pu8);
                Iterator<E> it4 = AbstractC165607oQ.A0x(c37975I2u, C37972I2r.class, 1109244276, 1697469441).iterator();
                while (it4.hasNext()) {
                    HT4 ht4A0V3 = AbstractC93734aB.A0V(it4);
                    C2Pu c2Pu9 = new C2Pu();
                    String strValueOf3 = String.valueOf(AbstractC165647oU.A0K(ht4A0V3, C37970I2p.class, -1922367150, -232790554).A0l());
                    String strValueOf4 = String.valueOf(AbstractC165647oU.A0K(ht4A0V3, C37970I2p.class, -1922367150, -232790554).A0r());
                    Context contextA004 = C41681s6.A00(c44101wk);
                    C24750yX.A0H(strValueOf3, zA0Q ? 1 : 0, strValueOf4);
                    IME ime = new IME();
                    ime.A02 = strValueOf3;
                    ime.A03 = strValueOf4;
                    ime.A00 = contextA004;
                    ime.A01 = C27791Ba.A00(contextA004, 147610);
                    AbstractC36440HSv.A15(ime, c2Pu9, list6);
                }
            }
        }
        return c45141yZ;
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 != 1935729872) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C38743IXg c38743IXg = (C38743IXg) c1gf.A01;
        return A00((C44101wk) c1gf.A00, c38743IXg.A02, c38743IXg.A03, c38743IXg.A04);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        int i = this.A00;
        FbUserSession fbUserSession = this.A02;
        C37975I2u c37975I2u = this.A03;
        List list = this.A04;
        int i2 = this.A01;
        AbstractC165637oT.A11(0, c44101wk, fbUserSession, list);
        return i != i2 ? new C45141yZ() : A00(c44101wk, fbUserSession, c37975I2u, list);
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C38743IXg c38743IXg = (C38743IXg) abstractC874845h;
                FbUserSession fbUserSession = this.A02;
                FbUserSession fbUserSession2 = c38743IXg.A02;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == c38743IXg.A00) {
                    List list = this.A04;
                    List list2 = c38743IXg.A04;
                    if (list != null) {
                        if (!list.equals(list2)) {
                            return false;
                        }
                    } else if (list2 != null) {
                        return false;
                    }
                    C37975I2u c37975I2u = this.A03;
                    C37975I2u c37975I2u2 = c38743IXg.A03;
                    if (c37975I2u != null) {
                        if (!c37975I2u.equals(c37975I2u2)) {
                            return false;
                        }
                    } else if (c37975I2u2 != null) {
                        return false;
                    }
                    if (this.A01 != c38743IXg.A01) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
