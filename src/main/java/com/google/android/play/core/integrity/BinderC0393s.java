package com.google.android.play.core.integrity;

import android.os.IInterface;
import com.google.android.play.integrity.internal.AbstractBinderC0394b;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.C46918MWg;
import p000X.MTC;
import redex.C$StoreFenceHelper;

/* renamed from: com.google.android.play.core.integrity.s */
/* loaded from: classes9.dex */
public final class BinderC0393s extends AbstractBinderC0394b implements IInterface {
    public final AnonymousClass415 A00;
    public final C46918MWg A01;
    public final /* synthetic */ MTC A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BinderC0393s(AnonymousClass415 anonymousClass415, MTC mtc) {
        this();
        this.A02 = mtc;
        int iA03 = C0DX.A03(-1886292617);
        C46918MWg c46918MWg = new C46918MWg();
        c46918MWg.A00 = AbstractC44813L6s.A0f("OnRequestIntegrityTokenCallback");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c46918MWg;
        this.A00 = anonymousClass415;
        C0DX.A09(-659758952, iA03);
    }

    public BinderC0393s() {
        int iA03 = C0DX.A03(354494532);
        attachInterface(this, "com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
        C0DX.A09(2004969641, iA03);
        C0DX.A09(-507884623, C0DX.A03(-1133778173));
    }
}
