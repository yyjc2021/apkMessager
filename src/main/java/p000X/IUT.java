package p000X;

import android.content.res.Resources;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsFragment;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsParams;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.google.common.collect.CompactHashMap;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class IUT extends AbstractC63432tz {
    public static final CallerContext A0D = CallerContext.A0B("ReactionListItemComponentSpec");
    public static final C53F A0E = HTG.A01(InterfaceC84623wX.A05, AbstractC22364AkP.A0F());

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JNR A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Reaction A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    public IUT() {
        super("ReactorListItemComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String str;
        C4G6 c4g6B8r;
        int i = c89744Gn.A01;
        if (i == -1547492764) {
            Object[] objArr = c89744Gn.A03;
            Reaction reaction = (Reaction) objArr[0];
            JNR jnr = (JNR) objArr[1];
            C24750yX.A0G(reaction, 1);
            if (jnr != null) {
                String str2 = reaction.A01;
                C24750yX.A0G(str2, 0);
                MessageReactorsFragment messageReactorsFragment = jnr.A00;
                InterfaceC22130AgG interfaceC22130AgG = messageReactorsFragment.A04;
                if (interfaceC22130AgG == null) {
                    str = "reactionsSender";
                } else {
                    MessageReactorsParams messageReactorsParams = messageReactorsFragment.A02;
                    str = "reactorsParams";
                    if (messageReactorsParams != null) {
                        interfaceC22130AgG.CpV(messageReactorsParams.A02, messageReactorsParams.A05, messageReactorsParams.A06, str2);
                        new C41681s6(messageReactorsFragment.requireContext());
                        InterfaceC44562Kyi interfaceC44562Kyi = messageReactorsFragment.A06;
                        str = "dataHandler";
                        if (interfaceC44562Kyi != null) {
                            if (interfaceC44562Kyi instanceof KI2) {
                                KI2 ki2 = (KI2) interfaceC44562Kyi;
                                List list = ki2.A09;
                                Iterator it = list.iterator();
                                int i2 = 0;
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    MessageReactionCount messageReactionCount = (MessageReactionCount) it.next();
                                    if (!C24750yX.areEqual(messageReactionCount.A02, str2) || !messageReactionCount.A05) {
                                        i2++;
                                    } else if (i2 >= 0 && i2 < list.size()) {
                                        MessageReactionCount messageReactionCount2 = (MessageReactionCount) list.get(i2);
                                        int i3 = messageReactionCount2.A00;
                                        if (i3 <= 1) {
                                            list.remove(i2);
                                        } else {
                                            list.set(i2, new MessageReactionCount(messageReactionCount2.A02, messageReactionCount2.A03, messageReactionCount2.A04, i3 - 1, messageReactionCount2.A01, false));
                                            messageReactorsFragment.A08 = AbstractC07670Bu.A00(ki2.A09);
                                            if (messageReactorsFragment.A01 != null) {
                                                c4g6B8r = ki2.B8r(messageReactorsFragment.A00);
                                            }
                                        }
                                    }
                                }
                                messageReactorsFragment.A10();
                                return null;
                            }
                            ImmutableMultimap immutableMultimapA00 = messageReactorsFragment.A07;
                            C24750yX.A0G(immutableMultimapA00, 0);
                            ImmutableCollection immutableCollectionAS3 = immutableMultimapA00.AS3();
                            C24750yX.A0C(immutableCollectionAS3);
                            Iterator<E> it2 = immutableCollectionAS3.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next = it2.next();
                                Map.Entry entry = (Map.Entry) next;
                                C24750yX.A0F(entry);
                                if (((Reactor) entry.getValue()).A03) {
                                    if (next != null) {
                                        CompactHashMap compactHashMap = null;
                                        ImmutableCollection immutableCollectionAS32 = immutableMultimapA00.AS3();
                                        C24750yX.A0C(immutableCollectionAS32);
                                        Iterator<E> it3 = immutableCollectionAS32.iterator();
                                        while (it3.hasNext()) {
                                            Map.Entry entryA13 = AnonymousClass001.A13(it3);
                                            C24750yX.A0F(entryA13);
                                            Object key = entryA13.getKey();
                                            Reactor reactor = (Reactor) entryA13.getValue();
                                            if (!reactor.A03) {
                                                if (key == null) {
                                                    L76.A01(key, reactor);
                                                    throw C0RU.createAndThrow();
                                                }
                                                if (compactHashMap == null) {
                                                    compactHashMap = new CompactHashMap();
                                                }
                                                C1C4 c1c4BuilderWithExpectedSize = (C1C4) compactHashMap.get(key);
                                                if (c1c4BuilderWithExpectedSize == null) {
                                                    c1c4BuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(4);
                                                    compactHashMap.put(key, c1c4BuilderWithExpectedSize);
                                                }
                                                c1c4BuilderWithExpectedSize.add(reactor);
                                            }
                                        }
                                        immutableMultimapA00 = compactHashMap == null ? ImmutableListMultimap.A00() : ImmutableListMultimap.A05(compactHashMap.entrySet(), null);
                                    }
                                }
                            }
                            messageReactorsFragment.A07 = immutableMultimapA00;
                            if (!immutableMultimapA00.isEmpty()) {
                                if (immutableMultimapA00.AWR(str2).isEmpty()) {
                                    messageReactorsFragment.A00 = 0;
                                }
                                messageReactorsFragment.A06 = new ALY(messageReactorsFragment.A07);
                                if (messageReactorsFragment.A01 != null) {
                                    c4g6B8r = messageReactorsFragment.A07;
                                    MessageReactorsFragment.A06(messageReactorsFragment, c4g6B8r);
                                    return null;
                                }
                                C24750yX.A0O("lithoView");
                                throw C0RU.createAndThrow();
                            }
                            messageReactorsFragment.A10();
                            return null;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        boolean z;
        FbUserSession fbUserSession = this.A07;
        boolean z2 = this.A0C;
        Reaction reaction = this.A09;
        String str = this.A0A;
        String str2 = this.A0B;
        int dimensionPixelSize = this.A00;
        int i = this.A01;
        int i2 = this.A04;
        int i3 = this.A05;
        int i4 = this.A02;
        int i5 = this.A03;
        Typeface typeface = this.A06;
        JNR jnr = this.A08;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0k(1, fbUserSession, reaction, str);
        C24750yX.A0G(str2, 5);
        if (z2 && jnr != null) {
            MessageReactorsFragment messageReactorsFragment = jnr.A00;
            MessageReactorsParams messageReactorsParams = messageReactorsFragment.A02;
            if (messageReactorsParams != null) {
                if (!messageReactorsParams.A09) {
                    C4IH c4ih = (C4IH) C272118f.A01(67605);
                    MessageReactorsParams messageReactorsParams2 = messageReactorsFragment.A02;
                    if (messageReactorsParams2 != null) {
                        Integer numA0S = ThreadKey.A0S(messageReactorsParams2.A01);
                        C24750yX.A0C(numA0S);
                        z = true;
                        if (c4ih.A03(numA0S)) {
                        }
                    }
                }
            }
            C24750yX.A0O("reactorsParams");
            throw C0RU.createAndThrow();
        }
        z = false;
        C2IK c2ikA2N = null;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A20(AnonymousClass277.VERTICAL, i2);
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2T(A0D);
        AbstractC22354AkF.A1G(c53eA06, str2);
        c53eA06.A2R(A0E);
        c53eA06.A16(C01892.round_profile_placeholder_gray);
        c53eA06.A1K(C01882._name_removed__res_0x7f190015);
        c53eA06.A1A(C01882._name_removed__res_0x7f190015);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c53eA06.A1z(anonymousClass277, C01882._name_removed__res_0x7f19000e);
        c53eA06.A28("android.view.View");
        c53eA06.A0D();
        anonymousClass273A01.A2P(c53eA06.A00);
        C89744Gn c89744GnA0G = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, str, 0);
        c2imA0h.A2s(i3);
        c2imA0h.A2o(i4);
        c2imA0h.A2v(typeface);
        c2imA0h.A0F();
        c2imA0h.A2l(1);
        c26uA01.A2P(c2imA0h.A2N());
        if (z) {
            C2IM c2imA05 = C2IK.A05(c41681s6, 0);
            c2imA05.A2r(2132025852);
            c2imA05.A2o(i5);
            c2imA05.A2t(C01882._name_removed__res_0x7f190030);
            c2ikA2N = c2imA05.A2N();
        }
        c26uA01.A2P(c2ikA2N);
        c26uA01.A2S(EnumC49622Gn.SPACE_BETWEEN);
        c26uA01.A0K();
        anonymousClass273A01.A2P(c26uA01.A00);
        C22527An5 c22527An5 = new C22527An5(c41681s6, new C22526An4());
        C22526An4 c22526An4 = c22527An5.A01;
        c22526An4.A01 = fbUserSession;
        BitSet bitSet = c22527An5.A02;
        bitSet.set(0);
        c22526An4.A02 = reaction;
        bitSet.set(1);
        c22527An5.A1o(c28u);
        c22527An5.A1J(dimensionPixelSize != -1 ? dimensionPixelSize : AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19001a));
        if (dimensionPixelSize == -1) {
            dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
        }
        c22527An5.A19(dimensionPixelSize);
        c22527An5.A20(AnonymousClass277.TOP, 0);
        c22527An5.A1y(anonymousClass277, i);
        c22527An5.A2K(new Object[]{reaction.A01}, 2132025841);
        anonymousClass273A01.A2P(c22527An5.A2N());
        if (z) {
            c89744GnA0G = c41681s6.A0G(IUT.class, "ReactorListItemComponent", new Object[]{reaction, jnr}, -1547492764);
        }
        anonymousClass273A01.A1a(c89744GnA0G);
        anonymousClass273A01.A0K();
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), AbstractC93734aB.A10(), this.A07, Boolean.valueOf(this.A0C), Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A04), this.A0A, this.A09, Integer.valueOf(this.A05), this.A06, this.A08, this.A0B};
    }
}
