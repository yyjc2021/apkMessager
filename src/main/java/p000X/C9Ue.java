package p000X;

import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.9Ue, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C9Ue extends AbstractC21295AGb {
    public void A00() {
        SettableFuture settableFuture;
        Object objM411of;
        if (this instanceof C197739Ul) {
            settableFuture = ((C197739Ul) this).A05;
        } else if (this instanceof C9Um) {
            settableFuture = ((C9Um) this).A05;
            objM411of = ImmutableList.m411of((Object) new DownloadedMedia(null, C0RG.A0N));
            settableFuture.set(objM411of);
        } else if (this instanceof C197719Uj) {
            C197719Uj c197719Uj = (C197719Uj) this;
            String str = c197719Uj.A04.A03;
            if (str != null) {
                AbstractC165607oQ.A1G(c197719Uj.A00, str, 0);
            }
            settableFuture = c197719Uj.A05;
        } else {
            if (!(this instanceof C197729Uk)) {
                ((C9Ui) this).A05.setException(AnonymousClass001.A0T("Storage permission not granted"));
                return;
            }
            settableFuture = ((C197729Uk) this).A06;
        }
        objM411of = new DownloadedMedia(null, C0RG.A0N);
        settableFuture.set(objM411of);
    }
}
