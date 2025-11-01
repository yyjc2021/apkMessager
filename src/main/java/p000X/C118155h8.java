package p000X;

import android.os.Bundle;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.client.type.PapayaRestrictions;
import com.facebook.papaya.p085fb.messenger.executors.text_suggestion.synthetic.SyntheticTextSuggestionExecutorFactory;

/* renamed from: X.5h8 */
/* loaded from: classes4.dex */
public final class C118155h8 implements InterfaceC164607mT {
    @Override // p000X.InterfaceC164607mT
    public Bundle AnD() {
        return null;
    }

    @Override // p000X.InterfaceC164607mT
    public Class AnE() {
        return SyntheticTextSuggestionExecutorFactory.class;
    }

    @Override // p000X.InterfaceC164607mT
    public PapayaRestrictions AnG() {
        C1BN.A0A();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(2378182855617481933L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(2378182855617547470L);
        C118195hD c118195hD = new C118195hD();
        c118195hD.A01(EnumC118205hE.A02, AbstractC93754aD.A07(zAc4 ? 1 : 0));
        c118195hD.A01(EnumC118205hE.A03, 1L);
        c118195hD.A01(EnumC118205hE.A0A, zAc42 ? 1L : 0L);
        return c118195hD.A00();
    }

    @Override // p000X.InterfaceC164607mT
    public boolean BX8() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A03(), 72339846403722444L);
    }

    @Override // p000X.InterfaceC164607mT
    public String getName() {
        C1BN.A0A();
        return C18O.A0k(C1CO.A03(), 72902796357402799L);
    }
}
