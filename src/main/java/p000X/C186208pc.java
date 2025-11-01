package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.common.VideoPlugin;
import com.facebook.video.plugins.subtitle.SubtitlePlugin;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.8pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186208pc extends AbstractC1521779z {

    /* renamed from: $t */
    public final int f400$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186208pc(FbUserSession fbUserSession, SubtitlePlugin subtitlePlugin, int i) {
        super(false);
        this.f400$t = i;
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = subtitlePlugin;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HVH
    public Class A05() {
        switch (this.f400$t) {
            case 2:
                return C6IJ.class;
            case 3:
                return AbstractC131966Iz.class;
            case 4:
            default:
                return C6IN.class;
            case 5:
                return AbstractC138426e1.class;
        }
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        InterfaceC22232AiA interfaceC22232AiA;
        switch (this.f400$t) {
            case 0:
                C138606eO.A00((C138606eO) this.A01);
                return;
            case 1:
                C138506e9 c138506e9 = (C138506e9) this.A01;
                if (((AbstractC36482HUz) c138506e9).A08 != null) {
                    C138506e9.A00(c138506e9);
                    return;
                }
                return;
            case 2:
                C6IJ c6ij = (C6IJ) interfaceC21871Abq;
                C24750yX.A0G(c6ij, 0);
                RichVideoPlayer richVideoPlayer = (RichVideoPlayer) ((C6IB) this.A01).A0N.get();
                if (richVideoPlayer == null || (interfaceC22232AiA = richVideoPlayer.A07) == null) {
                    return;
                }
                interfaceC22232AiA.C3E((FbUserSession) this.A00, c6ij);
                return;
            case 3:
                throw AnonymousClass001.A0R(Property.ICON_TEXT_FIT_WIDTH);
            case 4:
                C6IN c6in = (C6IN) interfaceC21871Abq;
                C24750yX.A0G(c6in, 0);
                C02M.A05("SubtitlePlugin.handlePlayerStateChangedEvent", 1779055631);
                try {
                    SubtitlePlugin subtitlePlugin = (SubtitlePlugin) this.A01;
                    C6IX c6ix = c6in.A01;
                    subtitlePlugin.A03 = c6ix;
                    C6J9 c6j9 = ((HZL) subtitlePlugin).A00;
                    if (c6ix != null && c6ix.A00() && c6j9 != null && subtitlePlugin.A08) {
                        subtitlePlugin.A0s(HVB.A00((FbUserSession) this.A00, c6j9));
                    }
                    if (subtitlePlugin.A0A) {
                        SubtitlePlugin.A00((FbUserSession) this.A00, subtitlePlugin.A03, subtitlePlugin);
                    }
                    C02M.A00(2312783);
                    return;
                } catch (Throwable th) {
                    C02M.A00(-1947089831);
                    throw th;
                }
            default:
                ((SubtitlePlugin) this.A01).A0p();
                throw AnonymousClass001.A0R("videoId");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186208pc(FbUserSession fbUserSession, C138606eO c138606eO) {
        super(false);
        this.f400$t = 0;
        this.A01 = c138606eO;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186208pc(FbUserSession fbUserSession, C138506e9 c138506e9) {
        super(false);
        this.f400$t = 1;
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = c138506e9;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186208pc(FbUserSession fbUserSession, C6IB c6ib) {
        super(false);
        this.f400$t = 2;
        this.A01 = c6ib;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186208pc(FbUserSession fbUserSession, VideoPlugin videoPlugin) {
        super(false);
        this.f400$t = 3;
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = videoPlugin;
        this.A00 = fbUserSession;
    }
}
