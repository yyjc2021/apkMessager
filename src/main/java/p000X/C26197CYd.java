package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.CYd */
/* loaded from: classes6.dex */
public final class C26197CYd {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public CLZ A08;

    public final void A00() {
        CharSequence charSequenceSubSequence;
        C27504CwJ c27504CwJ = (C27504CwJ) C273418w.A0D(this.A06);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c27504CwJ.A00);
        C28061Ce c28061Ce = C1DM.A7j;
        String strBGH = fbSharedPreferencesA0B.BGH(AbstractC93754aD.A0a(c27504CwJ.A01, c28061Ce));
        if (strBGH == null) {
            strBGH = "";
        }
        String strA0r = AbstractC93744aC.A0r(strBGH);
        char[] cArr = {','};
        C24750yX.A0G(strA0r, 0);
        int length = strA0r.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (strA0r.charAt(length) != cArr[0]) {
                    charSequenceSubSequence = strA0r.subSequence(0, length + 1);
                    break;
                } else if (i < 0) {
                    break;
                } else {
                    length = i;
                }
            }
        } else {
            charSequenceSubSequence = "";
        }
        String string = charSequenceSubSequence.toString();
        C27171Cq2 c27171Cq2 = (C27171Cq2) C273418w.A0D(this.A07);
        C24750yX.A0G(string, 1);
        Long l = c27171Cq2.A00;
        if (l != null) {
            AbstractC93744aC.A0O(c27171Cq2.A01).flowAnnotate(l.longValue(), "THREAD_MANAGER_THREADS_VIEWED", string);
        }
        ((C27504CwJ) C273418w.A0D(this.A06)).A00(CLZ.A02.toString());
        C27504CwJ c27504CwJ2 = (C27504CwJ) C273418w.A0D(this.A06);
        C48c c48cA0A = C273418w.A0A(c27504CwJ2.A00);
        c48cA0A.Co4(AbstractC93754aD.A0a(c27504CwJ2.A01, c28061Ce));
        c48cA0A.commitImmediately();
        C27171Cq2 c27171Cq22 = (C27171Cq2) C273418w.A0D(this.A07);
        Long l2 = c27171Cq22.A00;
        if (l2 != null) {
            AbstractC22360AkL.A1A(c27171Cq22.A01, l2.longValue());
        }
    }

    public final void A01() {
        SettableFuture settableFutureA00;
        AbstractC22357AkI.A0G(this.A03).A00(this.A01, EnumC25924CJw.A05);
        int iOrdinal = this.A08.ordinal();
        if (iOrdinal == 0) {
            settableFutureA00 = D8N.A00((D8N) C273418w.A0D(this.A05), Integer.MAX_VALUE);
        } else if (iOrdinal == 2) {
            settableFutureA00 = D8N.A01((D8N) C273418w.A0D(this.A05), true);
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            settableFutureA00 = D8N.A01((D8N) C273418w.A0D(this.A05), false);
        }
        C273418w.A0J(this.A04, C28534DcO.A00(this, 69), settableFutureA00);
    }
}
