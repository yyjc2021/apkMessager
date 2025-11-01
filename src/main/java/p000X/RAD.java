package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inspiration.model.movableoverlay.music.InspirationMusicStickerInfo;
import com.facebook.photos.creativeediting.model.RelativeImageOverlayParams;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.google.common.collect.ImmutableSet;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RAD implements InterfaceC36363HPo {
    public static final Set A01;
    public static final Set A02;
    public C1Ae A00;

    static {
        ImmutableSet immutableSetA03 = ImmutableSet.A03("LyricsOverlayRenderer", "LyricsOverlay");
        C24750yX.A0C(immutableSetA03);
        A02 = immutableSetA03;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A01 = hashSetA0x;
        hashSetA0x.add(C51811P3t.class);
    }

    @Override // p000X.InterfaceC36363HPo
    public InterfaceC22245AiP ALY(FbUserSession fbUserSession, PersistedGLRenderer persistedGLRenderer) {
        InterfaceC55717RnI c38272IEf;
        C24750yX.A0G(persistedGLRenderer, 1);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        C4MP c4mp = (C4MP) AbstractC272018e.A09(interfaceC76673fl, 657);
        RelativeImageOverlayParams relativeImageOverlayParamsA0Q = AbstractC50867Og2.A0Q(interfaceC76673fl, persistedGLRenderer, 1);
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        AbstractC272018e.A0F(c4mp);
        try {
            C24750yX.A0H(context, 1, relativeImageOverlayParamsA0Q);
            C51811P3t c51811P3t = new C51811P3t(relativeImageOverlayParamsA0Q);
            c51811P3t.A00 = context;
            C271918d c271918d = new C271918d(context, 65552);
            InspirationMusicStickerInfo inspirationMusicStickerInfo = relativeImageOverlayParamsA0Q.A06;
            if (inspirationMusicStickerInfo == null) {
                throw AnonymousClass001.A0L("LyricsOverlayRenderer: RelativeImageOverlayParams.getMusicStickerInfo()== null");
            }
            FbUserSession fbUserSession2 = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
            int i = inspirationMusicStickerInfo.A06;
            if (i != 201) {
                switch (i) {
                    case 100:
                        C24750yX.A0G(fbUserSessionA06, 1);
                        c38272IEf = new P0Q(context, fbUserSessionA06, new C53765Qac(inspirationMusicStickerInfo), true);
                        break;
                    case 101:
                        C24750yX.A0G(fbUserSessionA06, 1);
                        c38272IEf = new P0S(context, fbUserSessionA06, new C53765Qac(inspirationMusicStickerInfo), true);
                        break;
                    case 102:
                        C24750yX.A0G(fbUserSessionA06, 1);
                        c38272IEf = new P0R(context, fbUserSessionA06, new C53765Qac(inspirationMusicStickerInfo), true);
                        break;
                    case 103:
                        C24750yX.A0G(fbUserSessionA06, 1);
                        c38272IEf = new P0P(context, fbUserSessionA06, new C53765Qac(inspirationMusicStickerInfo), true);
                        break;
                    default:
                        throw AbstractC10760Rg.A03("LyricsOverlayRenderer: Unknown MusicStickerStyle.STYLE: ", i);
                }
            } else {
                c38272IEf = new C38272IEf(context, fbUserSessionA06, inspirationMusicStickerInfo);
            }
            InterfaceC55717RnI interfaceC55717RnI = c38272IEf;
            RA7 ra7 = c51811P3t.A01;
            RA7.A03(ra7, true);
            C53908QiQ c53908QiQ = ra7.A0H;
            c53908QiQ.overlayUri = null;
            if (interfaceC55717RnI == null) {
                c53908QiQ.A00 = null;
            } else if (c53908QiQ.A00 != interfaceC55717RnI) {
                c53908QiQ.A00 = interfaceC55717RnI;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c51811P3t;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    @Override // p000X.InterfaceC36363HPo
    public Set DEA() {
        return A02;
    }
}
