package com.facebook.video.plugins;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC169187vW;
import p000X.C188658uq;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C37861Hz0;
import p000X.C4H5;
import p000X.C6J9;
import p000X.HWW;
import p000X.InterfaceC44586Kz6;

/* loaded from: classes8.dex */
public class XappCoverImagePlugin extends CoverImagePlugin {
    public C188658uq A00;
    public String A01;
    public final C273418w A02;
    public final InterfaceC44586Kz6 A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XappCoverImagePlugin(Context context, CallerContext callerContext) {
        super(context, callerContext);
        C18P.A1I(context, callerContext);
        this.A02 = C273518x.A00(69208);
        C37861Hz0 c37861Hz0 = new C37861Hz0(context, this);
        this.A03 = c37861Hz0;
        ((HWW) this).A02 = c37861Hz0;
    }

    @Override // com.facebook.video.plugins.CoverImagePlugin, p000X.HWW, p000X.AbstractC36482HUz
    public void A0N() {
        super.A0N();
        this.A00 = null;
    }

    @Override // com.facebook.video.plugins.CoverImagePlugin, p000X.HWW, p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C24750yX.A0G(c6j9, 0);
        this.A01 = c6j9.A03();
        super.A0d(c6j9, z);
        C188658uq c188658uq = this.A00;
        if (c188658uq != null) {
            ImmutableMap immutableMap = c6j9.A04;
            String strValueOf = String.valueOf(immutableMap != null ? immutableMap.get("offlineThreadingId") : null);
            C4H5 c4h5Adn = c188658uq.A01.Adn();
            if (c4h5Adn == null || strValueOf == null) {
                return;
            }
            AbstractC169187vW.A01(c4h5Adn, strValueOf, "video", null, false);
        }
    }
}
