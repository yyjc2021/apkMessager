package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import com.facebook.litho.ComponentHost;
import com.facebook.rendercore.RenderTreeNode;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;

/* renamed from: X.1sw */
/* loaded from: classes2.dex */
public class C42131sw {
    public C459320b A00;
    public C20Z A01;
    public C2IB A02;
    public boolean A03;
    public boolean A04;
    public final AnonymousClass033 A05 = new AnonymousClass033(10);
    public final AbstractC65272xU A06;
    public final C42191tD A07;
    public final InterfaceC88734Bq A08;
    public final C42161t3 A09;

    public C42131sw(C42101st c42101st, AbstractC65272xU abstractC65272xU, InterfaceC88734Bq interfaceC88734Bq) {
        this.A06 = abstractC65272xU;
        this.A08 = interfaceC88734Bq;
        C42161t3 c42161t3 = AbstractC42141sx.A00;
        C42161t3 c42161t32 = new C42161t3();
        C42121sv c42121sv = AbstractC42111su.A01;
        C42161t3.A02(c42161t32, 6);
        this.A09 = c42161t32;
        Context context = abstractC65272xU.getContext();
        C24750yX.A0C(context);
        this.A07 = new C42191tD(context, c42101st, interfaceC88734Bq);
    }

    public static Object A00(Context context, C4E5 c4e5, InterfaceC874245b interfaceC874245b) {
        Object objAJp;
        String string;
        Class cls;
        C2K3 c2k3A00;
        if (!c4e5.B6b().A00 || (c2k3A00 = C2Jy.A00(context, c4e5, interfaceC874245b, c4e5.Chd())) == null || (objAJp = c2k3A00.A3l(c4e5)) == null) {
            boolean zBc3 = AbstractC40851qU.A01.Bc3();
            if (zBc3) {
                Object objB6a = c4e5.B6a();
                if (!(objB6a instanceof Class) || (cls = (Class) objB6a) == null || (string = cls.getSimpleName()) == null) {
                    string = objB6a.toString();
                }
                AbstractC40851qU.A01(AbstractC10760Rg.A0Z("MountContentPools:createMountContent ", string));
            }
            objAJp = c4e5.AJp(context);
            if (zBc3) {
                AbstractC40851qU.A00();
                return objAJp;
            }
        }
        return objAJp;
    }

    private void A01() {
        C20Z c20z = this.A01;
        if (c20z != null) {
            c20z.A03();
            List list = c20z.A07;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C459220a c459220a = (C459220a) list.get(i);
                c459220a.A01.A0D(c459220a);
            }
            c20z.A02();
            c20z.A03();
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C459220a c459220a2 = (C459220a) list.get(i2);
                c459220a2.A01.A0E(c459220a2);
            }
            c20z.A02();
            c20z.A05.A00 = null;
            c20z.A00 = null;
            list.clear();
            c20z.A02 = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A02(C50382Ju c50382Ju, C42131sw c42131sw, RenderTreeNode renderTreeNode, AbstractC89014Dc abstractC89014Dc, Object obj) throws Throwable {
        C20Z c20z = c42131sw.A01;
        if (c20z != null) {
            InterfaceC88734Bq interfaceC88734Bq = c42131sw.A08;
            c20z.A03();
            List list = c20z.A07;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                if (obj2 == null) {
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>");
                    throw C0RU.createAndThrow();
                }
                C459220a c459220a = (C459220a) obj2;
                C4BG c4bg = c459220a.A01;
                if (c4bg instanceof InterfaceC875745u) {
                    boolean zBc3 = interfaceC88734Bq.Bc3();
                    if (zBc3) {
                        C18P.A1D(c4bg, interfaceC88734Bq, "Extension:onUnmountItem ");
                    }
                    ((InterfaceC875745u) c4bg).Cc4(abstractC89014Dc, c459220a, obj);
                    if (zBc3) {
                        interfaceC88734Bq.ART();
                    }
                }
            }
            c20z.A02();
        }
        abstractC89014Dc.A0G(c50382Ju, c42131sw.A07, obj, renderTreeNode.A08);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A03(C50382Ju c50382Ju, RenderTreeNode renderTreeNode, AbstractC89014Dc abstractC89014Dc, Object obj) {
        Integer numA01 = C1H9.A01("RenderCore.MountItem.Mount");
        if (numA01 != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("renderUnitId", Long.valueOf(abstractC89014Dc.A0M()));
            mapA0w.put("description", abstractC89014Dc.A09());
            mapA0w.put("hashCode", C18O.A0Y(obj));
            mapA0w.put("bounds", renderTreeNode.A03);
            mapA0w.put("key", abstractC89014Dc.A08());
            int iIntValue = numA01.intValue();
            C2IB c2ib = this.A02;
            if (c2ib == null) {
                throw AnonymousClass001.A0O();
            }
            C1H9.A04("RenderCore.MountItem.Mount", String.valueOf(c2ib.A00), mapA0w, iIntValue);
        }
        abstractC89014Dc.A0F(c50382Ju, this.A07, obj, renderTreeNode.A08);
        C20Z c20z = this.A01;
        if (c20z != null) {
            InterfaceC88734Bq interfaceC88734Bq = this.A08;
            C24750yX.A0G(obj, 1);
            c20z.A03();
            List list = c20z.A07;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                if (obj2 == null) {
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>");
                    throw C0RU.createAndThrow();
                }
                C459220a c459220a = (C459220a) obj2;
                C4BG c4bg = c459220a.A01;
                if (c4bg instanceof InterfaceC875745u) {
                    boolean zBc3 = interfaceC88734Bq.Bc3();
                    if (zBc3) {
                        C18P.A1D(c4bg, interfaceC88734Bq, "Extension:onMountItem ");
                    }
                    ((InterfaceC875745u) c4bg).CFz(abstractC89014Dc, c459220a, obj);
                    if (zBc3) {
                        interfaceC88734Bq.ART();
                    }
                }
            }
            c20z.A02();
        }
        if (numA01 != null) {
            C18P.A1H(numA01);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A04(C50372Jt c50372Jt, C42131sw c42131sw) {
        RenderTreeNode renderTreeNode = c50372Jt.A01;
        AbstractC89014Dc abstractC89014Dc = renderTreeNode.A07;
        Object obj = c50372Jt.A04;
        Object obj2 = renderTreeNode.A08;
        C20Z c20z = c42131sw.A01;
        if (c20z != null) {
            InterfaceC88734Bq interfaceC88734Bq = c42131sw.A08;
            c20z.A03();
            List list = c20z.A07;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj3 = list.get(i);
                if (obj3 == null) {
                    C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>");
                    throw C0RU.createAndThrow();
                }
                C459220a c459220a = (C459220a) obj3;
                C4BG c4bg = c459220a.A01;
                if (c4bg instanceof InterfaceC875745u) {
                    boolean zBc3 = interfaceC88734Bq.Bc3();
                    if (zBc3) {
                        C18P.A1D(c4bg, interfaceC88734Bq, "Extension:onUnbindItem ");
                    }
                    ((InterfaceC875745u) c4bg).Cbx(abstractC89014Dc, c459220a, obj);
                    if (zBc3) {
                        interfaceC88734Bq.ART();
                    }
                }
            }
            c20z.A02();
        }
        abstractC89014Dc.A0E(c50372Jt.A03, c42131sw.A07, obj, obj2);
        c50372Jt.A02 = false;
    }

    private final void A05(C50372Jt c50372Jt, RenderTreeNode renderTreeNode) {
        C20Z c20z = this.A01;
        InterfaceC88734Bq interfaceC88734Bq = this.A08;
        boolean zBc3 = interfaceC88734Bq.Bc3();
        AbstractC89014Dc abstractC89014Dc = renderTreeNode.A07;
        Object obj = renderTreeNode.A08;
        RenderTreeNode renderTreeNode2 = c50372Jt.A01;
        AbstractC89014Dc abstractC89014Dc2 = renderTreeNode2.A07;
        Object obj2 = renderTreeNode2.A08;
        Object obj3 = c50372Jt.A04;
        C42161t3 c42161t3 = this.A09;
        long jA0M = abstractC89014Dc.A0M();
        AbstractC56240Ryp abstractC56240Ryp = (AbstractC56240Ryp) c42161t3.A03(jA0M);
        if (abstractC56240Ryp == null) {
            abstractC56240Ryp = C2JP.A00;
        }
        boolean z = abstractC56240Ryp.A01 != 0;
        c50372Jt.A01 = renderTreeNode;
        abstractC89014Dc2.A0B();
        if (c20z != null) {
            c20z.A03();
        }
        if (z || A0P(abstractC89014Dc2, abstractC89014Dc, obj2, obj)) {
            Integer numA01 = C1H9.A01("RenderCore.RenderUnit.Updated");
            if (numA01 != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("renderUnitId", Long.valueOf(jA0M));
                mapA0w.put("description", abstractC89014Dc.A09());
                mapA0w.put("bounds", renderTreeNode.A03);
                mapA0w.put("rootHostHashCode", C18O.A0Y(this.A06));
                mapA0w.put("key", abstractC89014Dc.A08());
                int iIntValue = numA01.intValue();
                C2IB c2ib = this.A02;
                if (c2ib == null) {
                    throw AnonymousClass001.A0O();
                }
                C1H9.A04("RenderCore.RenderUnit.Updated", String.valueOf(c2ib.A00), mapA0w, iIntValue);
            }
            if (zBc3) {
                A09(abstractC89014Dc, interfaceC88734Bq, "UpdateItem: ");
            }
            A0I(abstractC56240Ryp, c50372Jt, abstractC89014Dc, abstractC89014Dc2, obj3, obj2, obj);
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
            if (numA01 != null) {
                C18P.A1H(numA01);
            }
        } else if (!c50372Jt.A02) {
            A0L(c50372Jt);
        }
        c50372Jt.A02 = true;
        if (zBc3) {
            A09(abstractC89014Dc, interfaceC88734Bq, "UpdateBounds: ");
        }
        A0K(c20z, c50372Jt, renderTreeNode);
        if (zBc3) {
            interfaceC88734Bq.ART();
        }
        if (c20z != null) {
            c20z.A02();
        }
        abstractC89014Dc2.A0A();
    }

    private final void A06(C2IB c2ib, int i) throws Throwable {
        RenderTreeNode renderTreeNode = c2ib.A05[i];
        boolean zA0O = A0O(renderTreeNode);
        C50372Jt c50372Jt = (C50372Jt) this.A05.A06(renderTreeNode.A07.A0M());
        if (c50372Jt == null) {
            if (zA0O) {
                A0N(renderTreeNode);
            }
        } else if (zA0O) {
            A05(c50372Jt, renderTreeNode);
        } else {
            A0H(c50372Jt.A01.A07.A0M());
        }
    }

    public static final void A07(RenderTreeNode renderTreeNode, InterfaceC88734Bq interfaceC88734Bq, Object obj, boolean z) {
        Rect rect = renderTreeNode.A03;
        AbstractC50412Jx.A00(renderTreeNode.A04, interfaceC88734Bq, obj, rect.left, rect.top, rect.right, rect.bottom, z);
    }

    public static final void A08(AbstractC89014Dc abstractC89014Dc, AbstractC89014Dc abstractC89014Dc2, Object obj) {
        if (obj instanceof AbstractC65272xU) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n            Trying to mount a RenderTreeNode, its parent should be a Host, but was '");
        sbA0k.append(AnonymousClass001.A0X(obj));
        sbA0k.append("'.\n            Parent RenderUnit: id=");
        sbA0k.append(abstractC89014Dc2.A0M());
        sbA0k.append("; poolKey='");
        sbA0k.append(abstractC89014Dc2.A0N().B6a());
        sbA0k.append("'.\n            Child RenderUnit: id=");
        sbA0k.append(abstractC89014Dc.A0M());
        sbA0k.append("; poolKey='");
        sbA0k.append(abstractC89014Dc.A0N().B6a());
        throw AnonymousClass001.A0T(AbstractC18280lx.A0m(AnonymousClass001.A0e("'.\n            ", sbA0k)));
    }

    @NeverInline
    public static void A09(AbstractC89014Dc abstractC89014Dc, InterfaceC88734Bq interfaceC88734Bq, String str) {
        interfaceC88734Bq.ABK(AbstractC10760Rg.A0Z(str, abstractC89014Dc.A09()));
    }

    public C50372Jt A0A(int i) {
        C2IB c2ib = this.A02;
        if (c2ib != null) {
            return (C50372Jt) this.A05.A06(c2ib.A05[i].A07.A0M());
        }
        return null;
    }

    public C50372Jt A0B(RenderTreeNode renderTreeNode, Object obj) {
        C24750yX.A0G(renderTreeNode, 0);
        C24750yX.A0G(obj, 1);
        return new C50372Jt(renderTreeNode, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0030  */
    @Deprecated(message = "Only used for Litho's integration. Marked for removal.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C459220a A0C(C4BG c4bg) {
        boolean z;
        C20Z c20z = this.A01;
        if (c20z == null) {
            c20z = new C20Z(this, this.A08);
            this.A01 = c20z;
        }
        C459220a c459220a = new C459220a(c20z, c4bg, c4bg.A0A());
        if (c4bg instanceof C459320b) {
            C42131sw c42131sw = c20z.A05;
            C459320b c459320b = (C459320b) c4bg;
            C24750yX.A0G(c459320b, 0);
            c42131sw.A00 = c459320b;
            c20z.A00 = c459220a;
        }
        if (!c20z.A02) {
            z = c4bg instanceof C459420c;
        }
        c20z.A02 = z;
        c20z.A07.add(c459220a);
        return c459220a;
    }

    public Object A0D(long j) {
        C50372Jt c50372Jt = (C50372Jt) this.A05.A06(j);
        if (c50372Jt != null) {
            return c50372Jt.A04;
        }
        return null;
    }

    public void A0E() {
        C2IB c2ib = this.A02;
        if (c2ib != null) {
            InterfaceC88734Bq interfaceC88734Bq = this.A08;
            boolean zBc3 = interfaceC88734Bq.Bc3();
            if (zBc3) {
                interfaceC88734Bq.ABK("MountState.bind");
            }
            for (RenderTreeNode renderTreeNode : c2ib.A05) {
                C50372Jt c50372Jt = (C50372Jt) this.A05.A06(renderTreeNode.A07.A0M());
                if (c50372Jt != null && !c50372Jt.A02) {
                    Object obj = c50372Jt.A04;
                    A0L(c50372Jt);
                    if ((obj instanceof View) && !(obj instanceof AbstractC65272xU) && ((View) obj).isLayoutRequested()) {
                        A07(c50372Jt.A01, interfaceC88734Bq, obj, true);
                    }
                }
            }
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
        }
    }

    public void A0F() {
        C2IB c2ib = this.A02;
        if (c2ib != null) {
            InterfaceC88734Bq interfaceC88734Bq = this.A08;
            boolean zBc3 = interfaceC88734Bq.Bc3();
            if (zBc3) {
                interfaceC88734Bq.ABK("MountState.unbind");
                interfaceC88734Bq.ABK("MountState.unbindAllContent");
            }
            for (RenderTreeNode renderTreeNode : c2ib.A05) {
                C50372Jt c50372Jt = (C50372Jt) this.A05.A06(renderTreeNode.A07.A0M());
                if (c50372Jt != null && c50372Jt.A02) {
                    A04(c50372Jt, this);
                }
            }
            if (zBc3) {
                interfaceC88734Bq.ART();
                interfaceC88734Bq.ABK("MountState.unbindExtensions");
            }
            C20Z c20z = this.A01;
            if (c20z != null) {
                c20z.A03();
                List list = c20z.A07;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    C459220a c459220a = (C459220a) list.get(i);
                    c459220a.A01.A0D(c459220a);
                }
                c20z.A02();
            }
            if (zBc3) {
                interfaceC88734Bq.ART();
                interfaceC88734Bq.ART();
            }
        }
    }

    public void A0G() {
        try {
            AbstractC65272xU abstractC65272xU = this.A06;
            abstractC65272xU.A0U();
            if (this.A02 == null) {
                A01();
            } else {
                InterfaceC88734Bq interfaceC88734Bq = this.A08;
                boolean zBc3 = interfaceC88734Bq.Bc3();
                if (zBc3) {
                    interfaceC88734Bq.ABK("MountState.unmountAllItems");
                }
                A0H(0L);
                A01();
                if (zBc3) {
                    interfaceC88734Bq.ART();
                }
                this.A03 = true;
                this.A02 = null;
            }
            abstractC65272xU.A0V();
        } catch (Throwable th) {
            this.A06.A0V();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0H(long j) throws Throwable {
        boolean zContainsKey;
        AnonymousClass033 anonymousClass033 = this.A05;
        C50372Jt c50372Jt = (C50372Jt) anonymousClass033.A06(j);
        if (c50372Jt != null) {
            InterfaceC88734Bq interfaceC88734Bq = this.A08;
            boolean zBc3 = interfaceC88734Bq.Bc3();
            RenderTreeNode renderTreeNode = c50372Jt.A01;
            AbstractC89014Dc abstractC89014Dc = renderTreeNode.A07;
            C24750yX.A0K(abstractC89014Dc, "null cannot be cast to non-null type com.facebook.rendercore.RenderUnit<kotlin.Any>");
            Object obj = c50372Jt.A04;
            if (this.A00 != null) {
                C20Z c20z = this.A01;
                if (c20z == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C459220a c459220a = c20z.A00;
                if (c459220a == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                zContainsKey = ((C459520d) c459220a.A02).A0A.containsKey(c50372Jt.A01.A07);
            } else {
                zContainsKey = false;
            }
            Integer numA01 = C1H9.A01("RenderCore.RenderUnit.Unmounted");
            if (numA01 != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("renderUnitId", Long.valueOf(j));
                mapA0w.put("description", abstractC89014Dc.A09());
                mapA0w.put("bounds", renderTreeNode.A03);
                mapA0w.put("rootHostHashCode", C18O.A0Y(this.A06));
                mapA0w.put("key", abstractC89014Dc.A08());
                int iIntValue = numA01.intValue();
                C2IB c2ib = this.A02;
                if (c2ib == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C1H9.A04("RenderCore.RenderUnit.Unmounted", String.valueOf(c2ib.A00), mapA0w, iIntValue);
            }
            if (zBc3) {
                A09(abstractC89014Dc, interfaceC88734Bq, "UnmountItem: ");
            }
            if (renderTreeNode.A00() > 0) {
                int iA00 = renderTreeNode.A00();
                while (true) {
                    iA00--;
                    if (-1 >= iA00) {
                        break;
                    } else {
                        A0H(((RenderTreeNode) ((List) renderTreeNode.A09.getValue()).get(iA00)).A07.A0M());
                    }
                }
                if (!zContainsKey) {
                    C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.rendercore.Host");
                    if (((AbstractC65272xU) obj).A0R() > 0) {
                        throw AnonymousClass001.A0P("Recursively unmounting items from a ComponentHost, left some items behind maybe because not tracked by its MountState");
                    }
                }
            }
            long jA0M = abstractC89014Dc.A0M();
            if (jA0M == 0) {
                C50372Jt c50372Jt2 = (C50372Jt) anonymousClass033.A06(0L);
                if (c50372Jt2 != null) {
                    if (c50372Jt2.A02) {
                        A04(c50372Jt2, this);
                    }
                    anonymousClass033.A0B(0L);
                    C2IB c2ib2 = this.A02;
                    if (c2ib2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    RenderTreeNode renderTreeNode2 = c2ib2.A02;
                    A02(c50372Jt2.A03, this, renderTreeNode2, renderTreeNode2.A07, c50372Jt2.A04);
                }
            } else {
                anonymousClass033.A0B(jA0M);
                AbstractC65272xU abstractC65272xU = c50372Jt.A00;
                if (!zContainsKey) {
                    if (zBc3) {
                        A09(abstractC89014Dc, interfaceC88734Bq, "UnmountItem:remove: ");
                    }
                    if (abstractC65272xU != 0) {
                        abstractC65272xU.A0W(c50372Jt);
                    }
                    if (zBc3) {
                        interfaceC88734Bq.ART();
                    }
                    if (c50372Jt.A02) {
                        if (zBc3) {
                            A09(abstractC89014Dc, interfaceC88734Bq, "UnmountItem:unbind: ");
                        }
                        A04(c50372Jt, this);
                        if (zBc3) {
                            interfaceC88734Bq.ART();
                        }
                    }
                    if (obj instanceof View) {
                        ((View) obj).setPadding(0, 0, 0, 0);
                    }
                    if (zBc3) {
                        A09(abstractC89014Dc, interfaceC88734Bq, "UnmountItem:unmount: ");
                    }
                    A02(c50372Jt.A03, this, renderTreeNode, abstractC89014Dc, obj);
                    if (zBc3) {
                        interfaceC88734Bq.ART();
                    }
                    Context context = this.A07.A02;
                    RenderTreeNode renderTreeNode3 = c50372Jt.A01;
                    C2K4.A01(context, renderTreeNode3.A07.A0N(), renderTreeNode3.A05, obj);
                } else {
                    if (this.A00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C20Z c20z2 = this.A01;
                    if (c20z2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C459220a c459220a2 = c20z2.A00;
                    if (c459220a2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C459520d c459520d = (C459520d) c459220a2.A02;
                    C2I1 c2i1 = (C2I1) c459520d.A0A.get(c50372Jt.A01.A07);
                    C49892Hq c49892Hq = (C49892Hq) c459520d.A09.get(c2i1.A04);
                    if (c49892Hq != null) {
                        if (c49892Hq.A01[c2i1.A00] != null && abstractC65272xU != 0) {
                            ComponentHost componentHost = (ComponentHost) ((InterfaceC75423d1) abstractC65272xU);
                            C0AF c0af = componentHost.A0M;
                            int iA03 = c0af.A03(c50372Jt);
                            int iA02 = c0af.A01 ? c0af.A02(iA03) : c0af.A02[iA03];
                            if (obj instanceof Drawable) {
                                C2K8.A01(componentHost.A0L, componentHost.A03, iA02);
                            } else if (obj instanceof View) {
                                C2K8.A01(componentHost.A0N, componentHost.A05, iA02);
                                componentHost.A0G = true;
                                ComponentHost.A0P(componentHost, c50372Jt, iA02);
                            }
                            C2K8.A01(c0af, componentHost.A04, iA02);
                            ComponentHost.A0M(componentHost);
                            ArrayList arrayList = componentHost.A0C;
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                componentHost.A0C = arrayList;
                            }
                            arrayList.add(c50372Jt);
                            c50372Jt.A00 = null;
                            c459520d.A08.put(c50372Jt, abstractC65272xU);
                        }
                    }
                }
            }
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
            if (numA01 != null) {
                C18P.A1H(numA01);
            }
        }
    }

    public void A0I(AbstractC56240Ryp abstractC56240Ryp, C50372Jt c50372Jt, AbstractC89014Dc abstractC89014Dc, AbstractC89014Dc abstractC89014Dc2, Object obj, Object obj2, Object obj3) {
        abstractC89014Dc.A0C(abstractC56240Ryp, c50372Jt.A03, this.A07, this.A01, abstractC89014Dc2, obj, obj2, obj3, c50372Jt.A02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:414:0x01ac A[Catch: Exception -> 0x04ad, all -> 0x04c5, TryCatch #0 {Exception -> 0x04ad, blocks: (B:365:0x00c1, B:367:0x00c5, B:369:0x00cf, B:371:0x00d3, B:428:0x01ef, B:430:0x01f3, B:433:0x0203, B:435:0x0217, B:437:0x0222, B:439:0x022c, B:441:0x023b, B:442:0x0246, B:443:0x024b, B:447:0x0258, B:448:0x025b, B:452:0x026d, B:454:0x0273, B:455:0x027b, B:456:0x0287, B:461:0x0293, B:462:0x02a0, B:464:0x02a6, B:466:0x02b8, B:468:0x02c9, B:469:0x02cf, B:564:0x04ac, B:471:0x02ef, B:472:0x02f7, B:475:0x02fd, B:477:0x0303, B:478:0x0308, B:480:0x030e, B:482:0x0328, B:484:0x032e, B:486:0x0332, B:488:0x0336, B:563:0x04a8, B:509:0x0386, B:492:0x0349, B:494:0x034f, B:496:0x0353, B:498:0x0361, B:499:0x0363, B:504:0x036c, B:506:0x0374, B:510:0x038c, B:511:0x0392, B:507:0x0378, B:508:0x0383, B:513:0x039a, B:514:0x039d, B:516:0x03ab, B:518:0x03b1, B:521:0x03c8, B:522:0x03cb, B:524:0x03d2, B:525:0x03da, B:527:0x03de, B:529:0x03ea, B:530:0x03f8, B:532:0x03fd, B:533:0x0400, B:536:0x0408, B:519:0x03c3, B:560:0x0497, B:561:0x049c, B:396:0x0169, B:398:0x016d, B:400:0x0171, B:404:0x017b, B:406:0x0185, B:408:0x018c, B:410:0x01a2, B:411:0x01a5, B:427:0x01ed, B:412:0x01a8, B:414:0x01ac, B:416:0x01b0, B:417:0x01b7, B:418:0x01c0, B:420:0x01c6, B:422:0x01d6, B:425:0x01e5, B:426:0x01eb, B:562:0x04a1), top: B:597:0x00c1, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0378 A[Catch: Exception -> 0x04ad, all -> 0x04c5, TryCatch #0 {Exception -> 0x04ad, blocks: (B:365:0x00c1, B:367:0x00c5, B:369:0x00cf, B:371:0x00d3, B:428:0x01ef, B:430:0x01f3, B:433:0x0203, B:435:0x0217, B:437:0x0222, B:439:0x022c, B:441:0x023b, B:442:0x0246, B:443:0x024b, B:447:0x0258, B:448:0x025b, B:452:0x026d, B:454:0x0273, B:455:0x027b, B:456:0x0287, B:461:0x0293, B:462:0x02a0, B:464:0x02a6, B:466:0x02b8, B:468:0x02c9, B:469:0x02cf, B:564:0x04ac, B:471:0x02ef, B:472:0x02f7, B:475:0x02fd, B:477:0x0303, B:478:0x0308, B:480:0x030e, B:482:0x0328, B:484:0x032e, B:486:0x0332, B:488:0x0336, B:563:0x04a8, B:509:0x0386, B:492:0x0349, B:494:0x034f, B:496:0x0353, B:498:0x0361, B:499:0x0363, B:504:0x036c, B:506:0x0374, B:510:0x038c, B:511:0x0392, B:507:0x0378, B:508:0x0383, B:513:0x039a, B:514:0x039d, B:516:0x03ab, B:518:0x03b1, B:521:0x03c8, B:522:0x03cb, B:524:0x03d2, B:525:0x03da, B:527:0x03de, B:529:0x03ea, B:530:0x03f8, B:532:0x03fd, B:533:0x0400, B:536:0x0408, B:519:0x03c3, B:560:0x0497, B:561:0x049c, B:396:0x0169, B:398:0x016d, B:400:0x0171, B:404:0x017b, B:406:0x0185, B:408:0x018c, B:410:0x01a2, B:411:0x01a5, B:427:0x01ed, B:412:0x01a8, B:414:0x01ac, B:416:0x01b0, B:417:0x01b7, B:418:0x01c0, B:420:0x01c6, B:422:0x01d6, B:425:0x01e5, B:426:0x01eb, B:562:0x04a1), top: B:597:0x00c1, outer: #1 }] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v17, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r25v0, types: [X.1sw] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v22, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v19, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0J(AbstractC56240Ryp abstractC56240Ryp, C2IB c2ib) {
        ?? A0q;
        List list;
        RenderTreeNode renderTreeNode;
        ?? A0q2;
        C24750yX.A0G(abstractC56240Ryp, 1);
        if (c2ib == null) {
            throw AnonymousClass001.A0P("Trying to mount a null RenderTreeNode");
        }
        Integer numA01 = C1H9.A01("RenderCore.RenderTreeMounted");
        if (numA01 != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            AnonymousClass001.A1E("rootHostHashCode", mapA0w, this.A06.hashCode());
            AnonymousClass001.A1E("numMountableOutputs", mapA0w, c2ib.A05.length);
            C1H9.A04("RenderCore.RenderTreeMounted", String.valueOf(c2ib.A00), mapA0w, numA01.intValue());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1HA c1ha = C1HA.A02;
        ?? A0q3 = 0;
        if (c1ha.compareTo(C1H9.A00()) >= 0) {
            Set set = C1H9.A00;
            if (!set.isEmpty()) {
                for (Object obj : set) {
                    String[] strArr = ((AnonymousClass493) obj).A00;
                    if (AbstractC061004r.A0I("RenderCore.RenderTreeMount.Start", strArr) || AbstractC061004r.A0I("*", strArr)) {
                        A0q3 = C18O.A0q(A0q3);
                        A0q3.add(obj);
                    }
                }
                if (A0q3 == 0) {
                    A0q3 = C17700kr.A00;
                }
                if (!A0q3.isEmpty()) {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    C18N.A1N("rootHostHashCode", linkedHashMapA10, this.A06.hashCode());
                    C18N.A1N("numMountableOutputs", linkedHashMapA10, c2ib.A05.length);
                    C81993rC c81993rC = new C81993rC(c1ha, "RenderCore.RenderTreeMount.Start", String.valueOf(c2ib.A00), linkedHashMapA10, jCurrentTimeMillis);
                    Iterator it = A0q3.iterator();
                    while (it.hasNext()) {
                        C18O.A1J(c81993rC, it);
                    }
                }
            }
        }
        try {
            try {
                if (this.A04) {
                    throw AnonymousClass001.A0P("Trying to mount while already mounting!");
                }
                this.A04 = true;
                C2IB c2ib2 = this.A02;
                if (!C24750yX.areEqual(c2ib2, c2ib) || this.A03) {
                    C2IB c2ib3 = this.A02;
                    if (c2ib3 == null || this.A03) {
                        list = c2ib.A04;
                        if (list != null) {
                            C20Z c20z = this.A01;
                            if (c20z == null) {
                                c20z = new C20Z(this, this.A08);
                            }
                            List list2 = c20z.A07;
                            list2.clear();
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                C460020i c460020i = ((C36655Hb4) ((J0P) ((Pair) it2.next()).first)).A01;
                                if (c460020i != null) {
                                    C459220a c459220a = new C459220a(c20z, c460020i, c460020i.A0A());
                                    c20z.A02 = c20z.A02;
                                    list2.add(c459220a);
                                }
                            }
                            this.A01 = c20z;
                        }
                        this.A02 = c2ib;
                    } else {
                        List list3 = c2ib3.A04;
                        List list4 = c2ib.A04;
                        if (list3 != list4) {
                            if (list3 != null && list4 != null && list3.size() == list4.size()) {
                                int size = list3.size();
                                for (int i = 0; i < size; i++) {
                                    if (C24750yX.areEqual(((Pair) list3.get(i)).first, ((Pair) list4.get(i)).first)) {
                                    }
                                }
                            }
                            A01();
                            list = c2ib.A04;
                            if (list != null) {
                            }
                        }
                        this.A02 = c2ib;
                    }
                } else if (abstractC56240Ryp.A01 == 0) {
                    if (numA01 != null) {
                        A0q2 = 0;
                        C1H9.A02(numA01.intValue(), C05A.A0E());
                    } else {
                        A0q2 = 0;
                    }
                    this.A04 = false;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (c1ha.compareTo(C1H9.A00()) >= 0) {
                        Set set2 = C1H9.A00;
                        if (set2.isEmpty()) {
                            return;
                        }
                        for (Object obj2 : set2) {
                            String[] strArr2 = ((AnonymousClass493) obj2).A00;
                            if (AbstractC061004r.A0I("RenderCore.RenderTreeMount.End", strArr2) || AbstractC061004r.A0I("*", strArr2)) {
                                A0q2 = C18O.A0q(A0q2);
                                A0q2.add(obj2);
                            }
                        }
                        if (A0q2 == 0) {
                            A0q2 = C17700kr.A00;
                        }
                        if (A0q2.isEmpty()) {
                            return;
                        }
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        C18N.A1N("rootHostHashCode", linkedHashMapA102, this.A06.hashCode());
                        C18N.A1N("numMountableOutputs", linkedHashMapA102, c2ib.A05.length);
                        C81993rC c81993rC2 = new C81993rC(c1ha, "RenderCore.RenderTreeMount.End", String.valueOf(c2ib.A00), linkedHashMapA102, jCurrentTimeMillis2);
                        Iterator it3 = A0q2.iterator();
                        while (it3.hasNext()) {
                            C18O.A1J(c81993rC2, it3);
                        }
                        return;
                    }
                    return;
                }
                if (this.A02 == null) {
                    throw AnonymousClass001.A0O();
                }
                C42161t3 c42161t3 = this.A09;
                c42161t3.A06();
                Object[] objArr = abstractC56240Ryp.A03;
                long[] jArr = abstractC56240Ryp.A02;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if (((((-1) ^ j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - (((i2 - length) ^ (-1)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j & 255) < 128) {
                                    C49482Fz c49482Fz = (C49482Fz) objArr[(i2 << 3) + i4];
                                    long j2 = c49482Fz.A01;
                                    Object objA03 = c42161t3.A03(j2);
                                    if (objA03 == null) {
                                        C2JQ c2jq = C2JP.A00;
                                        objA03 = new C2JQ(6);
                                        c42161t3.A07(j2, objA03);
                                    }
                                    ((C2JQ) objA03).A0C(c49482Fz);
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            } else if (i2 == length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                InterfaceC88734Bq interfaceC88734Bq = this.A08;
                boolean zBc3 = interfaceC88734Bq.Bc3();
                AbstractC65272xU abstractC65272xU = this.A06;
                String strA0Q = abstractC65272xU.A0Q();
                if (zBc3) {
                    interfaceC88734Bq.ABK(AbstractC10760Rg.A0Z("MountState.mount", (strA0Q == null || AbstractC18130li.A0Q(strA0Q)) ? "" : AbstractC10760Rg.A0O(strA0Q, '[', ']')));
                    interfaceC88734Bq.ABK("RenderCoreExtension.beforeMount");
                }
                C20Z c20z2 = this.A01;
                List<Pair> list5 = c2ib.A04;
                if (c20z2 != null && list5 != null) {
                    Rect rect = new Rect();
                    abstractC65272xU.getLocalVisibleRect(rect);
                    int i5 = 0;
                    for (Pair pair : list5) {
                        Object obj3 = pair.second;
                        C460020i c460020i2 = ((C36655Hb4) ((J0P) pair.first)).A01;
                        if (c460020i2 != null) {
                            Object obj4 = c20z2.A07.get(i5);
                            C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>");
                            C459220a c459220a2 = (C459220a) obj4;
                            C4BG c4bg = c459220a2.A01;
                            if (c4bg != c460020i2) {
                                String str = String.format("state for %s was not found at expected index %d. Found %s at index instead.", Arrays.copyOf(new Object[]{pair.first, Integer.valueOf(i5), c4bg}, 3));
                                C24750yX.A0C(str);
                                throw AnonymousClass001.A0P(str);
                            }
                            c460020i2.A0B(rect, c459220a2, obj3);
                            i5++;
                        }
                    }
                }
                if (zBc3) {
                    interfaceC88734Bq.ART();
                    interfaceC88734Bq.ABK("MountState.prepareMount");
                }
                C2IB c2ib4 = this.A02;
                if (c2ib4 != null && c2ib2 != null) {
                    boolean zBc32 = interfaceC88734Bq.Bc3();
                    if (zBc32) {
                        interfaceC88734Bq.ABK("unmountOrMoveOldItems");
                    }
                    RenderTreeNode[] renderTreeNodeArr = c2ib2.A05;
                    int length2 = renderTreeNodeArr.length;
                    for (int i6 = 1; i6 < length2; i6++) {
                        AbstractC89014Dc abstractC89014Dc = renderTreeNodeArr[i6].A07;
                        int iA02 = c2ib4.A02(abstractC89014Dc.A0M());
                        AnonymousClass033 anonymousClass033 = this.A05;
                        C50372Jt c50372Jt = (C50372Jt) anonymousClass033.A06(abstractC89014Dc.A0M());
                        if (c50372Jt != null) {
                            if (this.A00 != null) {
                                C20Z c20z3 = this.A01;
                                if (c20z3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                C459220a c459220a3 = c20z3.A00;
                                if (c459220a3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (((C459520d) c459220a3.A02).A0A.containsKey(c50372Jt.A01.A07)) {
                                }
                            } else {
                                if (iA02 >= 0) {
                                    RenderTreeNode renderTreeNode2 = c2ib4.A05[iA02];
                                    if (renderTreeNode2 != null && (renderTreeNode = renderTreeNode2.A06) != null) {
                                        C50372Jt c50372Jt2 = (C50372Jt) anonymousClass033.A06(renderTreeNode.A07.A0M());
                                        Object obj5 = c50372Jt2 != null ? c50372Jt2.A04 : null;
                                        AbstractC65272xU abstractC65272xU2 = c50372Jt.A00;
                                        if (abstractC65272xU2 != null && abstractC65272xU2 == obj5) {
                                            int i7 = c50372Jt.A01.A02;
                                            int i8 = renderTreeNode2.A02;
                                            if (i7 != i8) {
                                                abstractC65272xU2.A0Y(c50372Jt, i7, i8);
                                            }
                                        }
                                    }
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                A0H(c50372Jt.A01.A07.A0M());
                            }
                        }
                    }
                    if (zBc32) {
                        interfaceC88734Bq.ART();
                    }
                }
                AnonymousClass033 anonymousClass0332 = this.A05;
                C50372Jt c50372Jt3 = (C50372Jt) anonymousClass0332.A06(0L);
                C2IB c2ib5 = this.A02;
                if (c2ib5 == null) {
                    throw AnonymousClass001.A0O();
                }
                RenderTreeNode renderTreeNode3 = c2ib5.A05[0];
                if (c50372Jt3 == null) {
                    C50372Jt c50372JtA0B = A0B(renderTreeNode3, abstractC65272xU);
                    A03(c50372JtA0B.A03, renderTreeNode3, renderTreeNode3.A07, abstractC65272xU);
                    anonymousClass0332.A0D(0L, c50372JtA0B);
                    A0L(c50372JtA0B);
                } else {
                    A05(c50372Jt3, renderTreeNode3);
                }
                if (zBc3) {
                    interfaceC88734Bq.ART();
                }
                A0M(c2ib);
                this.A03 = false;
                if (zBc3) {
                    interfaceC88734Bq.ART();
                    interfaceC88734Bq.ABK("RenderCoreExtension.afterMount");
                }
                C20Z c20z4 = this.A01;
                if (c20z4 != null) {
                    c20z4.A03();
                    List list6 = c20z4.A07;
                    int size2 = list6.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        C459220a c459220a4 = (C459220a) list6.get(i9);
                        c459220a4.A01.A0C(c459220a4);
                    }
                    c20z4.A02();
                }
                if (zBc3) {
                    interfaceC88734Bq.ART();
                }
                this.A04 = false;
                if (this.A01 != null && zBc3) {
                    interfaceC88734Bq.ABK("MountState.onRenderTreeUpdated");
                    interfaceC88734Bq.ART();
                }
                if (numA01 != null) {
                    C18P.A1H(numA01);
                }
                this.A04 = false;
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (c1ha.compareTo(C1H9.A00()) >= 0) {
                    Set set3 = C1H9.A00;
                    if (set3.isEmpty()) {
                        return;
                    }
                    ?? A0q4 = 0;
                    for (Object obj6 : set3) {
                        String[] strArr3 = ((AnonymousClass493) obj6).A00;
                        if (AbstractC061004r.A0I("RenderCore.RenderTreeMount.End", strArr3) || AbstractC061004r.A0I("*", strArr3)) {
                            A0q4 = C18O.A0q(A0q4);
                            A0q4.add(obj6);
                        }
                    }
                    if (A0q4 == 0) {
                        A0q4 = C17700kr.A00;
                    }
                    if (A0q4.isEmpty()) {
                        return;
                    }
                    LinkedHashMap linkedHashMapA103 = C18N.A10();
                    C18N.A1N("rootHostHashCode", linkedHashMapA103, abstractC65272xU.hashCode());
                    C18N.A1N("numMountableOutputs", linkedHashMapA103, c2ib.A05.length);
                    C81993rC c81993rC3 = new C81993rC(c1ha, "RenderCore.RenderTreeMount.End", String.valueOf(c2ib.A00), linkedHashMapA103, jCurrentTimeMillis3);
                    Iterator it4 = A0q4.iterator();
                    while (it4.hasNext()) {
                        C18O.A1J(c81993rC3, it4);
                    }
                }
            } catch (Exception e) {
                C28901Gt.A01(C1HA.A03, "MountState:Exception", AbstractC10760Rg.A1C("Exception while mounting: ", e), e);
                if (!(e instanceof RuntimeException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } catch (Throwable th) {
            if (numA01 != null) {
                A0q = 0;
                C1H9.A02(numA01.intValue(), C05A.A0E());
            } else {
                A0q = 0;
            }
            this.A04 = false;
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            if (c1ha.compareTo(C1H9.A00()) < 0) {
                throw th;
            }
            Set set4 = C1H9.A00;
            if (set4.isEmpty()) {
                throw th;
            }
            for (Object obj7 : set4) {
                String[] strArr4 = ((AnonymousClass493) obj7).A00;
                if (AbstractC061004r.A0I("RenderCore.RenderTreeMount.End", strArr4) || AbstractC061004r.A0I("*", strArr4)) {
                    A0q = C18O.A0q(A0q);
                    A0q.add(obj7);
                }
            }
            if (A0q == 0) {
                A0q = C17700kr.A00;
            }
            if (A0q.isEmpty()) {
                throw th;
            }
            LinkedHashMap linkedHashMapA104 = C18N.A10();
            C18N.A1N("rootHostHashCode", linkedHashMapA104, this.A06.hashCode());
            C18N.A1N("numMountableOutputs", linkedHashMapA104, c2ib.A05.length);
            C81993rC c81993rC4 = new C81993rC(c1ha, "RenderCore.RenderTreeMount.End", String.valueOf(c2ib.A00), linkedHashMapA104, jCurrentTimeMillis4);
            Iterator it5 = A0q.iterator();
            while (it5.hasNext()) {
                C18O.A1J(c81993rC4, it5);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0K(C20Z c20z, C50372Jt c50372Jt, RenderTreeNode renderTreeNode) {
        boolean z;
        if (renderTreeNode.A07.A0M() != 0) {
            Object obj = c50372Jt.A04;
            if (obj instanceof View) {
                z = ((View) obj).isLayoutRequested();
            }
            RenderTreeNode renderTreeNode2 = c50372Jt.A01;
            InterfaceC88734Bq interfaceC88734Bq = this.A08;
            A07(renderTreeNode2, interfaceC88734Bq, obj, z);
            if (c20z != null) {
                c20z.A05(renderTreeNode, interfaceC88734Bq, obj);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0L(C50372Jt c50372Jt) {
        RenderTreeNode renderTreeNode = c50372Jt.A01;
        AbstractC89014Dc abstractC89014Dc = renderTreeNode.A07;
        Object obj = c50372Jt.A04;
        Object obj2 = renderTreeNode.A08;
        abstractC89014Dc.A0D(c50372Jt.A03, this.A07, obj, obj2);
        C20Z c20z = this.A01;
        if (c20z != null) {
            InterfaceC88734Bq interfaceC88734Bq = this.A08;
            c20z.A03();
            List list = c20z.A07;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj3 = list.get(i);
                if (obj3 == null) {
                    C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>");
                    throw C0RU.createAndThrow();
                }
                C459220a c459220a = (C459220a) obj3;
                C4BG c4bg = c459220a.A01;
                if (c4bg instanceof InterfaceC875745u) {
                    boolean zBc3 = interfaceC88734Bq.Bc3();
                    if (zBc3) {
                        C18P.A1D(c4bg, interfaceC88734Bq, "Extension:onBindItem ");
                    }
                    ((InterfaceC875745u) c4bg).Brm(abstractC89014Dc, c459220a, obj);
                    if (zBc3) {
                        interfaceC88734Bq.ART();
                    }
                }
            }
            c20z.A02();
        }
        c50372Jt.A02 = true;
    }

    public void A0M(C2IB c2ib) throws Throwable {
        boolean z = AbstractC28661Fr.A02;
        int length = c2ib.A05.length;
        if (!z) {
            for (int i = 1; i < length; i++) {
                A06(c2ib, i);
            }
        } else {
            for (int i2 = length - 1; i2 > 0; i2--) {
                A06(c2ib, i2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public void A0N(RenderTreeNode renderTreeNode) {
        InterfaceC88734Bq interfaceC88734Bq;
        boolean zBc3;
        AnonymousClass033 anonymousClass033;
        AbstractC65272xU abstractC65272xU;
        Object objA00;
        C24750yX.A0G(renderTreeNode, 0);
        AbstractC89014Dc abstractC89014Dc = renderTreeNode.A07;
        long jA0M = abstractC89014Dc.A0M();
        if (jA0M == 0) {
            AbstractC65272xU abstractC65272xU2 = this.A06;
            C50372Jt c50372JtA0B = A0B(renderTreeNode, abstractC65272xU2);
            A03(c50372JtA0B.A03, renderTreeNode, abstractC89014Dc, abstractC65272xU2);
            this.A05.A0D(0L, c50372JtA0B);
            A0L(c50372JtA0B);
            return;
        }
        Set set = C1H9.A00;
        if (set.isEmpty()) {
            interfaceC88734Bq = this.A08;
            zBc3 = interfaceC88734Bq.Bc3();
            if (zBc3) {
                A09(abstractC89014Dc, interfaceC88734Bq, "MountItem: ");
            }
            RenderTreeNode renderTreeNode2 = renderTreeNode.A06;
            if (renderTreeNode2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC89014Dc abstractC89014Dc2 = renderTreeNode2.A07;
            if (zBc3) {
                A09(abstractC89014Dc2, interfaceC88734Bq, "MountItem:mount-parent ");
            }
            long jA0M2 = abstractC89014Dc2.A0M();
            anonymousClass033 = this.A05;
            if (anonymousClass033.A06(jA0M2) == null) {
                A0N(renderTreeNode2);
            }
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
            Object objA06 = anonymousClass033.A06(abstractC89014Dc2.A0M());
            if (objA06 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Object obj = ((C50372Jt) objA06).A04;
            A08(abstractC89014Dc, abstractC89014Dc2, obj);
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.rendercore.Host");
            abstractC65272xU = (AbstractC65272xU) obj;
            if (zBc3) {
                A09(abstractC89014Dc, interfaceC88734Bq, "MountItem:acquire-content ");
            }
            objA00 = A00(this.A07.A02, abstractC89014Dc.A0N(), renderTreeNode.A05);
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
            C20Z c20z = this.A01;
            if (c20z != null) {
                c20z.A03();
            }
            if (zBc3) {
                A09(abstractC89014Dc, interfaceC88734Bq, "MountItem:mount ");
            }
        } else {
            ?? A0t = 0;
            for (Object obj2 : set) {
                String[] strArr = ((AnonymousClass493) obj2).A00;
                if (AbstractC061004r.A0I("RenderCore.RenderUnit.Mounted", strArr) || AbstractC061004r.A0I("*", strArr)) {
                    if (A0t == 0) {
                        A0t = AnonymousClass001.A0t();
                    }
                    A0t.add(obj2);
                }
            }
            if (A0t == 0) {
                A0t = C17700kr.A00;
            }
            if (!A0t.isEmpty()) {
                ?? A0q = 0;
                for (Object obj3 : A0t) {
                    if (obj3 instanceof C81963r9) {
                        A0q = C18O.A0q(A0q);
                        A0q.add(obj3);
                    }
                }
                if (A0q == 0) {
                    A0q = C17700kr.A00;
                }
                C24750yX.A0K(A0q, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.rendercore.debug.TraceListener<kotlin.Any?>>");
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                linkedHashMapA10.put("renderUnitId", Long.valueOf(jA0M));
                linkedHashMapA10.put("name", abstractC89014Dc.A09());
                linkedHashMapA10.put("bounds", renderTreeNode.A03);
                linkedHashMapA10.put("rootHostHashCode", C18O.A0Y(this.A06));
                linkedHashMapA10.put("key", abstractC89014Dc.A08());
                ArrayList arrayListA1R = AnonymousClass177.A1R(A0q);
                Iterator it = A0q.iterator();
                while (it.hasNext()) {
                    C18P.A1N("RenderCore.RenderUnit.Mounted", arrayListA1R, it);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jNanoTime = System.nanoTime();
                InterfaceC88734Bq interfaceC88734Bq2 = this.A08;
                boolean zBc32 = interfaceC88734Bq2.Bc3();
                if (zBc32) {
                    A09(abstractC89014Dc, interfaceC88734Bq2, "MountItem: ");
                }
                RenderTreeNode renderTreeNode3 = renderTreeNode.A06;
                if (renderTreeNode3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                AbstractC89014Dc abstractC89014Dc3 = renderTreeNode3.A07;
                if (zBc32) {
                    A09(abstractC89014Dc3, interfaceC88734Bq2, "MountItem:mount-parent ");
                }
                long jA0M3 = abstractC89014Dc3.A0M();
                AnonymousClass033 anonymousClass0332 = this.A05;
                if (anonymousClass0332.A06(jA0M3) == null) {
                    A0N(renderTreeNode3);
                }
                if (zBc32) {
                    interfaceC88734Bq2.ART();
                }
                Object objA062 = anonymousClass0332.A06(abstractC89014Dc3.A0M());
                if (objA062 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Object obj4 = ((C50372Jt) objA062).A04;
                A08(abstractC89014Dc, abstractC89014Dc3, obj4);
                C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.rendercore.Host");
                AbstractC65272xU abstractC65272xU3 = (AbstractC65272xU) obj4;
                if (zBc32) {
                    A09(abstractC89014Dc, interfaceC88734Bq2, "MountItem:acquire-content ");
                }
                Object objA002 = A00(this.A07.A02, abstractC89014Dc.A0N(), renderTreeNode.A05);
                if (zBc32) {
                    interfaceC88734Bq2.ART();
                }
                C20Z c20z2 = this.A01;
                if (c20z2 != null) {
                    c20z2.A03();
                }
                if (zBc32) {
                    A09(abstractC89014Dc, interfaceC88734Bq2, "MountItem:mount ");
                }
                C50372Jt c50372JtA0B2 = A0B(renderTreeNode, objA002);
                A03(c50372JtA0B2.A03, renderTreeNode, abstractC89014Dc, objA002);
                anonymousClass0332.A0D(abstractC89014Dc.A0M(), c50372JtA0B2);
                abstractC65272xU3.A0X(c50372JtA0B2, renderTreeNode.A02);
                if (zBc32) {
                    interfaceC88734Bq2.ART();
                    A09(abstractC89014Dc, interfaceC88734Bq2, "MountItem:bind ");
                }
                A0L(c50372JtA0B2);
                if (zBc32) {
                    interfaceC88734Bq2.ART();
                    A09(abstractC89014Dc, interfaceC88734Bq2, "MountItem:applyBounds ");
                }
                Object obj5 = c50372JtA0B2.A04;
                A07(renderTreeNode, interfaceC88734Bq2, obj5, true);
                if (zBc32) {
                    interfaceC88734Bq2.ART();
                    A09(abstractC89014Dc, interfaceC88734Bq2, "MountItem:after ");
                }
                C20Z c20z3 = this.A01;
                if (c20z3 != null) {
                    c20z3.A05(renderTreeNode, interfaceC88734Bq2, obj5);
                }
                C20Z c20z4 = this.A01;
                if (c20z4 != null) {
                    c20z4.A02();
                }
                if (zBc32) {
                    interfaceC88734Bq2.ART();
                    interfaceC88734Bq2.ART();
                }
                long jNanoTime2 = System.nanoTime();
                C2IB c2ib = this.A02;
                if (c2ib == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C91774Qf c91774Qf = new C91774Qf("RenderCore.RenderUnit.Mounted", String.valueOf(c2ib.A00), linkedHashMapA10, jCurrentTimeMillis, jNanoTime2 - jNanoTime);
                int i = 0;
                for (Object obj6 : A0q) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    ((C81963r9) obj6).A03(c91774Qf, arrayListA1R.get(i));
                    i = i2;
                }
                Iterator it2 = A0t.iterator();
                while (it2.hasNext()) {
                    C18O.A1J(c91774Qf, it2);
                }
                return;
            }
            interfaceC88734Bq = this.A08;
            zBc3 = interfaceC88734Bq.Bc3();
            if (zBc3) {
                A09(abstractC89014Dc, interfaceC88734Bq, "MountItem: ");
            }
            RenderTreeNode renderTreeNode4 = renderTreeNode.A06;
            if (renderTreeNode4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC89014Dc abstractC89014Dc4 = renderTreeNode4.A07;
            if (zBc3) {
                A09(abstractC89014Dc4, interfaceC88734Bq, "MountItem:mount-parent ");
            }
            long jA0M4 = abstractC89014Dc4.A0M();
            anonymousClass033 = this.A05;
            if (anonymousClass033.A06(jA0M4) == null) {
                A0N(renderTreeNode4);
            }
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
            Object objA063 = anonymousClass033.A06(abstractC89014Dc4.A0M());
            if (objA063 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Object obj7 = ((C50372Jt) objA063).A04;
            A08(abstractC89014Dc, abstractC89014Dc4, obj7);
            C24750yX.A0K(obj7, "null cannot be cast to non-null type com.facebook.rendercore.Host");
            abstractC65272xU = (AbstractC65272xU) obj7;
            if (zBc3) {
                A09(abstractC89014Dc, interfaceC88734Bq, "MountItem:acquire-content ");
            }
            objA00 = A00(this.A07.A02, abstractC89014Dc.A0N(), renderTreeNode.A05);
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
            C20Z c20z5 = this.A01;
            if (c20z5 != null) {
                c20z5.A03();
            }
            if (zBc3) {
                A09(abstractC89014Dc, interfaceC88734Bq, "MountItem:mount ");
            }
        }
        C50372Jt c50372JtA0B3 = A0B(renderTreeNode, objA00);
        A03(c50372JtA0B3.A03, renderTreeNode, abstractC89014Dc, objA00);
        anonymousClass033.A0D(abstractC89014Dc.A0M(), c50372JtA0B3);
        abstractC65272xU.A0X(c50372JtA0B3, renderTreeNode.A02);
        if (zBc3) {
            interfaceC88734Bq.ART();
            A09(abstractC89014Dc, interfaceC88734Bq, "MountItem:bind ");
        }
        A0L(c50372JtA0B3);
        if (zBc3) {
            interfaceC88734Bq.ART();
            interfaceC88734Bq.ABK(AnonymousClass001.A0e(abstractC89014Dc.A09(), AnonymousClass001.A0n("MountItem:applyBounds ")));
        }
        Object obj8 = c50372JtA0B3.A04;
        A07(renderTreeNode, interfaceC88734Bq, obj8, true);
        if (zBc3) {
            interfaceC88734Bq.ART();
            A09(abstractC89014Dc, interfaceC88734Bq, "MountItem:after ");
        }
        C20Z c20z6 = this.A01;
        if (c20z6 != null) {
            c20z6.A05(renderTreeNode, interfaceC88734Bq, obj8);
        }
        C20Z c20z7 = this.A01;
        if (c20z7 != null) {
            c20z7.A02();
        }
        if (zBc3) {
            interfaceC88734Bq.ART();
            interfaceC88734Bq.ART();
        }
    }

    public final boolean A0O(RenderTreeNode renderTreeNode) {
        C24750yX.A0G(renderTreeNode, 0);
        C20Z c20z = this.A01;
        if (c20z != null && c20z.A02) {
            c20z.A03();
            List list = c20z.A07;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj = ((C459220a) list.get(i)).A01;
                if (obj instanceof InterfaceC875745u) {
                    InterfaceC875745u interfaceC875745u = (InterfaceC875745u) obj;
                    Object obj2 = list.get(i);
                    if (obj2 == null) {
                        C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>");
                        throw C0RU.createAndThrow();
                    }
                    interfaceC875745u.ABC(renderTreeNode, (C459220a) obj2);
                }
            }
            c20z.A02();
            Number number = (Number) c20z.A04.A06(renderTreeNode.A07.A0M());
            if (number == null || number.intValue() <= 0) {
                return false;
            }
        }
        return true;
    }

    public boolean A0P(AbstractC89014Dc abstractC89014Dc, AbstractC89014Dc abstractC89014Dc2, Object obj, Object obj2) {
        if (abstractC89014Dc != abstractC89014Dc2) {
            return true;
        }
        if (obj == obj2) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !((!(obj instanceof C4BZ) || !(obj2 instanceof C4BZ)) ? C2HV.A03(obj, obj2) : C2HV.A01((C4BZ) obj, (C4BZ) obj2));
    }
}
