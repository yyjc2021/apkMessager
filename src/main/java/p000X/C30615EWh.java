package p000X;

import android.net.Uri;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.EWh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30615EWh extends C45I {
    public final J2A A00;
    public final /* synthetic */ C42360K4o A01;

    public C30615EWh(J2A j2a, C42360K4o c42360K4o) {
        this.A01 = c42360K4o;
        this.A00 = j2a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        Object obj2;
        C30768Ebf c30768EbfA0w;
        String strA0n;
        String strA0n2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) {
            A03(new Throwable());
            return;
        }
        C42360K4o c42360K4o = this.A01;
        HSJ hsj = (HSJ) obj2;
        HT4 ht4 = (HT4) hsj;
        String strA0m = ht4.A0m();
        ArtItem artItem = null;
        uriA04 = null;
        uriA04 = null;
        Uri uriA04 = null;
        if (strA0m != null) {
            HS3 hs3BJS = hsj.BJS();
            if (hs3BJS != null && (strA0n2 = ((HT4) hs3BJS).A0n()) != null) {
                try {
                    uriA04 = C0C4.A04(strA0n2);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            C31634Epx c31634EpxBFn = hsj.BFn();
            C24750yX.A0K(c31634EpxBFn, "null cannot be cast to non-null type com.facebook.messaging.montage.graphql.FetchMontageArtPickerQueryInterfaces.MessengerMontageArtPickerMontageSticker.StickerStyles");
            ImmutableList immutableListA0w = c31634EpxBFn.A0w();
            if (immutableListA0w != null) {
                C4GG c4ggA0e = C18N.A0e(immutableListA0w);
                while (c4ggA0e.hasNext()) {
                    C31632Epv c31632EpvA0w = ((C31633Epw) c4ggA0e.next()).A0w();
                    if (c31632EpvA0w != null && (c30768EbfA0w = c31632EpvA0w.A0w()) != null && (strA0n = c30768EbfA0w.A0n()) != null) {
                        try {
                            Uri uriA042 = C0C4.A04(strA0n);
                            if (uriA042 != null) {
                                String strA0t = c30768EbfA0w.A0t(-196041627);
                                boolean z = true;
                                if (!"image/gif".equalsIgnoreCase(strA0t) && !"image/webp".equalsIgnoreCase(strA0t)) {
                                    z = false;
                                }
                                int iA05 = AbstractC165607oQ.A05(c30768EbfA0w);
                                int iA04 = AbstractC165607oQ.A04(c30768EbfA0w);
                                FZN fzn = new FZN();
                                fzn.A02 = uriA042;
                                fzn.A03 = z;
                                fzn.A01 = iA05;
                                fzn.A00 = iA04;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder.add((Object) fzn);
                            }
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                    }
                }
            }
            C40763JRi c40763JRi = new C40763JRi(uriA04, builder.build(), ht4.A0t(1746464963));
            G64 g64 = new G64();
            g64.A0F = strA0m;
            g64.A04 = c40763JRi;
            artItem = new ArtItem(g64);
        }
        C273418w.A0E(c42360K4o.A04).execute(new RunnableC36075HDr(this, c42360K4o, artItem));
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C24750yX.A0G(th, 0);
        C42360K4o c42360K4o = this.A01;
        C273418w.A0E(c42360K4o.A04).execute(new RunnableC36074HDq(this, c42360K4o, th));
    }
}
