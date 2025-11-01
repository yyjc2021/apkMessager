package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.stickers.model.Sticker;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.854 */
/* loaded from: classes5.dex */
public final class AnonymousClass854 implements InterfaceC22152Agc {
    public final C273418w A00;
    public final AnonymousClass709 A01;
    public final C7t9 A02;
    public final FbUserSession A03;
    public final C19p A04;
    public final AnonymousClass713 A05;
    public final InterfaceC22278Aiy A06;
    public final InterfaceC22290AjA A07;
    public final InterfaceC22151Agb A08;
    public final InterfaceC22189AhI A09;
    public final InterfaceC22076AfC A0A;
    public final InterfaceC22077AfD A0B;
    public final InterfaceC147926v3 A0C;
    public final Function1 A0D;
    public final Function1 A0E;
    public final C08Q A0F;

    public AnonymousClass854(C7t9 c7t9, AnonymousClass713 anonymousClass713, InterfaceC22278Aiy interfaceC22278Aiy, InterfaceC22290AjA interfaceC22290AjA, InterfaceC22151Agb interfaceC22151Agb, InterfaceC22189AhI interfaceC22189AhI, InterfaceC22076AfC interfaceC22076AfC, InterfaceC22077AfD interfaceC22077AfD, InterfaceC147926v3 interfaceC147926v3, Function1 function1, Function1 function12, C08Q c08q) {
        C18P.A1I(interfaceC22290AjA, interfaceC147926v3);
        C24750yX.A0G(function12, 12);
        this.A07 = interfaceC22290AjA;
        this.A0C = interfaceC147926v3;
        this.A08 = interfaceC22151Agb;
        this.A05 = anonymousClass713;
        this.A06 = interfaceC22278Aiy;
        this.A02 = c7t9;
        this.A0B = interfaceC22077AfD;
        this.A09 = interfaceC22189AhI;
        this.A0D = function1;
        this.A0F = c08q;
        this.A0A = interfaceC22076AfC;
        this.A0E = function12;
        C19p c19pA0L = AbstractC165627oS.A0L();
        this.A04 = c19pA0L;
        FbUserSession fbUserSessionA02 = c19pA0L.A02();
        this.A03 = fbUserSessionA02;
        this.A00 = AbstractC29061Hl.A02(fbUserSessionA02, 66663);
        this.A01 = AnonymousClass709.A0a;
    }

    private final String A00(Context context, C113935Wc c113935Wc) {
        int i;
        String string;
        Object[] objArr;
        String string2 = C5x9.A03(c113935Wc.A03) ? context.getString(2132033445) : c113935Wc.A02;
        boolean z = c113935Wc.A0F;
        if (string2 != null) {
            if (!z) {
                i = C0424R.string.mapbox_myLocationViewContentDescription;
                C5W0 c5w0 = ((AbstractC187088rA) c113935Wc).A05;
                String str = c5w0.A0A;
                if (str == null) {
                    str = c5w0.A07;
                    C24750yX.A0C(str);
                }
                objArr = new Object[]{str, string2};
                string = context.getString(i, objArr);
                C24750yX.A0F(string);
                return string;
            }
            i = 2132032902;
        } else {
            if (z) {
                string = context.getString(2132032899);
                C24750yX.A0F(string);
                return string;
            }
            i = 2132031446;
            C5W0 c5w02 = ((AbstractC187088rA) c113935Wc).A05;
            string2 = c5w02.A0A;
            if (string2 == null) {
                string2 = c5w02.A07;
                C24750yX.A0C(string2);
            }
        }
        objArr = new Object[]{string2};
        string = context.getString(i, objArr);
        C24750yX.A0F(string);
        return string;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0031  */
    @Override // p000X.InterfaceC22152Agc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        boolean z;
        int iBMQ;
        Uri uri;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C24750yX.A0G(list, 4);
        C113935Wc c113935Wc = (C113935Wc) ((C131016Ek) interfaceC21908AcS).A00;
        String str = c113935Wc.A03;
        String str2 = c113935Wc.A04;
        AnonymousClass713 anonymousClass713 = this.A05;
        if (anonymousClass713 != null) {
            z = anonymousClass713.A02(c113935Wc);
        }
        C29Y c29y = C29X.A02;
        boolean z2 = this.A02 != null;
        C186678qR c186678qR = new C186678qR(6, interfaceC21908AcS, this);
        Integer num = C0RG.A04;
        if (!z2) {
            c186678qR = null;
        }
        C29X c29x = new C29X(null, new C61692qy(num, c186678qR, 2));
        if (C5x9.A04(str)) {
            InterfaceC22290AjA interfaceC22290AjA = this.A07;
            Context context = c44101wk.A0C;
            C24750yX.A0C(context);
            iBMQ = interfaceC22290AjA.BMQ(context, c113935Wc);
        } else {
            iBMQ = 0;
        }
        InterfaceC22290AjA interfaceC22290AjA2 = this.A07;
        Context context2 = c44101wk.A0C;
        C24750yX.A0C(context2);
        List listAqR = interfaceC22290AjA2.AqR(context2);
        C24750yX.A0G(listAqR, 1);
        if (C5x9.A03(str) && !listAqR.isEmpty()) {
            InterfaceC22278Aiy interfaceC22278Aiy = this.A06;
            if (interfaceC22278Aiy instanceof C168127ti) {
                C168127ti c168127ti = (C168127ti) interfaceC22278Aiy;
                if (c168127ti.A00.intValue() == 1) {
                    String str3 = (String) this.A0E.invoke(c113935Wc);
                    String strA00 = A00(context2, c113935Wc);
                    Integer numValueOf = Integer.valueOf(interfaceC22290AjA2.BHC(context2));
                    InterfaceC22151Agb interfaceC22151Agb = this.A08;
                    return new C196489Nr(interfaceC22151Agb != null ? interfaceC22151Agb.AsW(c113935Wc) : null, c29x, c168127ti, numValueOf, str3, str, str2, strA00, listAqR, iBMQ, z);
                }
                FbUserSession fbUserSession = this.A03;
                String str4 = (String) this.A0E.invoke(c113935Wc);
                String strA002 = A00(context2, c113935Wc);
                Integer numValueOf2 = Integer.valueOf(interfaceC22290AjA2.BHC(context2));
                InterfaceC22151Agb interfaceC22151Agb2 = this.A08;
                return new AnonymousClass855(fbUserSession, interfaceC22151Agb2 != null ? interfaceC22151Agb2.AsW(c113935Wc) : null, c29x, c168127ti, numValueOf2, str4, str, str2, strA002, c113935Wc.A0A, listAqR, this.A0D, iBMQ, 255, z);
            }
        }
        Sticker stickerA02 = ((C139266fc) this.A00.A00.get()).A02(str);
        Map mapAyY = (stickerA02 == null || (uri = stickerA02.A08) == null) ? null : this.A0C.AyY(this.A03, c113935Wc, new C83B(AnonymousClass839.A00(context2, uri)), 0);
        InterfaceC22077AfD interfaceC22077AfD = this.A0B;
        String strA003 = A00(context2, c113935Wc);
        int iBHC = interfaceC22290AjA2.BHC(context2);
        InterfaceC22151Agb interfaceC22151Agb3 = this.A08;
        C4ZN c4znAsW = interfaceC22151Agb3 != null ? interfaceC22151Agb3.AsW(c113935Wc) : null;
        InterfaceC22189AhI interfaceC22189AhI = this.A09;
        InterfaceC22076AfC interfaceC22076AfC = this.A0A;
        String str5 = c113935Wc.A08;
        String str6 = c113935Wc.A0A;
        C08Q c08q = C24750yX.areEqual(c113935Wc.A01, true) ? this.A0F : null;
        CallerContext callerContext = C85I.A0I;
        return new C85I(c4znAsW, c29x, interfaceC22189AhI, interfaceC22076AfC, interfaceC22077AfD, Integer.valueOf(iBHC), str, str2, strA003, str6, str5, mapAyY, null, c08q, iBMQ, 255, z, false);
    }
}
