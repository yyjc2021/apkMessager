package p000X;

import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import java.util.List;

/* renamed from: X.AxB */
/* loaded from: classes6.dex */
public final class C23104AxB extends AndroidViewModel {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public List A09;
    public C0WC A0A;
    public C0WF A0B;
    public boolean A0C;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, C23104AxB c23104AxB, Integer num, String str) {
        Object value;
        C22381Akh c22381Akh;
        Integer num2;
        boolean z;
        BTR btr;
        C0WC c0wc = c23104AxB.A0A;
        Integer num3 = (Integer) ((C22381Akh) c0wc.getValue()).A05;
        do {
            value = c0wc.getValue();
            c22381Akh = (C22381Akh) value;
            num2 = C0RG.A01;
            if (!c23104AxB.A09.isEmpty()) {
                z = c23104AxB.A0C ? false : true;
            }
        } while (!c0wc.AH4(value, C22381Akh.A01(null, new BTL(num, str, z), null, c22381Akh, num2, num3, null, 476, false)));
        BQ2 bq2A00 = C27784D4a.A00(c23104AxB.A06);
        if (bq2A00 == null || (btr = bq2A00.A01) == null) {
            A01(c23104AxB, null);
        } else {
            AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C29026Dlo(c23104AxB, btr, context, str, null, 11), ViewModelKt.getViewModelScope(c23104AxB), 2);
        }
    }

    public static final void A01(C23104AxB c23104AxB, String str) {
        Object value;
        C0WC c0wc = c23104AxB.A0A;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C22381Akh.A01(null, null, null, (C22381Akh) value, null, null, str, StringTreeSet.OFFSET_BASE_ENCODING, true)));
    }
}
