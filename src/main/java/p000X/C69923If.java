package p000X;

import android.content.Context;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.rendercore.RenderTreeNode;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* renamed from: X.3If, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C69923If {
    public final int A00;
    public final C56375S3u A01;
    public final C41681s6 A02;
    public final InterfaceC873444p A03;
    public final Runnable A04 = new Runnable() { // from class: X.3WI
        public static final String __redex_internal_original_name = "ContentPreAllocator$runnable$1";

        @Override // java.lang.Runnable
        public final void run() {
            String simpleName;
            String strA0Z;
            int iA06;
            C69923If c69923If = this.A00;
            Integer numA01 = C1H9.A01("Litho.ComponentTree.MountContent.Preallocated");
            if (numA01 != null) {
                C1H9.A04("Litho.ComponentTree.MountContent.Preallocated", String.valueOf(c69923If.A00), AnonymousClass001.A0w(), numA01.intValue());
            }
            boolean z = c69923If.A07;
            String strA0Z2 = AbstractC10760Rg.A0Z("preAllocateMountContentForTree", z ? "(avoidRedundantPreAllocations)" : "");
            try {
                if (ComponentsSystrace.A00.Bc3()) {
                    ComponentsSystrace.A01(strA0Z2);
                }
                List<RenderTreeNode> list = (List) c69923If.A05.invoke();
                if (!list.isEmpty()) {
                    C56375S3u c56375S3u = AbstractC57734SuI.A00;
                    C56375S3u c56375S3u2 = new C56375S3u(6);
                    for (RenderTreeNode renderTreeNode : list) {
                        C1GB c1gb = AbstractC63612uM.A00(renderTreeNode).A03;
                        try {
                            if (!(c1gb instanceof AbstractC63432tz) || !((AbstractC63432tz) c1gb).ADZ()) {
                                AbstractC89014Dc abstractC89014Dc = renderTreeNode.A07;
                                if (!(abstractC89014Dc instanceof C2HY) || !((C2HY) abstractC89014Dc).A00.A01.A01.ADZ()) {
                                }
                            }
                            if (z) {
                                C56375S3u c56375S3u3 = c69923If.A01;
                                synchronized (c56375S3u3) {
                                    try {
                                        iA06 = c56375S3u3.A06(simpleName, 0);
                                    } finally {
                                    }
                                }
                                int iA062 = c56375S3u2.A06(simpleName, 0);
                                c56375S3u2.A08(simpleName, iA062 + 1);
                                if (iA062 < iA06) {
                                    continue;
                                }
                            }
                            if (ComponentsSystrace.A00.Bc3()) {
                                ComponentsSystrace.A01(strA0Z);
                            }
                            Function3 function3 = c69923If.A06;
                            C41681s6 c41681s6 = c69923If.A02;
                            Context contextA00 = C41681s6.A00(c41681s6);
                            C4E5 c4e5A0N = renderTreeNode.A07.A0N();
                            InterfaceC88454Ae interfaceC88454Ae = AbstractC49922Ht.A00;
                            C45111yW c45111yW = c41681s6.A07;
                            Object objAjN = c45111yW == null ? interfaceC88454Ae.AjN() : c45111yW.A00(interfaceC88454Ae);
                            C24750yX.A0C(objAjN);
                            if (AnonymousClass001.A1U(((C74343ax) function3).invoke(contextA00, c4e5A0N, objAjN)) && z) {
                                C56375S3u c56375S3u4 = c69923If.A01;
                                synchronized (c56375S3u4) {
                                    c56375S3u4.A08(simpleName, c56375S3u4.A06(simpleName, 0) + 1);
                                }
                            }
                            C18P.A0u();
                        } catch (Throwable th) {
                            C18P.A0u();
                            throw th;
                        }
                        simpleName = c1gb.getSimpleName();
                        C24750yX.A0C(simpleName);
                        strA0Z = AbstractC10760Rg.A0Z("preallocateMount: ", simpleName);
                    }
                }
                C18P.A0u();
                if (numA01 != null) {
                    C18P.A1H(numA01);
                }
            } catch (Throwable th2) {
                C18P.A0u();
                throw th2;
            }
        }
    };
    public final Function0 A05;
    public final Function3 A06;
    public final boolean A07;

    @NeverInline
    public C69923If(C41681s6 c41681s6, InterfaceC873444p interfaceC873444p, Function0 function0, Function3 function3, int i, boolean z) {
        this.A00 = i;
        this.A02 = c41681s6;
        this.A03 = interfaceC873444p;
        this.A07 = z;
        this.A05 = function0;
        this.A06 = function3;
        C56375S3u c56375S3u = AbstractC57734SuI.A00;
        this.A01 = new C56375S3u(6);
    }
}
