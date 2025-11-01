package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsFragment;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38680IUv extends AbstractC63432tz {
    public static final float[] A0D = {60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f};

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JNQ A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JNR A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40699JOr A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44562Kyi A09;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public Integer A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public Integer A0C;

    public C38680IUv() {
        super("MessageReactionsReactorsComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String str;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == -334106531) {
            JNR jnr = ((C38680IUv) c89744Gn.A00.A01).A07;
            if (jnr != null) {
                jnr.A00.A0z();
                return null;
            }
        } else if (i == 823540209) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            int i2 = ((C40743JQm) obj).A00;
            JNR jnr2 = (JNR) c89744Gn.A03[0];
            C24750yX.A0G(c41681s6, 0);
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC165627oS.A0W(Integer.valueOf(i2), 0), "updateState:MessageReactionsReactorsComponent.updateTabIndex");
            }
            if (jnr2 != null) {
                MessageReactorsFragment messageReactorsFragment = jnr2.A00;
                messageReactorsFragment.A00 = i2;
                if (messageReactorsFragment.A01 == null) {
                    str = "lithoView";
                } else {
                    InterfaceC44562Kyi interfaceC44562Kyi = messageReactorsFragment.A06;
                    if (interfaceC44562Kyi != null) {
                        MessageReactorsFragment.A06(messageReactorsFragment, interfaceC44562Kyi.B8r(i2));
                        return null;
                    }
                    str = "dataHandler";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00ca  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        ThreadViewColorScheme threadViewColorScheme;
        C1GB c1gbA0S;
        IWE iwe = (IWE) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A04;
        JNQ jnq = this.A06;
        C1GB c1gb = this.A05;
        ImmutableList immutableList = this.A0A;
        C40699JOr c40699JOr = this.A08;
        InterfaceC44562Kyi interfaceC44562Kyi = this.A09;
        JNR jnr = this.A07;
        Integer num = this.A0B;
        Typeface typefaceA01 = this.A01;
        Integer num2 = this.A0C;
        Typeface typefaceA012 = this.A02;
        AbstractC89334Eq abstractC89334Eq = this.A03;
        String strA0O = c41681s6.A0O();
        JNQ jnq2 = this.A06;
        J8H j8h = new J8H();
        j8h.A01 = strA0O;
        j8h.A00 = jnq2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable c64x = (Drawable) c41681s6.A0N(j8h, strA0O, 0);
        if (c64x == null) {
            JNQ jnq3 = this.A06;
            C24750yX.A0G(jnq3, 1);
            float[] fArr = A0D;
            AbstractC165607oQ.A1O(c41681s6);
            ThreadViewColorScheme threadViewColorScheme2 = jnq3.A00.A03;
            if (threadViewColorScheme2 != null) {
                c64x = new C64X(fArr, threadViewColorScheme2.A0E.AlR());
                c41681s6.A0U(j8h, c64x, strA0O, 0);
                int i = iwe.A00;
                C24750yX.A0G(fbUserSession, 1);
                AbstractC22363AkO.A1V(jnq, c1gb, immutableList, c40699JOr, interfaceC44562Kyi);
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                C28u c28u = C28u.CENTER;
                c26uA01.A2Q(c28u);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
                c26uA01.A20(anonymousClass277, 0);
                C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                c26uA012.A0Y(1.0f);
                Context context = c41681s6.A0C;
                c26uA012.A1y(anonymousClass277, context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e));
                c26uA012.A1y(AnonymousClass277.VERTICAL, AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f19000e));
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                C2IM c2imA05 = C2IK.A05(c41681s6, 0);
                c2imA05.A2r(2132025849);
                c2imA05.A2s(num == null ? num.intValue() : context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190031));
                if (typefaceA01 == null) {
                    typefaceA01 = C43911wQ.A01(context, C0RG.A0N);
                }
                c2imA05.A2v(typefaceA01);
                threadViewColorScheme = jnq.A00.A03;
                if (threadViewColorScheme != null) {
                    c2imA05.A2o(threadViewColorScheme.A0E.B7S());
                    c2imA05.A0W(1.0f);
                    c2imA05.A2H(true);
                    c2imA05.A2D(true);
                    AbstractC36436HSr.A1Q(anonymousClass273A01, c2imA05);
                    C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, c41681s6);
                    AbstractC22354AkF.A1H(c2goA0e, c41681s6, C38680IUv.class, "MessageReactionsReactorsComponent", -334106531);
                    anonymousClass273A01.A2P(c2goA0e.A2N());
                    anonymousClass273A01.A1z(AnonymousClass277.ALL, C01882._name_removed__res_0x7f19000e);
                    AbstractC165607oQ.A1K(c26uA012, anonymousClass273A01);
                    if (immutableList.isEmpty()) {
                        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A012.A2V();
                        anonymousClass273A012.A2R(c28u);
                        anonymousClass273A012.A0Y(1.0f);
                        C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
                        c1071951tA05.A0p(50.0f);
                        c1071951tA05.A0a(50.0f);
                        c1071951tA05.A0D();
                        c1gbA0S = AbstractC22352AkD.A0S(c1071951tA05.A01, anonymousClass273A012);
                    } else {
                        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
                        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
                        int iA02 = AbstractC165627oS.A02(context);
                        int iIntValue = num2 != null ? num2.intValue() : context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190031);
                        if (typefaceA012 == null) {
                            typefaceA012 = C43911wQ.A01(context, C0RG.A0N);
                        }
                        C29Y c29y = C29X.A02;
                        C29X c29xA00 = C61682qx.A00(AbstractC22363AkO.A0P(null, C0RG.A01, 1.0f), C0RG.A00, 1, AbstractC22356AkH.A07());
                        C38496INp c38496INp = new C38496INp();
                        c38496INp.A06 = fbUserSession;
                        c38496INp.A08 = jnq;
                        c38496INp.A0A = immutableList;
                        c38496INp.A00 = dimensionPixelSize;
                        c38496INp.A01 = dimensionPixelSize2;
                        c38496INp.A02 = iA02;
                        c38496INp.A03 = iIntValue;
                        c38496INp.A04 = typefaceA012;
                        c38496INp.A05 = abstractC89334Eq;
                        c38496INp.A09 = jnr;
                        c38496INp.A07 = c29xA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c1gbA0S = c38496INp;
                    }
                    c26uA012.A2P(c1gbA0S);
                    IVS ivs = new IVS();
                    IJG ijg = new IJG(ivs, c41681s6, 0, 0);
                    ijg.A03 = new String[]{"colorStrategy", "fbUserSession", "selectedTabIndex", "tabTextSize", "titles"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(5);
                    ijg.A02 = bitSetA1D;
                    ijg.A01 = ivs;
                    ijg.A00 = c41681s6;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ivs.A02 = fbUserSession;
                    bitSetA1D.set(1);
                    ivs.A04 = jnq;
                    bitSetA1D.set(0);
                    ImmutableMap immutableMapB8e = interfaceC44562Kyi.B8e();
                    int iA00 = C0CS.A00(context, 14.0f);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    String string = context.getString(2132031405);
                    if (string != null) {
                        builder.add((Object) string);
                    }
                    Set setEntrySet = immutableMapB8e.entrySet();
                    C24750yX.A0C(setEntrySet);
                    C24750yX.A0F(builder);
                    Iterator it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(it);
                        C24750yX.A0F(entryA13);
                        String str = (String) entryA13.getKey();
                        Integer num3 = (Integer) entryA13.getValue();
                        C24750yX.A0F(str);
                        C24750yX.A0F(num3);
                        Drawable drawableAlc = ((C2IP) AbstractC165627oS.A0y(c40699JOr.A00)).Alc(str, AbstractC143086mX.A00);
                        if (drawableAlc == null) {
                            drawableAlc = new C37089HiM(str, iA00);
                        }
                        drawableAlc.setBounds(0, 0, iA00, iA00);
                        String strA00 = C0RB.A00(C18N.A0F(context), num3, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false);
                        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(AbstractC204099mU.A00(drawableAlc, str, str));
                        spannableStringBuilderA0A.append((CharSequence) AbstractC10760Rg.A0Z("  ", strA00));
                        builder.add((Object) spannableStringBuilderA0A);
                    }
                    ijg.A01.A06 = C1C4.A01(builder);
                    ijg.A02.set(4);
                    int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190017);
                    IVS ivs2 = ijg.A01;
                    ivs2.A01 = dimensionPixelSize3;
                    BitSet bitSet = ijg.A02;
                    bitSet.set(3);
                    ivs2.A00 = i;
                    bitSet.set(2);
                    ivs2.A05 = EnumC39744IuD.A02;
                    ijg.A01.A03 = c41681s6.A0G(C38680IUv.class, "MessageReactionsReactorsComponent", new Object[]{jnr}, 823540209);
                    AbstractC88894Cm.A05(ijg.A02, ijg.A03, 5);
                    ijg.A0D();
                    c26uA012.A2P(ijg.A01);
                    c26uA012.A1Q(c64x);
                    AbstractC22352AkD.A1G(c26uA012, c26uA01);
                    return c26uA01.A00;
                }
            }
        } else {
            int i2 = iwe.A00;
            C24750yX.A0G(fbUserSession, 1);
            AbstractC22363AkO.A1V(jnq, c1gb, immutableList, c40699JOr, interfaceC44562Kyi);
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            C28u c28u2 = C28u.CENTER;
            c26uA013.A2Q(c28u2);
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
            c26uA013.A20(anonymousClass2772, 0);
            C26u c26uA0122 = C26D.A01(c41681s6, null, 0);
            c26uA0122.A0Y(1.0f);
            Context context2 = c41681s6.A0C;
            c26uA0122.A1y(anonymousClass2772, context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e));
            c26uA0122.A1y(AnonymousClass277.VERTICAL, AbstractC36437HSs.A09(context2, C01882._name_removed__res_0x7f19000e));
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            C2IM c2imA052 = C2IK.A05(c41681s6, 0);
            c2imA052.A2r(2132025849);
            c2imA052.A2s(num == null ? num.intValue() : context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190031));
            if (typefaceA01 == null) {
            }
            c2imA052.A2v(typefaceA01);
            threadViewColorScheme = jnq.A00.A03;
            if (threadViewColorScheme != null) {
            }
        }
        C24750yX.A0O("threadColorScheme");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWE();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWE iwe = (IWE) abstractC64162vT;
        Integer numValueOf = Integer.valueOf(this.A00);
        if (numValueOf != null) {
            iwe.A00 = numValueOf.intValue();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A06, this.A09, null, null, null, this.A04, this.A0B, this.A01, Integer.valueOf(this.A00), this.A08, null, this.A07, this.A03, null, this.A0C, this.A02, null, null, this.A0A, null};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C38680IUv c38680IUv = (C38680IUv) super.makeShallowCopy();
        c38680IUv.A05 = AbstractC93754aD.A0R(c38680IUv.A05);
        return c38680IUv;
    }
}
