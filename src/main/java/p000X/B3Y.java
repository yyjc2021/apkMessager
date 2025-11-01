package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3Y extends C62082rd {
    public static final String __redex_internal_original_name = "CommunityProfileFragment";
    public InterfaceC875145m A00;
    public LithoView A01;
    public Community A02;
    public MigColorScheme A03;
    public final C273418w A04 = AbstractC22354AkF.A0N();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -103340253);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A01 = lithoViewA0Q;
        C0DX.A08(902791862, iA05);
        return lithoViewA0Q;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00e3  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        String str = "community";
        Parcelable parcelable = requireArguments().getParcelable("community");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = (Community) parcelable;
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            this.A03 = AbstractC22362AkN.A0k(this);
            C27797D4s c27797D4s = new C27797D4s();
            Community community = this.A02;
            if (community != null) {
                ParcelableSecondaryData parcelableSecondaryDataA00 = C27797D4s.A00(community, c27797D4s);
                LithoView lithoView2 = this.A01;
                if (lithoView2 != null) {
                    C41681s6 c41681s6 = lithoView2.A0A;
                    C25352BvE c25352BvE = new C25352BvE();
                    BXE bxe = new BXE(c25352BvE, c41681s6, 0, 0);
                    str = "colorScheme";
                    bxe.A03 = new String[]{"colorScheme", "extraData", "fbUserSession", "fragmentManager", "lifecycleOwner", "profileBundle", "upListener", "user"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(8);
                    bxe.A02 = bitSetA1D;
                    bxe.A01 = c25352BvE;
                    bxe.A00 = c41681s6;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c25352BvE.A03 = fbUserSessionA0L;
                    bitSetA1D.set(2);
                    bxe.A01.A02 = getViewLifecycleOwner();
                    bxe.A02.set(4);
                    bxe.A01.A01 = getParentFragmentManager();
                    bxe.A02.set(3);
                    User user = (User) C273418w.A0D(this.A04);
                    C25352BvE c25352BvE2 = bxe.A01;
                    c25352BvE2.A06 = user;
                    BitSet bitSet = bxe.A02;
                    bitSet.set(7);
                    MigColorScheme migColorScheme = this.A03;
                    if (migColorScheme != null) {
                        c25352BvE2.A04 = migColorScheme;
                        bitSet.set(0);
                        Bundle bundleA0G = C18N.A0G();
                        C25352BvE c25352BvE3 = bxe.A01;
                        c25352BvE3.A00 = bundleA0G;
                        BitSet bitSet2 = bxe.A02;
                        bitSet2.set(5);
                        c25352BvE3.A07 = parcelableSecondaryDataA00;
                        bitSet2.set(1);
                        c25352BvE3.A05 = C28261DSh.A00(this, 63);
                        bitSet2.set(6);
                        AbstractC88894Cm.A05(bitSet2, bxe.A03, 8);
                        bxe.A0D();
                        C25352BvE c25352BvE4 = bxe.A01;
                        C24750yX.A0C(c25352BvE4);
                        lithoView.A11(c25352BvE4);
                        this.A00 = AbstractC44921yC.A00(view);
                        return;
                    }
                } else {
                    str = "lithoView";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
