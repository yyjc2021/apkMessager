package p000X;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dxa */
/* loaded from: classes6.dex */
public final class C29741Dxa extends C0RQ implements Function1 {
    public final /* synthetic */ InterfaceC22548AnS $boltTheme;
    public final /* synthetic */ C4H5 $composerEventEnqueuer;
    public final /* synthetic */ boolean $isGeneratedStickerEnabled;
    public final /* synthetic */ Function1 $onCutoutStickerCreationEntryPointClicked;
    public final /* synthetic */ AbstractC89334Eq $onScrollListener;
    public final /* synthetic */ boolean $shouldEnableGeneratedStickerNewEntryPoint;
    public final /* synthetic */ boolean $shouldJoinAiAndCutoutEntrypoints;
    public final /* synthetic */ C71M this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29741Dxa(AbstractC89334Eq abstractC89334Eq, InterfaceC22548AnS interfaceC22548AnS, C4H5 c4h5, C71M c71m, Function1 function1, boolean z, boolean z2, boolean z3) {
        super(1);
        this.this$0 = c71m;
        this.$onScrollListener = abstractC89334Eq;
        this.$boltTheme = interfaceC22548AnS;
        this.$composerEventEnqueuer = c4h5;
        this.$isGeneratedStickerEnabled = z;
        this.$shouldJoinAiAndCutoutEntrypoints = z2;
        this.$onCutoutStickerCreationEntryPointClicked = function1;
        this.$shouldEnableGeneratedStickerNewEntryPoint = z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f9  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        float f;
        boolean z2;
        boolean z3;
        C27075CoS c27075CoS = (C27075CoS) obj;
        C24750yX.A0G(c27075CoS, 0);
        AbstractC22426AlQ abstractC22426AlQ = (AbstractC22426AlQ) c27075CoS.A00;
        if (abstractC22426AlQ != null) {
            if (abstractC22426AlQ instanceof C25843CGl) {
                C141166iz c141166iz = this.this$0.A0A;
                if (c141166iz != null) {
                    z3 = c141166iz.A00() ^ true;
                }
                C71M c71m = this.this$0;
                FbUserSession fbUserSession = c71m.A05;
                C0X0 childFragmentManager = c71m.A03.getChildFragmentManager();
                boolean z4 = ((C25843CGl) abstractC22426AlQ).A00;
                C71M c71m2 = this.this$0;
                return new IR9(c71m2.A00, c71m2.A01, null, null, childFragmentManager, null, fbUserSession, null, c71m2.A09, this.this$0.A0C, this.$boltTheme, C9Y7.A03, this.$composerEventEnqueuer, c71m2.A0D, null, C24750yX.A07(this.$onScrollListener), z3, z4, true);
            }
            if (abstractC22426AlQ instanceof C25844CGm) {
                C141166iz c141166iz2 = this.this$0.A0A;
                if (c141166iz2 != null) {
                    z = c141166iz2.A00() ^ true;
                }
                C71M c71m3 = this.this$0;
                FbUserSession fbUserSession2 = c71m3.A05;
                C25844CGm c25844CGm = (C25844CGm) abstractC22426AlQ;
                boolean z5 = c25844CGm.A02;
                InterfaceC30135E9v interfaceC30135E9v = c71m3.A0D;
                ColorStateList colorStateList = c71m3.A00;
                ColorStateList colorStateList2 = c71m3.A01;
                int i = 2132022435;
                if (this.$isGeneratedStickerEnabled) {
                    i = 2132018327;
                    f = 0.8f;
                } else {
                    f = 0.55f;
                }
                ThreadKey threadKey = c71m3.A09;
                List listA1E = AbstractC93734aB.A1E(new AbstractC89334Eq[]{this.$onScrollListener, c71m3.A04});
                C71M c71m4 = this.this$0;
                InterfaceC30112E8y interfaceC30112E8y = c71m4.A0G;
                InterfaceC30112E8y interfaceC30112E8y2 = this.$isGeneratedStickerEnabled ? c71m4.A0F : null;
                int iCsH = this.$boltTheme.CsH(C0RG.A0e);
                int iCsH2 = this.$boltTheme.CsH(C0RG.A0F);
                List list = c25844CGm.A01;
                List list2 = c25844CGm.A06;
                C71M c71m5 = this.this$0;
                InterfaceC163967lM interfaceC163967lM = c71m5.A0E;
                C146426sY c146426sY = c71m5.A0C;
                View view = c71m5.A02;
                Fragment fragment = c71m5.A03;
                boolean z6 = c71m5.A0I;
                boolean z7 = c71m5.A0H;
                boolean z8 = c25844CGm.A08;
                if (z8) {
                    z2 = this.$shouldJoinAiAndCutoutEntrypoints;
                }
                InterfaceC22548AnS interfaceC22548AnS = this.$boltTheme;
                C4H5 c4h5 = this.$composerEventEnqueuer;
                Function1 function1 = this.$onCutoutStickerCreationEntryPointClicked;
                Boolean boolValueOf = Boolean.valueOf(this.$isGeneratedStickerEnabled);
                boolean z9 = this.$shouldEnableGeneratedStickerNewEntryPoint;
                C24750yX.A0G(interfaceC22548AnS, 3);
                AbstractC165617oR.A1V(c4h5, 10, function1);
                C24861Bmc c24861Bmc = new C24861Bmc();
                c24861Bmc.A08 = fbUserSession2;
                c24861Bmc.A09 = threadKey;
                c24861Bmc.A0B = interfaceC22548AnS;
                c24861Bmc.A07 = fragment;
                c24861Bmc.A04 = colorStateList;
                c24861Bmc.A05 = colorStateList2;
                c24861Bmc.A01 = i;
                c24861Bmc.A00 = f;
                c24861Bmc.A0M = z5;
                c24861Bmc.A0C = c4h5;
                c24861Bmc.A0L = function1;
                c24861Bmc.A0J = listA1E;
                c24861Bmc.A0D = interfaceC30135E9v;
                c24861Bmc.A0G = interfaceC30112E8y;
                c24861Bmc.A0F = interfaceC30112E8y2;
                c24861Bmc.A0I = list;
                c24861Bmc.A02 = iCsH;
                c24861Bmc.A03 = iCsH2;
                c24861Bmc.A0K = list2;
                c24861Bmc.A0E = interfaceC163967lM;
                c24861Bmc.A0A = c146426sY;
                c24861Bmc.A06 = view;
                c24861Bmc.A0Q = z6;
                c24861Bmc.A0H = boolValueOf;
                c24861Bmc.A0P = z9;
                c24861Bmc.A0S = z;
                c24861Bmc.A0N = z7;
                c24861Bmc.A0O = z8;
                c24861Bmc.A0R = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24861Bmc;
            }
        }
        return null;
    }
}
