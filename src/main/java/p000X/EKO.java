package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.forked.viewer.model.StoryBucketLaunchConfig;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class EKO extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C30281EGj A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EKQ A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33828FwT A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27501CwE A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC143056mU A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EH0 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36408HRi A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33194FlV A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EKN A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33195FlW A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    public EKO() {
        super("StoryViewerFeedbackOverlayComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A00;
        C30281EGj c30281EGj = this.A01;
        EH0 eh0 = this.A06;
        InterfaceC36408HRi interfaceC36408HRi = this.A07;
        C27501CwE c27501CwE = this.A04;
        C33828FwT c33828FwT = this.A03;
        EKN ekn = this.A09;
        C33194FlV c33194FlV = this.A08;
        C33195FlW c33195FlW = this.A0A;
        boolean z = this.A0B;
        EKQ ekq = this.A02;
        EnumC143056mU enumC143056mU = this.A05;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A0u(3, fbUserSession, c30281EGj, eh0, interfaceC36408HRi);
        AbstractC22360AkL.A1Q(c27501CwE, c33828FwT);
        AbstractC93764aE.A15(ekn, c33194FlV, c33195FlW);
        AbstractC165617oR.A1X(ekq, 14, enumC143056mU);
        ImmutableList immutableListAoa = interfaceC36408HRi.Aoa();
        if (immutableListAoa == null) {
            return null;
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        AbstractC165617oR.A1A(c26uA00);
        if (interfaceC36408HRi.Aoa() != null && !interfaceC36408HRi.Aoa().isEmpty()) {
            IFC ifc = new IFC(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2), 0);
            StoryBucketLaunchConfig storyBucketLaunchConfig = (StoryBucketLaunchConfig) c30281EGj.A01(StoryBucketLaunchConfig.class);
            C4GG c4ggA0e = C18N.A0e(immutableListAoa);
            while (c4ggA0e.hasNext()) {
                EJK ejk = (EJK) c4ggA0e.next();
                EKS eks = new EKS(c41681s6, new EKR());
                EKR ekr = eks.A01;
                ekr.A00 = fbUserSession;
                BitSet bitSet = eks.A02;
                bitSet.set(4);
                ekr.A03 = c30281EGj;
                bitSet.set(12);
                ekr.A08 = eh0;
                bitSet.set(1);
                ekr.A0D = storyBucketLaunchConfig.A02;
                bitSet.set(6);
                String str = storyBucketLaunchConfig.A04;
                if (str == null) {
                    str = "";
                }
                ekr.A0E = str;
                bitSet.set(13);
                ekr.A09 = interfaceC36408HRi;
                bitSet.set(10);
                ekr.A0B = ekn;
                bitSet.set(3);
                ekr.A01 = ejk;
                bitSet.set(11);
                ekr.A06 = c27501CwE;
                bitSet.set(0);
                ekr.A0A = c33194FlV;
                bitSet.set(7);
                ekr.A0C = c33195FlW;
                bitSet.set(2);
                ekr.A05 = ekq;
                bitSet.set(9);
                ekr.A02 = ifc;
                ekr.A04 = (C30317EHx) c30281EGj.A01(C30317EHx.class);
                bitSet.set(5);
                ekr.A07 = enumC143056mU;
                bitSet.set(8);
                c26uA00.A2O(eks);
            }
        }
        EKU eku = new EKU(c41681s6, new EKT());
        EKT ekt = eku.A01;
        ekt.A00 = fbUserSession;
        BitSet bitSet2 = eku.A02;
        bitSet2.set(0);
        ekt.A02 = z;
        ekt.A01 = c33828FwT;
        bitSet2.set(2);
        bitSet2.set(1);
        c26uA00.A2O(eku);
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A06, this.A0A, this.A09, this.A00, C18N.A0g(), this.A05, this.A08, this.A03, this.A02, Boolean.valueOf(this.A0B), this.A07, this.A01};
    }
}
