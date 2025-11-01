package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.autocomplete.event.SuggestionInputChangeEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DEW implements TextWatcher {
    public FbUserSession A00;
    public DAM A01;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        InterfaceC30104E8q interfaceC30104E8q;
        ThreadKey threadKeyBIw;
        boolean z;
        int length;
        C24750yX.A0G(editable, 0);
        DAM dam = this.A01;
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        if (!((C181618gk) C273418w.A0D(dam.A02)).A01(fbUserSession) || (interfaceC30104E8q = dam.A07) == null || (threadKeyBIw = interfaceC30104E8q.BIw()) == null) {
            return;
        }
        if (ThreadKey.A0q(threadKeyBIw) || threadKeyBIw.A1L()) {
            AtomicBoolean atomicBoolean = dam.A0A;
            if (atomicBoolean.get()) {
                return;
            }
            if (editable.getSpanStart(dam.A0B.getValue()) != -1) {
                z = true;
                length = editable.getSpanStart(dam.A0B.getValue());
            } else {
                z = false;
                length = editable.length();
            }
            String strA05 = C24750yX.A05(editable.toString(), 0, length);
            C137236bs c137236bs = dam.A08;
            SuggestionInputChangeEvent suggestionInputChangeEvent = new SuggestionInputChangeEvent();
            suggestionInputChangeEvent.A00 = strA05;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, suggestionInputChangeEvent);
            String strA00 = dam.A06.A00(strA05);
            boolean zA04 = DAM.A04(dam);
            if (strA00 == null) {
                if (zA04 && !dam.A05()) {
                    DAM.A01(fbUserSession, dam, strA05);
                }
            } else if (zA04 && !dam.A05()) {
                DAM.A03(dam, strA00, length);
                return;
            }
            if (z) {
                AbstractC26583Cg8.A00(atomicBoolean, new C22457Alx(length, 26, editable));
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C24750yX.A0G(charSequence, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Long lValueOf;
        C24750yX.A0G(charSequence, 0);
        DAM dam = this.A01;
        if (dam.A0A.get()) {
            return;
        }
        CT2 ct2 = dam.A03;
        if (i3 != 0) {
            if (i3 > i2) {
                lValueOf = null;
            }
            C27059CoA c27059CoA = dam.A04;
            if (i3 == 0) {
                c27059CoA.A00 = i3 - i2 != 1;
                return;
            }
            return;
        }
        lValueOf = Long.valueOf(C273418w.A00(ct2.A00));
        ct2.A01 = lValueOf;
        C27059CoA c27059CoA2 = dam.A04;
        if (i3 == 0) {
        }
    }
}
