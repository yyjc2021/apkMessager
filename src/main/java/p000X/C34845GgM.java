package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.GgM */
/* loaded from: classes7.dex */
public final class C34845GgM implements HMQ {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ GSD A01;
    public final /* synthetic */ C02P A02;
    public final /* synthetic */ C41681s6 A03;
    public final /* synthetic */ C45611zV A04;
    public final /* synthetic */ String A05;

    public C34845GgM(FbUserSession fbUserSession, GSD gsd, C02P c02p, C41681s6 c41681s6, C45611zV c45611zV, String str) {
        this.A05 = str;
        this.A02 = c02p;
        this.A01 = gsd;
        this.A03 = c41681s6;
        this.A04 = c45611zV;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HMQ
    public void CaN(I04 i04) {
        String str = C33651cP.A0A;
        String str2 = this.A05;
        String strA04 = C24750yX.A04(C24750yX.A03(Pi6.A03));
        C02P c02p = this.A02;
        int iOrdinal = c02p.ordinal();
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, str2, strA04, iOrdinal != 1 ? iOrdinal != 0 ? XplatRemoteAsset.UNKNOWN : "messenger_story" : "facebook_story");
        if (c02p == C02P.A0D) {
            GSD gsd = this.A01;
            Context contextA00 = C41681s6.A00(this.A03);
            C24750yX.A0F(strLocaleSafe);
            gsd.A05(contextA00, strLocaleSafe);
            return;
        }
        if (c02p == C02P.A0Q) {
            this.A04.A0C(C41681s6.A00(this.A03), AbstractC93734aB.A0G(strLocaleSafe), Uri.parse(StringFormatUtil.formatStrLocaleSafe(C33651cP.A0B, str2)), this.A00, C0RG.A0N);
        } else {
            C18960nH.A0G("EventsStickerOverlayComponentSpec", "handle events sticker in unexpected product");
        }
    }
}
