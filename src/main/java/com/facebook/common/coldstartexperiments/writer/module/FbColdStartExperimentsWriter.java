package com.facebook.common.coldstartexperiments.writer.module;

import android.content.Context;
import com.facebook.inject.FbInjector;
import p000X.C187908sm;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C46a;
import p000X.C98754jT;
import p000X.InterfaceC12750aj;

/* loaded from: classes4.dex */
public final class FbColdStartExperimentsWriter implements C46a {
    public final C98754jT A00;

    public FbColdStartExperimentsWriter() {
        C273418w c273418wA00 = C273518x.A00(131091);
        C273418w c273418wA002 = C273518x.A00(131090);
        C273418w c273418wA003 = C273518x.A00(131089);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = new C98754jT(contextA00, c273418wA00, c273418wA002, c273418wA003, new InterfaceC12750aj() { // from class: X.4jS
            @Override // p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                return C272118f.A01(16518);
            }
        }, new C187908sm(this, 1));
    }

    @Override // p000X.C46a
    public int Afn() {
        return -1;
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        C98754jT c98754jT = this.A00;
        if (c98754jT.A01.get() != 0) {
            c98754jT.A0b();
        }
    }
}
