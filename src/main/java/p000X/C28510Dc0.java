package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dc0 */
/* loaded from: classes6.dex */
public final class C28510Dc0 implements Function {

    /* renamed from: $t */
    public final int f1381$t;
    public final Object A00;

    @NeverInline
    public C28510Dc0(Function1 function1, int i) {
        this.f1381$t = i;
        switch (i) {
            case 0:
            case 10:
            case 11:
            case 12:
                C24750yX.A0G(function1, 1);
                break;
        }
        this.A00 = function1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0065, code lost:
    
        if (p000X.AbstractC22354AkF.A1a(r2, r1 != null ? p000X.AbstractC93734aB.A1B(p000X.AbstractC165637oT.A0y(r3), r1) : "") != false) goto L132;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01e1  */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object apply(Object obj) {
        TreeJNI treeJNIA0S;
        HT4 ht4;
        HT4 ht4A0F;
        HT4 ht4A0J;
        HT4 ht42;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        ImmutableList immutableListA0a;
        String strA0l;
        EnumC121675o9 enumC121675o9;
        int iA01;
        ?? A1R;
        User user;
        String strA0z;
        Note noteA00;
        String strA02;
        switch (this.f1381$t) {
            case 6:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                ImmutableList.Builder builder = ImmutableList.builder();
                String strA0t = null;
                if (abstractC1519679d == null || (ht42 = (HT4) abstractC1519679d.A03) == null) {
                    treeJNIA0S = null;
                    if (abstractC1519679d != null) {
                        ht4 = (HT4) abstractC1519679d.A03;
                        if (ht4 != null && (ht4A0F = AbstractC165607oQ.A0F(ht4, C58462jc.class, -1845510947)) != null && (ht4A0J = C18N.A0J(ht4A0F, C58462jc.class, -1336106763, 1773993276)) != null) {
                            strA0t = ht4A0J.A0t(-1897465552);
                        }
                    }
                } else {
                    HT4 ht4A0F2 = AbstractC165607oQ.A0F(ht42, C58462jc.class, -1845510947);
                    if (ht4A0F2 != null && (ht4A0J3 = C18N.A0J(ht4A0F2, C58462jc.class, -1336106763, 1773993276)) != null && (immutableListA0a = ht4A0J3.A0a(-1305889961, C58462jc.class)) != null) {
                        Iterator it = immutableListA0a.iterator();
                        while (it.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(it);
                            String strA0m = ht4A0V.A0m();
                            if (strA0m != null && (strA0l = ht4A0V.A0l()) != null && (!AbstractC18130li.A0Q(strA0l)) && ((enumC121675o9 = (EnumC121675o9) ht4A0V.A0h(EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -617021961)) == EnumC121675o9.CAN_REQUEST || enumC121675o9 == EnumC121675o9.OUTGOING_REQUEST)) {
                                String strA0p = AbstractC22361AkM.A0p(ht4A0V, C58462jc.class, -653407128);
                                C58462jc c58462jcA0K = C18N.A0K(ht4A0V, 1003689066, -1328292329);
                                if (c58462jcA0K != null) {
                                    iA01 = AbstractC22354AkF.A01(c58462jcA0K);
                                    ImmutableList immutableListA1J = c58462jcA0K.A1J(1708798903);
                                    if (immutableListA1J != null) {
                                        A1R = AnonymousClass177.A1R(immutableListA1J);
                                        Iterator it2 = immutableListA1J.iterator();
                                        while (it2.hasNext()) {
                                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                                            String strA0m2 = ht4A0V2.A0m();
                                            String str = "";
                                            if (strA0m2 == null) {
                                                strA0m2 = "";
                                            }
                                            String strA0l2 = ht4A0V2.A0l();
                                            if (strA0l2 != null) {
                                                str = strA0l2;
                                            }
                                            A1R.add(new C186438pz(strA0m2, str, 0));
                                        }
                                    }
                                    ImmutableList immutableListA0R = AbstractC93764aE.A0R(ht4A0V, -1511388632);
                                    C1CQ c1cqA00 = ELC.A00(enumC121675o9);
                                    C1CQ c1cq = C1CQ.UNKNOWN;
                                    String strA0q = AbstractC22361AkM.A0q(ht4A0V, C58462jc.class, -823445795, -160604014);
                                    C18O.A1P(strA0m, 1, c1cqA00);
                                    C22614AoY c22614AoY = new C22614AoY();
                                    c22614AoY.A06 = strA0m;
                                    c22614AoY.A03 = strA0l;
                                    c22614AoY.A04 = strA0p;
                                    c22614AoY.A00 = iA01;
                                    c22614AoY.A07 = A1R;
                                    c22614AoY.A08 = immutableListA0R;
                                    c22614AoY.A01 = c1cqA00;
                                    c22614AoY.A02 = c1cq;
                                    c22614AoY.A05 = strA0q;
                                    c22614AoY.A09 = false;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builder.add((Object) c22614AoY);
                                } else {
                                    iA01 = 0;
                                }
                                A1R = C17700kr.A00;
                                ImmutableList immutableListA0R2 = AbstractC93764aE.A0R(ht4A0V, -1511388632);
                                C1CQ c1cqA002 = ELC.A00(enumC121675o9);
                                C1CQ c1cq2 = C1CQ.UNKNOWN;
                                String strA0q2 = AbstractC22361AkM.A0q(ht4A0V, C58462jc.class, -823445795, -160604014);
                                C18O.A1P(strA0m, 1, c1cqA002);
                                C22614AoY c22614AoY2 = new C22614AoY();
                                c22614AoY2.A06 = strA0m;
                                c22614AoY2.A03 = strA0l;
                                c22614AoY2.A04 = strA0p;
                                c22614AoY2.A00 = iA01;
                                c22614AoY2.A07 = A1R;
                                c22614AoY2.A08 = immutableListA0R2;
                                c22614AoY2.A01 = c1cqA002;
                                c22614AoY2.A02 = c1cq2;
                                c22614AoY2.A05 = strA0q2;
                                c22614AoY2.A09 = false;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder.add((Object) c22614AoY2);
                            }
                        }
                    }
                    HT4 ht4A0F3 = AbstractC165607oQ.A0F(ht42, C58462jc.class, -1845510947);
                    if (ht4A0F3 != null && (ht4A0J2 = C18N.A0J(ht4A0F3, C58462jc.class, -1336106763, 1773993276)) != null) {
                        treeJNIA0S = ht4A0J2.A0S(C58462jc.class, -1121199273);
                    }
                    ht4 = (HT4) abstractC1519679d.A03;
                    if (ht4 != null) {
                        strA0t = ht4A0J.A0t(-1897465552);
                    }
                }
                return new C0MK(builder.build(), treeJNIA0S, strA0t);
            case 8:
                BTQ btq = (BTQ) obj;
                if (btq != null && (strA0z = AbstractC22353AkE.A0z((user = (User) btq.A02))) != null && strA0z.length() != 0) {
                    MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity = (MessengerInternalPresenceDebugActivity) this.A00;
                    if (messengerInternalPresenceDebugActivity.A03 != null) {
                        String strA0y = AbstractC22358AkJ.A0y(user);
                        C0M4 c0m4 = messengerInternalPresenceDebugActivity.A08.A00;
                        String strA1B = AbstractC93734aB.A1B(AbstractC165637oT.A0y(c0m4), strA0y);
                        String str2 = messengerInternalPresenceDebugActivity.A03;
                        break;
                    }
                    C56K c56k = (C56K) btq.A01;
                    EnumC51172Oe enumC51172Oe = c56k.A06 == C0RG.A00 ? EnumC51172Oe.A01 : c56k.A03 > 0 ? EnumC51172Oe.A0a : EnumC51172Oe.A0T;
                    InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                    Note note = (Note) btq.A00;
                    String strA0k = (note == null || (noteA00 = note.A00(interfaceC17960lNA0P)) == null || (strA02 = noteA00.A02(messengerInternalPresenceDebugActivity.getResources())) == null) ? user.A17 : AbstractC10760Rg.A0k(strA02, " \u2022 ", user.A17);
                    C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A04(messengerInternalPresenceDebugActivity, messengerInternalPresenceDebugActivity.A2g(), 16670);
                    C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                    c1083656wA0c.A08 = c36571hz.A0S(user, enumC51172Oe);
                    c1083656wA0c.A08(AbstractC22353AkE.A0z(user));
                    c1083656wA0c.A07(strA0k);
                    DRR.A00(c1083656wA0c, user, messengerInternalPresenceDebugActivity, 20);
                    return c1083656wA0c.A00();
                }
                return null;
            case 13:
                MigColorScheme migColorScheme = (MigColorScheme) this.A00;
                CTT ctt = new CTT();
                ctt.A02 = (User) obj;
                ctt.A00 = null;
                ctt.A01 = migColorScheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ctt;
            default:
                return ((Function1) this.A00).invoke(obj);
        }
    }

    public C28510Dc0(Object obj, int i) {
        this.f1381$t = i;
        this.A00 = obj;
    }
}
