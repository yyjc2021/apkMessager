package p000X;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p002ui.layout.SubcomposeSlotReusePolicy;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.Snapshot;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TZa */
/* loaded from: classes11.dex */
public final class C58602TZa implements U95 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C42121sv A04;
    public C42121sv A05;
    public C42121sv A06;
    public C42121sv A07;
    public THR A08;
    public C59779TxW A09;
    public C58711TbN A0A;
    public C58718TbV A0B;
    public C55007RWq A0C;
    public SubcomposeSlotReusePolicy A0D;
    public C58734Tbl A0E;

    /* JADX WARN: Removed duplicated region for block: B:56:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C58734Tbl A00(C58602TZa c58602TZa, Object obj) {
        int i;
        if (c58602TZa.A03 != 0) {
            List listA07 = c58602TZa.A0E.A0Z.A00.A07();
            int size = listA07.size() - c58602TZa.A02;
            int i2 = size - c58602TZa.A03;
            int i3 = size - 1;
            while (true) {
                if (i3 < i2) {
                    i = -1;
                    break;
                }
                Object objA04 = c58602TZa.A05.A04(listA07.get(i3));
                C24750yX.A0F(objA04);
                if (C24750yX.areEqual(((C57182SiC) objA04).A02, obj)) {
                    i = i3;
                    break;
                }
                i3--;
            }
            if (i == -1) {
                i3 = size - 1;
                while (i3 >= i2) {
                    Object objA042 = c58602TZa.A05.A04(listA07.get(i3));
                    C24750yX.A0F(objA042);
                    C57182SiC c57182SiC = (C57182SiC) objA042;
                    Object obj2 = c57182SiC.A02;
                    if (obj2 == TIp.A00 || c58602TZa.A0D.A9R(obj, obj2)) {
                        c57182SiC.A02 = obj;
                        i = i3;
                        if (i != -1) {
                            if (i3 != i2) {
                                A02(c58602TZa, i3, i2);
                            }
                            c58602TZa.A03--;
                            C58734Tbl c58734Tbl = (C58734Tbl) listA07.get(i2);
                            Object objA043 = c58602TZa.A05.A04(c58734Tbl);
                            C24750yX.A0F(objA043);
                            C57182SiC c57182SiC2 = (C57182SiC) objA043;
                            c57182SiC2.A00 = AbstractC58634Ta7.A03(true);
                            c57182SiC2.A06 = true;
                            c57182SiC2.A05 = true;
                            return c58734Tbl;
                        }
                    } else {
                        i3--;
                    }
                }
            } else if (i != -1) {
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01(C57182SiC c57182SiC, boolean z) {
        InterfaceC60164UBu interfaceC60164UBu;
        if (z || !c57182SiC.A04) {
            c57182SiC.A00 = AbstractC58634Ta7.A03(false);
            if (!z) {
            }
            interfaceC60164UBu = c57182SiC.A01;
            if (interfaceC60164UBu == null) {
                interfaceC60164UBu.deactivate();
                return;
            }
            return;
        }
        MutableState.A01(c57182SiC.A00, false);
        View view = (View) TIq.A00(this.A0E);
        if (view.isAttachedToWindow()) {
            final C56252Rz4 c56252Rz4 = new C56252Rz4(c57182SiC, 3);
            Handler handler = view.getHandler();
            if (handler == null) {
                throw AnonymousClass001.A0L("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
            handler.postAtFrontOfQueue(new Runnable() { // from class: X.Tsx
                public static final String __redex_internal_original_name = "AndroidComposeView$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    Function0 function0 = c56252Rz4;
                    C0T6.A01("AndroidOwner:outOfFrameExecutor", 145759397);
                    try {
                        function0.invoke();
                        C0T6.A00(-1452071654);
                    } catch (Throwable th) {
                        C0T6.A00(-676037531);
                        throw th;
                    }
                }
            });
            return;
        }
        if (c57182SiC.A04) {
            return;
        }
        interfaceC60164UBu = c57182SiC.A01;
        if (interfaceC60164UBu == null) {
        }
    }

    public static final void A02(C58602TZa c58602TZa, int i, int i2) {
        C58734Tbl c58734Tbl = c58602TZa.A0E;
        c58734Tbl.A0L = true;
        c58734Tbl.A0W(i, i2, 1);
        c58734Tbl.A0L = false;
    }

    public static final void A03(C58602TZa c58602TZa, C58734Tbl c58734Tbl, Object obj, Function2 function2) {
        C42121sv c42121sv = c58602TZa.A05;
        Object objA04 = c42121sv.A04(c58734Tbl);
        Object obj2 = objA04;
        if (objA04 == null) {
            Function2 function22 = AbstractC57767Sup.A00;
            C57182SiC c57182SiC = new C57182SiC();
            c57182SiC.A02 = obj;
            c57182SiC.A03 = function22;
            c57182SiC.A01 = null;
            c57182SiC.A00 = AbstractC58634Ta7.A03(AnonymousClass001.A0K());
            c42121sv.A0E(c58734Tbl, c57182SiC);
            obj2 = c57182SiC;
        }
        C57182SiC c57182SiC2 = (C57182SiC) obj2;
        boolean zA1T = true;
        boolean zA1X = AbstractC93744aC.A1X(c57182SiC2.A03, function2);
        InterfaceC60164UBu interfaceC60164UBu = c57182SiC2.A01;
        if (interfaceC60164UBu != null) {
            C58604TZc c58604TZc = (C58604TZc) interfaceC60164UBu;
            synchronized (c58604TZc.A0A) {
                zA1T = C18O.A1T(c58604TZc.A01.A01);
            }
        }
        if (zA1X || zA1T || c57182SiC2.A05) {
            c57182SiC2.A03 = function2;
            Snapshot snapshotA02 = TUt.A02();
            Function1 function1A07 = snapshotA02 != null ? snapshotA02.A07() : null;
            Snapshot snapshotA03 = TUt.A03(snapshotA02);
            try {
                C58734Tbl c58734Tbl2 = c58602TZa.A0E;
                c58734Tbl2.A0L = true;
                InterfaceC60164UBu c58604TZc2 = c57182SiC2.A01;
                THR thr = c58602TZa.A08;
                if (thr == null) {
                    throw AnonymousClass001.A0P("parent composition reference not set");
                }
                if (c58604TZc2 == null || ((C58604TZc) c58604TZc2).A00 == 3) {
                    ViewGroup.LayoutParams layoutParams = AbstractC57773Suv.A00;
                    TZZ tzz = new TZZ();
                    tzz.A01 = c58734Tbl;
                    tzz.A02 = AnonymousClass001.A0t();
                    tzz.A00 = c58734Tbl;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c58604TZc2 = new C58604TZc(tzz, thr);
                }
                c57182SiC2.A01 = c58604TZc2;
                Function2 function2A01 = c57182SiC2.A03;
                if (((AndroidComposeView) TIq.A00(c58602TZa.A0E)).isAttachedToWindow()) {
                    c57182SiC2.A04 = false;
                } else {
                    c57182SiC2.A04 = true;
                    function2A01 = AbstractC58461THe.A01(new C22476AmG(1, c57182SiC2, function2A01), 1524156494, true);
                }
                if (c57182SiC2.A06) {
                    C58604TZc c58604TZc3 = (C58604TZc) c58604TZc2;
                    synchronized (c58604TZc3.A0A) {
                        if (c58604TZc3.A00 == 1) {
                            c58604TZc3.A00 = 0;
                        }
                    }
                    int i = c58604TZc3.A00;
                    if (i != 0) {
                        throw AnonymousClass001.A0P(i != 1 ? i != 2 ? "The composition is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed." : "The composition should be activated before setting content.");
                    }
                    C11000Sk c11000Sk = c58604TZc3.A06;
                    c11000Sk.A02 = 100;
                    c11000Sk.A0a = true;
                    c58604TZc3.A02 = function2A01;
                    c58604TZc3.A07.A0J(c58604TZc3, function2A01);
                    if (c11000Sk.A0X || c11000Sk.A02 != 100) {
                        throw AnonymousClass001.A0L("Cannot disable reuse from root if it was caused by other groups");
                    }
                    c11000Sk.A02 = -1;
                    c11000Sk.A0a = false;
                } else {
                    c58604TZc2.Cxg(function2A01);
                }
                c57182SiC2.A06 = false;
                c58734Tbl2.A0L = false;
                TUt.A06(snapshotA02, snapshotA03, function1A07);
                c57182SiC2.A05 = false;
            } catch (Throwable th) {
                TUt.A06(snapshotA02, snapshotA03, function1A07);
                throw th;
            }
        }
    }

    public static final void A04(C58602TZa c58602TZa, boolean z) {
        c58602TZa.A02 = 0;
        c58602TZa.A06.A0B();
        List listA07 = c58602TZa.A0E.A0Z.A00.A07();
        int size = listA07.size();
        if (c58602TZa.A03 != size) {
            c58602TZa.A03 = size;
            Snapshot snapshotA02 = TUt.A02();
            Function1 function1A07 = snapshotA02 != null ? snapshotA02.A07() : null;
            Snapshot snapshotA03 = TUt.A03(snapshotA02);
            for (int i = 0; i < size; i++) {
                try {
                    C58734Tbl c58734Tbl = (C58734Tbl) listA07.get(i);
                    C57182SiC c57182SiC = (C57182SiC) c58602TZa.A05.A04(c58734Tbl);
                    if (c57182SiC != null && MutableState.A02(c57182SiC.A00)) {
                        C58452TGr c58452TGr = c58734Tbl.A0Y;
                        C56445S6u c56445S6u = c58452TGr.A06;
                        Integer num = C0RG.A0C;
                        c56445S6u.A0D = num;
                        C56444S6t c56444S6t = c58452TGr.A05;
                        if (c56444S6t != null) {
                            c56444S6t.A09 = num;
                        }
                        c58602TZa.A01(c57182SiC, z);
                        c57182SiC.A02 = TIp.A00;
                    }
                } catch (Throwable th) {
                    TUt.A06(snapshotA02, snapshotA03, function1A07);
                    throw th;
                }
            }
            TUt.A06(snapshotA02, snapshotA03, function1A07);
            c58602TZa.A07.A0B();
        }
        c58602TZa.A06();
    }

    public final UAU A05(Object obj, Function2 function2) {
        C58734Tbl c58734Tbl;
        C58734Tbl c58734Tbl2 = this.A0E;
        if (c58734Tbl2.A0F != null) {
            A06();
            if (!this.A07.A06(obj)) {
                this.A04.A0A(obj);
                C42121sv c42121sv = this.A06;
                Object objA04 = c42121sv.A04(obj);
                Object obj2 = objA04;
                if (objA04 == null) {
                    C58734Tbl c58734TblA00 = A00(this, obj);
                    C57126Sev c57126Sev = c58734Tbl2.A0Z;
                    C59779TxW c59779TxW = c57126Sev.A00;
                    if (c58734TblA00 != null) {
                        A02(this, c59779TxW.A07().indexOf(c58734TblA00), C59779TxW.A00(c57126Sev.A00));
                        c58734Tbl = c58734TblA00;
                    } else {
                        int iA00 = C59779TxW.A00(c59779TxW);
                        C58734Tbl c58734Tbl3 = new C58734Tbl(true, AbstractC58484TIv.A00.addAndGet(1));
                        C58734Tbl c58734Tbl4 = this.A0E;
                        c58734Tbl4.A0L = true;
                        c58734Tbl4.A0Z(c58734Tbl3, iA00);
                        c58734Tbl4.A0L = false;
                        c58734Tbl = c58734Tbl3;
                    }
                    this.A02++;
                    c42121sv.A0E(obj, c58734Tbl);
                    obj2 = c58734Tbl;
                }
                A03(this, (C58734Tbl) obj2, obj, function2);
            }
        }
        return this.A0E.A0F != null ? new C58717TbU(this, obj) : new C58716TbT();
    }

    public final void A06() {
        StringBuilder sbA0k;
        int iA00 = C59779TxW.A00(this.A0E.A0Z.A00);
        int i = this.A05.A01;
        if (i == iA00) {
            int i2 = this.A03;
            int i3 = this.A02;
            if ((iA00 - i2) - i3 >= 0) {
                int i4 = this.A06.A01;
                if (i4 == i3) {
                    return;
                }
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Incorrect state. Precomposed children ");
                sbA0k.append(i3);
                sbA0k.append(". Map size ");
                sbA0k.append(i4);
            } else {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Incorrect state. Total children ");
                sbA0k.append(iA00);
                sbA0k.append(". Reusable children ");
                sbA0k.append(i2);
                sbA0k.append(". Precomposed children ");
                sbA0k.append(i3);
            }
        } else {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Inconsistency between the count of nodes tracked by the state (");
            sbA0k.append(i);
            sbA0k.append(") and the children count on the SubcomposeLayout (");
            sbA0k.append(iA00);
            sbA0k.append("). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        throw AnonymousClass001.A0L(sbA0k.toString());
    }

    public final void A07(int i) {
        this.A03 = 0;
        C58734Tbl c58734Tbl = this.A0E;
        List listA07 = c58734Tbl.A0Z.A00.A07();
        int size = (listA07.size() - this.A02) - 1;
        if (i <= size) {
            C55007RWq c55007RWq = this.A0C;
            c55007RWq.clear();
            if (i <= size) {
                int i2 = i;
                while (true) {
                    Object objA04 = this.A05.A04(listA07.get(i2));
                    C24750yX.A0F(objA04);
                    c55007RWq.A00.A08(((C57182SiC) objA04).A02);
                    if (i2 == size) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.A0D.BEP(c55007RWq);
            Snapshot snapshotA02 = TUt.A02();
            Function1 function1A07 = snapshotA02 != null ? snapshotA02.A07() : null;
            Snapshot snapshotA03 = TUt.A03(snapshotA02);
            boolean z = false;
            while (size >= i) {
                try {
                    C58734Tbl c58734Tbl2 = (C58734Tbl) listA07.get(size);
                    C42121sv c42121sv = this.A05;
                    Object objA042 = c42121sv.A04(c58734Tbl2);
                    C24750yX.A0F(objA042);
                    C57182SiC c57182SiC = (C57182SiC) objA042;
                    Object obj = c57182SiC.A02;
                    if (c55007RWq.contains(obj)) {
                        this.A03++;
                        if (MutableState.A02(c57182SiC.A00)) {
                            C58452TGr c58452TGr = c58734Tbl2.A0Y;
                            C56445S6u c56445S6u = c58452TGr.A06;
                            Integer num = C0RG.A0C;
                            c56445S6u.A0D = num;
                            C56444S6t c56444S6t = c58452TGr.A05;
                            if (c56444S6t != null) {
                                c56444S6t.A09 = num;
                            }
                            A01(c57182SiC, false);
                            if (c57182SiC.A04) {
                                z = true;
                            }
                        }
                    } else {
                        c58734Tbl.A0L = true;
                        c42121sv.A0A(c58734Tbl2);
                        InterfaceC60164UBu interfaceC60164UBu = c57182SiC.A01;
                        if (interfaceC60164UBu != null) {
                            interfaceC60164UBu.dispose();
                        }
                        c58734Tbl.A0V(size, 1);
                        c58734Tbl.A0L = false;
                    }
                    this.A07.A0A(obj);
                    size--;
                } finally {
                    TUt.A06(snapshotA02, snapshotA03, function1A07);
                }
            }
            if (z) {
                TUt.A05();
            }
        }
        A06();
    }

    @Override // p000X.U95
    public void Bzb() {
        A04(this, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x004d  */
    @Override // p000X.U95
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void COi() {
        InterfaceC60164UBu interfaceC60164UBu;
        C58734Tbl c58734Tbl = this.A0E;
        c58734Tbl.A0L = true;
        C42121sv c42121sv = this.A05;
        Object[] objArr = c42121sv.A04;
        long[] jArr = c42121sv.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                    for (int i2 = 0; i2 < iA06; i2++) {
                        if ((255 & j) < 128 && (interfaceC60164UBu = ((C57182SiC) AbstractC56224RyX.A0g(objArr, i, i2)).A01) != null) {
                            interfaceC60164UBu.dispose();
                        }
                        j >>= 8;
                    }
                    if (iA06 != 8) {
                        break;
                    } else if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        c58734Tbl.A0Q();
        c58734Tbl.A0L = false;
        c42121sv.A0B();
        this.A07.A0B();
        this.A02 = 0;
        this.A03 = 0;
        this.A06.A0B();
        A06();
    }
}
