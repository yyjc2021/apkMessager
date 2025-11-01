package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import kotlin.jvm.functions.Function0;

/* renamed from: X.7oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165867oq extends C0RQ implements Function0 {
    public final /* synthetic */ C0K4 $actionDrawerMenuFactory;
    public final /* synthetic */ C0K4 $actionDrawerNoticeEligibility;
    public final /* synthetic */ InterfaceC22133AgJ $customLongPressEligibilityRule;
    public final /* synthetic */ boolean $enableContextMenu;
    public final /* synthetic */ boolean $isHostedInBottomSheet;
    public final /* synthetic */ boolean $isReactionKeyboardFixEnabled;
    public final /* synthetic */ boolean $isSmoothKeyboardEnabled;
    public final /* synthetic */ C0K4 $loggingHelper;
    public final /* synthetic */ C0K4 $reactionsSender;
    public final /* synthetic */ C0K4 $showCustomReactionIconHandler;
    public final /* synthetic */ int $surfaceContainerId;
    public final /* synthetic */ C140626hx $this_reactionsFeature;
    public final /* synthetic */ C0K4 $threadViewActionsController;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C165867oq(InterfaceC22133AgJ interfaceC22133AgJ, C140626hx c140626hx, C0K4 c0k4, C0K4 c0k42, C0K4 c0k43, C0K4 c0k44, C0K4 c0k45, C0K4 c0k46, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        super(0);
        this.$this_reactionsFeature = c140626hx;
        this.$customLongPressEligibilityRule = interfaceC22133AgJ;
        this.$reactionsSender = c0k4;
        this.$actionDrawerMenuFactory = c0k42;
        this.$enableContextMenu = z;
        this.$actionDrawerNoticeEligibility = c0k43;
        this.$showCustomReactionIconHandler = c0k44;
        this.$isReactionKeyboardFixEnabled = z2;
        this.$surfaceContainerId = i;
        this.$threadViewActionsController = c0k45;
        this.$loggingHelper = c0k46;
        this.$isHostedInBottomSheet = z3;
        this.$isSmoothKeyboardEnabled = z4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C167057re c167057re = (C167057re) C273318u.A05(this.$this_reactionsFeature.AZ5(), 67095);
        C4IH c4ih = (C4IH) C272118f.A01(67605);
        C169457vz c169457vz = (C169457vz) AbstractC272018e.A05(68588);
        C169467w0 c169467w0 = (C169467w0) C273318u.A05(this.$this_reactionsFeature.AZ5(), 67008);
        AbstractC272018e.A05(68997);
        C140626hx c140626hx = this.$this_reactionsFeature;
        C144636p9 c144636p9 = new C144636p9(c140626hx.AZ5(), c140626hx.Ao4(), C144626p8.A00);
        Integer num = C0RG.A0N;
        C140626hx c140626hx2 = this.$this_reactionsFeature;
        FbUserSession fbUserSessionAo4 = c140626hx2.Ao4();
        Integer numA0S = ThreadKey.A0S(c140626hx2.BIw());
        C24750yX.A0C(numA0S);
        C167077rg c167077rg = new C167077rg(interfaceC17960lN, new C169477w1(this.$customLongPressEligibilityRule), num, c4ih.A02(fbUserSessionAo4, numA0S));
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322894905363969L);
        InterfaceC22130AgG interfaceC22130AgG = (InterfaceC22130AgG) this.$reactionsSender.getValue();
        C140626hx c140626hx3 = this.$this_reactionsFeature;
        C143536nK c143536nKB96 = c140626hx3.B96();
        InterfaceC90084Ig interfaceC90084IgAr1 = c140626hx3.Ar1();
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx3.Af7();
        C47E c47eBEi = c140626hx3.BEi();
        C167107rj c167107rj = new C167107rj(interfaceC22348Ak9Af7, (InterfaceC22033AeV) this.$actionDrawerMenuFactory.getValue(), (InterfaceC22133AgJ) this.$actionDrawerNoticeEligibility.getValue(), this.$enableContextMenu);
        C169547w8 c169547w8 = (C169547w8) this.$showCustomReactionIconHandler.getValue();
        int i = this.$isReactionKeyboardFixEnabled ? this.$surfaceContainerId : 0;
        C4H5 c4h5Adn = this.$this_reactionsFeature.Adn();
        C0K4 c0k4 = this.$threadViewActionsController;
        C145006pl c145006pl = c0k4 != null ? (C145006pl) c0k4.getValue() : null;
        InterfaceC22284Aj4 interfaceC22284Aj4 = (InterfaceC22284Aj4) this.$loggingHelper.getValue();
        ThreadKey threadKeyBIw = this.$this_reactionsFeature.BIw();
        return new C167127rl(threadKeyBIw, c167107rj, interfaceC22130AgG, c4h5Adn, c47eBEi, new C7p1(C165847oo.A00, C7w9.A00, C169557wA.A00), interfaceC22284Aj4, c169547w8, c167057re, interfaceC22348Ak9Af7, c167077rg, c143536nKB96, c169457vz, c169467w0, c145006pl, interfaceC90084IgAr1, c144636p9, i, threadKeyBIw.A15() || (zAc4 && threadKeyBIw.A1R()), this.$isHostedInBottomSheet, this.$isSmoothKeyboardEnabled);
    }
}
