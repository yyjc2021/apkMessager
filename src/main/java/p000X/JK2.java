package p000X;

import android.view.animation.Interpolator;

/* loaded from: classes8.dex */
public abstract class JK2 {
    public static final AbstractC51872Rq A00;
    public static final AbstractC51872Rq A01;
    public static final AbstractC51872Rq A02;
    public static final AbstractC51872Rq A03;
    public static final InterfaceC89594Fw A04;
    public static final InterfaceC89594Fw A05;

    static {
        int iA00 = JCN.A00(C0RG.A0N);
        Interpolator interpolator = EnumC39907Iwq.A06.value;
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C2S0 c2s0 = new C2S0(interpolator, iA00);
        A04 = c2s0;
        C2S0 c2s02 = new C2S0(EnumC39907Iwq.A07.value, JCN.A00(C0RG.A0Y));
        A05 = c2s02;
        EnumC51922Rv enumC51922Rv2 = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv2, "FDSContextualMessageTransitionKey");
        AnonymousClass488 anonymousClass488 = C2IU.A03;
        c51932RwA00.A03(anonymousClass488);
        c51932RwA00.A02 = c2s02;
        c51932RwA00.A02(0.95f);
        AnonymousClass488 anonymousClass4882 = C2IU.A00;
        c51932RwA00.A03(anonymousClass4882);
        c51932RwA00.A02 = c2s02;
        c51932RwA00.A02(0.0f);
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02("FDSContextualMessageRootTransitionKey");
        AnonymousClass488 anonymousClass4883 = C2IU.A01;
        c51932RwA02.A03(anonymousClass4883);
        A00 = AbstractC22357AkI.A0K(c51932RwA00, c51932RwA02);
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv2, "FDSContextualMessageTransitionKey");
        c51932RwA002.A03(anonymousClass488);
        c51932RwA002.A02 = c2s0;
        c51932RwA002.A01(0.95f);
        c51932RwA002.A03(anonymousClass4882);
        c51932RwA002.A02 = c2s0;
        c51932RwA002.A01(0.0f);
        C51932Rw c51932RwA022 = AbstractC51872Rq.A02("FDSContextualMessageRootTransitionKey");
        c51932RwA022.A03(anonymousClass4883);
        A01 = AbstractC22357AkI.A0K(c51932RwA002, c51932RwA022);
        int iA002 = JCN.A00(C0RG.A0u);
        C51932Rw c51932RwA003 = AbstractC51872Rq.A00(enumC51922Rv2, "FDSContextualMessageTransitionKey");
        c51932RwA003.A03(anonymousClass488);
        EnumC39907Iwq enumC39907Iwq = EnumC39907Iwq.A0B;
        Interpolator interpolator2 = enumC39907Iwq.value;
        AbstractC36436HSr.A1E(interpolator2, c51932RwA003, iA002);
        c51932RwA003.A02(0.95f);
        c51932RwA003.A03(anonymousClass4882);
        AbstractC36436HSr.A1E(interpolator2, c51932RwA003, iA002);
        c51932RwA003.A02(0.0f);
        C51932Rw c51932RwA023 = AbstractC51872Rq.A02("FDSContextualMessageRootTransitionKey");
        c51932RwA023.A03(anonymousClass4883);
        AbstractC36436HSr.A1E(enumC39907Iwq.value, c51932RwA023, iA002);
        c51932RwA023.A02(0.0f);
        A02 = new C179638cR(AbstractC22357AkI.A0K(c51932RwA003, c51932RwA023), iA002);
        int iA003 = JCN.A00(C0RG.A0j);
        C51932Rw c51932RwA004 = AbstractC51872Rq.A00(enumC51922Rv2, "FDSContextualMessageTransitionKey");
        c51932RwA004.A03(anonymousClass488);
        EnumC39907Iwq enumC39907Iwq2 = EnumC39907Iwq.A0A;
        Interpolator interpolator3 = enumC39907Iwq2.value;
        AbstractC36436HSr.A1E(interpolator3, c51932RwA004, iA003);
        c51932RwA004.A01(0.95f);
        c51932RwA004.A03(anonymousClass4882);
        AbstractC36436HSr.A1E(interpolator3, c51932RwA004, iA003);
        c51932RwA004.A01(0.0f);
        C51932Rw c51932RwA024 = AbstractC51872Rq.A02("FDSContextualMessageRootTransitionKey");
        c51932RwA024.A03(anonymousClass4883);
        AbstractC36436HSr.A1E(enumC39907Iwq2.value, c51932RwA024, iA002);
        A03 = new C179638cR(AbstractC22357AkI.A0K(c51932RwA004, c51932RwA024), iA003);
    }
}
