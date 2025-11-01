package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.GQe */
/* loaded from: classes7.dex */
public final class C34413GQe {
    public static final int[] A04 = {2132019316, 2132019318, 2132019317, 2132019315};
    public final Context A00;
    public final ThreadSummary A01;
    public final boolean A02;
    public final boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C34413GQe(Context context, ThreadSummary threadSummary) {
        boolean z;
        this.A00 = context;
        if (!threadSummary.A0i.A18()) {
            z = C2TH.A07(threadSummary);
        }
        this.A02 = z;
        this.A01 = threadSummary;
        this.A03 = ((GLG) C272118f.A01(101072)).A03();
    }

    private final String A00(List list, int i) {
        User user;
        String strA02;
        String str = "";
        if (i < list.size() && (user = (User) list.get(i)) != null) {
            if (user.A0C()) {
                String str2 = user.A0a.displayName;
                str = user.A1S;
                if (str2 == null || C24750yX.areEqual(str, str2)) {
                    C24750yX.A0F(str);
                } else {
                    strA02 = this.A00.getString(2132024216, str2, str);
                    C24750yX.A0C(strA02);
                }
            } else {
                if (user.A0D()) {
                    String str3 = user.A17;
                    if (str3 != null && str3.length() != 0) {
                        Name name = user.A0a;
                        String strA00 = name.A00();
                        C24750yX.A0C(strA00);
                        if (strA00.length() == 0) {
                            C4GG c4ggA0e = C18N.A0e(this.A01.A1B);
                            while (true) {
                                if (!c4ggA0e.hasNext()) {
                                    break;
                                }
                                ThreadParticipant threadParticipantA0O = ECH.A0O(c4ggA0e);
                                if (C24750yX.areEqual(C2NN.A00(threadParticipantA0O), user.A0n)) {
                                    if (threadParticipantA0O != null) {
                                        strA02 = threadParticipantA0O.A05.A0A.A00;
                                        if (strA02 == null) {
                                            return "";
                                        }
                                    }
                                }
                            }
                        } else {
                            strA02 = name.A00();
                        }
                    }
                } else {
                    strA02 = user.A0a.A02();
                }
                C24750yX.A0C(strA02);
            }
            return strA02;
        }
        return str;
    }

    public final String A01(int i) {
        String quantityString = (!this.A03 || this.A01.A0i.A11()) ? this.A00.getResources().getQuantityString(R.plurals._name_removed__res_0x7f12004a, i) : this.A00.getString(2132023280);
        C24750yX.A0F(quantityString);
        return quantityString;
    }

    public final String A02(List list) {
        String string;
        if (list.isEmpty()) {
            return "";
        }
        int size = list.size();
        int[] iArr = A04;
        int iMin = Math.min(size, 4) - 1;
        String strValueOf = String.valueOf(list.size() - 2);
        if (this.A02) {
            string = C18O.A0f(this.A00, A00(list, 0), 2132019323);
        } else if (!this.A03 || this.A01.A0i.A11()) {
            string = this.A00.getString(iArr[iMin], A00(list, 0), A00(list, 1), strValueOf);
        } else {
            string = this.A00.getString(2132023423);
        }
        C24750yX.A0C(string);
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A03(List list) throws Resources.NotFoundException {
        String quantityString;
        if (this.A02) {
            boolean z = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (C18N.A0Z(it).A0D()) {
                        z = true;
                        break;
                    }
                }
            }
            quantityString = this.A00.getString(z ? 2132019320 : 2132019324);
        } else if (this.A03) {
            boolean zA11 = this.A01.A0i.A11();
            int i = R.plurals._name_removed__res_0x7f12004b;
            if (zA11) {
                i = R.plurals._name_removed__res_0x7f120013;
            }
            quantityString = this.A00.getResources().getQuantityString(i, list.size(), AnonymousClass001.A1Z(list.size()));
        }
        C24750yX.A0C(quantityString);
        return quantityString;
    }
}
