package p000X;

import android.graphics.drawable.ColorDrawable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.facebook.litho.LithoView;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.widget.CustomRelativeLayout;
import java.util.HashMap;
import java.util.LinkedList;

/* renamed from: X.9W0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9W0 extends CustomRelativeLayout implements C8AS {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public ColorDrawable A04;
    public View A05;
    public ImageView A06;
    public C273418w A07;
    public LithoView A08;
    public C113475Ty A09;
    public C131276Fw A0A;
    public InterfaceC22177Ah5 A0B;
    public C207799ta A0C;
    public C9Ut A0D;
    public boolean A0E;
    public boolean A0F;

    public static void A00(Pair pair, C167327sI c167327sI, C167227rv c167227rv) {
        C6J9 c6j9 = c167227rv.A0L;
        PlayerOrigin playerOrigin = ((C167207rt) pair.first).A00;
        C6I3 c6i3 = c167227rv.A0G;
        C89L c89lA05 = c167227rv.A05();
        c167327sI.A1E(c167227rv.A0E, c6i3, null, playerOrigin, c167227rv.A09, c89lA05, c6j9, c167227rv.A0h, c167227rv.A0c, false);
    }

    public static void A01(C167327sI c167327sI, C167227rv c167227rv, C131276Fw c131276Fw) {
        Float f;
        if (!c131276Fw.A00.A0G() || (f = c167227rv.A0Q) == null) {
            return;
        }
        c167327sI.A1I(EnumC105054wK.A18, f.floatValue());
    }

    public static final void A02(C9W0 c9w0) {
        int i;
        C132016Je c132016Je;
        boolean z = c9w0.A0E;
        C131276Fw c131276Fw = c9w0.A0A;
        if (c131276Fw == null) {
            C24750yX.A0O("videoStateManager");
            throw C0RU.createAndThrow();
        }
        LinkedList linkedList = c131276Fw.A0G;
        if (!linkedList.isEmpty()) {
            C167227rv c167227rv = (C167227rv) ((Pair) linkedList.getLast()).second;
            C167227rv c167227rv2 = c167227rv.A00;
            C167327sI c167327sIA04 = c167227rv2 != null ? c167227rv2.A04() : null;
            Object obj = c167227rv.A04.get();
            if (c167327sIA04 != null && !c167327sIA04.equals(obj)) {
                c167327sIA04.Cgd(EnumC105054wK.A0Y);
            }
        }
        C02M.A05("VideoStateManager.endCurrentTransition", -445363209);
        try {
            C02M.A05("VideoStateManager.endCurrentTransition", -1984125458);
            try {
                LinkedList linkedList2 = c131276Fw.A0G;
                if (linkedList2.isEmpty()) {
                    i = -1439491557;
                } else {
                    Pair pair = (Pair) linkedList2.getLast();
                    Object obj2 = pair.second;
                    C24750yX.A0B(obj2);
                    C167227rv c167227rv3 = (C167227rv) obj2;
                    if (c167227rv3.A0O != null) {
                        C167327sI c167327sIA042 = c167227rv3.A04();
                        if (c167327sIA042 != null) {
                            boolean zA1Y = C18O.A1Y(c167227rv3.A0O, true);
                            c167327sIA042.A28.get();
                            c167327sIA042.A09.A06 = zA1Y;
                        }
                        c167227rv3.A0O = null;
                    }
                    Object obj3 = pair.second;
                    C24750yX.A0B(obj3);
                    C167227rv c167227rv4 = (C167227rv) obj3;
                    Double d = c167227rv4.A0P;
                    if (d == null || d.doubleValue() != -1.0d) {
                        C167327sI c167327sIA043 = c167227rv4.A04();
                        if (c167327sIA043 != null) {
                            Double d2 = c167227rv4.A0P;
                            C50968Oho c50968Oho = c167327sIA043.A0J;
                            if (c50968Oho != null) {
                                c50968Oho.A04 = d2;
                            }
                        }
                        c167227rv4.A0P = Double.valueOf(-1.0d);
                    }
                    C1BN.A09();
                    int iIntValue = ((C167227rv) pair.second).A0U.intValue();
                    if (iIntValue == 1) {
                        C131276Fw.A01(null, c131276Fw);
                        C131276Fw.A03(((C167227rv) pair.second).A00, c131276Fw);
                        C167227rv c167227rv5 = (C167227rv) pair.second;
                        Integer num = C0RG.A00;
                        C24750yX.A0G(num, 0);
                        c167227rv5.A0U = num;
                        C167227rv c167227rv6 = ((C167227rv) pair.second).A00;
                        C167327sI c167327sI = (C167327sI) c167227rv5.A04.get();
                        if (c167327sI != null) {
                            A00(pair, c167327sI, c167227rv5);
                            A01(c167327sI, c167227rv5, c131276Fw);
                            C131276Fw.A00(c167327sI, c167227rv5);
                        }
                        C167227rv.A00(c167327sI, c167227rv5);
                        if (c167227rv6 != null) {
                            c167227rv6.A01 = null;
                        }
                        ((C167227rv) pair.second).A00 = null;
                        C24750yX.A0F(linkedList2.removeLast());
                    } else if (iIntValue == 2) {
                        C131276Fw.A03(((C167227rv) pair.second).A00, c131276Fw);
                        C167227rv c167227rv7 = (C167227rv) pair.second;
                        Integer num2 = C0RG.A00;
                        C24750yX.A0G(num2, 0);
                        c167227rv7.A0U = num2;
                        C167227rv c167227rv8 = ((C167227rv) pair.second).A00;
                        C167327sI c167327sI2 = (C167327sI) c167227rv7.A04.get();
                        if (c167327sI2 != null) {
                            A00(pair, c167327sI2, c167227rv7);
                            A01(c167327sI2, c167227rv7, c131276Fw);
                            C131276Fw.A00(c167327sI2, c167227rv7);
                        }
                        C167227rv.A00(c167327sI2, c167227rv7);
                        if (c167227rv8 != null) {
                            c167227rv8.A01 = null;
                        }
                        ((C167227rv) pair.second).A00 = null;
                        C24750yX.A0F(linkedList2.removeLast());
                    } else if (iIntValue == 3) {
                        C167227rv c167227rv9 = (C167227rv) pair.second;
                        Integer num3 = C0RG.A00;
                        C24750yX.A0G(num3, 0);
                        c167227rv9.A0U = num3;
                        C167227rv c167227rv10 = ((C167227rv) pair.second).A00;
                        C167327sI c167327sI3 = (C167327sI) c167227rv9.A04.get();
                        if (c167327sI3 != null) {
                            A00(pair, c167327sI3, c167227rv9);
                            A01(c167327sI3, c167227rv9, c131276Fw);
                            C131276Fw.A00(c167327sI3, c167227rv9);
                        }
                        C167227rv.A00(c167327sI3, c167227rv9);
                        if (c167227rv10 != null) {
                            c167227rv10.A01 = null;
                        }
                        ((C167227rv) pair.second).A00 = null;
                        C24750yX.A0F(linkedList2.removeLast());
                    }
                    c131276Fw.A0D.A05(pair.first, pair.second);
                    C167227rv c167227rv11 = (C167227rv) pair.second;
                    if (c167227rv11.A0T != null) {
                        C167327sI c167327sIA044 = c167227rv11.A04();
                        if (c167327sIA044 != null) {
                            Integer num4 = c167227rv11.A0T;
                            c167327sIA044.A1r.set(num4 != null ? num4.intValue() : 1);
                        }
                        c167227rv11.A0T = null;
                    }
                    Boolean bool = c167227rv11.A0M;
                    Boolean boolA0K = AnonymousClass001.A0K();
                    if (C24750yX.areEqual(bool, boolA0K)) {
                        C167327sI c167327sIA045 = c167227rv11.A04();
                        if (c167327sIA045 != null) {
                            C167327sI.A0d(c167327sIA045, c167227rv11.A0L);
                        }
                        c167227rv11.A0M = null;
                    }
                    if (C24750yX.areEqual(c167227rv11.A0N, boolA0K)) {
                        C167327sI c167327sIA046 = c167227rv11.A04();
                        if (c167327sIA046 != null && (c132016Je = c167327sIA046.A0F) != null) {
                            synchronized (c132016Je) {
                                c132016Je.A1C = false;
                            }
                        }
                        c167227rv11.A0N = null;
                    }
                    HashMap map = c167227rv11.A0A;
                    synchronized (map) {
                        if (!map.isEmpty()) {
                            map.clear();
                        }
                    }
                    C7ZN c7zn = (C7ZN) C273418w.A0D(c131276Fw.A0B);
                    C167207rt c167207rt = (C167207rt) pair.first;
                    String str = c167207rt.A01;
                    String string = c167207rt.A00.toString();
                    String strA00 = AbstractC18990nK.A00(pair.second);
                    if (AbstractC131976Ja.A00()) {
                        C273418w.A0C(c7zn.A00).markEventBuilder(1900625, "end_transition").annotate(TraceFieldType.VideoId, str).annotate("player_origin", string).annotate(AbstractC93724aA.A00(482), strA00).report();
                    }
                    Object obj4 = pair.first;
                    C24750yX.A0B(obj4);
                    C131276Fw.A02((C167207rt) obj4, c131276Fw);
                    i = 279430737;
                }
                C02M.A00(i);
                C02M.A00(-555331176);
                ImageView imageView = c9w0.A06;
                imageView.setOnClickListener(null);
                imageView.setVisibility(4);
                imageView.setImageAlpha(0);
                c9w0.A00 = -1.0f;
                c9w0.A01 = -1.0f;
                C207799ta c207799ta = c9w0.A0C;
                if (c207799ta != null && z) {
                    String strA03 = c207799ta.A02.A03();
                    C131276Fw c131276Fw2 = c207799ta.A01;
                    C6IC c6icA07 = c131276Fw2.A07(c207799ta.A03.A06, strA03).A07();
                    if (c6icA07 != null) {
                        c6icA07.A0A(new C6JU(EnumC105054wK.A1L, C18P.A03((Number) ((C189188vj) C273418w.A0D(c131276Fw2.A08)).A00.A03(strA03))));
                    }
                }
                ViewParent parent = c9w0.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(c9w0);
                }
            } catch (Throwable th) {
                C02M.A00(-2115123266);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(1126954176);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0E() {
        C167227rv c167227rv;
        C6IC c6icA07;
        C6IX c6ixA06;
        C131276Fw c131276Fw = this.A0A;
        ViewGroup viewGroupA03 = null;
        if (c131276Fw == null) {
            C24750yX.A0O("videoStateManager");
            throw C0RU.createAndThrow();
        }
        Pair pair = (Pair) c131276Fw.A0G.peekLast();
        if (pair != null) {
            c167227rv = (C167227rv) pair.second;
            if (c167227rv != null) {
                viewGroupA03 = c167227rv.A03();
            }
        } else {
            c167227rv = null;
        }
        if (this.A0C != null && c167227rv != null && (c6icA07 = c167227rv.A07()) != null && (c6ixA06 = c167227rv.A06()) != null) {
            c6icA07.A0A(new C6IN(null, c6ixA06, c167227rv.BNI()));
        }
        if (viewGroupA03 != null) {
            int[] iArr = new int[2];
            viewGroupA03.getLocationInWindow(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            if (i == 0 && i2 == 0) {
                this.A0D.A00 = true;
            } else {
                this.A0D.A00 = false;
                this.A00 = i;
                this.A01 = i2;
            }
        }
        this.A06.setVisibility(4);
        this.A09.A07(0.0d);
    }

    @Override // p000X.C8AS
    public void onBackPressed() {
        this.A06.callOnClick();
    }
}
