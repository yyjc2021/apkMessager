package com.facebook.messaging.reels.unreadviewer.viewmodel;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.reels.dal.ReelsRecapReceiverFetcher;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Fetched;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Pending;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class UnreadReelsViewerViewModel extends ViewModel {
    public FbUserSession A00;
    public C273418w A01;

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0066, code lost:
    
        r3 = (com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Pending) r3;
        r10 = r3.A04;
        r11 = r3.A03;
        r7 = new com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Fetched(r3.A00, r3.A01, r10, r11, null, r3.A02);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ae  */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Fetched] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Context context, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        ?? unreadReelModel$ReceiverFetch$Fetched;
        List<UnreadReelModel> list2 = list;
        if (C28995Dkl.A00(2, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 2);
            }
        }
        Object objA01 = c28995Dkl.A02;
        ?? A1R = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            ReelsRecapReceiverFetcher reelsRecapReceiverFetcher = (ReelsRecapReceiverFetcher) C273418w.A0D(this.A01);
            FbUserSession fbUserSession = this.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list2) {
                if (obj instanceof UnreadReelModel$ReceiverFetch$Pending) {
                    arrayListA0t.add(obj);
                }
            }
            c28995Dkl.A01 = list2;
            c28995Dkl.A00 = 1;
            objA01 = reelsRecapReceiverFetcher.A01(context, fbUserSession, arrayListA0t, c28995Dkl);
            if (objA01 != A1R) {
            }
            return A1R;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        list2 = (List) c28995Dkl.A01;
        C0AX.A01(objA01);
        List list3 = (List) objA01;
        A1R = AnonymousClass177.A1R(list2);
        for (UnreadReelModel unreadReelModel : list2) {
            if (unreadReelModel instanceof UnreadReelModel$ReceiverFetch$Pending) {
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    unreadReelModel$ReceiverFetch$Fetched = it.next();
                    if (C24750yX.areEqual(((UnreadReelModel$ReceiverFetch$Fetched) unreadReelModel$ReceiverFetch$Fetched).A00, ((UnreadReelModel$ReceiverFetch$Pending) unreadReelModel).A03)) {
                        if (unreadReelModel$ReceiverFetch$Fetched == 0) {
                            break;
                        }
                    }
                }
                unreadReelModel = unreadReelModel$ReceiverFetch$Fetched;
            }
            A1R.add(unreadReelModel);
        }
        return A1R;
    }
}
