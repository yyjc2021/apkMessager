package p000X;

import android.content.Context;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* loaded from: classes7.dex */
public final class HDC implements Runnable {
    public static final String __redex_internal_original_name = "ThreadTitleView$updateStatusTextView$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FFS A01;

    public HDC(FbUserSession fbUserSession, FFS ffs) {
        this.A01 = ffs;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x008f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        User userA0Y;
        User userA00;
        User userA002;
        C1CR c1cr;
        CharSequence text;
        FFS ffs = this.A01;
        TextView textView = ffs.A00;
        C48332Ba c48332Ba = ffs.A09;
        C24750yX.A0F(c48332Ba);
        User userA003 = c48332Ba.A00(ffs.A0A);
        C136096Zp c136096Zp = ffs.A06;
        C24750yX.A0F(c136096Zp);
        FbUserSession fbUserSession = this.A00;
        Context contextA0B = AbstractC93734aB.A0B(ffs);
        String string = (textView == null || (text = textView.getText()) == null) ? null : text.toString();
        if (string == null) {
            string = "";
        }
        Integer num = C0RG.A01;
        G1E g1e = ffs.A07;
        C24750yX.A0F(g1e);
        UserKey userKey = ffs.A0A;
        if (!C18N.A1X(C1CO.A08(), 36323938590282745L)) {
            C33952Fyl c33952Fyl = (C33952Fyl) C273418w.A0D(g1e.A00);
            if (userKey != null) {
                C5UL c5ul = c33952Fyl.A00;
                User userA004 = ((C48332Ba) C1C7.A05(fbUserSession, 65744)).A00(userKey);
                if ((userA004 == null || (c1cr = userA004.A0X) == null || c1cr == C1CR.A03 || c1cr == C1CR.A09) && !C5UL.A00(fbUserSession, userKey) && !c5ul.A02(fbUserSession, userKey) && (((userA0Y = C18P.A0Y()) == null || !C24750yX.areEqual(userA0Y.A17, userKey.f3830id)) && (((userA00 = ((C48332Ba) C1C7.A05(fbUserSession, 65744)).A00(userKey)) == null || !userA00.A27) && (((userA002 = ((C48332Ba) C1C7.A05(fbUserSession, 65744)).A00(userKey)) == null || !userA002.A1l) && C273418w.A0D(g1e.A01) == C02P.A0Q && !C18P.A1P(69407))))) {
                    z = true;
                } else {
                    z = false;
                    if (ffs.A0C) {
                    }
                }
            }
        }
        String strA05 = c136096Zp.A05(contextA0B, fbUserSession, userA003, num, string, z);
        if (strA05 == null || strA05.length() == 0 || strA05.equals(contextA0B.getString(2132030030))) {
            ECH.A1C(textView);
            textView.setText("");
        } else {
            C24750yX.A0F(textView);
            textView.setVisibility(0);
            textView.setText(strA05);
        }
    }
}
