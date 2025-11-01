package p000X;

import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

@Deprecated(message = "Use MetaAIIntentFragment instead and FoaFragment")
/* renamed from: X.Isn */
/* loaded from: classes8.dex */
public abstract class AbstractC39659Isn extends AbstractC41978Jt9 {
    public static boolean A01;
    public static final JV4 A02 = new JV4();
    public InterfaceC44495Kxc A00;

    public C41781JnR A0G() {
        if (this instanceof C39658Ism) {
            C39658Ism c39658Ism = (C39658Ism) this;
            C49952O5p c49952O5p = new C49952O5p(1.0f, false);
            EnumC36980HgU enumC36980HgU = EnumC36980HgU.A03;
            Integer num = C0RG.A0N;
            CdsBottomSheetDimmingBehaviour.FixedAlpha fixedAlpha = new CdsBottomSheetDimmingBehaviour.FixedAlpha();
            fixedAlpha.A00 = 0.5f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new C41781JnR(enumC36980HgU, null, C42031JuB.A01() ? AbstractC40517JHk.A00(((AbstractC41978Jt9) c39658Ism).A00, EnumC40033Iyx.A1i) : null, null, fixedAlpha, c49952O5p, c39658Ism.A00, num, AbstractC36435HSq.A1N(c39658Ism, 45), 48, true, C42031JuB.A01(), false);
        }
        C39657Isl c39657Isl = (C39657Isl) this;
        OYW c49952O5p2 = c39657Isl.A01.A03 ? LE0.A00 : new C49952O5p(1.0f, false);
        EnumC36980HgU enumC36980HgU2 = EnumC36980HgU.A03;
        Integer num2 = C0RG.A0N;
        CdsBottomSheetDimmingBehaviour.FixedAlpha fixedAlpha2 = new CdsBottomSheetDimmingBehaviour.FixedAlpha();
        fixedAlpha2.A00 = 0.5f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C41781JnR(enumC36980HgU2, null, null, null, fixedAlpha2, c49952O5p2, c39657Isl.A00, num2, null, 48, true, false, false);
    }
}
