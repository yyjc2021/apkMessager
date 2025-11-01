package p000X;

import android.app.Activity;
import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes7.dex */
public final class FDQ extends C9Ue {

    /* renamed from: $t */
    public final int f1743$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public FDQ(int i, Object obj, Object obj2, Object obj3) {
        this.f1743$t = i;
        this.A02 = obj2;
        this.A00 = obj;
        this.A01 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0073 A[EDGE_INSN: B:21:0x0073->B:22:0x0083 BREAK  A[LOOP:1: B:17:0x005d->B:32:?]] */
    @Override // p000X.C9Ue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        AbstractC62992t9 abstractC62992t9;
        boolean z;
        if (this.f1743$t != 0) {
            C138126dU c138126dU = (C138126dU) this.A02;
            CallerContext callerContext = C138126dU.A1h;
            C133746Pz c133746Pz = c138126dU.A0z;
            if (c133746Pz != null) {
                AbstractC165617oR.A1T(c133746Pz, 2132022336);
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            C32934FfP c32934FfP = (C32934FfP) this.A02;
            if (!c32934FfP.A05.BRh(AbstractC22351AkC.A00(0))) {
                EW4.A06(((C32934FfP) this.A02).A04.A00);
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                z = false;
                break;
            }
            ContentResolver contentResolver = c32934FfP.A00.getContentResolver();
            C24750yX.A0C(contentResolver);
            List list = (List) this.A00;
            LinkedHashSet linkedHashSetA01 = GM1.A01(contentResolver);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA0t.addAll(GM1.A00(contentResolver, (Uri) it.next()));
            }
            if (!(arrayListA0t instanceof Collection) || !arrayListA0t.isEmpty()) {
                Iterator it2 = arrayListA0t.iterator();
                while (it2.hasNext()) {
                    if (!linkedHashSetA01.contains(AbstractC93744aC.A0Y((Number) it2.next()))) {
                        EW4.A06(((C32934FfP) this.A02).A04.A00);
                        abstractC62992t9 = (AbstractC62992t9) this.A01;
                        z = false;
                        break;
                    }
                }
            }
            abstractC62992t9 = (AbstractC62992t9) this.A01;
            z = true;
        }
        ECG.A1S(abstractC62992t9, z);
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        C137946dB c137946dB;
        if (this.f1743$t == 0) {
            ECG.A1S((AbstractC62992t9) this.A01, true);
            return;
        }
        C138126dU c138126dU = (C138126dU) this.A02;
        CallerContext callerContext = C138126dU.A1h;
        Message message = c138126dU.A0Z;
        if (message == null || c138126dU.A0H == null || (c137946dB = c138126dU.A15) == null) {
            return;
        }
        C24750yX.A0F(message);
        c137946dB.A02(c138126dU.A0H, new C34942Ghv((Activity) this.A00, c138126dU, (InterfaceC165107nL) this.A01), message.A0V, null, C18M.A00(53));
    }
}
