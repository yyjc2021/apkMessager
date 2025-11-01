package p000X;

import android.net.Uri;
import redex.C$StoreFenceHelper;

/* renamed from: X.TmA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59318TmA implements U8a {
    public TCB A00;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    @Override // p000X.U8a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        String string;
        boolean z;
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SON) {
            SON son = (SON) abstractC57240SjS;
            TCB tcb = this.A00;
            String str = son.A01;
            TLR tlr = son.A00;
            AbstractC93764aE.A0i();
            if (!AbstractC93754aD.A1W(tcb.A01)) {
                if (((C40920JXz) tcb.A00.get()).A00(tlr.A0B, tlr.A01, tlr.A00, tlr.A0L, tlr.A0N) != null) {
                    string = "";
                    z = false;
                } else {
                    Uri.Builder builderBuildUpon = C0C4.A04(str).buildUpon();
                    String str2 = tlr.A0C;
                    if (str2 != null && C18N.A1X(C1CO.A08(), 2342162768792141362L)) {
                        builderBuildUpon.appendQueryParameter("c", str2);
                    }
                    builderBuildUpon.appendQueryParameter("hc", String.valueOf(C18N.A0Q(((C40920JXz) tcb.A00.get()).A00).Atr(JK7.A0B, AbstractC57465Snv.A00(C0RG.A00))));
                    string = builderBuildUpon.toString();
                    z = true;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C56662SNt c56662SNt = new C56662SNt(son);
            c56662SNt.A00 = string;
            c56662SNt.A01 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            u8u.AOu(c56662SNt);
        }
    }
}
