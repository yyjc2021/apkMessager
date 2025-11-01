package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.wellbeing.selfremediation.block.group.blockmember.BlockMemberFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.G8p */
/* loaded from: classes7.dex */
public final class C34138G8p {
    public final /* synthetic */ BlockMemberFragment A00;

    public C34138G8p(BlockMemberFragment blockMemberFragment) {
        this.A00 = blockMemberFragment;
    }

    public void A00(ImmutableList immutableList) {
        String str;
        BlockMemberFragment blockMemberFragment = this.A00;
        LithoView lithoView = blockMemberFragment.A02;
        if (lithoView != null) {
            FbUserSession fbUserSession = blockMemberFragment.A01;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                String string = blockMemberFragment.mShowsDialog ? blockMemberFragment.getString(BlockMemberFragment.A06(blockMemberFragment)) : null;
                MigColorScheme migColorScheme = blockMemberFragment.A07;
                if (migColorScheme != null) {
                    GwU gwUA00 = GwU.A00(blockMemberFragment, 32);
                    AbstractC89334Eq abstractC89334Eq = blockMemberFragment.A00;
                    C31935Ew1 c31935Ew1 = new C31935Ew1();
                    c31935Ew1.A01 = fbUserSession;
                    c31935Ew1.A05 = string;
                    c31935Ew1.A04 = immutableList;
                    c31935Ew1.A02 = migColorScheme;
                    c31935Ew1.A03 = gwUA00;
                    c31935Ew1.A00 = abstractC89334Eq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A10(c31935Ew1);
                    return;
                }
                str = "colorScheme";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
