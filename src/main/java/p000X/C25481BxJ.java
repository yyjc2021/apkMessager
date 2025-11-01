package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxJ */
/* loaded from: classes6.dex */
public final class C25481BxJ extends AbstractC63432tz {
    public static final ReactionsSet A0I;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E7X A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public E9O A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C26992Cmu A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ReactionsSet A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC82773sf A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0B;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HashSet A0C;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    static {
        C18170lm c18170lm = C18170lm.A00;
        A0I = new ReactionsSet(c18170lm, c18170lm);
    }

    public C25481BxJ() {
        super("EmojiPickerComponent");
        this.A06 = A0I;
        this.A00 = 0;
    }

    public static C24066BZn A05(C41681s6 c41681s6) {
        C25481BxJ c25481BxJ = new C25481BxJ();
        C24066BZn c24066BZn = new C24066BZn(c25481BxJ, c41681s6, 0, 0);
        c24066BZn.A03 = new String[]{"colorScheme", "emojiList", "fbUserSession", "listener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c24066BZn.A02 = bitSetA1D;
        c24066BZn.A01 = c25481BxJ;
        c24066BZn.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24066BZn;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) throws Resources.NotFoundException {
        C120725mb c120725mb;
        C25578Bys c25578Bys = (C25578Bys) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        E7X e7x = this.A03;
        MigColorScheme migColorScheme = this.A08;
        List<EmojiSet> list = this.A0D;
        E9O e9o = this.A04;
        ReactionsSet reactionsSet = this.A06;
        C26992Cmu c26992Cmu = this.A05;
        boolean z = this.A0F;
        int i3 = this.A00;
        ThreadThemeInfo threadThemeInfo = this.A09;
        InterfaceC82773sf interfaceC82773sf = this.A07;
        boolean z2 = this.A0H;
        HashSet hashSet = this.A0C;
        boolean z3 = this.A0G;
        Integer num = this.A0A;
        String str = this.A0B;
        C1GB c1gb = this.A02;
        boolean z4 = this.A0E;
        int[] iArr = c25578Bys.A03;
        C57162hE c57162hE = c25578Bys.A00;
        C52082Sn c52082Sn = c25578Bys.A01;
        C23201Ayt c23201Ayt = c25578Bys.A02;
        AbstractC22363AkO.A0u(3, fbUserSession, e7x, migColorScheme, list);
        C24750yX.A0G(reactionsSet, 8);
        AbstractC22357AkI.A1S(iArr, 21, c57162hE);
        AbstractC22360AkL.A1S(c52082Sn, c23201Ayt);
        int size = View.MeasureSpec.getSize(i);
        Context contextA00 = C41681s6.A00(c41681s6);
        int iA00 = size - (C0CS.A00(contextA00, 10.0f) * 2);
        int iA002 = iA00 / C0CS.A00(contextA00, ((num != null ? num.intValue() : 5) * 2) + 50);
        int i4 = iA00 / iA002;
        C44101wk c44101wk = new C44101wk(c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C25429BwT c25429BwT = new C25429BwT();
        BXO bxo = new BXO(c25429BwT, c41681s6, 0, 0);
        bxo.A03 = new String[]{"colorScheme", "defaultEmojiPickerSection", "fbUserSession", "itemWidth", "listener", "recyclerConfiguration"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        bxo.A02 = bitSetA1D;
        bxo.A01 = c25429BwT;
        bxo.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25429BwT.A04 = fbUserSession;
        bitSetA1D.set(2);
        c25429BwT.A0G = z;
        c25429BwT.A0B = interfaceC82773sf;
        c25429BwT.A0E = str;
        C59F c59f = new C59F();
        c59f.A01 = iA002;
        c59f.A02 = 1;
        c25429BwT.A07 = c59f.ACS();
        bitSetA1D.set(5);
        c25429BwT.A0H = z3;
        c25429BwT.A0D = num;
        C25595Bz9 c25595Bz9 = new C25595Bz9();
        c25595Bz9.A01 = fbUserSession;
        c25595Bz9.A09 = list;
        c25595Bz9.A00 = i4;
        c25595Bz9.A04 = c26992Cmu;
        c25595Bz9.A02 = e7x;
        c25595Bz9.A06 = migColorScheme;
        c25595Bz9.A05 = reactionsSet;
        c25595Bz9.A08 = num;
        c25595Bz9.A07 = threadThemeInfo;
        c25595Bz9.A03 = e9o;
        c25595Bz9.A0A = z4;
        C25429BwT c25429BwT2 = bxo.A01;
        c25429BwT2.A05 = c25595Bz9;
        BitSet bitSet = bxo.A02;
        bitSet.set(1);
        c25429BwT2.A02 = i3;
        c25429BwT2.A08 = e7x;
        bitSet.set(4);
        c25429BwT2.A01 = i4;
        bitSet.set(3);
        bxo.A0b(100.0f);
        bxo.A0q(100.0f);
        c25429BwT2.A00 = AbstractC22352AkD.A01(bxo, 10.0f);
        C25429BwT c25429BwT3 = bxo.A01;
        c25429BwT3.A0C = migColorScheme;
        bxo.A02.set(0);
        c25429BwT3.A0A = reactionsSet;
        c25429BwT3.A09 = e9o;
        c25429BwT3.A06 = c52082Sn;
        c25429BwT3.A03 = c23201Ayt;
        c25429BwT3.A0F = hashSet;
        c26uA01.A2O(bxo);
        if (z2) {
            int i5 = 0;
            ImmutableList.Builder builder = ImmutableList.builder();
            for (EmojiSet emojiSet : list) {
                Resources resourcesA09 = AbstractC165607oQ.A09(c44101wk);
                Drawable drawable = resourcesA09.getDrawable(emojiSet.A01);
                if (drawable == null) {
                    throw AnonymousClass001.A0O();
                }
                String strA0k = AbstractC93744aC.A0k(resourcesA09, emojiSet.A00);
                CYN cyn = new CYN();
                cyn.A02 = strA0k;
                cyn.A01 = drawable;
                cyn.A00 = i5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                DSW dsw = new DSW();
                dsw.A00 = cyn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) dsw);
                i5++;
            }
            c120725mb = new C120725mb(c57162hE, null, EnumC44251wz.A04, null, migColorScheme, EnumC120715ma.A03, new DSV(iArr, c52082Sn, 1), C1C4.A01(builder), -1, true, false, false);
        } else {
            c120725mb = null;
        }
        C26T c26tA0X = AbstractC165607oQ.A0X(c26uA01, c120725mb);
        int size2 = list.size();
        int[] iArr2 = new int[size2];
        for (int i6 = 1; i6 < size2; i6++) {
            int i7 = i6 - 1;
            iArr2[i6] = iArr2[i7] + ((EmojiSet) list.get(i7)).A03.A01.size() + 1;
        }
        if (!Arrays.equals(iArr, iArr2)) {
            c23201Ayt.A02 = iArr2;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC165627oS.A0W(iArr2, 0), "updateState:EmojiPickerComponent.onUpdateSectionOffsets");
            }
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        if (c1gb != null) {
            c26uA012.A2P(c1gb);
        }
        c26uA012.A2P(c26tA0X);
        c26uA012.A0q(100.0f);
        return c26uA012.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25578Bys();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25578Bys c25578Bys = (C25578Bys) abstractC64162vT;
        List list = this.A0D;
        C18O.A1N(c41681s6, 0, list);
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 1; i < size; i++) {
            int i2 = i - 1;
            iArr[i] = iArr[i2] + ((EmojiSet) list.get(i2)).A03.A01.size() + 1;
        }
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        C52082Sn c52082Sn = new C52082Sn();
        C23201Ayt c23201Ayt = new C23201Ayt();
        c23201Ayt.A00 = c41681s6;
        c23201Ayt.A01 = c57162hEA0Q;
        c23201Ayt.A02 = iArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25578Bys.A03 = iArr;
        c25578Bys.A00 = c57162hEA0Q;
        c25578Bys.A01 = c52082Sn;
        c25578Bys.A02 = c23201Ayt;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0C, this.A08, this.A05, this.A0A, this.A0D, this.A01, Boolean.valueOf(this.A0E), Boolean.valueOf(this.A0F), this.A03, Boolean.valueOf(this.A0G), this.A02, this.A07, this.A0B, this.A06, Boolean.valueOf(this.A0H), Integer.valueOf(this.A00), this.A04, this.A09};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25481BxJ c25481BxJ = (C25481BxJ) super.makeShallowCopy();
        c25481BxJ.A02 = AbstractC93754aD.A0R(c25481BxJ.A02);
        return c25481BxJ;
    }
}
