package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.customization.repository.MetaAiCustomizationRepository;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.voicecard.conversationstarters.impl.data.MetaAiConversationStartersRepository;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27963DGl implements ViewModelProvider.Factory {
    public Context A00;
    public InterfaceC30131E9r A01;
    public AnonymousClass473 A02;
    public C22606AoP A03;
    public MetaAILoggingParams A04;
    public C27479Cvo A05;
    public InterfaceC09530Lf A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function3 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23154Ay6.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Context context = this.A00;
        AnonymousClass473 anonymousClass473 = this.A02;
        InterfaceC30131E9r interfaceC30131E9r = this.A01;
        InterfaceC09530Lf interfaceC09530Lf = this.A06;
        Function0 function0 = this.A08;
        Function0 function02 = this.A07;
        Function0 function03 = this.A0A;
        Function0 function04 = this.A0C;
        Function0 function05 = this.A0B;
        Function0 function06 = this.A09;
        Function0 function07 = this.A0D;
        Function3 function3 = this.A0E;
        C27479Cvo c27479Cvo = this.A05;
        boolean z = this.A0J;
        boolean z2 = this.A0G;
        boolean z3 = this.A0I;
        boolean z4 = this.A0K;
        boolean z5 = this.A0F;
        MetaAILoggingParams metaAILoggingParams = this.A04;
        boolean z6 = this.A0L;
        boolean z7 = this.A0H;
        C22606AoP c22606AoP = this.A03;
        long j = C23154Ay6.A0k;
        C18P.A1I(context, anonymousClass473);
        CT6 ct6 = new CT6();
        ct6.A00 = context;
        ct6.A01 = anonymousClass473;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MetaAiConversationStartersRepository metaAiConversationStartersRepositoryA00 = AbstractC40520JHn.A00(context, anonymousClass473);
        Object objA00 = ((G90) AbstractC29061Hl.A06(anonymousClass473, 101226)).A00(C26092CRl.class, new C43763Kkl(32, context, anonymousClass473));
        C24750yX.A0C(objA00);
        C26092CRl c26092CRl = (C26092CRl) objA00;
        Object objA002 = ((G90) AbstractC29061Hl.A06(anonymousClass473, 101226)).A00(MetaAiCustomizationRepository.class, new C43751KkZ(29, context, anonymousClass473));
        C24750yX.A0C(objA002);
        MetaAiCustomizationRepository metaAiCustomizationRepository = (MetaAiCustomizationRepository) objA002;
        AbstractC22363AkO.A0u(3, interfaceC30131E9r, interfaceC09530Lf, function0, function02);
        AbstractC22362AkN.A1U(function03, function04, function05);
        AbstractC93764aE.A15(function06, function07, function3);
        C24750yX.A0G(c22606AoP, 22);
        C24750yX.A0G(metaAiConversationStartersRepositoryA00, 24);
        C24750yX.A0G(c26092CRl, 25);
        C24750yX.A0G(metaAiCustomizationRepository, 26);
        C23154Ay6 c23154Ay6 = new C23154Ay6();
        c23154Ay6.A00 = context;
        c23154Ay6.A06 = anonymousClass473;
        c23154Ay6.A02 = interfaceC30131E9r;
        c23154Ay6.A0H = interfaceC09530Lf;
        c23154Ay6.A0J = function0;
        c23154Ay6.A0I = function02;
        c23154Ay6.A0L = function03;
        c23154Ay6.A0N = function04;
        c23154Ay6.A0M = function05;
        c23154Ay6.A0K = function06;
        c23154Ay6.A0O = function07;
        c23154Ay6.A0P = function3;
        c23154Ay6.A0F = c27479Cvo;
        c23154Ay6.A0c = z;
        c23154Ay6.A0Z = z2;
        c23154Ay6.A0b = z3;
        c23154Ay6.A0e = z4;
        c23154Ay6.A0Y = z5;
        c23154Ay6.A0C = metaAILoggingParams;
        c23154Ay6.A0a = z7;
        c23154Ay6.A07 = ct6;
        c23154Ay6.A0E = metaAiConversationStartersRepositoryA00;
        c23154Ay6.A0D = c26092CRl;
        c23154Ay6.A09 = metaAiCustomizationRepository;
        c23154Ay6.A0B = JHN.A00(anonymousClass473, null);
        C0VW c0vwA10 = AbstractC22352AkD.A10(c22606AoP);
        c23154Ay6.A0V = c0vwA10;
        c23154Ay6.A0X = c0vwA10;
        C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 0, 0);
        c23154Ay6.A0T = c07370AoA00;
        c23154Ay6.A0S = c07370AoA00;
        J9K j9k = new J9K();
        j9k.A00 = 0.0f;
        j9k.A01 = 0.0f;
        C0VW c0vwA11 = AbstractC22355AkG.A11(j9k);
        c23154Ay6.A0U = c0vwA11;
        c23154Ay6.A0W = c0vwA11;
        c23154Ay6.A0d = true;
        c23154Ay6.A0A = new C27478Cvn();
        c23154Ay6.A01 = C273318u.A00(66216);
        c23154Ay6.A08 = new C27477Cvm(c23154Ay6);
        c23154Ay6.A0f = true;
        c23154Ay6.A0g = true;
        c23154Ay6.A0i = z6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23154Ay6;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }
}
