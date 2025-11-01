package p000X;

import android.os.Handler;
import android.os.Message;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LDB implements Handler.Callback {
    public final /* synthetic */ LD5 A00;

    public LDB(LD5 ld5) {
        this.A00 = ld5;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        LD5 ld5;
        int i;
        int i2;
        if (C2IO.A03()) {
            int i3 = message.what;
            if (i3 == 1) {
                ld5 = this.A00;
                Object obj = message.obj;
                if (obj == null) {
                    LBR.A00(obj);
                    throw C0RU.createAndThrow();
                }
                LD9 ld9 = (LD9) obj;
                try {
                    C36768Hcy c36768Hcy = ld5.A01;
                    if (c36768Hcy != null) {
                        C36768Hcy.A00(c36768Hcy);
                    }
                    AbstractC36771Hd1 abstractC36771Hd1 = ld5.A00;
                    if (abstractC36771Hd1 == null) {
                        LD5.A00(ld5, 8);
                    } else {
                        ld9.A01.A04(abstractC36771Hd1);
                    }
                    ld5.A01 = ld9.A01;
                    i2 = ld9.A00;
                    LD5.A00(ld5, i2);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    ld5.A01 = ld9.A01;
                    i = ld9.A00;
                    LD5.A00(ld5, i);
                    throw th;
                }
            }
            if (i3 != 2) {
                return false;
            }
            ld5 = this.A00;
            Object obj2 = message.obj;
            LBR.A00(obj2);
            LN5 ln5 = (LN5) obj2;
            C36768Hcy c36768Hcy2 = ld5.A01;
            if (c36768Hcy2 != null) {
                Map map = ld5.A08;
                map.putAll(ln5.A02);
                HashMap map2 = new HashMap(map);
                try {
                    C118825ig c118825igA02 = c36768Hcy2.A02();
                    JT1 jt1 = ln5.A01;
                    HashMap mapA02 = HYD.A02(jt1.A01.A02, map2);
                    AbstractC36680HbT.A00(AbstractC36766Hcw.A00(jt1, c118825igA02, mapA02), AbstractC44812L6r.A0x(c118825igA02), jt1.A02);
                    i2 = ln5.A00;
                    LD5.A00(ld5, i2);
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    i = ln5.A00;
                    LD5.A00(ld5, i);
                    throw th;
                }
            }
        } else {
            LD8 ld8 = this.A00.A04;
            ld8.A00(ld8.obtainMessage(message.what, message.obj));
        }
        return true;
    }
}
