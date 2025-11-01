package p000X;

import android.content.Context;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DOD implements InterfaceC44613KzX {
    public final /* synthetic */ MediaGridViewFragment A00;
    public final /* synthetic */ MediaGridViewFragment A01;

    public DOD(MediaGridViewFragment mediaGridViewFragment, MediaGridViewFragment mediaGridViewFragment2) {
        this.A01 = mediaGridViewFragment;
        this.A00 = mediaGridViewFragment2;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BPs(String str) {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BPu() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQJ() {
        String str;
        MediaGridViewFragment mediaGridViewFragment = this.A01;
        Context contextRequireContext = mediaGridViewFragment.requireContext();
        ThreadKey threadKey = mediaGridViewFragment.A08;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            D3S d3s = new D3S(contextRequireContext, threadKey);
            if (mediaGridViewFragment.A01 != null) {
                Message message = mediaGridViewFragment.A07;
                if (message == null) {
                    return false;
                }
                ((GDE) C273418w.A0D(d3s.A02)).A01(d3s.A00, null, message, NavigationTrigger.A00(C51R.A5z, "media_viewer_grid_view"), false);
                return true;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQL() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQZ() {
        EAD ead = this.A01.A04;
        if (ead == null) {
            return true;
        }
        ead.CEW("ellipsis");
        return true;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQj() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQk(Function0 function0, int i) {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQl(int i) {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQr() {
        MediaGridViewFragment mediaGridViewFragment = this.A01;
        ThreadKey threadKey = mediaGridViewFragment.A08;
        if (threadKey == null) {
            AbstractC22352AkD.A13();
            throw C0RU.createAndThrow();
        }
        boolean zA15 = threadKey.A15();
        MediaGridViewFragment mediaGridViewFragment2 = this.A00;
        if (zA15) {
            MediaGridViewFragment.A09(mediaGridViewFragment, mediaGridViewFragment2, E06.A00, false);
            return true;
        }
        MediaGridViewFragment.A06(mediaGridViewFragment, mediaGridViewFragment2);
        return true;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQt() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQy() {
        MediaGridViewFragment mediaGridViewFragment = this.A01;
        ThreadKey threadKey = mediaGridViewFragment.A08;
        if (threadKey == null) {
            AbstractC22352AkD.A13();
            throw C0RU.createAndThrow();
        }
        boolean zA15 = threadKey.A15();
        MediaGridViewFragment mediaGridViewFragment2 = this.A00;
        if (zA15) {
            MediaGridViewFragment.A09(mediaGridViewFragment, mediaGridViewFragment2, new C22554AnZ(mediaGridViewFragment, 41), true);
        } else {
            ListenableFuture listenableFutureA06 = MediaGridViewFragment.A06(mediaGridViewFragment, mediaGridViewFragment2);
            if (listenableFutureA06 == null) {
                return false;
            }
            C1E6.A0E(C28534DcO.A00(mediaGridViewFragment, 46), listenableFutureA06, AbstractC93734aB.A1F(16398));
        }
        EAD ead = mediaGridViewFragment.A04;
        if (ead != null) {
            ead.CEW("share");
        }
        return true;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BR8() {
        return false;
    }
}
