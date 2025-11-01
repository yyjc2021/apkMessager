package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class GmQ implements InterfaceC88814Cc {

    /* renamed from: $t */
    public final int f1871$t;
    public final Object A00;
    public final Object A01;

    public GmQ(Object obj, Object obj2, int i) {
        this.f1871$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0148  */
    @Override // p000X.InterfaceC88814Cc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CBv(Object obj) {
        Uri uri;
        UserKey userKey;
        MontageCard montageCardA0s;
        ImmutableList<MontageBucketInfo> immutableList = (ImmutableList) obj;
        if (2 - this.f1871$t != 0) {
            C24750yX.A0G(immutableList, 0);
            AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
            C35191Gmc c35191Gmc = (C35191Gmc) this.A01;
            C6GH c6gh = (C6GH) c35191Gmc.A01.get();
            C24750yX.A0G(c35191Gmc.A00, 0);
            HashMap mapA0w = AnonymousClass001.A0w();
            for (MontageBucketInfo montageBucketInfo : immutableList) {
                ImmutableList immutableList2 = montageBucketInfo.A02;
                C24750yX.A0C(immutableList2);
                mapA0w.put(montageBucketInfo, c6gh.A0F(immutableList2));
            }
            abstractC62992t9.set(mapA0w);
            return;
        }
        F1Y f1y = (F1Y) this.A00;
        int size = ((AbstractCollection) this.A01).size();
        if (immutableList.isEmpty()) {
            return;
        }
        ImmutableList immutableList3 = ((MontageBucketInfo) immutableList.get(0)).A02;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = immutableList3.iterator();
        while (it.hasNext()) {
            MontageCard montageCard = (MontageCard) it.next();
            if (!((C6GH) f1y.A0B.get()).A0I(montageCard) && !EIF.A01(montageCard.A0J)) {
                builderA0x.add((Object) montageCard);
            }
        }
        ImmutableList immutableListBuild = builderA0x.build();
        if (!immutableListBuild.isEmpty()) {
            C4GG it2 = immutableListBuild.iterator();
            while (true) {
                if (it2.hasNext()) {
                    montageCardA0s = (MontageCard) it2.next();
                    if (montageCardA0s.A0R) {
                        break;
                    }
                } else {
                    montageCardA0s = ECF.A0s(immutableListBuild, 0);
                    if (montageCardA0s == null) {
                    }
                }
            }
            int iOrdinal = montageCardA0s.A07.ordinal();
            if (iOrdinal != 0) {
                uri = (iOrdinal != 2 || montageCardA0s.A01().isEmpty() || ECF.A0j(montageCardA0s.A01(), 0).A08.A0A == null) ? Uri.EMPTY : ECF.A0j(montageCardA0s.A01(), 0).A08.A0A;
            } else {
                C64M c64m = (C64M) f1y.A0A.get();
                FbUserSession fbUserSession = f1y.A01;
                Preconditions.checkNotNull(fbUserSession);
                uri = ((ImageAttachmentData) c64m.A01(fbUserSession, montageCardA0s).get(0)).A06.A02;
            }
        }
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        C4GG it3 = immutableList.iterator();
        while (it3.hasNext()) {
            ImmutableList immutableList4 = ((MontageBucketInfo) it3.next()).A02;
            if (!immutableList4.isEmpty() && immutableList4.get(0) != 0 && ECF.A0s(immutableList4, 0).A0A != null && ECF.A0s(immutableList4, 0).A0A.A04 != null && ECF.A0s(immutableList4, 0).A0A.A04.A02 != null) {
                builderA0x2.add((Object) ECF.A0s(immutableList4, 0).A0A.A04.A02);
            }
        }
        ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
        C4GG it4 = immutableList.iterator();
        while (it4.hasNext()) {
            ImmutableList immutableList5 = ((MontageBucketInfo) it4.next()).A02;
            if (!immutableList5.isEmpty() && ECF.A0s(immutableList5, 0).A08 != null && (userKey = ECF.A0s(immutableList5, 0).A08.A01) != null) {
                builderA0x3.add((Object) userKey);
            }
        }
        if (f1y.A03 != null) {
            C0M4 c0m4 = f1y.A07;
            if (ECF.A0M(c0m4).A0A()) {
                F1Y.A01(uri, f1y, builderA0x2, builderA0x3, size);
            } else {
                ECF.A0M(c0m4).A06(new RunnableC36106HEw(uri, f1y, builderA0x2, builderA0x3, size));
            }
        }
    }
}
