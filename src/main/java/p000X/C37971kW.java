package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.android.gms.common.GoogleApiAvailability;
import dalvik.annotation.optimization.NeverInline;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.1kW */
/* loaded from: classes2.dex */
public final class C37971kW {
    public final C273418w A02 = C273318u.A00(131826);
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A00 = C273318u.A00(132363);

    @NeverInline
    public static final L8B A00(C37971kW c37971kW) {
        return (L8B) c37971kW.A02.A00.get();
    }

    @NeverInline
    public static final void A01(Context context, FbUserSession fbUserSession, L8C l8c, C37971kW c37971kW) {
        C22444Alk c22444Alk = new C22444Alk(0, context, fbUserSession, l8c, c37971kW, new HashMap());
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        A03(c37971kW, str);
        ((L8F) AbstractC272018e.A05(131468)).A00(fbUserSession, c22444Alk, str);
    }

    public static final void A02(Context context, FbUserSession fbUserSession, L8C l8c, C37971kW c37971kW, String str, String str2, String str3, boolean z) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (str3.length() == 0) {
            A00(c37971kW).A09(l8c, C0RG.A0h);
        } else {
            arrayListA0t = AbstractC12100Xa.A0g(C18O.A0w(str3, "||", 0));
        }
        Iterator it = arrayListA0t.iterator();
        int iIndexOf = -1;
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (AbstractC18130li.A0V(strA0h, str, false)) {
                iIndexOf = arrayListA0t.indexOf(strA0h);
            }
        }
        if (iIndexOf != -1) {
            A00(c37971kW).A09(l8c, C0RG.A0g);
            arrayListA0t.remove(iIndexOf);
        }
        arrayListA0t.add(AbstractC10760Rg.A0b(str, str2, '|'));
        String strA0b = AbstractC12100Xa.A0b("||", "", "", arrayListA0t, null, -1);
        Charset charset = AnonymousClass062.A05;
        byte[] bytes = strA0b.getBytes(charset);
        C24750yX.A0C(bytes);
        if (bytes.length > 4000) {
            A00(c37971kW).A09(l8c, C0RG.A0i);
            return;
        }
        final byte[] bytes2 = strA0b.getBytes(charset);
        C24750yX.A0C(bytes2);
        C068708h c068708hA00 = AbstractC067307s.A00(context);
        InterfaceC16840jB interfaceC16840jB = new InterfaceC16840jB() { // from class: X.3Tg
            @Override // p000X.InterfaceC16840jB
            public byte[] toByteArray() {
                return bytes2;
            }
        };
        C39O c39o = C39O.A02;
        (z ? c068708hA00.A08(interfaceC16840jB, c39o) : c068708hA00.A09(interfaceC16840jB, c39o, "")).A04(new C27983DHf(4, fbUserSession, l8c, c37971kW));
    }

    @NeverInline
    public static final void A03(C37971kW c37971kW, String str) {
        C4JC c4jcA06 = C1YC.A0c.A06(str);
        C24750yX.A0C(c4jcA06);
        C48c c48cEdit = ((FbSharedPreferences) c37971kW.A01.A00.get()).edit();
        c48cEdit.CkB((C28051Cd) c4jcA06, System.currentTimeMillis());
        c48cEdit.commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A04(FbUserSession fbUserSession, C37971kW c37971kW, String str) {
        boolean z;
        String str2;
        if (!"facebook_cloud_nonce".equals(str)) {
            String str3 = ((FbUserSessionImpl) fbUserSession).A00;
            DblLiteCredentials dblLiteCredentialsA01 = ((C37981kX) C272118f.A01(16683)).A01(str3);
            if (dblLiteCredentialsA01 != null && (str2 = dblLiteCredentialsA01.nonce) != null) {
                int length = str2.length();
                z = true;
                if (length == 0) {
                }
                if (z) {
                }
                return false;
            }
            z = false;
            if (z) {
                C4JC c4jcA06 = C1YC.A0c.A06(str3);
                C24750yX.A0C(c4jcA06);
                if (System.currentTimeMillis() - ((FbSharedPreferences) c37971kW.A01.A00.get()).AxM((C28051Cd) c4jcA06, 0L) > 604800000) {
                    A00(c37971kW).A09(L8C.A07, C0RG.A0p);
                }
            }
            return false;
        }
        return true;
    }

    public final C22I A05(Context context) {
        int iA05 = GoogleApiAvailability.A00.A05(context, 12451000);
        if ((iA05 == 0 || iA05 == 2) && Build.VERSION.SDK_INT >= 29) {
            return AbstractC067307s.A00(context).A0B(C39O.A02, "");
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer A06(Context context, FbUserSession fbUserSession) throws InterruptedException {
        boolean z;
        C24750yX.A0I(fbUserSession, context);
        int iA05 = GoogleApiAvailability.A00.A05(context, 12451000);
        if (iA05 != 0) {
            z = iA05 == 2;
        }
        if (!z) {
            return C0RG.A0C;
        }
        C22I c22iA07 = AbstractC067307s.A00(context).A07();
        try {
            c22iA07.A01.await();
        } catch (InterruptedException unused) {
        }
        Boolean bool = (Boolean) c22iA07.A00;
        return !(bool != null ? bool.booleanValue() : false) ? C0RG.A01 : C0RG.A00;
    }

    public final void A07(final Context context, final FbUserSession fbUserSession, final L8C l8c, final Integer num, final String str, final String str2) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0J(1, str, str2, context, num);
        C24750yX.A0G(l8c, 5);
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC067307s.A00(context).A0B(C39O.A02, "").A04(new C48Y() { // from class: X.3OR
                @Override // p000X.C48Y
                public /* bridge */ /* synthetic */ void Ct4(Object obj) {
                    L8C l8c2;
                    L8B l8bA00;
                    Integer num2;
                    AbstractC11950Wl abstractC11950Wl = (AbstractC11950Wl) obj;
                    if (abstractC11950Wl != null) {
                        if (abstractC11950Wl instanceof C0V9) {
                            C37971kW c37971kW = this;
                            FbUserSession fbUserSession2 = fbUserSession;
                            String str3 = str;
                            String str4 = str2;
                            Context context2 = context;
                            boolean zA1W = C18O.A1W(C0RG.A00, num);
                            l8c2 = l8c;
                            C37971kW.A02(context2, fbUserSession2, l8c2, c37971kW, str3, str4, new String(((C0V9) abstractC11950Wl).A00, AnonymousClass062.A05), zA1W);
                            l8bA00 = C37971kW.A00(c37971kW);
                            num2 = C0RG.A0m;
                        } else {
                            if (!(abstractC11950Wl instanceof C11700Vi)) {
                                throw C18N.A16();
                            }
                            C37971kW c37971kW2 = this;
                            FbUserSession fbUserSession3 = fbUserSession;
                            String str5 = str;
                            String str6 = str2;
                            Context context3 = context;
                            boolean zA1W2 = C18O.A1W(C0RG.A00, num);
                            l8c2 = l8c;
                            C37971kW.A02(context3, fbUserSession3, l8c2, c37971kW2, str5, str6, "", zA1W2);
                            l8bA00 = C37971kW.A00(c37971kW2);
                            num2 = C0RG.A0n;
                        }
                        l8bA00.A09(l8c2, num2);
                    }
                }
            });
        } else {
            A02(context, fbUserSession, l8c, this, str, str2, "", C18O.A1W(C0RG.A00, num));
        }
    }

    public final void A08(FbUserSession fbUserSession, Context context) {
        C0M4 c0m4 = this.A01.A00;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        C28051Cd c28051Cd = C1YC.A0S;
        if (fbSharedPreferences.Ac7(c28051Cd, false)) {
            return;
        }
        int iA05 = GoogleApiAvailability.A00.A05(context, 12451000);
        if ((iA05 == 0 || iA05 == 2) && Build.VERSION.SDK_INT >= 29) {
            C18P.A14(c0m4, c28051Cd, true);
            AbstractC067307s.A00(context).A0B(C39O.A02, "").A04(new C27983DHf(5, context, fbUserSession, this));
        }
    }
}
