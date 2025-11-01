package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.messaging.location.picker.NearbyPlacesView;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Oyk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51716Oyk extends C45I {
    public final /* synthetic */ C48673NGf A00;
    public final /* synthetic */ C54377R3c A01;
    public final /* synthetic */ String A02;

    public C51716Oyk(C48673NGf c48673NGf, C54377R3c c54377R3c, String str) {
        this.A01 = c54377R3c;
        this.A02 = str;
        this.A00 = c48673NGf;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Object obj) {
        boolean z;
        C54377R3c c54377R3c = this.A01;
        CallerContext callerContext = C54377R3c.A06;
        QNA qna = c54377R3c.A05;
        if (qna != null) {
            String str = this.A02;
            ImmutableList immutableListDFX = c54377R3c.A04.DFX(this.A00, obj);
            AbstractC51642Owp abstractC51642Owp = qna.A01;
            if (immutableListDFX.isEmpty()) {
                NearbyPlace nearbyPlace = abstractC51642Owp.A02;
                NearbyPlacesView nearbyPlacesView = abstractC51642Owp.A06;
                if (nearbyPlace == null) {
                    AbstractC50867Og2.A0q(abstractC51642Owp, nearbyPlacesView, Platform.stringIsNullOrEmpty(str) ? 2132021073 : 2132021072);
                    return;
                } else {
                    nearbyPlacesView.A00.setVisibility(8);
                    return;
                }
            }
            if (abstractC51642Owp.A09) {
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add((Object) NearbyPlace.A0D);
                immutableListDFX = C1C4.A02(builder, immutableListDFX);
            }
            if (Platform.stringIsNullOrEmpty(str)) {
                z = AbstractC50867Og2.A19(abstractC51642Owp);
            }
            ImmutableList.Builder builder2 = ImmutableList.builder();
            NearbyPlace nearbyPlace2 = abstractC51642Owp.A02;
            if (nearbyPlace2 != null) {
                builder2.add((Object) nearbyPlace2);
            }
            if (abstractC51642Owp.A09 && z) {
                ImmutableList immutableListA01 = AbstractC51642Owp.A01(abstractC51642Owp);
                if (!immutableListA01.isEmpty()) {
                    builder2.add((Object) NearbyPlace.A0E);
                    builder2.addAll(immutableListA01);
                }
            }
            ImmutableList immutableListA02 = C1C4.A02(builder2, immutableListDFX);
            NearbyPlacesView nearbyPlacesView2 = abstractC51642Owp.A06;
            C37506Hs1 c37506Hs1 = nearbyPlacesView2.A04;
            c37506Hs1.A03 = immutableListA02;
            c37506Hs1.A07();
            nearbyPlacesView2.A00.setVisibility(8);
            nearbyPlacesView2.A01.setVisibility(0);
            nearbyPlacesView2.A06.A03();
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C54377R3c c54377R3c = this.A01;
        CallerContext callerContext = C54377R3c.A06;
        QNA qna = c54377R3c.A05;
        if (qna != null) {
            qna.A00(this.A02);
        }
    }
}
