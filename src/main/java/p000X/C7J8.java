package p000X;

import android.content.Context;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.7J8 */
/* loaded from: classes4.dex */
public abstract class C7J8 extends AbstractC878046y {
    public static final C96254f5 A00(Object obj) {
        Context context = (Context) obj;
        C24750yX.A0G(context, 1);
        C96254f5 c96254f5 = new C96254f5();
        c96254f5.A00 = context;
        AbstractC93754aD.A13(C18N.A0D());
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C96274f8 c96274f8A00 = AbstractC96264f7.A00();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        c96274f8A00.A05 = mobileConfigUnsafeContext.Ac4(36324247819277750L);
        c96274f8A00.A07 = mobileConfigUnsafeContext.Ac4(36324247819343287L);
        c96274f8A00.A06 = mobileConfigUnsafeContext.Ac4(36324247819474360L);
        c96274f8A00.A04 = mobileConfigUnsafeContext.Ac4(36324247819998655L);
        c96274f8A00.A00 = mobileConfigUnsafeContext.AkJ(37168672750699265L);
        c96274f8A00.A01 = mobileConfigUnsafeContext.AkJ(37168672750895874L);
        c96274f8A00.A02 = mobileConfigUnsafeContext.AkJ(37168672750961411L);
        c96274f8A00.A03 = mobileConfigUnsafeContext.Ac4(36324247821440463L);
        c96254f5.A02 = c96274f8A00;
        if (c96274f8A00.A05) {
            c96254f5.A01 = ((C50662Ld) C273418w.A0D(AbstractC29061Hl.A02(C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552)), 67579))).AMI(1065948245);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c96254f5;
    }
}
