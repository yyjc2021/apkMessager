package com.facebook.messaging.nativepagereply.plugins.richmedia.keyboard;

import android.content.res.Resources;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC39182Ii6;
import p000X.AbstractC93754aD;
import p000X.C0X0;
import p000X.C137236bs;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.M29;

/* loaded from: classes9.dex */
public final class BusinessInboxSendFileKeyboardView extends AbstractC39182Ii6 {
    public C0X0 A00;
    public C273418w A01;
    public C273418w A02;
    public LithoView A03;
    public M29 A04;
    public MigColorScheme A05;
    public C137236bs A06;

    @Override // p000X.AbstractC39182Ii6
    public void A0c(MigColorScheme migColorScheme) throws Resources.NotFoundException {
        C24750yX.A0G(migColorScheme, 0);
        super.A0c(migColorScheme);
        if (migColorScheme.equals(this.A05)) {
            return;
        }
        this.A05 = migColorScheme;
        this.A04.A0U(AbstractC93754aD.A0M(this.A06.A00), this.A05);
    }
}
