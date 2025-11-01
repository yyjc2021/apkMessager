package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

/* renamed from: X.7xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170447xc {
    public static InterfaceC50553OYf A00;
    public static InterfaceC50553OYf A01;
    public static final C170447xc A04 = new C170447xc();
    public static final EnumC170457xd A03 = EnumC170457xd.A04;
    public static final C273418w A02 = C273518x.A00(66011);

    public final C186418px A00(Context context, C0X0 c0x0, ThreadKey threadKey, Capabilities capabilities, InterfaceC22079AfF interfaceC22079AfF, Integer num, Integer num2, Integer num3, Long l, boolean z) {
        InterfaceC50553OYf interfaceC50553OYf;
        C186418px c186418px;
        C24750yX.A0G(context, 0);
        C186418px c186418px2 = null;
        if (c0x0 != null && threadKey != null && l != null && num3 != null && num != null && num2 != null) {
            FbUserSession fbUserSessionA02 = ((C19p) A02.A00.get()).A02();
            C2AU c2au = (C2AU) AbstractC29061Hl.A06(fbUserSessionA02, 68535);
            long jLongValue = l.longValue();
            C186298pl c186298pl = new C186298pl(threadKey, 3, jLongValue);
            long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239778017755L);
            if (A01 == null) {
                C31701Wa c31701Wa = new C31701Wa();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                c31701Wa.A05(jAxI, timeUnit);
                A01 = c31701Wa.A02();
                C31701Wa c31701Wa2 = new C31701Wa();
                c31701Wa2.A05(TimeUnit.DAYS.toMillis(1L), timeUnit);
                A00 = c31701Wa2.A02();
            }
            InterfaceC50553OYf interfaceC50553OYf2 = A01;
            if (interfaceC50553OYf2 != null && (c186418px = (C186418px) interfaceC50553OYf2.AsH(c186298pl)) != null) {
                return c186418px;
            }
            int iIntValue = num2.intValue();
            if (iIntValue >= ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239777559000L)) && iIntValue <= ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239777493463L))) {
                if (num.intValue() > ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239776903638L)) - ((iIntValue - 1) * ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239777624537L))) && c2au.A03(threadKey, capabilities, jLongValue, z, false)) {
                    AXK axk = new AXK(fbUserSessionA02, threadKey, interfaceC22079AfF, num2, l, new WeakReference(c0x0), new WeakReference(context));
                    boolean z2 = c2au.A01(threadKey) && !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339764802095948L);
                    int iIntValue2 = num3.intValue();
                    String string = context.getString(2132034531);
                    C24750yX.A0C(string);
                    AbstractC272018e.A05(83151);
                    C140706i8 c140706i8 = new C140706i8(threadKey.A04, A03.loggingEntrypoint, C140686i6.A00.A02(threadKey), threadKey.A19(), z2);
                    c186418px2 = new C186418px(new C23032Avl(c140706i8, new WeakReference(c0x0), axk, iIntValue2), new C206669r6(c140706i8), string);
                    if (jAxI > 0 && (interfaceC50553OYf = A01) != null) {
                        interfaceC50553OYf.Cju(c186298pl, c186418px2);
                        return c186418px2;
                    }
                }
            }
        }
        return c186418px2;
    }
}
