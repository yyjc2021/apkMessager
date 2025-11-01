package p000X;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AmI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22478AmI implements C4LW {

    /* renamed from: $t */
    public final int f943$t;
    public final Object A00;

    @NeverInline
    public C22478AmI(Object obj, int i) {
        this.f943$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f943$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("AdvancedCryptoSessionRepository", "Failed to get security alerts count", th);
                break;
            case 2:
                C24750yX.A0G(th, 0);
                MediaViewFragment mediaViewFragment = (MediaViewFragment) this.A00;
                C273418w.A06(mediaViewFragment.A16).softReport("MediaViewFragment", "Could not save photo to storage for sharing", th);
                AbstractC22363AkO.A1P(mediaViewFragment);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        HT4 ht42;
        TreeJNI treeJNIA0L;
        switch (this.f943$t) {
            case 0:
                Number number = (Number) obj;
                if (number != null) {
                    C119785km c119785km = (C119785km) this.A00;
                    int iIntValue = number.intValue();
                    MutableLiveData mutableLiveData = (MutableLiveData) c119785km.A05.getValue();
                    if (mutableLiveData != null) {
                        AbstractC22357AkI.A0G(c119785km.A02).A00(mutableLiveData, Integer.valueOf(iIntValue));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht42 = (HT4) ht4.A0V(C124715u0.class, -772698958)) != null && (treeJNIA0L = ht42.A0L(-2054018237, C124725u1.class, 1717631201)) != null) {
                    C119775kl c119775kl = (C119775kl) this.A00;
                    if (treeJNIA0L.hasFieldValue(1223073049)) {
                        C119775kl.A00(c119775kl, treeJNIA0L.getBooleanValue(1223073049));
                    }
                }
                ((C119775kl) this.A00).A04 = true;
                return;
            case 2:
                DownloadedMedia downloadedMedia = (DownloadedMedia) obj;
                C24750yX.A0G(downloadedMedia, 0);
                Integer num = downloadedMedia.A01;
                if (num == C0RG.A0C) {
                    MediaViewFragment mediaViewFragment = (MediaViewFragment) this.A00;
                    C273418w.A06(mediaViewFragment.A16).DBI("MediaViewFragment", "Could not save photo to storage for sharing");
                    AbstractC22363AkO.A1P(mediaViewFragment);
                    return;
                }
                if (num != C0RG.A0N) {
                    MediaViewFragment mediaViewFragment2 = (MediaViewFragment) this.A00;
                    if (mediaViewFragment2.A0A == null) {
                        C24750yX.A0O("fbUserSession");
                    } else {
                        Context context = mediaViewFragment2.A06;
                        if (context != null) {
                            Uri uriA01 = DAd.A01(context, downloadedMedia);
                            if (mediaViewFragment2.A0A != null) {
                                Context context2 = mediaViewFragment2.A06;
                                if (context2 != null) {
                                    DAd.A02(context2, uriA01, "image/jpeg");
                                    return;
                                }
                            }
                            C24750yX.A0O("fbUserSession");
                        }
                        C24750yX.A0O("themeWrappedContext");
                    }
                    throw C0RU.createAndThrow();
                }
                return;
            default:
                long jA0G = AbstractC12100Xa.A0G(AbstractC22355AkG.A0y(obj).values());
                C22M c22m = (C22M) this.A00;
                C48c c48cEdit = C22M.A01(c22m).edit();
                c48cEdit.CkB(AbstractC462821t.A01(C22M.A00(c22m), C1DM.A7d), jA0G);
                c48cEdit.commitImmediately();
                return;
        }
    }
}
