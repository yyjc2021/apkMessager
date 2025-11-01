package com.facebook.litho;

import com.facebook.systrace.Systrace;
import com.facebook.systrace.SystraceMessage;
import java.io.IOException;
import p000X.AbstractC40851qU;
import p000X.C0CT;
import p000X.C4Lt;
import p000X.C72563Vc;
import p000X.InterfaceC88734Bq;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class FbComponentsSystrace implements InterfaceC88734Bq {
    public final boolean A00;
    public final boolean A01;

    public FbComponentsSystrace(boolean z, boolean z2) {
        this.A00 = z;
        this.A01 = z2;
    }

    @Override // p000X.InterfaceC88734Bq
    public void ABH(String str, int i) {
        Systrace.A03(4194304L, str, i);
    }

    @Override // p000X.InterfaceC88734Bq
    public void ABK(String str) {
        if (!this.A00 || Bc3()) {
            C0CT.A01(4194304L, str, -1890615981);
        }
    }

    @Override // p000X.InterfaceC88734Bq
    public C4Lt ABL(String str) {
        if (!Systrace.A0F(4194304L)) {
            return AbstractC40851qU.A00;
        }
        C72563Vc c72563Vc = new C72563Vc();
        c72563Vc.A00 = SystraceMessage.A00(SystraceMessage.A00, str, 4194304L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c72563Vc;
    }

    @Override // p000X.InterfaceC88734Bq
    public void ARI(String str, int i) throws IOException {
        Systrace.A05(4194304L, str, i);
    }

    @Override // p000X.InterfaceC88734Bq
    public void ART() {
        if (!this.A00 || Bc3()) {
            C0CT.A00(4194304L, 999028204);
        }
    }

    @Override // p000X.InterfaceC88734Bq
    public boolean Bc3() {
        if (this.A01) {
            return false;
        }
        return Systrace.A0F(4194304L);
    }

    public FbComponentsSystrace() {
        this(false, false);
    }
}
