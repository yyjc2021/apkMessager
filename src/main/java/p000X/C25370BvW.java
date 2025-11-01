package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.BvW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25370BvW extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;
    public C89744Gn A03;
    public C52052Sj A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44603KzN A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C120755me A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 6)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A09;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C25370BvW() {
        super("MigSegmentedControlRecycler");
        this.A0B = true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        AbstractC882949k abstractC882949k;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1560631762) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            int i2 = ((C27036Cnm) obj).A00;
            int iA01 = AnonymousClass001.A01(c89744Gn.A03[0]);
            C25571Byl c25571Byl = (C25571Byl) AbstractC165617oR.A0K(c41681s6);
            C52082Sn c52082Sn = c25571Byl.A01;
            AnonymousClass671 anonymousClass671 = c25571Byl.A02;
            AbstractC22360AkL.A1O(c52082Sn, anonymousClass671);
            if (iA01 != i2) {
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC165627oS.A0W(Integer.valueOf(i2), 0), "updateState:MigSegmentedControlRecycler.updateSelectedTabState");
                }
                RecyclerView recyclerViewA02 = c52082Sn.A02();
                if (recyclerViewA02 != null && (abstractC882949k = recyclerViewA02.A0K) != null && !recyclerViewA02.A0c) {
                    ((C4O7) anonymousClass671).A00 = i2;
                    abstractC882949k.A11(anonymousClass671);
                }
                C1GB c1gb = c41681s6.A02;
                if (c1gb != null && (c89744Gn2 = ((C25370BvW) c1gb).A03) != null) {
                    C27036Cnm c27036Cnm = new C27036Cnm();
                    c27036Cnm.A00 = i2;
                    c89744Gn2.A00(c27036Cnm);
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25571Byl c25571Byl = (C25571Byl) AbstractC165617oR.A0K(c41681s6);
        List list = this.A0A;
        List list2 = this.A09;
        C120755me c120755me = this.A07;
        InterfaceC44603KzN interfaceC44603KzN = this.A05;
        int i = this.A02;
        int i2 = this.A01;
        MigColorScheme migColorScheme = this.A06;
        int i3 = this.A00;
        String str = this.A08;
        boolean z = this.A0B;
        int i4 = c25571Byl.A00;
        C52082Sn c52082Sn = c25571Byl.A01;
        C24750yX.A0G(list, 1);
        AbstractC93764aE.A0k(2, list2, c120755me, interfaceC44603KzN);
        C24750yX.A0G(migColorScheme, 7);
        boolean z2 = interfaceC44603KzN.B95().A02.A0E;
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        AbstractC22352AkD.A1I(c41681s6);
        C25604BzI c25604BzI = new C25604BzI();
        ImmutableList.Builder builder = ImmutableList.builder();
        int size = list.size();
        int i5 = i / 2;
        for (int i6 = 0; i6 < size; i6++) {
            boolean zA1O = AnonymousClass001.A1O(i6);
            boolean zA1P = AnonymousClass001.A1P(i6, size - 1);
            int i7 = i5;
            if (zA1O) {
                i7 = i2;
            }
            int i8 = i5;
            if (zA1P) {
                i8 = i2;
            }
            EAM eam = (EAM) list.get(i6);
            boolean zA1P2 = AnonymousClass001.A1P(i6, i4);
            C24750yX.A0G(eam, 1);
            C120865mp c120865mp = new C120865mp();
            c120865mp.A04 = zA1P2;
            c120865mp.A00 = i7;
            c120865mp.A01 = i8;
            c120865mp.A03 = eam;
            c120865mp.A02 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c120865mp);
        }
        c25604BzI.A01 = C1C4.A01(builder);
        if (i4 != i3) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int size2 = list.size();
            int i9 = 0;
            while (i9 < size2) {
                arrayListA0t.add(i9 == i3 ? ((EAM) list.get(i9)).Cq5(fbUserSessionA09, c120755me, false) : i9 == i4 ? ((EAM) list.get(i9)).Cq5(fbUserSessionA09, c120755me, true) : list2.get(i9));
                i9++;
            }
            list2 = arrayListA0t;
        }
        c25604BzI.A02 = list2;
        c25604BzI.A00 = c41681s6.A0G(C25370BvW.class, "MigSegmentedControlRecycler", AnonymousClass001.A1Z(i4), 1560631762);
        c25604BzI.A03 = z;
        c2SdA05.A2W(c25604BzI);
        c2SdA05.A2a(true);
        c2SdA05.A2Y(interfaceC44603KzN);
        c2SdA05.A2X(c52082Sn);
        c2SdA05.A01.A03 = 2;
        c2SdA05.A0Y(z2 ? 0.0f : 1.0f);
        c2SdA05.A0a(48.0f);
        c2SdA05.A29(str);
        c2SdA05.A0U(z ? 1.0f : 0.34f);
        anonymousClass273A00.A2P(c2SdA05.A2N());
        anonymousClass273A00.A2U();
        anonymousClass273A00.A0T();
        if (z2) {
            anonymousClass273A00.A2V();
        }
        return anonymousClass273A00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25571Byl();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        AbstractC882949k abstractC882949k;
        if (c52052Sj.A02 == -1676137196) {
            C41681s6 c41681s6 = c52052Sj.A00;
            int i = ((C27036Cnm) obj).A00;
            int i2 = ((C25571Byl) AbstractC165617oR.A0K(c41681s6)).A00;
            C52082Sn c52082Sn = ((C25571Byl) AbstractC165617oR.A0K(c41681s6)).A01;
            AnonymousClass671 anonymousClass671 = ((C25571Byl) AbstractC165617oR.A0K(c41681s6)).A02;
            AbstractC22360AkL.A1O(c52082Sn, anonymousClass671);
            if (i2 != i) {
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22360AkL.A0S(Integer.valueOf(i)), "updateState:MigSegmentedControlRecycler.updateSelectedTabState");
                }
                RecyclerView recyclerViewA02 = c52082Sn.A02();
                if (recyclerViewA02 != null && (abstractC882949k = recyclerViewA02.A0K) != null && !recyclerViewA02.A0c) {
                    ((C4O7) anonymousClass671).A00 = i;
                    abstractC882949k.A11(anonymousClass671);
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A04;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25571Byl c25571Byl = (C25571Byl) abstractC64162vT;
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        Integer numValueOf = Integer.valueOf(i);
        C52082Sn c52082Sn = new C52082Sn();
        AnonymousClass671 anonymousClass671 = new AnonymousClass671(C41681s6.A00(c41681s6));
        anonymousClass671.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (numValueOf != null) {
            c25571Byl.A00 = numValueOf.intValue();
        }
        c25571Byl.A01 = c52082Sn;
        c25571Byl.A02 = anonymousClass671;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, Boolean.valueOf(this.A0B), Integer.valueOf(this.A00), this.A09, this.A05, Integer.valueOf(this.A01), this.A08, this.A07, Integer.valueOf(this.A02), this.A0A};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
