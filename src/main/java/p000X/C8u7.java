package p000X;

import android.view.View;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.8u7, reason: invalid class name */
/* loaded from: classes5.dex */
public class C8u7 extends AbstractC36470HUl {
    public final View.OnClickListener A00;

    public C8u7(View.OnClickListener onClickListener) {
        this.A00 = onClickListener;
    }

    @Override // p000X.AbstractC36470HUl
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        View.OnClickListener onClickListener;
        boolean z = this instanceof C9XG;
        C24750yX.A0J(c6j9, c6ic);
        if (z) {
            C24750yX.A0G(c6ix, 6);
            if (c6ix != C6IX.A06) {
                return null;
            }
            onClickListener = null;
        } else {
            C24750yX.A0G(c6ix, 6);
            if (c6ix.A00()) {
                return null;
            }
            onClickListener = this.A00;
        }
        return new C188288uF(onClickListener, c6j9, c6ic);
    }

    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A0N;
    }

    @Override // p000X.L6U
    public String Awp() {
        return this instanceof C9XG ? "AutoPlayAndLoopVideoPlayButtonPluginDescriptor" : "VideoPlayButtonPluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        C24750yX.A0G(c6j9, 0);
        ImmutableMap immutableMap = c6j9.A04;
        return immutableMap == null || immutableMap.get("HidePreviewPlayButton") == null;
    }

    public C8u7() {
        this(null);
    }
}
