package p000X;

import android.app.Application;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Hr1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37456Hr1 extends AndroidViewModel implements TextWatcher {
    public Application A00;
    public AnonymousClass473 A01;
    public C41805Jnw A02;
    public C41854JqZ A03;
    public C42000JtW A04;
    public JYL A05;
    public ImagineCreateParams A06;
    public String A07;
    public List A08;
    public Function2 A09;
    public C0WC A0A;
    public C0WF A0B;

    public static final boolean A00(C37456Hr1 c37456Hr1, CharSequence charSequence) {
        List list = c37456Hr1.A08;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C03L) it.next()).A08(charSequence)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.A05.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String string;
        boolean z;
        Object value;
        JZF jzf;
        Object value2;
        JZF jzf2;
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        String strA0r = AbstractC93744aC.A0r(string);
        ImagineCreateParams imagineCreateParams = this.A06;
        if (!imagineCreateParams.A0Y) {
            z = A00(this, strA0r);
        }
        AnonymousClass473 anonymousClass473 = this.A01;
        if (AbstractC41824JoH.A02(anonymousClass473, imagineCreateParams) && z) {
            this.A05.A00();
            C0WC c0wc = this.A0A;
            do {
                value2 = c0wc.getValue();
                JZF jzf3 = (JZF) value2;
                C42813KMk c42813KMk = C42813KMk.A00;
                String str = jzf3.A02;
                boolean z2 = jzf3.A03;
                C24750yX.A0G(str, 3);
                jzf2 = new JZF();
                jzf2.A00 = c42813KMk;
                jzf2.A01 = null;
                jzf2.A02 = str;
                jzf2.A03 = z2;
            } while (!AbstractC36436HSr.A1Z(value2, jzf2, c0wc));
            return;
        }
        if (strA0r.length() >= 7 && C42031JuB.A06(anonymousClass473)) {
            JYL jyl = this.A05;
            C24750yX.A0G(anonymousClass473, 0);
            C1BN.A0A();
            jyl.A01(strA0r, C18O.A0k(C1CO.A08(), 36887167708890836L));
            return;
        }
        C0WC c0wc2 = this.A0A;
        do {
            value = c0wc2.getValue();
            JZF jzf4 = (JZF) value;
            C42812KMj c42812KMj = C42812KMj.A00;
            String str2 = jzf4.A02;
            boolean z3 = jzf4.A03;
            C24750yX.A0G(str2, 3);
            jzf = new JZF();
            jzf.A00 = c42812KMj;
            jzf.A01 = null;
            jzf.A02 = str2;
            jzf.A03 = z3;
        } while (!AbstractC36436HSr.A1Z(value, jzf, c0wc2));
    }
}
