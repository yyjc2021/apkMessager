package p000X;

import android.content.Intent;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.KAm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42514KAm implements InterfaceC55673Rma {
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ C39233Ik3 A01;

    public C42514KAm(Intent intent, C39233Ik3 c39233Ik3) {
        this.A01 = c39233Ik3;
        this.A00 = intent;
    }

    @Override // p000X.InterfaceC55673Rma
    public boolean CDl(L0G l0g) {
        C39233Ik3 c39233Ik3 = this.A01;
        CallerContext callerContext = C39233Ik3.A0I;
        AbstractC36436HSr.A11(this.A00, c39233Ik3, AbstractC36435HSq.A10(c39233Ik3.A02).A06());
        return true;
    }
}
