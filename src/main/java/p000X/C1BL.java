package p000X;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1BL */
/* loaded from: classes2.dex */
public final class C1BL implements InterfaceC90234Iy {
    public ViewerContext A00;
    public ViewerContext A01;
    public final C0M4 A02;
    public final ThreadLocal A03;
    public final boolean A04;

    public C1BL(Context context, C0M4 c0m4) {
        C24750yX.A0G(context, 2);
        this.A02 = c0m4;
        this.A04 = context instanceof Application;
        this.A03 = new ThreadLocal() { // from class: X.1BM
            @Override // java.lang.ThreadLocal
            public /* bridge */ /* synthetic */ Object initialValue() {
                return new ArrayList();
            }
        };
    }

    private final ViewerContext A00() {
        List list = (List) this.A03.get();
        if (list != null && (!list.isEmpty())) {
            return (ViewerContext) list.get(list.size() - 1);
        }
        ViewerContext viewerContext = this.A00;
        if (viewerContext == null) {
            return null;
        }
        return viewerContext;
    }

    private final void A01() {
        if (C24750yX.areEqual(ViewerContext.A02.get(), true) && C16320gt.A01(C18N.A0D()).A4u) {
            C18P.A0X().ACl("Code running within an Executor has erroneously injected a ViewerContext or derived data.", 817904728).report();
        }
    }

    @Override // p000X.InterfaceC90234Iy
    public Intent Au3() {
        Intent intent = new Intent();
        ViewerContext viewerContext = this.A00;
        if (viewerContext != null) {
            intent.putExtra("com.facebook.orca.auth.OVERRIDDEN_VIEWER_CONTEXT", viewerContext);
        }
        return intent;
    }

    @Override // p000X.InterfaceC90234Iy
    public ViewerContext Ax1() {
        return ((InterfaceC89084Dk) this.A02.get()).Ax1();
    }

    @Override // p000X.InterfaceC90234Iy
    public ViewerContext B3g() {
        ViewerContext viewerContext = this.A01;
        if (viewerContext != null) {
            return viewerContext;
        }
        ViewerContext viewerContextA00 = A00();
        if (viewerContextA00 == null) {
            viewerContextA00 = ((InterfaceC89084Dk) this.A02.get()).Ax1();
            if (C24750yX.areEqual(viewerContextA00, ViewerContext.A01)) {
                return null;
            }
        }
        return viewerContextA00;
    }

    @Override // p000X.InterfaceC90234Iy
    public ViewerContext B40() {
        return this.A00;
    }

    @Override // p000X.InterfaceC90234Iy
    public ViewerContext BO7() {
        A01();
        ViewerContext viewerContextA00 = A00();
        if (viewerContextA00 == null) {
            viewerContextA00 = ((InterfaceC89084Dk) this.A02.get()).Ax1();
            if (C24750yX.areEqual(viewerContextA00, ViewerContext.A01)) {
                viewerContextA00 = null;
            }
        }
        if (B3g() == null) {
            this.A01 = viewerContextA00;
        }
        return viewerContextA00;
    }

    @Override // p000X.InterfaceC90234Iy
    public ViewerContext BO8() {
        A01();
        ViewerContext viewerContextA00 = A00();
        if (viewerContextA00 == null || viewerContextA00.equals(Ax1())) {
            return null;
        }
        return viewerContextA00;
    }

    @Override // p000X.InterfaceC90234Iy
    public void Chh() {
        List list = (List) this.A03.get();
        if (list == null || list.isEmpty()) {
            throw AnonymousClass001.A14();
        }
        list.remove(list.size() - 1);
    }

    @Override // p000X.InterfaceC90234Iy
    public InterfaceC90984Mo Cjs(ViewerContext viewerContext) {
        if (viewerContext == null) {
            return InterfaceC90984Mo.A01;
        }
        ViewerContext viewerContextAx1 = Ax1();
        List list = (List) this.A03.get();
        if (list != null) {
            list.add(viewerContext);
        }
        if (!viewerContext.equals(viewerContextAx1)) {
            String str = viewerContext.mUserId;
            String str2 = viewerContextAx1.mUserId;
            if (str2 == null) {
                str2 = StrictModeDI.empty;
            }
            AbstractC77903je.A01(str, 817893305, str2, "call to VCMImpl.pushViewerContext");
        }
        return new InterfaceC90984Mo() { // from class: X.1NH
            public final /* synthetic */ ViewerContext A01;

            public C1NH(ViewerContext viewerContext2) {
                viewerContext = viewerContext2;
            }

            @Override // p000X.InterfaceC90984Mo, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                String str3;
                C1BL c1bl = this.A00;
                ViewerContext viewerContextBO7 = c1bl.BO7();
                if (viewerContextBO7 != null && (str3 = viewerContextBO7.mUserId) != null && !str3.equals(viewerContext.mUserId)) {
                    throw AnonymousClass001.A0P("Attempting to close a PushedViewerContext while another was pushed");
                }
                c1bl.Chh();
            }
        };
    }

    @Override // p000X.InterfaceC90234Iy
    public void D2S(ViewerContext viewerContext) {
        Preconditions.checkState(!this.A04, "Cannot override viewer context on the application context", C18N.A1Z());
        ViewerContext viewerContextAx1 = Ax1();
        if (!viewerContext.equals(viewerContextAx1)) {
            String str = viewerContext.mUserId;
            String str2 = viewerContextAx1.mUserId;
            if (str2 == null) {
                str2 = StrictModeDI.empty;
            }
            AbstractC77903je.A01(str, 817893305, str2, "call to VCMImpl.setOverriddenViewerContext");
        }
        this.A00 = viewerContext;
    }
}
