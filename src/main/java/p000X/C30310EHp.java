package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.montage.viewer.seensheet.MontageViewerSeenFacePileView;
import com.facebook.messaging.montage.viewer.seensheet.MontageViewerSeenHeadsView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.EHp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30310EHp extends AbstractC30302EHh {
    public MontageCard A00;
    public final C0M4 A01;
    public final Context A02;
    public final FbUserSession A03;

    public C30310EHp(ViewGroup viewGroup, FbUserSession fbUserSession, C30300EHf c30300EHf, int i) {
        super(viewGroup, c30300EHf, i);
        this.A01 = ECG.A0D();
        this.A02 = viewGroup.getContext();
        this.A03 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0195 A[PHI: r6
      0x0195: PHI (r6v2 com.google.common.collect.ImmutableList) = 
      (r6v1 com.google.common.collect.ImmutableList)
      (r6v1 com.google.common.collect.ImmutableList)
      (r6v3 com.google.common.collect.ImmutableList)
     binds: [B:59:0x0161, B:61:0x0167, B:70:0x0194] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019d  */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.facebook.messaging.montage.viewer.seensheet.MontageViewerSeenHeadsView] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View, com.facebook.messaging.montage.viewer.seensheet.MontageViewerSeenFacePileView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00() {
        String str;
        ?? r2;
        MontageUser montageUser;
        MontageCard montageCard;
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        mapA0w.clear();
        mapA0w2.clear();
        arrayListA0t.clear();
        MontageCard montageCard2 = this.A00;
        if (montageCard2 != null) {
            for (Object obj : montageCard2.A04().keySet()) {
                long j = 0;
                for (MontageMessageReaction montageMessageReaction : this.A00.A04().AWR(obj)) {
                    long j2 = montageMessageReaction.A01;
                    if (j2 > j) {
                        mapA0w.put(obj, montageMessageReaction.A02);
                        mapA0w2.put(obj, Long.valueOf(j2));
                        j = j2;
                    }
                }
            }
        }
        C18N.A14(this.A01).execute(new LAS(arrayListA0t, mapA0w, mapA0w2));
        FbUserSession fbUserSession = this.A03;
        C30345EJc c30345EJc = (C30345EJc) C1C7.A04(fbUserSession, 98512);
        String str2 = null;
        if (c30345EJc == null || (montageCard = this.A00) == null || (str = montageCard.A0G) == null) {
            str = null;
        } else {
            c30345EJc.A00(montageCard.A03(), str);
            c30345EJc.A01(this.A00.A04(), str);
        }
        MontageCard montageCard3 = this.A00;
        if (montageCard3 != null && (montageUser = montageCard3.A08) != null) {
            str2 = montageUser.A01.f3830id;
        }
        View view = super.A00;
        Context context = this.A02;
        if (context == null || !(view instanceof MontageViewerSeenFacePileView)) {
            r2 = (MontageViewerSeenHeadsView) view;
            if (r2 == 0) {
                return;
            }
            if (montageCard3 != null) {
                ImmutableList immutableListA00 = montageCard3.A0D;
                C272118f.A01(98439);
                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(r2.getContext());
                if (C18N.A1X(C1CO.A05(fbUserSessionA0G), 72340842837448662L)) {
                    if (immutableListA00 != null) {
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        Iterator it = immutableListA00.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (!((MontageUser) next).A01.f3830id.equals(str2)) {
                                arrayListA0t2.add(next);
                            }
                        }
                        immutableListA00 = AbstractC07670Bu.A00(arrayListA0t2);
                        if (immutableListA00 != null) {
                            EKW ekw = r2.A05;
                            List listA00 = MontageViewerSeenHeadsView.A00(immutableListA00);
                            if (immutableListA00 != null) {
                            }
                            ekw.A0J(listA00, mapA0w, mapA0w2);
                        }
                    } else {
                        immutableListA00 = null;
                        EKW ekw2 = r2.A05;
                        List listA002 = MontageViewerSeenHeadsView.A00(immutableListA00);
                        if (immutableListA00 != null) {
                        }
                        ekw2.A0J(listA002, mapA0w, mapA0w2);
                    }
                } else if (immutableListA00 != null || immutableListA00.isEmpty()) {
                    EKW ekw22 = r2.A05;
                    List listA0022 = MontageViewerSeenHeadsView.A00(immutableListA00);
                    if (immutableListA00 != null) {
                        immutableListA00.size();
                    }
                    ekw22.A0J(listA0022, mapA0w, mapA0w2);
                } else {
                    C30347EJe c30347EJeA0n = r2.A00;
                    if (c30347EJeA0n == null) {
                        c30347EJeA0n = r2.A02.A0n(r2.A01.getContext(), fbUserSessionA0G);
                        r2.A00 = c30347EJeA0n;
                    }
                    if (c30347EJeA0n != null) {
                        c30347EJeA0n.A00 = new C30369EKb(r2, immutableListA00, mapA0w, mapA0w2);
                        c30347EJeA0n.A00(str, immutableListA00);
                    }
                }
            }
            if (context == null) {
                return;
            }
        } else {
            r2 = (MontageViewerSeenFacePileView) view;
            if (r2 == 0) {
                return;
            }
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(r2.getContext());
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66204);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            MontageCard montageCard4 = this.A00;
            if (montageCard4 == null) {
                return;
            }
            C4GG it2 = montageCard4.A0D.iterator();
            while (it2.hasNext()) {
                UserKey userKey = ((MontageUser) it2.next()).A01;
                if (userKey != null && !userKey.f3830id.equals(str2)) {
                    hashSetA0x.add(userKey);
                }
            }
            C22661ApN c22661ApN = new C22661ApN(fbUserSession, migColorScheme, str, str2, AnonymousClass001.A0v(hashSetA0x), arrayListA0t, this.A00.A0D);
            LithoView lithoView = r2.A00;
            lithoView.A10(AbstractC165607oQ.A0X(C26D.A01(c41681s6A0L, null, 0), c22661ApN));
            lithoView.setVisibility(hashSetA0x.isEmpty() ? 8 : 0);
        }
        r2.setContentDescription(context.getString(2132027397));
    }

    @Override // p000X.AbstractC30302EHh
    public void A06(MontageBucket montageBucket, EH0 eh0) {
        super.A06(montageBucket, eh0);
        MontageBucket montageBucket2 = super.A01;
        if (montageBucket2 == null || ECF.A0r(montageBucket2) == null) {
            return;
        }
        MontageCard montageCardA0r = ECF.A0r(super.A01);
        this.A00 = montageCardA0r;
        if (montageCardA0r.A0Q) {
            A00();
            return;
        }
        View view = super.A00;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // p000X.AbstractC30302EHh
    public void A07(MontageCard montageCard) {
        super.A07(montageCard);
        this.A00 = montageCard;
        A00();
    }
}
