package p000X;

import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.EDo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30218EDo implements InterfaceC36340HOp {
    public final /* synthetic */ FriendsTabFragment A00;

    public C30218EDo(FriendsTabFragment friendsTabFragment) {
        this.A00 = friendsTabFragment;
    }

    @Override // p000X.InterfaceC36340HOp
    public void CCL() {
        C18N.A14(this.A00.A18).execute(new Runnable() { // from class: X.H9l
            public static final String __redex_internal_original_name = "FriendsTabFragment$15$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                FriendsTabFragment friendsTabFragment = this.A00.A00;
                if (friendsTabFragment.mDetached) {
                    return;
                }
                C34216GCy c34216GCy = (C34216GCy) friendsTabFragment.A0r.get();
                ECI.A1M(c34216GCy.A02);
                if ("contacts".equals(c34216GCy.A00)) {
                    C273418w.A0C(c34216GCy.A04).markerEnd(5505121, (short) 3);
                    ScheduledFuture scheduledFuture = c34216GCy.A01;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        c34216GCy.A01 = null;
                    }
                }
            }
        });
    }

    @Override // p000X.InterfaceC36340HOp
    public void CQY(final EDU edu) {
        C18N.A14(this.A00.A18).execute(new Runnable() { // from class: X.EED
            public static final String __redex_internal_original_name = "FriendsTabFragment$15$$ExternalSyntheticLambda1";

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                C30218EDo c30218EDo = this.A00;
                EDU edu2 = edu;
                if (edu2.B14() != EDW.A04) {
                    AnonymousClass644 anonymousClass644B13 = edu2.B13();
                    if (anonymousClass644B13 == null) {
                        anonymousClass644B13 = AnonymousClass644.A02;
                    }
                    ImmutableList immutableList = anonymousClass644B13.A00.A00;
                    int size = immutableList == null ? 0 : immutableList.size();
                    int i = 0;
                    if (immutableList != null) {
                        int size2 = immutableList.size();
                        int i2 = 0;
                        while (i < size2) {
                            if (((MontageBucketPreview) immutableList.get(i)).A0B) {
                                i2++;
                            }
                            i++;
                        }
                        i = i2;
                    }
                    ((AnonymousClass643) c30218EDo.A00.A0C.get()).A04(size, i);
                }
                FriendsTabFragment friendsTabFragment = c30218EDo.A00;
                if (friendsTabFragment.mDetached) {
                    return;
                }
                C34216GCy c34216GCy = (C34216GCy) friendsTabFragment.A0r.get();
                ECI.A1M(c34216GCy.A02);
                if ("contacts".equals(c34216GCy.A00)) {
                    C273418w.A0C(c34216GCy.A04).markerPoint(5505121, AbstractC10760Rg.A0Z("contacts", "_data_loaded"));
                }
                friendsTabFragment.A0O = edu2;
                FriendsTabFragment.A06(friendsTabFragment);
            }
        });
    }
}
