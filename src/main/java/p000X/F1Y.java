package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F1Y extends EW8 {
    public static final String __redex_internal_original_name = "MontageViewMorePageFrament";
    public View A00;
    public FbUserSession A01;
    public C0M4 A02;
    public LithoView A03;
    public MontageViewerFragment A04;
    public MontageViewerControlsContainer A05;
    public MontageProgressIndicatorView A06;
    public final C0M4 A09 = C271918d.A00(16396);
    public final C0M4 A08 = AbstractC93744aC.A0H();
    public final C0M4 A0B = new C27801Bb(this, 68048);
    public final C0M4 A0A = C271918d.A00(69455);
    public final C0M4 A0C = C271918d.A00(100821);
    public final C0M4 A07 = C271818c.A00(16424);

    public static void A01(Uri uri, F1Y f1y, ImmutableList.Builder builder, ImmutableList.Builder builder2, int i) {
        LithoView lithoView = f1y.A03;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            C32024Exk c32024Exk = new C32024Exk();
            C31830Eu5 c31830Eu5 = new C31830Eu5(c32024Exk, c41681s6, 0, 0);
            c31830Eu5.A03 = new String[]{"bucketSize", "clickListener", "fbUserSession", "imageUri", "userKeyList", "userNameList"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(6);
            c31830Eu5.A02 = bitSetA1D;
            c31830Eu5.A01 = c32024Exk;
            c31830Eu5.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession = f1y.A01;
            Preconditions.checkNotNull(fbUserSession);
            C32024Exk c32024Exk2 = c31830Eu5.A01;
            c32024Exk2.A02 = fbUserSession;
            BitSet bitSet = c31830Eu5.A02;
            bitSet.set(2);
            c32024Exk2.A01 = uri;
            bitSet.set(3);
            c32024Exk2.A00 = i;
            bitSet.set(0);
            c31830Eu5.A01.A05 = builder.build();
            c31830Eu5.A02.set(5);
            ImmutableList immutableListBuild = builder2.build();
            C32024Exk c32024Exk3 = c31830Eu5.A01;
            c32024Exk3.A04 = immutableListBuild;
            BitSet bitSet2 = c31830Eu5.A02;
            bitSet2.set(4);
            c32024Exk3.A03 = f1y.A04;
            bitSet2.set(1);
            AbstractC88894Cm.A05(bitSet2, c31830Eu5.A03, 6);
            c31830Eu5.A0D();
            lithoView.A11(c31830Eu5.A01);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        this.A01 = fbUserSessionA09;
        this.A02 = AbstractC93734aB.A0L(fbUserSessionA09, 65658);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A1h(ImmutableList immutableList) {
        if (immutableList.isEmpty()) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iMin = Math.min(3, immutableList.size());
        for (int i = 0; i < iMin; i++) {
            arrayListA0t.add(String.valueOf(((MontageBucketPreview) immutableList.get(i)).A03.A00));
        }
        if (getContext() != null) {
            Executor executor = (Executor) C272118f.A01(16427);
            C56392fW c56392fW = (C56392fW) ECG.A0t(this.A02);
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                builder.add((Object) Long.valueOf(AnonymousClass001.A0h(it)));
            }
            c56392fW.A04(new GmQ(immutableList, this, 2), builder.build(), executor);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1118904508);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e045d);
        C0DX.A08(1383288404, iA02);
        return viewA0C;
    }

    @Override // p000X.EW8, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        F1Y f1y;
        super.onViewCreated(view, bundle);
        MontageViewerFragment montageViewerFragment = this.A04;
        if (montageViewerFragment == null || (f1y = montageViewerFragment.A0H) == null) {
            return;
        }
        f1y.A1h(montageViewerFragment.A1c.build());
    }
}
