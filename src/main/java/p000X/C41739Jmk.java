package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Jmk */
/* loaded from: classes8.dex */
public final class C41739Jmk {
    public final C273418w A01 = C273518x.A00(16436);
    public final C273418w A00 = C273518x.A00(32785);

    public static final String A00(String str) {
        return AbstractC18130li.A0V(str, "webp", false) ? "image/webp" : (AbstractC18130li.A0V(str, "jpeg", false) || AbstractC18130li.A0V(str, "jpg", false)) ? "image/jpeg" : AbstractC18130li.A0V(str, "png", false) ? "image/png" : "";
    }

    public final Object A01(C2CD c2cd, InterfaceC09350Kg interfaceC09350Kg) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        A02(c2cd, new C42697KHp(c42811uK, 1));
        return c42811uK.A0F();
    }

    public final void A02(C2CD c2cd, InterfaceC44471KxD interfaceC44471KxD) {
        C24750yX.A0G(c2cd, 0);
        C4AG c4agA09 = ((C2DT) C273418w.A0D(this.A00)).A09(c2cd, CallerContext.A0B("ImageFetcher"));
        c4agA09.DDv(new HZV(1, c4agA09, c2cd, interfaceC44471KxD, this), C273418w.A0E(this.A01));
    }

    public final void A03(InterfaceC44470KxC interfaceC44470KxC, List list) {
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C2DT) C273418w.A0D(this.A00)).A09((C2CD) it.next(), CallerContext.A0B("ImageFetcher")));
        }
        C4AG[] c4agArr = (C4AG[]) arrayListA1R.toArray(new C4AG[0]);
        C112755Qd.A01((C4AG[]) Arrays.copyOf(c4agArr, c4agArr.length)).DDv(new C37848Hyn(3, arrayListA1R, interfaceC44470KxC, this), C273418w.A0E(this.A01));
    }
}
