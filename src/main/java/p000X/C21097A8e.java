package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaSelected;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.A8e */
/* loaded from: classes5.dex */
public final class C21097A8e implements Observer {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ LiveData A02;
    public final /* synthetic */ C167777t8 A03;
    public final /* synthetic */ C21094A8b A04;
    public final /* synthetic */ C21094A8b A05;
    public final /* synthetic */ InterfaceC164647mX A06;
    public final /* synthetic */ InterfaceC21908AcS A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public C21097A8e(C0X0 c0x0, LiveData liveData, C167777t8 c167777t8, C21094A8b c21094A8b, C21094A8b c21094A8b2, InterfaceC164647mX interfaceC164647mX, InterfaceC21908AcS interfaceC21908AcS, int i, boolean z, boolean z2) {
        this.A02 = liveData;
        this.A03 = c167777t8;
        this.A06 = interfaceC164647mX;
        this.A07 = interfaceC21908AcS;
        this.A00 = i;
        this.A08 = z;
        this.A09 = z2;
        this.A01 = c0x0;
        this.A04 = c21094A8b;
        this.A05 = c21094A8b2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x02fd  */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        List listA0u;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        C7MC c7mc;
        ImmutableList immutableList;
        Iterator it;
        C5WZ c5wz;
        ImmutableList immutableList2;
        Message message;
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
        C24750yX.A0G(threadSummaryDataModel, 0);
        this.A02.removeObserver(this);
        ThreadSummary threadSummary = threadSummaryDataModel.A00;
        C167777t8 c167777t8 = this.A03;
        InterfaceC164647mX interfaceC164647mX = this.A06;
        ThreadKey threadKey = c167777t8.A09;
        boolean z7 = true;
        if (threadKey.A1J()) {
            C9IU c9iu = (C9IU) interfaceC164647mX.B09(AM3.A00);
            if ((c9iu != null ? c9iu.A00 : null) == EnumC182658ij.A02) {
            }
        } else if (threadSummary == null) {
            z7 = false;
        } else if (threadKey.A12()) {
            C4GG c4ggA0e = C18N.A0e(threadSummary.A1B);
            while (c4ggA0e.hasNext()) {
                if (((ThreadParticipant) c4ggA0e.next()).A05.A0F != C2MA.NOT_BLOCKED) {
                    break;
                }
            }
            if (!threadKey.A13()) {
                C273418w.A0G(c167777t8.A04);
                if (C24750yX.areEqual(C18O.A0g(threadKey), C34781ei.A0E(c167777t8.A03)) && C18N.A1X(C1CO.A08(), 36321052382545081L)) {
                    if (!threadKey.A1D() && (!ThreadKey.A0q(threadKey) || threadSummary.A29)) {
                    }
                }
            }
        } else if (!threadKey.A13()) {
        }
        FbUserSession fbUserSession = c167777t8.A03;
        boolean zA1X = C18N.A1X(C1CO.A08(), 36320695881777894L);
        InterfaceC21908AcS interfaceC21908AcS = this.A07;
        int i = this.A00;
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX2 = c131016Ek.A00;
        boolean z8 = interfaceC164647mX2 instanceof C5WZ;
        if (!z8 && !(interfaceC164647mX2 instanceof C113945We) && !(interfaceC164647mX2 instanceof C6BU)) {
            throw new AWL("Unsupported RenderableMessage type. must be VideoMessage/PhotoMessage");
        }
        C131006Ej c131006Ej = c131016Ek.A01;
        SharedMedia sharedMediaA03 = SharedMedia.A03(threadKey, interfaceC164647mX2, c131006Ej, i);
        C24750yX.A0K(sharedMediaA03, "null cannot be cast to non-null type com.facebook.messaging.photos.service.MediaMessageItem");
        boolean z9 = interfaceC164647mX instanceof C5WZ;
        if (z9) {
            int size = ((C5WZ) interfaceC164647mX).A01.size();
            listA0u = AnonymousClass001.A0u(size);
            for (int i2 = 0; i2 < size; i2++) {
                if (!z8 && !(interfaceC164647mX2 instanceof C113945We) && !(interfaceC164647mX2 instanceof C6BU)) {
                    throw new AWL("Unsupported RenderableMessage type. must be VideoMessage/PhotoMessage");
                }
                SharedMedia sharedMediaA032 = SharedMedia.A03(threadKey, interfaceC164647mX2, c131006Ej, i2);
                C24750yX.A0K(sharedMediaA032, "null cannot be cast to non-null type com.facebook.messaging.photos.service.MediaMessageItem");
                listA0u.add(sharedMediaA032);
            }
        } else if (interfaceC164647mX instanceof C6BU) {
            ImmutableList immutableList3 = ((C7MC) interfaceC164647mX).A00;
            int size2 = immutableList3.size();
            listA0u = AnonymousClass001.A0u(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                SharedMedia sharedMediaA033 = SharedMedia.A03(threadKey, (InterfaceC164647mX) immutableList3.get(i3), null, 0);
                C24750yX.A0K(sharedMediaA033, "null cannot be cast to non-null type com.facebook.messaging.photos.service.MediaMessageItem");
                listA0u.add(sharedMediaA033);
            }
        } else {
            listA0u = C17700kr.A00;
        }
        if (C2TH.A04(threadSummary)) {
            z = true;
        } else if (!ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) && ((message = sharedMediaA03.A02) == null || !message.A27)) {
            z = false;
        }
        if ((z9 || (interfaceC164647mX instanceof C6BU)) && C273418w.A0D(c167777t8.A06) == C02P.A0Q) {
            int size3 = listA0u.size();
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(c167777t8.A05);
            if (size3 >= C1514072p.A00(fbUserSession)) {
                z2 = ((C1514072p) c0m4A0I.get()).A01(fbUserSession, threadKey);
            }
        }
        Context context = c167777t8.A02;
        MediaViewerTheme mediaViewerThemeA00 = AbstractC209819yc.A00(context, c167777t8.A0C);
        C1738489v c1738489v = (C1738489v) AbstractC29061Hl.A06(fbUserSession, 66938);
        c1738489v.A03(threadKey);
        if (!listA0u.isEmpty()) {
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) listA0u);
            C24750yX.A0C(immutableListCopyOf);
            c1738489v.A05(immutableListCopyOf);
        } else {
            if (c1738489v.A01 == null) {
                throw AnonymousClass001.A0O();
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.add((Object) sharedMediaA03);
            ImmutableList immutableList4 = c1738489v.A02;
            if (immutableList4 != null) {
                builder.addAll(immutableList4);
            }
            c1738489v.A02 = builder.build();
        }
        if (!z2) {
            InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
            MediaResource mediaResource = sharedMediaA03.A03;
            String strA02 = mediaResource.A02();
            C2M9 c2m9 = threadKey.A06;
            C24750yX.A0B(c2m9);
            interfaceC875945wA00.Cjl(new OnMediaSelected(c2m9, mediaResource.A0R, strA02, "threadview"));
            C271918d c271918dA00 = C271918d.A00(69169);
            if (C273418w.A0D(c167777t8.A06) != C02P.A0Q || sharedMediaA03.A02 == null) {
                z3 = true;
            } else {
                z3 = false;
                if (!((C9wH) c271918dA00.get()).A00(fbUserSession, threadKey, sharedMediaA03)) {
                }
            }
            C7ZS c7zs = MediaViewFragment.A1Z;
            Integer num = c167777t8.A0E;
            boolean z10 = this.A08;
            String strA0k = z10 ? AbstractC93744aC.A0k(context.getResources(), 2132035274) : null;
            if (threadKey.A13()) {
                C0M4 c0m4 = c167777t8.A04.A00;
                if (!((C34781ei) c0m4.get()).A1T(AbstractC93744aC.A0n(threadKey))) {
                    z4 = ((C34781ei) c0m4.get()).A1G(fbUserSession);
                }
            }
            InterfaceC22031AeT interfaceC22031AeT = c167777t8.A0A;
            if (interfaceC22031AeT != null) {
                z5 = interfaceC22031AeT.BZK(context);
            }
            MediaViewFragment mediaViewFragmentA01 = c7zs.A01(mediaViewerThemeA00, threadKey, sharedMediaA03, num, strA0k, 0, z10, z7, z3, z, this.A09, z10, z10, z4, z5);
            mediaViewFragmentA01.A0Y = threadSummary;
            C0X0 c0x0 = this.A01;
            c0x0.A0Z.add(this.A04);
            mediaViewFragmentA01.A1G(new C0A7(c0x0), "media_view_fragment_e2ee", true);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis >= c167777t8.A00 + c167777t8.A01) {
            c167777t8.A00 = jCurrentTimeMillis;
            if (!z9 || (c5wz = (C5WZ) interfaceC164647mX) == null || (immutableList2 = c5wz.A01) == null || ((immutableList2 instanceof Collection) && immutableList2.isEmpty())) {
                if ((interfaceC164647mX instanceof C6BU) && (c7mc = (C7MC) interfaceC164647mX) != null && (immutableList = c7mc.A00) != null && (!(immutableList instanceof Collection) || !immutableList.isEmpty())) {
                    it = immutableList.iterator();
                    while (it.hasNext()) {
                        Photo photoA08 = ((C5WZ) it.next()).A08();
                        if (photoA08 != null && photoA08.A0I) {
                            z6 = true;
                            break;
                        }
                    }
                }
                z6 = false;
            } else {
                Iterator it2 = immutableList2.iterator();
                while (it2.hasNext()) {
                    if (((Photo) it2.next()).A0I) {
                        break;
                    }
                }
                if (interfaceC164647mX instanceof C6BU) {
                    it = immutableList.iterator();
                    while (it.hasNext()) {
                    }
                }
                z6 = false;
            }
            AbstractC93734aB.A1F(16436).execute(new RunnableC21662AVi(this.A01, AbstractC165607oQ.A0J(), mediaViewerThemeA00, threadSummary, c167777t8, this.A05, interfaceC21908AcS, AnonymousClass001.A0v(((AnonymousClass402) AbstractC272018e.A05(98641)).A01(threadSummary).asList()), listA0u, z7, z, zA1X, z6));
        }
    }
}
