package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IS7 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsData A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40985JaF A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JVD A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsPostclickRenderState A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public IS7() {
        super("InboxAdsImageCarouselComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IH1 ih1;
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        MigColorScheme migColorScheme = this.A05;
        C40985JaF c40985JaF = this.A02;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A04;
        boolean z = this.A06;
        JVD jvd = this.A03;
        BZA bzaA05 = C25406Bw6.A05(c41681s6);
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        int i = 0;
        while (true) {
            ImmutableList immutableListA07 = inboxAdsData.A07();
            if (i >= immutableListA07.size()) {
                bzaA05.A2P(anonymousClass273A0S);
                return bzaA05.A2N();
            }
            float f = 16.0f;
            if (((InboxAdsMediaInfo) immutableListA07.get(i)).A00().contains(EnumC121855oT.A03)) {
                IVK ivk = new IVK();
                C38324IGz c38324IGz = new C38324IGz(ivk, c41681s6, 0, 0);
                c38324IGz.A03 = new String[]{"clickListener", "colorScheme", "fbUserSession", "mediaInfo"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                c38324IGz.A02 = bitSetA1D;
                c38324IGz.A01 = ivk;
                c38324IGz.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ivk.A01 = fbUserSession;
                bitSetA1D.set(2);
                InboxAdsMediaInfo inboxAdsMediaInfo = (InboxAdsMediaInfo) immutableListA07.get(i);
                IVK ivk2 = c38324IGz.A01;
                ivk2.A02 = inboxAdsMediaInfo;
                c38324IGz.A02.set(3);
                ivk2.A00 = i;
                EnumC26001CMv enumC26001CMvA00 = EnumC26001CMv.A00(i, immutableListA07.size());
                IVK ivk3 = c38324IGz.A01;
                ivk3.A03 = enumC26001CMvA00;
                ivk3.A06 = migColorScheme;
                BitSet bitSet = c38324IGz.A02;
                bitSet.set(1);
                ivk3.A04 = c40985JaF;
                bitSet.set(0);
                ivk3.A07 = z;
                ivk3.A05 = jvd;
                ih1 = c38324IGz;
            } else {
                IH1 ih1A07 = C38696IVl.A07(c41681s6);
                ih1A07.A01.A01 = fbUserSession;
                ih1A07.A02.set(2);
                InboxAdsMediaInfo inboxAdsMediaInfo2 = (InboxAdsMediaInfo) immutableListA07.get(i);
                C38696IVl c38696IVl = ih1A07.A01;
                c38696IVl.A02 = inboxAdsMediaInfo2;
                ih1A07.A02.set(3);
                c38696IVl.A00 = i;
                EnumC26001CMv enumC26001CMvA002 = EnumC26001CMv.A00(i, immutableListA07.size());
                C38696IVl c38696IVl2 = ih1A07.A01;
                c38696IVl2.A03 = enumC26001CMvA002;
                c38696IVl2.A07 = migColorScheme;
                BitSet bitSet2 = ih1A07.A02;
                bitSet2.set(1);
                c38696IVl2.A04 = c40985JaF;
                bitSet2.set(0);
                c38696IVl2.A06 = inboxAdsPostclickRenderState;
                bitSet2.set(4);
                c38696IVl2.A08 = z;
                c38696IVl2.A05 = jvd;
                ih1 = ih1A07;
            }
            ih1.A1s(AnonymousClass277.LEFT, i == 0 ? 16.0f : 2.0f);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
            if (i != ECF.A06(immutableListA07)) {
                f = 2.0f;
            }
            ih1.A1s(anonymousClass277, f);
            ih1.A0p(252.0f);
            ih1.A0K();
            anonymousClass273A0S.A2O(ih1);
            i++;
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A05, this.A01, this.A00, this.A04, this.A03, Boolean.valueOf(this.A06)};
    }
}
