package p000X;

import android.view.View;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class EHA implements HQP {
    public final /* synthetic */ MontageViewerFragment A00;

    public EHA(MontageViewerFragment montageViewerFragment) {
        this.A00 = montageViewerFragment;
    }

    @Override // p000X.HQP
    public void BtA() {
        MontageViewerFragment.A0U(this.A00);
    }

    @Override // p000X.HQP
    public void C22(double d) {
        MontageBucket montageBucket;
        MontageViewerFragment montageViewerFragment = this.A00;
        C30294EGz c30294EGz = montageViewerFragment.A0E;
        if (c30294EGz != null && montageViewerFragment.A06 != null && (montageBucket = c30294EGz.A03) != null && montageBucket.A02 != null && C18N.A1X(C1CO.A03(), 72343673219852416L)) {
            UserKey userKey = montageViewerFragment.A0E.A03.A02;
            montageViewerFragment.mShowsDialog = false;
            MontageViewerFragment.A0g(montageViewerFragment, false);
            MontageViewerFragment.A0Z(montageViewerFragment, userKey);
            return;
        }
        ECG.A1J(montageViewerFragment, C0RG.A0u);
        View view = montageViewerFragment.mView;
        if (view != null) {
            EGO ego = montageViewerFragment.A0R;
            Preconditions.checkNotNull(ECF.A0K(montageViewerFragment));
            float height = view.getHeight();
            C113475Ty c113475Ty = ego.A0F;
            if (ego.A07 == C0RG.A00) {
                d = -d;
            }
            c113475Ty.A08(d);
            c113475Ty.A06(ego.A0E.getTranslationY());
            c113475Ty.A07(height);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HQP
    public void CVt() {
        C30294EGz c30294EGz;
        ImmutableList immutableList;
        MontageBucketPreview montageBucketPreview;
        MontageViewerFragment montageViewerFragment = this.A00;
        C30213EDi c30213EDi = montageViewerFragment.A0C;
        if (c30213EDi != null && (c30294EGz = montageViewerFragment.A0E) != null) {
            MontageBucket montageBucket = c30294EGz.A03;
            if (montageBucket != null) {
                long j = montageBucket.A01.A00;
                if (j > 0) {
                    FriendsTabFragment friendsTabFragment = c30213EDi.A00;
                    AnonymousClass644 anonymousClass644B13 = friendsTabFragment.A0O.B13();
                    Preconditions.checkNotNull(anonymousClass644B13);
                    ImmutableList immutableListCopyOf = anonymousClass644B13.A00.A00;
                    HashMap mapA0w = AnonymousClass001.A0w();
                    int size = immutableListCopyOf.size();
                    for (int i = 0; i < size; i++) {
                        MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) immutableListCopyOf.get(i);
                        mapA0w.put(montageBucketPreview2.A06, montageBucketPreview2);
                    }
                    boolean zIsEmpty = friendsTabFragment.A0Z.isEmpty();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if (zIsEmpty) {
                        AnonymousClass644 anonymousClass644B132 = friendsTabFragment.A0O.B13();
                        Preconditions.checkNotNull(anonymousClass644B132);
                        ImmutableList immutableList2 = anonymousClass644B132.A00.A00;
                        int size2 = immutableList2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            arrayListA0t.add(((MontageBucketPreview) immutableList2.get(i2)).A06);
                        }
                        friendsTabFragment.A0Z = arrayListA0t;
                    } else {
                        int size3 = immutableListCopyOf.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            MontageBucketPreview montageBucketPreview3 = (MontageBucketPreview) immutableListCopyOf.get(i3);
                            if (montageBucketPreview3.A0D) {
                                arrayListA0t.add(montageBucketPreview3);
                            }
                        }
                        int size4 = friendsTabFragment.A0Z.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            Object obj = friendsTabFragment.A0Z.get(i4);
                            if (mapA0w.containsKey(obj) && (montageBucketPreview = (MontageBucketPreview) mapA0w.get(obj)) != null && !montageBucketPreview.A0D) {
                                arrayListA0t.add(montageBucketPreview);
                            }
                        }
                        immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                    }
                    int i5 = 0;
                    while (true) {
                        if (i5 >= immutableListCopyOf.size()) {
                            i5 = -1;
                            break;
                        } else if (((MontageBucketPreview) immutableListCopyOf.get(i5)).A03.A00 == j) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    if (i5 != friendsTabFragment.A00) {
                        FriendsTabFragment.A06(friendsTabFragment);
                    }
                }
            }
            MontageBucket montageBucket2 = montageViewerFragment.A0E.A03;
            if (montageBucket2 != null && (immutableList = montageBucket2.A03) != null) {
                int i6 = montageBucket2.A00;
                while (true) {
                    i6++;
                    if (i6 >= immutableList.size()) {
                        break;
                    }
                    if (immutableList.get(i6) != 0) {
                        MontageCard montageCardA0s = ECF.A0s(immutableList, i6);
                        if (montageCardA0s.A0R) {
                            C30213EDi c30213EDi2 = montageViewerFragment.A0C;
                            long j2 = montageViewerFragment.A0E.A03.A01.A00;
                            FriendsTabFragment friendsTabFragment2 = c30213EDi2.A00;
                            friendsTabFragment2.A1F.put(Long.valueOf(j2), montageCardA0s);
                            FriendsTabFragment.A06(friendsTabFragment2);
                            break;
                        }
                    }
                }
            }
        }
        MontageViewerFragment.A0U(montageViewerFragment);
    }
}
