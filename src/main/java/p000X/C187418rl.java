package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.text.Spannable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.8rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187418rl implements InterfaceC162707jE {

    /* renamed from: $t */
    public final int f499$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    @NeverInline
    public C187418rl(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f499$t = i;
        this.A01 = obj2;
        this.A03 = str;
        this.A00 = obj;
        this.A02 = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() throws Resources.NotFoundException {
        Resources resources;
        int i;
        String string;
        InterfaceC164647mX interfaceC164647mXA6k;
        Spannable spannableNewSpannable;
        C10230Ou c10230Ou;
        switch (this.f499$t) {
            case 0:
                String strAMf = ((C6BA) this.A01).AMf(this.A03);
                C24750yX.A0C(strAMf);
                interfaceC164647mXA6k = (InterfaceC164647mX) this.A00;
                C6BK c6bk = (C6BK) this.A02;
                C130946Dy c130946Dy = C130946Dy.A00;
                C130956Dz c130956Dz = (C130956Dz) interfaceC164647mXA6k.B09(c130946Dy);
                if (c130956Dz == null || (spannableNewSpannable = c130956Dz.A00) == null) {
                    spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(strAMf);
                }
                C24750yX.A0F(spannableNewSpannable);
                C24750yX.A0G(spannableNewSpannable, 0);
                InterfaceC163867lB interfaceC163867lB = c6bk.A01;
                if (interfaceC163867lB instanceof C6BJ) {
                    InterfaceC163227k6 interfaceC163227k6 = ((C6BJ) interfaceC163867lB).A00;
                    if (interfaceC163227k6 instanceof C6BM) {
                        ((C6BM) interfaceC163227k6).A00 = interfaceC164647mXA6k;
                    }
                }
                try {
                    ArrayList arrayListA01 = AnonymousClass529.A01(spannableNewSpannable, (C6E5) c6bk.A00.A00.get(), 15);
                    c10230Ou = arrayListA01.isEmpty() ? new C10230Ou(spannableNewSpannable, false) : AnonymousClass529.A00(spannableNewSpannable, interfaceC163867lB, arrayListA01);
                } catch (RuntimeException e) {
                    e.getMessage();
                    c10230Ou = new C10230Ou(spannableNewSpannable, false);
                }
                C24750yX.A0C(c10230Ou);
                Spannable spannable = (Spannable) c10230Ou.A00;
                if (((Boolean) c10230Ou.A01).booleanValue()) {
                    InterfaceC164647mX interfaceC164647mXA6k2 = interfaceC164647mXA6k.A6k(C6SL.A00, new C6SM());
                    if (spannable == null) {
                        C2N6.A07(spannable, "text");
                        throw C0RU.createAndThrow();
                    }
                    interfaceC164647mXA6k = interfaceC164647mXA6k2.A6k(c130946Dy, new C130956Dz(spannable));
                }
                C24750yX.A0C(interfaceC164647mXA6k);
                return interfaceC164647mXA6k;
            case 1:
                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) this.A00;
                if (interfaceC164647mX instanceof C5W2) {
                    string = ((C6BA) this.A01).AMf(((C5W2) interfaceC164647mX).A03);
                } else if (interfaceC164647mX instanceof C113935Wc) {
                    String str = ((C113935Wc) interfaceC164647mX).A03;
                    C24750yX.A0G(str, 0);
                    if (str.equals("1414612202018851") || str.equals("1414612185352186") || str.equals("1414612162018855") || str.equals("227878347358915") || str.equals("369239263222822") || str.equals("369239343222814") || str.equals("369239383222810")) {
                        C57152hC c57152hC = InterfaceC77103i2.A00;
                        string = C57152hC.A00;
                    } else {
                        string = AbstractC93744aC.A0l(AbstractC93744aC.A06(((C6B4) this.A02).A00), this.A03, 2132032897);
                        C24750yX.A0C(string);
                    }
                } else {
                    if (interfaceC164647mX instanceof C6EA) {
                        resources = (Resources) ((C6B4) this.A02).A00.A00.get();
                        i = 2132032897;
                    } else if (interfaceC164647mX instanceof C5WZ) {
                        C5WZ c5wz = (C5WZ) interfaceC164647mX;
                        C24750yX.A0G(c5wz, 0);
                        ImmutableList immutableList = c5wz.A01;
                        boolean z = false;
                        if (immutableList.size() == 1 && ((Photo) immutableList.get(0)).A0K) {
                            z = true;
                        }
                        resources = (Resources) ((C6B4) this.A02).A00.A00.get();
                        i = 2132032896;
                        if (z) {
                            i = 2132032893;
                        }
                    } else {
                        if (!(interfaceC164647mX instanceof C113945We)) {
                            return interfaceC164647mX;
                        }
                        resources = (Resources) ((C6B4) this.A02).A00.A00.get();
                        i = 2132032898;
                    }
                    string = resources.getString(i, this.A03);
                }
                C24750yX.A0F(string);
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                C6E8 c6e8 = C6E8.A00;
                if (string == null) {
                    C2N6.A07(string, "messageSnippet");
                    throw C0RU.createAndThrow();
                }
                interfaceC164647mXA6k = abstractC187088rA.A6k(c6e8, new C6E9(string));
                C24750yX.A0C(interfaceC164647mXA6k);
                return interfaceC164647mXA6k;
            default:
                C6BA c6ba = (C6BA) this.A01;
                String strAMf2 = c6ba.AMf(this.A03);
                C24750yX.A0C(strAMf2);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                C148256vi c148256vi = (C148256vi) this.A02;
                try {
                    Uri uriA04 = C0C4.A04(strAMf2);
                    if (uriA04 != null) {
                        Uri uri = (Uri) ((C188628un) AbstractC29061Hl.A04(c148256vi.A0A, fbUserSession, 131266)).A00.AsH(uriA04);
                        if (uri != null) {
                            C148256vi.A01(uri, c148256vi);
                        } else if ((c148256vi.A04 == null || !"mms".equals(uriA04.getAuthority())) && ((FbDataConnectionManager) c148256vi.A0C.A00.get()).A04() == EnumC57652i8.A07) {
                            InterfaceC22246AiQ interfaceC22246AiQ = c148256vi.A05;
                            if (interfaceC22246AiQ != null) {
                                interfaceC22246AiQ.C8e();
                            }
                        } else {
                            C148256vi.A00(uriA04, fbUserSession, c6ba, c148256vi, true);
                        }
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                return C0Es.A00;
        }
    }
}
