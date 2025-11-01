package com.facebook.cameracore.ardelivery.xplat.effectmanager;

import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.xplat.models.XplatModelPaths;
import com.google.common.collect.ImmutableList;
import java.io.File;
import p000X.AbstractC22363AkO;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C48303Myv;
import p000X.C52436PnH;
import p000X.C52635Pqh;
import p000X.C52788PtO;
import p000X.LBB;
import p000X.QJU;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class AREngineMaskEffectAdapter implements AREngineEffectAdapter {
    @Override // com.facebook.cameracore.ardelivery.xplat.effectmanager.AREngineEffectAdapter
    public C52788PtO toAREngineEffect(File file, XplatModelPaths xplatModelPaths, C52436PnH c52436PnH, ARRequestAsset aRRequestAsset, String str, String str2) {
        C24750yX.A0G(file, 0);
        AbstractC22363AkO.A1U(xplatModelPaths, c52436PnH, aRRequestAsset, str);
        C24750yX.A0G(str2, 5);
        C48303Myv c48303Myv = xplatModelPaths.aRModelPaths;
        C52788PtO c52788PtO = new C52788PtO();
        c52788PtO.A03 = C0RG.A00;
        c52788PtO.A02 = new QJU();
        c52788PtO.A00 = c48303Myv;
        c52788PtO.A01 = c52436PnH;
        c52788PtO.A06 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LBB lbb = aRRequestAsset.A02;
        String str3 = lbb.A09;
        String str4 = lbb.A0A;
        String absolutePath = file.getAbsolutePath();
        if (!TextUtils.isEmpty(absolutePath) && str3 != null) {
            String str5 = lbb.A0B;
            ImmutableList immutableList = aRRequestAsset.A04;
            C52635Pqh c52635Pqh = new C52635Pqh();
            c52635Pqh.A02 = str3;
            c52635Pqh.A03 = str4;
            c52635Pqh.A04 = str5;
            c52635Pqh.A01 = absolutePath;
            c52635Pqh.A00 = immutableList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52788PtO.A06.add(c52635Pqh);
        }
        c52788PtO.A04 = str;
        c52788PtO.A05 = str2;
        return c52788PtO;
    }
}
