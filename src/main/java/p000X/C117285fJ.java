package p000X;

import android.content.Context;
import android.util.Base64;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.security.SecureRandom;
import redex.C$StoreFenceHelper;

/* renamed from: X.5fJ */
/* loaded from: classes4.dex */
public final class C117285fJ {
    public static final C1O7 A05 = new C1O7("".getBytes(C1O7.A01));
    public InterfaceC76673fl A00;
    public final Context A01 = (Context) AbstractC272018e.A09(null, 66026);
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;

    public C117285fJ(C45U c45u) {
        C273418w c273418wA00 = C273518x.A00(131091);
        C271818c c271818c = new C271818c(16577);
        this.A03 = c271818c;
        C271918d c271918d = new C271918d((InterfaceC76673fl) null, 131250);
        this.A04 = c271918d;
        C271818c c271818c2 = new C271818c(32785);
        this.A02 = c271818c2;
        this.A00 = c45u.BBz();
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c273418wA00.A00.get())).Ac4(36322688746343716L)) {
            return;
        }
        c271818c2.get();
        c271818c.get();
        c271918d.get();
    }

    public static C30681Pc A00(C117285fJ c117285fJ, String str) {
        Integer num = C0RG.A01;
        SecureRandom secureRandom = (SecureRandom) c117285fJ.A04.get();
        byte[] bArrDecode = Base64.decode(str, 0);
        C7c4 c7c4 = new C7c4();
        c7c4.A00 = secureRandom;
        c7c4.A01 = bArrDecode;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C30681Pc(c7c4, ((C1NT) c117285fJ.A03.get()).A00, num);
    }
}
