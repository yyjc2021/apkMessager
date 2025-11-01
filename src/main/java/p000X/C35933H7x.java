package p000X;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.photoquality.PhotoQuality;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Comparator;

/* renamed from: X.H7x, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35933H7x implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f2027$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C35933H7x(int i, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2027$t = i;
        this.A04 = obj3;
        this.A03 = obj4;
        this.A01 = obj2;
        this.A00 = j;
        this.A02 = obj;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        ThreadKey threadKey;
        String strA00;
        switch (this.f2027$t) {
            case 0:
                Uri uri = (Uri) obj;
                C117395fU c117395fU = (C117395fU) this.A04;
                C117275fI c117275fI = c117395fU.A06;
                MediaResource mediaResource = (MediaResource) this.A03;
                MediaResource mediaResourceA02 = c117275fI.A02(mediaResource);
                if (uri != null) {
                    Comparator comparator = MediaResource.A1H;
                    C5VS c5vsA01 = C5VS.A01(mediaResourceA02);
                    c5vsA01.A0G = uri;
                    c5vsA01.A0x = "application/octet-stream";
                    mediaResourceA02 = AbstractC93734aB.A0p(c5vsA01);
                }
                H9G h9g = (H9G) this.A01;
                long j = this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                c117275fI.A08(fbUserSession, mediaResource, C0RG.A0N, C0RG.A00);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("mediaResource", mediaResourceA02);
                bundleA0G.putLong("attempt_id", j);
                bundleA0G.putSerializable("resumableUploadConfig", h9g);
                C1EZ c1ezA09 = ECG.A09(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A08(C117395fU.class, "media_upload"), ECH.A0A(c117395fU.A01), "media_upload", -1058459773), true);
                ((C117415fW) AbstractC29061Hl.A06(fbUserSession, 132621)).A02(c1ezA09, mediaResource);
                C2AH c2ahA0Z = ECJ.A0Z(c117395fU.A03, H7R.A00, c1ezA09);
                return (uri == null || (threadKey = mediaResource.A0K) == null) ? c2ahA0Z : C2AA.A00(new KJF(2, uri, fbUserSession, c117275fI, threadKey), c2ahA0Z, C273418w.A0E(c117395fU.A02));
            case 1:
                Uri uri2 = (Uri) obj;
                C117475fc c117475fc = (C117475fc) this.A01;
                C117275fI c117275fI2 = c117475fc.A0J;
                MediaResource mediaResource2 = (MediaResource) this.A04;
                MediaResource mediaResourceA022 = c117275fI2.A02(mediaResource2);
                if (uri2 != null) {
                    Comparator comparator2 = MediaResource.A1H;
                    C5VS c5vsA012 = C5VS.A01(mediaResourceA022);
                    c5vsA012.A0G = uri2;
                    c5vsA012.A0x = "application/octet-stream";
                    mediaResourceA022 = AbstractC93734aB.A0p(c5vsA012);
                }
                H9G h9g2 = (H9G) this.A02;
                long j2 = this.A00;
                c117275fI2.A08(c117475fc.A03, mediaResource2, C0RG.A0N, C0RG.A00);
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putParcelable("mediaResource", mediaResourceA022);
                bundleA0G2.putLong("attempt_id", j2);
                bundleA0G2.putSerializable("resumableUploadConfig", h9g2);
                if (mediaResource2.A0R == C5VO.A0G) {
                    boolean z = c117275fI2.A01;
                    strA00 = z ? AbstractC44809L6o.A00(28) : C18M.A00(1992);
                    c117275fI2.A01 = !z;
                } else {
                    strA00 = "media_upload";
                }
                C2AH c2ahA00 = C117475fc.A00(bundleA0G2, c117475fc, mediaResource2, strA00);
                return uri2 != null ? ECI.A0n(c117475fc.A07, new KJF(2, uri2, this.A03, c117275fI2, mediaResource2.A0K), c2ahA00) : c2ahA00;
            case 2:
                EnumC39795Iv2 enumC39795Iv2 = EnumC39795Iv2.A05;
                C117475fc c117475fc2 = (C117475fc) this.A01;
                if (obj == enumC39795Iv2) {
                    GDM gdm = (GDM) c117475fc2.A06.get();
                    String str = ((MediaResource) this.A02).A10;
                    C273418w.A0C(gdm.A01).markerPoint(481247024, C18P.A06(str), "media_cache_hit");
                    gdm.A00(str);
                    return C1FJ.A01;
                }
                C117255fF c117255fF = c117475fc2.A0F;
                MediaResource mediaResource3 = (MediaResource) this.A02;
                Integer num = (Integer) this.A03;
                c117255fF.A02(mediaResource3, C18O.A1W(num, C0RG.A01));
                return c117475fc2.A01((PhotoQuality) this.A04, mediaResource3, num, this.A00);
            default:
                Uri uri3 = (Uri) obj;
                C117455fa c117455fa = (C117455fa) this.A04;
                C117275fI c117275fIA01 = C117455fa.A01(c117455fa);
                MediaResource mediaResource4 = (MediaResource) this.A03;
                MediaResource mediaResourceA023 = c117275fIA01.A02(mediaResource4);
                if (uri3 != null) {
                    Comparator comparator3 = MediaResource.A1H;
                    C5VS c5vsA013 = C5VS.A01(mediaResourceA023);
                    c5vsA013.A0G = uri3;
                    c5vsA013.A0x = "application/octet-stream";
                    mediaResourceA023 = AbstractC93734aB.A0p(c5vsA013);
                }
                FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                long j3 = this.A00;
                C117455fa.A01(c117455fa).A08(fbUserSession2, mediaResource4, C0RG.A0N, C0RG.A00);
                Bundle bundleA0G3 = C18N.A0G();
                bundleA0G3.putParcelable("mediaResource", mediaResourceA023);
                bundleA0G3.putLong("attempt_id", j3);
                C1EZ c1ezA092 = ECG.A09(C1EO.A00(bundleA0G3, fbUserSession2, CallerContext.A08(C117455fa.class, "media_upload"), ECH.A0A(c117455fa.A03), "media_upload", -564301381), true);
                ((C117415fW) C273418w.A0D(c117455fa.A06)).A02(c1ezA092, mediaResource4);
                C2AH c2ahA0Z2 = ECJ.A0Z(c117455fa.A0H, H7S.A00, c1ezA092);
                if (uri3 == null) {
                    return c2ahA0Z2;
                }
                C117275fI c117275fIA012 = C117455fa.A01(c117455fa);
                ThreadKey threadKey2 = mediaResource4.A0K;
                if (threadKey2 != null) {
                    return C2AA.A00(new KJF(2, uri3, fbUserSession2, c117275fIA012, threadKey2), c2ahA0Z2, C273418w.A0E(c117455fa.A0D));
                }
                throw AnonymousClass001.A0O();
        }
    }
}
