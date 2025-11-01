package p000X;

import java.util.AbstractMap;

/* renamed from: X.4FU, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4FU implements C0L7 {
    @Override // p000X.C0L7
    public C0LQ Agw() {
        C4VL c4vl;
        C92864Wx c92864Wx;
        return (!(this instanceof C91764Qe) || (c4vl = (C4VL) ((C91764Qe) this).A07.get()) == null || (c92864Wx = c4vl.A06) == null) ? C77503ip.A00 : c92864Wx;
    }

    @Override // p000X.C0L7
    public boolean BZ6(int i) {
        C92094Sh c92094Sh;
        InterfaceC76473fO interfaceC76473fO;
        InterfaceC08480Fn interfaceC08480Fn;
        int iIndexOfKey;
        if (!(this instanceof C91764Qe)) {
            return false;
        }
        C91764Qe c91764Qe = (C91764Qe) this;
        C4VL c4vl = (C4VL) c91764Qe.A07.get();
        if (c4vl == null || (c92094Sh = c4vl.A04) == null) {
            return false;
        }
        C0M4 c0m4 = ((C92414Tu) c91764Qe.A0D.get()).A00;
        boolean z = C1FS.A00;
        return ((c91764Qe.A03 == null || !C18P.A1Z(C77953jk.A01)) && ((interfaceC76473fO = c92094Sh.A00) == null || interfaceC76473fO.indexOfKey(i) < 0)) || ((interfaceC08480Fn = c4vl.A02.A00) != null && (iIndexOfKey = interfaceC08480Fn.indexOfKey(i)) >= 0 && (((InterfaceC93244Yk) interfaceC08480Fn.valueAt(iIndexOfKey)).BZF(Long.valueOf(((InterfaceC80933pM) c0m4.get()).BMR().A00).longValue()) ^ true));
    }

    @Override // p000X.C0L7
    public boolean Bls(int i) {
        C77953jk c77953jk;
        if (!(this instanceof C91764Qe) || (c77953jk = ((C91764Qe) this).A03) == null) {
            return true;
        }
        return c77953jk.A01(i);
    }

    @Override // p000X.C0L7
    public int CsL(int i, String str) {
        C4VL c4vl;
        C92054Sd c92054Sd;
        AbstractMap abstractMap;
        Number number;
        return (!(this instanceof C91764Qe) || (c4vl = (C4VL) ((C91764Qe) this).A07.get()) == null || (c92054Sd = c4vl.A05) == null || (abstractMap = (AbstractMap) c92054Sd.A00.get(i)) == null || (number = (Number) abstractMap.get(str)) == null) ? i : number.intValue();
    }
}
