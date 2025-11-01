package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.common.dextricks.Constants;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Skg */
/* loaded from: classes11.dex */
public abstract class AbstractC57293Skg {
    public void A00() {
        WeakReference weakReference = ((C56370S3p) this).A00;
        if (weakReference.get() == null || !((S8P) weakReference.get()).A0I) {
            return;
        }
        S8P s8p = (S8P) weakReference.get();
        MutableLiveData mutableLiveDataA0A = s8p.A0D;
        if (mutableLiveDataA0A == null) {
            mutableLiveDataA0A = AbstractC22352AkD.A0A();
            s8p.A0D = mutableLiveDataA0A;
        }
        S8P.A00(mutableLiveDataA0A, true);
    }

    public void A01(int i, CharSequence charSequence) {
        WeakReference weakReference = ((C56370S3p) this).A00;
        if (weakReference.get() == null || ((S8P) weakReference.get()).A0J || !((S8P) weakReference.get()).A0I) {
            return;
        }
        S8P s8p = (S8P) weakReference.get();
        C57287SkL c57287SkL = new C57287SkL();
        c57287SkL.A00 = i;
        c57287SkL.A01 = charSequence;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MutableLiveData mutableLiveDataA0A = s8p.A08;
        if (mutableLiveDataA0A == null) {
            mutableLiveDataA0A = AbstractC22352AkD.A0A();
            s8p.A08 = mutableLiveDataA0A;
        }
        S8P.A00(mutableLiveDataA0A, c57287SkL);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C57118Sel c57118Sel) {
        WeakReference weakReference = ((C56370S3p) this).A00;
        if (weakReference.get() == null || !((S8P) weakReference.get()).A0I) {
            return;
        }
        if (c57118Sel.A00 == -1) {
            C58563TSr c58563TSr = c57118Sel.A01;
            S8P s8p = (S8P) weakReference.get();
            C46883MUi c46883MUi = s8p.A06;
            if (c46883MUi != null) {
                int iA00 = N46.A00(s8p.A05, c46883MUi);
                if ((iA00 & 32767) != 0) {
                    int i = (iA00 & Constants.LOAD_RESULT_PGO) != 0 ? -1 : 2;
                    c57118Sel = new C57118Sel();
                    c57118Sel.A01 = c58563TSr;
                    c57118Sel.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
        }
        S8P s8p2 = (S8P) weakReference.get();
        MutableLiveData mutableLiveDataA0A = s8p2.A0A;
        if (mutableLiveDataA0A == null) {
            mutableLiveDataA0A = AbstractC22352AkD.A0A();
            s8p2.A0A = mutableLiveDataA0A;
        }
        S8P.A00(mutableLiveDataA0A, c57118Sel);
    }
}
