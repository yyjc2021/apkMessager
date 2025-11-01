package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwU */
/* loaded from: classes6.dex */
public final class C25430BwU extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Fragment A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A07;
    public C89744Gn A08;
    public C89744Gn A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C146426sY A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22548AnS A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C70H A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC163967lM A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function1 A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0J;

    public C25430BwU() {
        super("StickersViewPagerComponent");
        this.A01 = -1;
        this.A02 = C01892.fb_ic_plus_outline_24;
        this.A03 = C01892.fb_ic_face_happy_filled_24;
    }

    public static C24052BYz A05(C41681s6 c41681s6) {
        C25430BwU c25430BwU = new C25430BwU();
        C24052BYz c24052BYz = new C24052BYz(c25430BwU, c41681s6, 0, 0);
        c24052BYz.A03 = new String[]{"fbUserSession", "stickerLayout"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24052BYz.A02 = bitSetA1D;
        c24052BYz.A01 = c25430BwU;
        c24052BYz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24052BYz;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0175  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 93413553:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                int i = ((C27076CoT) obj).A00;
                C24750yX.A0G(c41681s6, 0);
                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -892020616, "view_pager_key");
                if (eventTrigger != null) {
                    C27076CoT c27076CoT = new C27076CoT();
                    c27076CoT.A00 = i;
                    AbstractC22352AkD.A1J(eventTrigger, c27076CoT);
                    return null;
                }
                return null;
            case 212701001:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                int i2 = ((C27076CoT) obj).A00;
                C24750yX.A0G(c41681s62, 0);
                C52052Sj eventTrigger2 = C1GB.getEventTrigger(c41681s62, 73593826, "view_pager_key");
                if (eventTrigger2 != null) {
                    C27076CoT c27076CoT2 = new C27076CoT();
                    c27076CoT2.A00 = i2;
                    AbstractC22352AkD.A1J(eventTrigger2, c27076CoT2);
                }
                C1GB c1gb = c41681s62.A02;
                if (c1gb != null && (c89744Gn3 = ((C25430BwU) c1gb).A08) != null) {
                    C155047Lz c155047Lz = new C155047Lz();
                    c155047Lz.A00 = i2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C170877yM.A00(c89744Gn3, c155047Lz);
                    return null;
                }
                return null;
            case 239582340:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s63 = c1gf.A00;
                AbstractC22426AlQ abstractC22426AlQ = (AbstractC22426AlQ) ((C27075CoS) obj).A00;
                C25430BwU c25430BwU = (C25430BwU) c4aq;
                FbUserSession fbUserSession = c25430BwU.A07;
                C70H c70h = c25430BwU.A0C;
                InterfaceC22548AnS interfaceC22548AnS = c25430BwU.A0B;
                Function1 function1 = c25430BwU.A0F;
                boolean z2 = c25430BwU.A0I;
                AbstractC89334Eq abstractC89334Eq = c25430BwU.A06;
                Fragment fragment = c25430BwU.A05;
                C146426sY c146426sY = c25430BwU.A0A;
                View view = c25430BwU.A04;
                boolean z3 = c25430BwU.A0J;
                boolean z4 = c25430BwU.A0H;
                InterfaceC163967lM interfaceC163967lM = c25430BwU.A0D;
                boolean zA0Q = C24750yX.A0Q(0, c41681s63, fbUserSession);
                C24750yX.A0G(c70h, 2);
                boolean z5 = abstractC22426AlQ instanceof C25842CGk;
                if (!z5 && !(abstractC22426AlQ instanceof C25841CGj) && !(abstractC22426AlQ instanceof C147676ud)) {
                    if (!(abstractC22426AlQ instanceof C25844CGm) || z4) {
                        C26u c26uA01 = C26D.A01(c41681s63, null, 0);
                        c26uA01.A0K();
                        c26uA01.A0T();
                        C26T c26t = c26uA01.A00;
                        C1GB c1gb2 = c41681s63.A02;
                        if (c1gb2 == null || (c89744Gn2 = ((C25430BwU) c1gb2).A09) == null) {
                            return c26t;
                        }
                        C27075CoS c27075CoS = new C27075CoS();
                        c27075CoS.A00 = abstractC22426AlQ;
                        Object objA00 = c89744Gn2.A00(c27075CoS);
                        return objA00 == null ? c26t : objA00;
                    }
                    C25844CGm c25844CGm = (C25844CGm) abstractC22426AlQ;
                    String str = c70h.A04;
                    String str2 = c70h.A03;
                    C1GB c1gb3 = c41681s63.A02;
                    C89744Gn c89744Gn4 = c1gb3 == null ? null : ((C25430BwU) c1gb3).A08;
                    C59F c59f = new C59F();
                    c59f.A01 = 2;
                    C59H c59hACS = c59f.ACS();
                    C24750yX.A0G(c25844CGm, 4);
                    C24710BkB c24710BkB = new C24710BkB();
                    c24710BkB.A01 = fbUserSession;
                    c24710BkB.A06 = str;
                    c24710BkB.A05 = str2;
                    c24710BkB.A04 = c25844CGm;
                    c24710BkB.A03 = c59hACS;
                    c24710BkB.A00 = 8;
                    c24710BkB.A02 = c89744Gn4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c24710BkB;
                }
                C25355BvH c25355BvH = new C25355BvH();
                C24032BYf c24032BYf = new C24032BYf(c25355BvH, c41681s63, 0, 0);
                String[] strArr = {"fbUserSession", "recentStickerTabTextColor", "stickerTab"};
                c24032BYf.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                c24032BYf.A02 = bitSetA1D;
                c24032BYf.A01 = c25355BvH;
                c24032BYf.A00 = c41681s63;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25355BvH.A04 = fbUserSession;
                bitSetA1D.set(0);
                c25355BvH.A0A = abstractC22426AlQ;
                bitSetA1D.set(2);
                c25355BvH.A0B = Boolean.valueOf(z3);
                c25355BvH.A03 = abstractC89334Eq;
                c25355BvH.A02 = fragment;
                c25355BvH.A01 = view;
                c25355BvH.A06 = c146426sY;
                c25355BvH.A07 = interfaceC22548AnS;
                C1GB c1gb4 = c41681s63.A02;
                c25355BvH.A05 = c1gb4 == null ? null : ((C25430BwU) c1gb4).A08;
                c25355BvH.A00 = -9473418;
                bitSetA1D.set(zA0Q ? 1 : 0);
                c25355BvH.A0C = function1;
                boolean z6 = abstractC22426AlQ.A08;
                c25355BvH.A0D = z6;
                if (z6) {
                    z = z2;
                }
                c25355BvH.A0E = z;
                c25355BvH.A08 = z5 ? COR.A08 : abstractC22426AlQ instanceof C25841CGj ? COR.A09 : COR.A06;
                c25355BvH.A09 = interfaceC163967lM;
                AbstractC88894Cm.A05(bitSetA1D, strArr, 3);
                c24032BYf.A0D();
                C25355BvH c25355BvH2 = c24032BYf.A01;
                C24750yX.A0F(c25355BvH2);
                return c25355BvH2;
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                AbstractC22426AlQ abstractC22426AlQ2 = (AbstractC22426AlQ) c2qd.A01;
                AbstractC22426AlQ abstractC22426AlQ3 = (AbstractC22426AlQ) c2qd.A00;
                C18P.A1I(abstractC22426AlQ2, abstractC22426AlQ3);
                return Boolean.valueOf(C24750yX.areEqual(abstractC22426AlQ2.A05, abstractC22426AlQ3.A05));
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A07;
        C70H c70h = this.A0C;
        InterfaceC22548AnS interfaceC22548AnS = this.A0B;
        Integer num = this.A0E;
        int i = this.A02;
        int i2 = this.A03;
        int i3 = this.A00;
        int i4 = this.A01;
        boolean z = this.A0G;
        String strA0O = c41681s6.A0O();
        CY3 cy3 = new CY3();
        cy3.A00 = strA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC44603KzN interfaceC44603KzNACS = (InterfaceC44603KzN) c41681s6.A0N(cy3, strA0O, 0);
        if (interfaceC44603KzNACS == null) {
            C2SW c2sw = new C2SW();
            c2sw.A01 = 0;
            c2sw.A02 = Integer.MAX_VALUE;
            interfaceC44603KzNACS = c2sw.ACS();
            c41681s6.A0U(cy3, interfaceC44603KzNACS, strA0O, 0);
        }
        int iA04 = AbstractC93754aD.A04(fbUserSession, c70h, 1);
        if (c70h.A08) {
            C26u c26uA00 = C26D.A00(c41681s6);
            c26uA00.A0q(100.0f);
            c26uA00.A0K();
            c26uA00.A2U();
            c26uA00.A2V();
            C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
            c1071951tA05.A2O();
            c1071951tA05.A1K(2132344938);
            c1071951tA05.A1A(2132344938);
            c1071951tA05.A2P(-7829368);
            c26uA00.A2O(c1071951tA05);
            return c26uA00.A00;
        }
        ImmutableList immutableList = c70h.A02;
        if (immutableList == null) {
            throw AnonymousClass001.A0O();
        }
        int i5 = c70h.A00;
        int i6 = c70h.A01;
        BZ2 bz2A06 = C25500Bxc.A06(c41681s6);
        bz2A06.A0q(100.0f);
        bz2A06.A0K();
        bz2A06.A29("view_pager_key");
        C25500Bxc c25500Bxc = bz2A06.A01;
        c25500Bxc.A00 = i5;
        c25500Bxc.A08 = immutableList;
        bz2A06.A02.set(0);
        C25501Bxd c25501Bxd = new C25501Bxd();
        C24033BYg c24033BYg = new C24033BYg(c25501Bxd, c41681s6, 0, 0);
        c24033BYg.A03 = new String[]{"fbUserSession", "selectedIndex", "selectedTabBgColor", "stickerStoreIconHeightPercent", "stickerStoreIconRes", "stickerTabErrorIconRes", "stickerTabs"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        c24033BYg.A02 = bitSetA1D;
        c24033BYg.A01 = c25501Bxd;
        c24033BYg.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25501Bxd.A07 = fbUserSession;
        bitSetA1D.set(0);
        c25501Bxd.A0D = num;
        c24033BYg.A29("view_pager_key");
        C25501Bxd c25501Bxd2 = c24033BYg.A01;
        c25501Bxd2.A0B = interfaceC22548AnS;
        c25501Bxd2.A02 = i5;
        c24033BYg.A02.set(1);
        c25501Bxd2.A01 = i3;
        int iA03 = i4 == -1 ? AbstractC22353AkE.A03(c41681s6.A0C, EnumC41571rt.A0K) : 0;
        C25501Bxd c25501Bxd3 = c24033BYg.A01;
        c25501Bxd3.A03 = iA03;
        BitSet bitSet = c24033BYg.A02;
        bitSet.set(iA04);
        c25501Bxd3.A0C = immutableList;
        bitSet.set(6);
        c25501Bxd3.A05 = i2;
        bitSet.set(5);
        c25501Bxd3.A00 = 100.0f;
        bitSet.set(3);
        c25501Bxd3.A04 = i;
        bitSet.set(4);
        c25501Bxd3.A06 = i6;
        C89744Gn c89744GnA0E = c41681s6.A0E(C25430BwU.class, "StickersViewPagerComponent", 93413553);
        C25501Bxd c25501Bxd4 = c24033BYg.A01;
        c25501Bxd4.A09 = c89744GnA0E;
        C1GB c1gb = c41681s6.A02;
        c25501Bxd4.A08 = c1gb == null ? null : ((C25430BwU) c1gb).A08;
        c25501Bxd4.A0E = z;
        AbstractC88894Cm.A05(c24033BYg.A02, c24033BYg.A03, 7);
        C25501Bxd c25501Bxd5 = c24033BYg.A01;
        C52052Sj c52052SjNewEventTrigger = c25501Bxd5.A0A;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(c24033BYg.A00, c25501Bxd5, 73593826);
        }
        c24033BYg.A01.A0A = c52052SjNewEventTrigger;
        c24033BYg.A0D();
        bz2A06.A01.A01 = AbstractC165627oS.A0U(c24033BYg.A01);
        bz2A06.A01.A04 = c41681s6.A0D(C25430BwU.class, "StickersViewPagerComponent", 239582340);
        bz2A06.A01.A03 = c41681s6.A0D(C25430BwU.class, "StickersViewPagerComponent", 947264300);
        C89744Gn c89744GnA0E2 = c41681s6.A0E(C25430BwU.class, "StickersViewPagerComponent", 212701001);
        C25500Bxc c25500Bxc2 = bz2A06.A01;
        c25500Bxc2.A05 = c89744GnA0E2;
        c25500Bxc2.A09 = true;
        c25500Bxc2.A07 = interfaceC44603KzNACS;
        C25500Bxc c25500BxcA2N = bz2A06.A2N();
        C24750yX.A0C(c25500BxcA2N);
        return c25500BxcA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0B, Boolean.valueOf(this.A0G), this.A07, this.A05, this.A0E, Boolean.valueOf(this.A0H), this.A0F, -9473418, this.A06, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Boolean.valueOf(this.A0I), this.A0C, this.A0A, this.A0D, Float.valueOf(100.0f), Integer.valueOf(this.A02), Integer.valueOf(this.A03), Boolean.valueOf(this.A0J), this.A04};
    }
}
