package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class DEZ implements TextWatcher {
    public int A00;
    public int A01;
    public C27132CpO A02;
    public AtomicBoolean A03;

    private final void A00(int i, int i2, String str) {
        int iMin = Math.min(AbstractC22358AkJ.A06(str), i2 - i);
        for (int i3 = 0; i3 < iMin; i3++) {
            C27132CpO c27132CpO = this.A02;
            int i4 = i + i3;
            String strValueOf = String.valueOf((char) str.codePointAt(i3));
            C24750yX.A0G(strValueOf, 1);
            C41681s6 c41681s6 = c27132CpO.A00;
            List list = c27132CpO.A01;
            C25508Bxk.A0A(c41681s6, (C57162hE) list.get(i4), strValueOf);
            C25508Bxk.A09(c41681s6, (C57162hE) list.get(i4), 1, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void afterTextChanged(Editable editable) {
        C41681s6 c41681s6;
        C27132CpO c27132CpO;
        if (editable == null) {
            throw C18N.A0k();
        }
        AtomicBoolean atomicBoolean = this.A03;
        if (atomicBoolean.get()) {
            return;
        }
        int i = this.A01;
        int i2 = this.A00;
        boolean zA1P = AnonymousClass001.A1P(i2, i - 1);
        int iA06 = AbstractC22358AkJ.A06(editable.toString());
        if (iA06 > 2) {
            String strA00 = D0Q.A00(editable.toString(), i, i2);
            int iA062 = AbstractC22358AkJ.A06(strA00);
            if (iA062 == i) {
                A00(0, i, strA00);
                c27132CpO = this.A02;
            } else {
                A00(i2, i, strA00);
                c27132CpO = this.A02;
                i = i2 + iA062;
            }
            AbstractC22357AkI.A1I(c27132CpO.A00, c27132CpO.A01, i - 1);
            return;
        }
        if (iA06 != 2) {
            if (iA06 > 0) {
            }
            C27132CpO c27132CpO2 = this.A02;
            if (iA06 == 0) {
                atomicBoolean.set(true);
                int i3 = i2 + 1;
                while (i3 < i) {
                    CharSequence charSequenceA06 = C25508Bxk.A06(c27132CpO2.A00, (C57162hE) c27132CpO2.A01.get(i3));
                    C24750yX.A0C(charSequenceA06);
                    if (charSequenceA06.length() <= 0) {
                        break;
                    } else {
                        i3++;
                    }
                }
                for (int i4 = i3; i4 < i3; i4++) {
                    C41681s6 c41681s62 = c27132CpO2.A00;
                    List list = c27132CpO2.A01;
                    CharSequence charSequenceA062 = C25508Bxk.A06(c41681s62, (C57162hE) list.get(i4));
                    C24750yX.A0C(charSequenceA062);
                    C25508Bxk.A0A(c41681s62, (C57162hE) list.get(i4 - 1), charSequenceA062);
                }
                if (i2 != i3 - 1) {
                    C25508Bxk.A0A(c27132CpO2.A00, (C57162hE) c27132CpO2.A01.get(i3 - 1), "");
                }
                if (i2 - 1 >= 0) {
                    AbstractC22357AkI.A1I(c27132CpO2.A00, c27132CpO2.A01, i2 - 1);
                }
                atomicBoolean.set(false);
            }
            c41681s6 = c27132CpO2.A00;
            if (c41681s6.A02 == null) {
                c41681s6.A0T(AbstractC165627oS.A0W(c41681s6, 0), "updateState:EbSetupRecoveryCodeTextInputComponent.updateRecoveryCode");
                return;
            }
            return;
        }
        editable.delete(0, 1);
        if (!zA1P) {
            C27132CpO c27132CpO3 = this.A02;
            AbstractC22357AkI.A1I(c27132CpO3.A00, c27132CpO3.A01, i2 + 1);
        }
        C27132CpO c27132CpO22 = this.A02;
        if (iA06 == 0) {
        }
        c41681s6 = c27132CpO22.A00;
        if (c41681s6.A02 == null) {
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
