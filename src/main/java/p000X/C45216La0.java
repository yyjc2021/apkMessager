package p000X;

import android.content.Intent;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.stickers.model.StickerPack;
import java.util.HashMap;

/* renamed from: X.La0, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45216La0 extends C3CM {
    public final /* synthetic */ C49022NfC A00;
    public final /* synthetic */ StickerPack A01;

    public C45216La0(C49022NfC c49022NfC, StickerPack stickerPack) {
        this.A00 = c49022NfC;
        this.A01 = stickerPack;
    }

    @Override // p000X.C3CM
    public void A00(OperationResult operationResult) {
        C24750yX.A0G(operationResult, 0);
        String str = operationResult.resultDataString;
        C24750yX.A0C(str);
        int iCeil = (int) Math.ceil(Double.parseDouble(str) * 100.0d);
        Integer numValueOf = Integer.valueOf(iCeil);
        C49022NfC c49022NfC = this.A00;
        CallerContext callerContext = C49022NfC.A07;
        HashMap map = c49022NfC.A06;
        StickerPack stickerPack = this.A01;
        map.put(stickerPack.A0B, numValueOf);
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.stickers.DOWNLOAD_PROGRESS");
        intentA08.putExtra("stickerPack", stickerPack);
        intentA08.putExtra("progress", iCeil);
        c49022NfC.A00.Cur(intentA08);
    }
}
