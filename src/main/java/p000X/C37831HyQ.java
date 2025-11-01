package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerResetButton;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import redex.C$StoreFenceHelper;

/* renamed from: X.HyQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37831HyQ extends C36821iQ {
    public ArtPickerCategory A00;
    public final FbUserSession A01;
    public final ImmutableList.Builder A02 = AbstractC93734aB.A0x();
    public final WeakReference A03;
    public final /* synthetic */ J7k A04;

    public C37831HyQ(FbUserSession fbUserSession, J7k j7k, CircularArtPickerView circularArtPickerView) {
        this.A04 = j7k;
        this.A03 = AbstractC93734aB.A1C(circularArtPickerView);
        this.A01 = fbUserSession;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        this.A03.get();
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        JYI jyi;
        EnumC39797Iv4 enumC39797Iv4;
        ImmutableList immutableList;
        LinkedHashMap linkedHashMap = ((C21065A0w) obj2).A03;
        linkedHashMap.size();
        CircularArtPickerView circularArtPickerView = (CircularArtPickerView) this.A03.get();
        if (circularArtPickerView == null || (jyi = circularArtPickerView.A0H) == null || linkedHashMap.isEmpty() || !circularArtPickerView.isAttachedToWindow()) {
            return;
        }
        ArtPickerCategory artPickerCategory = (ArtPickerCategory) AbstractC53412Zr.A07(linkedHashMap.keySet(), 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        for (ArtPickerCategory artPickerCategory2 : linkedHashMap.keySet()) {
            String str = artPickerCategory2.A02;
            if (jyi == null || (immutableList = jyi.A01) == null || immutableList.contains(str)) {
                builder.addAll((Iterable) linkedHashMap.get(artPickerCategory2));
            }
        }
        ImmutableList immutableListBuild = builder.build();
        Preconditions.checkNotNull(artPickerCategory);
        if (Objects.equal(artPickerCategory.A03, "")) {
            C0M4 c0m4 = this.A04.A05;
            ((C868642i) c0m4.get()).A04(null);
            ((C868642i) c0m4.get()).A03(0);
        }
        if (this.A00 == null) {
            this.A00 = artPickerCategory;
        }
        ImmutableList.Builder builder2 = this.A02;
        builder2.addAll(immutableListBuild);
        J7k j7k = this.A04;
        if (!j7k.A0A.isEmpty()) {
            LinkedBlockingQueue linkedBlockingQueue = j7k.A0A;
            if (linkedBlockingQueue.isEmpty()) {
                return;
            }
            J4M j4m = (J4M) linkedBlockingQueue.poll();
            AbstractC36548HYb abstractC36548HYb = j4m.A02;
            abstractC36548HYb.Cwp(j4m.A00);
            abstractC36548HYb.A0A(j4m.A01);
            return;
        }
        JQE jqe = j7k.A08;
        ArtPickerCategory artPickerCategory3 = this.A00;
        ImmutableList immutableListBuild2 = builder2.build();
        boolean z = jyi != null;
        FbUserSession fbUserSession = this.A01;
        View viewA0h = AbstractC36435HSq.A0h(jqe.A00);
        if (viewA0h != null) {
            int i = 8;
            if (immutableListBuild2.isEmpty()) {
                viewA0h.setVisibility(8);
                CustomLinearLayout customLinearLayout = jqe.A01.A0M;
                if (customLinearLayout != null) {
                    customLinearLayout.setVisibility(8);
                    return;
                }
                return;
            }
            CircularArtPickerView circularArtPickerView2 = jqe.A01;
            JYI jyi2 = circularArtPickerView2.A0H;
            CircularArtPickerResetButton circularArtPickerResetButton = circularArtPickerView2.A0g;
            if (jyi2 != null) {
                if (!jyi2.A04 && (enumC39797Iv4 = jyi2.A00) != EnumC39797Iv4.A05 && enumC39797Iv4 != EnumC39797Iv4.A04) {
                    i = 0;
                }
                circularArtPickerResetButton.setVisibility(i);
            } else {
                circularArtPickerResetButton.setVisibility(0);
            }
            JYI jyi3 = circularArtPickerView2.A0H;
            if (jyi3 == null || jyi3.A05) {
                return;
            }
            EnumC39797Iv4 enumC39797Iv42 = jyi3.A00;
            String str2 = jyi3.A02;
            boolean z2 = jyi3.A07;
            boolean z3 = jyi3.A04;
            boolean z4 = jyi3.A08;
            boolean z5 = jyi3.A06;
            String str3 = jyi3.A03;
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) artPickerCategory3.A02);
            JYI jyi4 = new JYI();
            jyi4.A00 = enumC39797Iv42;
            jyi4.A02 = str2;
            jyi4.A07 = z2;
            jyi4.A04 = z3;
            jyi4.A08 = z4;
            jyi4.A05 = true;
            jyi4.A06 = z5;
            jyi4.A01 = immutableListM411of;
            jyi4.A03 = str3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            circularArtPickerView2.A0H = jyi4;
            C1E6.A0C(circularArtPickerView2.A0B, new KJP(4, artPickerCategory3, jqe, viewA0h, fbUserSession), ((AnonymousClass469) circularArtPickerView2.A07.get()).submit(new OHD(2, fbUserSession, jqe, immutableListBuild2, z)));
        }
    }
}
