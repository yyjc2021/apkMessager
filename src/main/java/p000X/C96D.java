package p000X;

import android.app.Application;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.lifecycle.AndroidViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.96D, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C96D extends AndroidViewModel {
    public final C0X0 A00;
    public final C273418w A01;
    public final InterfaceC187048r6 A02;
    public final InterfaceC22305AjS A03;
    public final C181488gO A04;
    public final InterfaceC187018r0 A05;
    public final FbUserSession A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C96D(Application application, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        super(application);
        C24750yX.A0G(application, 2);
        this.A06 = fbUserSession;
        this.A03 = interfaceC22305AjS;
        this.A04 = c181488gO;
        this.A02 = interfaceC187048r6;
        this.A05 = interfaceC187018r0;
        this.A00 = c0x0;
        this.A01 = C273518x.A00(284);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final CharSequence A00(InterfaceC22305AjS interfaceC22305AjS, C96D c96d) {
        String strA0t;
        String strA0q = ((HT4) interfaceC22305AjS).A0q();
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        if (c118275hOAzx == null || (strA0t = c118275hOAzx.A0t(-628465240)) == null || AbstractC18130li.A0Q(strA0t)) {
            return strA0q;
        }
        Application application = c96d.application;
        C24750yX.A0K(application, AbstractC22351AkC.A00(13));
        SpannableString spannableString = new SpannableString(AbstractC165617oR.A0t(application.getResources(), strA0t, strA0q, 2132033392));
        spannableString.setSpan(new StyleSpan(1), 0, strA0t.length(), 33);
        return spannableString;
    }

    public static final String A01(InterfaceC22305AjS interfaceC22305AjS, C96D c96d) {
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        if (c118275hOAzx == null) {
            return null;
        }
        C0C9 c0c9 = (C0C9) C273418w.A0D(c96d.A01);
        String strA0t = c118275hOAzx.A0t(243764420);
        String strA0t2 = c118275hOAzx.A0t(-1103796227);
        String strA0t3 = c118275hOAzx.A0t(-1383636348);
        return c0c9.A04(strA0t3 != null ? AbstractC18180ln.A0g(strA0t3) : null, strA0t, strA0t2, false);
    }

    public final MigColorScheme A02() {
        MigColorScheme migColorSchemeB0P;
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        if (interfaceC187048r6 != null && (migColorSchemeB0P = interfaceC187048r6.B0P()) != null) {
            return migColorSchemeB0P;
        }
        Application application = this.application;
        C24750yX.A0K(application, AbstractC22351AkC.A00(13));
        return AbstractC93754aD.A0Z(application.getApplicationContext(), 66203);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A03() {
        if (A04()) {
            return true;
        }
        InterfaceC22305AjS interfaceC22305AjS = this.A03;
        CharSequence charSequenceA00 = A00(interfaceC22305AjS, this);
        if (charSequenceA00 != null && !AbstractC18130li.A0Q(charSequenceA00)) {
            return true;
        }
        HT4 ht4 = (HT4) interfaceC22305AjS;
        String strA0t = ht4.A0t(1752000145);
        return ((strA0t == null && (strA0t = ht4.A0i()) == null) || AbstractC18130li.A0Q(strA0t)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A04() {
        boolean z;
        String strA01 = A01(this.A03, this);
        if (strA01 != null) {
            z = AbstractC18130li.A0Q(strA01);
        }
        return !z;
    }
}
