package p000X;

import android.content.Context;
import android.content.IntentFilter;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import org.apache.http.client.ResponseHandler;

/* loaded from: classes9.dex */
public final class NFF {
    public static final ResponseHandler A05 = new C50264OJb();
    public static volatile boolean A06;
    public C60192oE A00;
    public InterfaceC76673fl A01;
    public JRU A02;
    public C47722Mn7 A03;
    public String A04;

    public void A01() {
        if (A06) {
            return;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        Context contextA0A = ECF.A0A(this.A01);
        int iA00 = C1Vd.A00(AbstractC47500Mj9.A00, interfaceC90164IoA08, -1);
        if (iA00 > 0) {
            synchronized (NOh.class) {
                NOh.A01(NOh.A01, iA00);
            }
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        C85713yx c85713yx = new C85713yx(mobileConfigUnsafeContext.BGD(36875412383400475L), mobileConfigUnsafeContext.BGD(36875412383531548L), null, null, null, Integer.MAX_VALUE);
        QBM.A00 = new C48996Neh(contextA0A);
        JRU jru = this.A02;
        synchronized (C53996QlE.class) {
            if (C53996QlE.A07 != jru) {
                C53996QlE.A07 = jru;
            }
        }
        String str = this.A04;
        AbstractC85703yw.A03 = this.A03;
        AbstractC85703yw.A0E = str;
        AbstractC85703yw.A02 = contextA0A.getApplicationContext();
        AbstractC85703yw.A00 = 0L;
        AbstractC85703yw.A08 = true;
        AbstractC85703yw.A0D = c85713yx;
        if (AbstractC85703yw.A01 == null) {
            LH8 lh8 = new LH8();
            AbstractC85703yw.A01 = lh8;
            C03Z.A00(lh8, AbstractC85703yw.A02, new IntentFilter(C18M.A00(67)));
        }
        AbstractC48238Mxf.A01 = new LP4(this);
        A06 = true;
    }
}
