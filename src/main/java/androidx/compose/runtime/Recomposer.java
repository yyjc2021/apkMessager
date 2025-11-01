package androidx.compose.runtime;

import android.util.Log;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC07270Ab;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56240Ryp;
import p000X.AbstractC57751SuZ;
import p000X.AnonymousClass001;
import p000X.C0WC;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C1GT;
import p000X.C24750yX;
import p000X.C2JQ;
import p000X.C2tq;
import p000X.C42121sv;
import p000X.C56856SYy;
import p000X.C57094Sdl;
import p000X.C58531TMa;
import p000X.C58604TZc;
import p000X.C58609TZi;
import p000X.C59779TxW;
import p000X.C59780TxX;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC60165UBv;
import p000X.InterfaceC880948m;
import p000X.InterfaceC89104Dm;
import p000X.S5M;
import p000X.S5N;
import p000X.SUM;
import p000X.T9n;
import p000X.TBY;
import p000X.THR;
import p000X.U09;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class Recomposer extends THR {
    public long A00;
    public C42121sv A01;
    public C42121sv A02;
    public C42121sv A03;
    public C2JQ A04;
    public C58609TZi A05;
    public TBY A06;
    public T9n A07;
    public C59779TxW A08;
    public C58531TMa A09;
    public Object A0A;
    public Throwable A0B;
    public List A0C;
    public List A0D;
    public List A0E;
    public List A0F;
    public Set A0G;
    public InterfaceC09530Lf A0H;
    public InterfaceC89104Dm A0I;
    public InterfaceC880948m A0J;
    public C2tq A0K;
    public C0WC A0L;
    public boolean A0M;
    public C57094Sdl A0N;
    public List A0O;
    public static final C0WC A0Q = AbstractC07270Ab.A00(U09.A03);
    public static final AtomicReference A0P = new AtomicReference(C18N.A0g());

    public static final List A00(Recomposer recomposer) {
        List list = recomposer.A0D;
        if (list != null) {
            return list;
        }
        List list2 = recomposer.A0C;
        List listA0v = list2.isEmpty() ? C17700kr.A00 : AnonymousClass001.A0v(list2);
        recomposer.A0D = listA0v;
        return listA0v;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC89104Dm A01(Recomposer recomposer) {
        SUM sum;
        C0WC c0wc = recomposer.A0L;
        if (AbstractC56224RyX.A0E(c0wc) > 0) {
            if (recomposer.A0N != null) {
                sum = SUM.A03;
            } else if (recomposer.A0J == null) {
                recomposer.A04 = AbstractC56240Ryp.A04();
                recomposer.A08.A08();
                if (A05(recomposer)) {
                    sum = SUM.A04;
                }
            } else {
                sum = (recomposer.A08.A00 == 0 && recomposer.A04.A01 == 0 && recomposer.A0E.isEmpty() && recomposer.A0F.isEmpty() && !A05(recomposer) && recomposer.A02.A01 == 0) ? SUM.A02 : SUM.A05;
            }
            c0wc.D60(sum);
            if (sum != SUM.A05) {
                return null;
            }
            InterfaceC89104Dm interfaceC89104Dm = recomposer.A0I;
            recomposer.A0I = null;
            return interfaceC89104Dm;
        }
        Iterator it = A00(recomposer).iterator();
        while (it.hasNext()) {
            it.next();
        }
        recomposer.A0C.clear();
        recomposer.A0D = C17700kr.A00;
        recomposer.A04 = AbstractC56240Ryp.A04();
        recomposer.A08.A08();
        recomposer.A0E.clear();
        recomposer.A0F.clear();
        recomposer.A0O = null;
        InterfaceC89104Dm interfaceC89104Dm2 = recomposer.A0I;
        if (interfaceC89104Dm2 != null) {
            interfaceC89104Dm2.ADx(null);
        }
        recomposer.A0I = null;
        recomposer.A0N = null;
        return null;
    }

    public static final void A02(InterfaceC60165UBv interfaceC60165UBv, Recomposer recomposer) {
        List listA0t = recomposer.A0O;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
            recomposer.A0O = listA0t;
        }
        if (!listA0t.contains(interfaceC60165UBv)) {
            listA0t.add(interfaceC60165UBv);
        }
        if (recomposer.A0C.remove(interfaceC60165UBv)) {
            recomposer.A0D = null;
        }
    }

    public static final void A03(InterfaceC60165UBv interfaceC60165UBv, Recomposer recomposer, Throwable th) {
        if (!AnonymousClass001.A1U(A0P.get()) || (th instanceof C56856SYy)) {
            synchronized (recomposer.A0A) {
                C57094Sdl c57094Sdl = recomposer.A0N;
                if (c57094Sdl != null) {
                    throw c57094Sdl.A00;
                }
                C57094Sdl c57094Sdl2 = new C57094Sdl();
                c57094Sdl2.A00 = th;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                recomposer.A0N = c57094Sdl2;
            }
            throw th;
        }
        synchronized (recomposer.A0A) {
            Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
            recomposer.A0E.clear();
            recomposer.A08.A08();
            recomposer.A04 = AbstractC56240Ryp.A04();
            recomposer.A0F.clear();
            recomposer.A02.A0B();
            recomposer.A03.A0B();
            C57094Sdl c57094Sdl3 = new C57094Sdl();
            c57094Sdl3.A00 = th;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            recomposer.A0N = c57094Sdl3;
            if (interfaceC60165UBv != null) {
                A02(interfaceC60165UBv, recomposer);
            }
            A01(recomposer);
        }
    }

    public static final void A04(S5M s5m) {
        try {
            if (s5m.A0M() instanceof S5N) {
                throw AnonymousClass001.A0P("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            s5m.A0A();
        }
    }

    public static final boolean A05(Recomposer recomposer) {
        return !recomposer.A0M && (recomposer.A05.A03.get() & 134217727) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A06(Recomposer recomposer) {
        boolean z;
        synchronized (recomposer.A0A) {
            if (recomposer.A04.A01 == 0 && recomposer.A08.A00 == 0) {
                z = false;
                if (A05(recomposer)) {
                }
            } else {
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A07(Recomposer recomposer) {
        AtomicReference atomicReference;
        Object obj;
        C59780TxX c59780TxX;
        boolean z;
        Object obj2 = recomposer.A0A;
        synchronized (obj2) {
            if (recomposer.A04.A01 == 0) {
                z = (recomposer.A08.A00 == 0 && !A05(recomposer) && recomposer.A02.A01 == 0) ? false : true;
            } else {
                List listA00 = A00(recomposer);
                C2JQ c2jq = recomposer.A04;
                C59780TxX c59780TxX2 = new C59780TxX();
                c59780TxX2.A00 = c2jq;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                recomposer.A04 = AbstractC56240Ryp.A04();
                try {
                    int size = listA00.size();
                    for (int i = 0; i < size; i++) {
                        C58604TZc c58604TZc = (C58604TZc) ((InterfaceC60165UBv) listA00.get(i));
                        do {
                            atomicReference = c58604TZc.A0C;
                            obj = atomicReference.get();
                            if (obj == null || obj.equals(AbstractC57751SuZ.A00)) {
                                c59780TxX = c59780TxX2;
                            } else if (obj instanceof Set) {
                                c59780TxX = new Set[]{(Set) obj, c59780TxX2};
                            } else {
                                if (!(obj instanceof Object[])) {
                                    throw C18P.A0d(atomicReference, "corrupt pendingModifications: ", AnonymousClass001.A0k());
                                }
                                Object[] objArr = (Object[]) obj;
                                C24750yX.A0G(objArr, 0);
                                int length = objArr.length;
                                Object[] objArrCopyOf = Arrays.copyOf(objArr, length + 1);
                                objArrCopyOf[length] = c59780TxX2;
                                c59780TxX = objArrCopyOf;
                            }
                        } while (!C1GT.A00(atomicReference, obj, c59780TxX));
                        if (obj == null) {
                            synchronized (c58604TZc.A0A) {
                                try {
                                    C58604TZc.A02(c58604TZc);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (AbstractC56224RyX.A0E(recomposer.A0L) <= 0) {
                            break;
                        }
                    }
                    synchronized (obj2) {
                        if (A01(recomposer) != null) {
                            throw AnonymousClass001.A0P("called outside of runRecomposeAndApplyChanges");
                        }
                        if (recomposer.A08.A00 != 0 || A05(recomposer) || recomposer.A02.A01 != 0) {
                        }
                    }
                } catch (Throwable th2) {
                    synchronized (obj2) {
                        recomposer.A04.A0B(c59780TxX2);
                        throw th2;
                    }
                }
            }
        }
        return z;
    }

    public final void A0O() {
        synchronized (this.A0A) {
            C0WC c0wc = this.A0L;
            if (((SUM) c0wc.getValue()).compareTo(SUM.A02) >= 0) {
                c0wc.D60(SUM.A07);
            }
        }
        this.A0K.ADv(null);
    }
}
