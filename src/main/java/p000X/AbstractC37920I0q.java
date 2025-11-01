package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.I0q, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37920I0q extends AbstractC37931I1b {
    public EnumC39919Ix2 A00;
    public EnumC39913Iww A01;
    public C40158J2x A02;
    public C89744Gn A03;
    public String A04;
    public boolean A05;
    public CharSequence A06;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        C41681s6 c41681s6 = super.A04;
        I1N i1nA00 = AbstractC40391JCi.A00(c41681s6);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, "FDSInternalPillButton");
        anonymousClass273A01.A2Q(C28u.FLEX_START);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A1o(this.A01.alignSelf);
        anonymousClass273A01.A2V();
        C40158J2x c40158J2x = this.A02;
        EnumC39919Ix2 enumC39919Ix2 = this.A00;
        boolean zA1S = AnonymousClass001.A1S(this.A04);
        AbstractC88894Cm abstractC88894CmACd = null;
        C0NH c0nhA06 = C273418w.A06(A0R().A02);
        CallerContext callerContext = c40334JAd.A00;
        if (callerContext == null) {
            callerContext = CallerContext.A08;
            C24750yX.A0D(callerContext);
        }
        AbstractC88894Cm abstractC88894CmACd2 = null;
        if (c40158J2x != null) {
            InterfaceC44609KzT interfaceC44609KzT = c40158J2x.A01;
            if (interfaceC44609KzT != null) {
                int i = zA1S ? c40158J2x.A00 : 0;
                try {
                    interfaceC44609KzT.Bi7(AnonymousClass277.START, i);
                } catch (NullPointerException unused) {
                    if (c0nhA06 != null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Null error exception when assigning margin: ");
                        sbA0k.append(i);
                        c0nhA06.DBR("FDSInternalPillButton_marginIsNullLeftAddOn", AnonymousClass001.A0Z(callerContext, ". Caller Context: ", sbA0k));
                    }
                }
            }
            if (interfaceC44609KzT instanceof I1R) {
                I13 i13 = (I13) interfaceC44609KzT;
                i13.A0v(enumC39919Ix2.iconTextColor);
                abstractC88894CmACd2 = i13.ACd(c40334JAd);
            } else if (interfaceC44609KzT != null) {
                abstractC88894CmACd2 = interfaceC44609KzT.ACd(c40334JAd);
            }
        }
        anonymousClass273A01.A2O(abstractC88894CmACd2);
        if (this.A04 != null) {
            I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
            String str = this.A04;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            i14A08.A06 = str;
            C41921Jrm c41921JrmA09 = AbstractC42040JuP.A09(i14A08, EnumC40022Iym.A0B);
            c41921JrmA09.A01 = 1;
            c41921JrmA09.A04(c40334JAd.A00(this.A00.iconTextColor));
            AbstractC42040JuP.A0O(i14A08, c41921JrmA09);
            i14A08.A0s(AnonymousClass277.HORIZONTAL, 6.0f);
            AbstractC37931I1b.A02(i14A08).A1B(2);
            abstractC88894CmACd = i14A08.ACd(c40334JAd);
        }
        anonymousClass273A01.A2O(abstractC88894CmACd);
        C41731sB c41731sB = super.A05;
        EnumC39919Ix2 enumC39919Ix22 = this.A00;
        C62O c62oA0T = AbstractC22353AkE.A0T();
        c62oA0T.setShape(0);
        c62oA0T.setCornerRadius(c41731sB.A01(18.0f));
        c62oA0T.setColor(c40334JAd.A00(enumC39919Ix22.backgroundColor));
        anonymousClass273A01.A1Q(c62oA0T);
        anonymousClass273A01.A10(6.0f);
        anonymousClass273A01.A0h(36.0f);
        anonymousClass273A01.A0c(36.0f);
        anonymousClass273A01.A0a(36.0f);
        anonymousClass273A01.A0L();
        anonymousClass273A01.A0Y(this.A01.flexGrow);
        ((AbstractC37926I0w) i1nA00).A04 = anonymousClass273A01;
        i1nA00.A06 = this.A03;
        CharSequence charSequence = this.A06;
        if (charSequence == null) {
            charSequence = this.A04;
        }
        i1nA00.A08 = charSequence;
        AbstractC42040JuP.A0M(i1nA00);
        i1nA00.A09 = "android.widget.Button";
        i1nA00.A0B = this.A05;
        return i1nA00.A0r();
    }

    @Override // p000X.AbstractC37931I1b
    public void A0k(CharSequence charSequence) {
        this.A06 = charSequence;
        super.A0k(charSequence);
    }
}
