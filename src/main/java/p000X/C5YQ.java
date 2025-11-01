package p000X;

import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.p123io.Files;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: X.5YQ */
/* loaded from: classes4.dex */
public final class C5YQ implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "QTLanguagePackGetMethod";
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C5YR c5yr = (C5YR) obj;
        C24750yX.A0G(c5yr, 0);
        C864640t c864640t = new C864640t();
        c864640t.A0D = "getQTLanguagePack";
        c864640t.A0F = "qt_language_packs";
        c864640t.A0E = "GET";
        c864640t.A03(RequestPriority.CAN_WAIT);
        c864640t.A0J = c5yr.A01();
        c864640t.A06 = C0RG.A01;
        return c864640t.A01();
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [boolean] */
    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) throws Exception {
        String strA0K;
        Integer num;
        String strA0K2;
        AbstractC38141kx abstractC38141kxA0G;
        String strA0K3;
        Object objM407of;
        C5YR c5yr = (C5YR) obj;
        ?? A0Q = C24750yX.A0Q(0, c5yr, c867842a);
        C5YO c5yo = c5yr.A00;
        try {
            C77173i9 c77173i9 = (C77173i9) c867842a.A01().A0G("data");
            if (c77173i9 == null || c77173i9._children.size() == 0) {
                C273418w.A0G(this.A02);
                C24750yX.A0G(c5yo, 0);
                C1BN.A09();
                C5JN.A00(c5yo, LigerHttpResponseHandler.DEFAULT_REASON, AnonymousClass001.A0w());
                Absent absent = Absent.INSTANCE;
                C24750yX.A0C(absent);
                return absent;
            }
            int size = c77173i9._children.size();
            if (size > A0Q) {
                C273418w.A0G(this.A02);
                C24750yX.A0G(c5yo, 0);
                C1BN.A09();
                C5JN.A00(c5yo, AbstractC36434HSp.A00(123), new L8I(size, A0Q == true ? 1 : 0));
                throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("Expecting 1 QT language pack. Got ", size));
            }
            AbstractC38141kx abstractC38141kxA0E = c77173i9.A0E(0);
            if (abstractC38141kxA0E == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Integer num2 = C0RG.A00;
            AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0E.A0G(C5YS.A00(num2));
            if (abstractC38141kxA0G2 != null && (strA0K = abstractC38141kxA0G2.A0K()) != null) {
                String strA0t = AbstractC93754aD.A0t(strA0K);
                if (strA0t.equals("NEW")) {
                    num = num2;
                } else {
                    if (!strA0t.equals("UNCHANGED")) {
                        throw AnonymousClass001.A0L(strA0t);
                    }
                    num = C0RG.A01;
                }
                if (num == num2) {
                    try {
                        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0E.A0G(C5YS.A00(C0RG.A01));
                        if (abstractC38141kxA0G3 != null && (strA0K2 = abstractC38141kxA0G3.A0K()) != null && (abstractC38141kxA0G = abstractC38141kxA0E.A0G(C5YS.A00(C0RG.A0C))) != null && (strA0K3 = abstractC38141kxA0G.A0K()) != null) {
                            C5JN c5jn = (C5JN) C273418w.A0D(this.A02);
                            C24750yX.A0G(c5yo, 0);
                            C1BN.A0G(AbstractC272018e.A05(65552));
                            C5JN.A00(c5yo, "new", new L8I(strA0K2));
                            HashMap mapA00 = C5YP.A00(c5yo);
                            mapA00.put(AbstractC44809L6o.A00(529), strA0K2);
                            C5JN.A02(c5jn, mapA00, 4456457);
                            byte[] bArrDecode = Base64.decode(strA0K3, 0);
                            FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC93744aC.A0f(this.A00, 65552));
                            C5JO c5jo = (C5JO) C273418w.A0D(this.A01);
                            C24750yX.A0F(bArrDecode);
                            C24750yX.A0G(fbUserSessionA06, 0);
                            C24750yX.A0G(bArrDecode, A0Q == true ? 1 : 0);
                            if (!strA0K2.equals(C0DI.A04(bArrDecode, "MD5"))) {
                                int i = c5yo.A00;
                                String str = c5yo.A04;
                                String str2 = c5yo.A05;
                                C24750yX.A0G(str, 2);
                                C24750yX.A0G(str2, 3);
                                throw new C160147f0(C18N.A0x(Locale.US, "Failed to verify QT file content for build %d and locale %s and user %s", Arrays.copyOf(new Object[]{Integer.valueOf(i), str, str2}, 3)));
                            }
                            File fileA00 = C5JO.A00(fbUserSessionA06, c5jo);
                            int i2 = c5yo.A00;
                            String str3 = c5yo.A04;
                            String str4 = c5yo.A05;
                            C24750yX.A0G(str3, A0Q == true ? 1 : 0);
                            C24750yX.A0G(str4, 2);
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(i2);
                            sbA0k.append('-');
                            sbA0k.append(str3);
                            sbA0k.append('-');
                            sbA0k.append(str4);
                            sbA0k.append('-');
                            sbA0k.append(strA0K2);
                            File fileA0F = AnonymousClass001.A0F(fileA00, AnonymousClass001.A0e(".langpack", sbA0k));
                            try {
                                Files.A04(fileA0F, bArrDecode);
                                QQ1 qq1A00 = Q7E.A00(fileA0F);
                                C5JN c5jn2 = (C5JN) C273418w.A0D(this.A02);
                                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                                ((LightweightQuickPerformanceLogger) C273418w.A0D(c5jn2.A00)).markerEnd(4456457, (short) 2);
                                objM407of = Optional.m407of(qq1A00);
                            } catch (IOException e) {
                                throw new C160157f1(e);
                            }
                        }
                        throw AnonymousClass001.A0P("Required value was null.");
                    } catch (Exception e2) {
                        C5JN c5jn3 = (C5JN) C273418w.A0D(this.A02);
                        C1BN.A09();
                        C5JN.A01(c5jn3, e2, 4456457);
                        throw e2;
                    }
                }
                C273418w.A0G(this.A02);
                C24750yX.A0G(c5yo, 0);
                C1BN.A09();
                C5JN.A00(c5yo, "unchanged", AnonymousClass001.A0w());
                objM407of = Absent.INSTANCE;
                C24750yX.A0F(objM407of);
                return objM407of;
            }
            throw AnonymousClass001.A0P("Required value was null.");
        } catch (Exception e3) {
            throw new C155177Mp(e3);
        }
    }
}
