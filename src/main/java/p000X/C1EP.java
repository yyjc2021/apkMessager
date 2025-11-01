package p000X;

import android.content.Intent;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Objects;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1EP */
/* loaded from: classes2.dex */
public final class C1EP implements InterfaceC90234Iy {
    public final C4BJ A00;
    public final ViewerContext A01;
    public final String A02;
    public final ThreadLocal A03 = new ThreadLocal() { // from class: X.1EQ
        public C1EQ() {
        }

        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return new ArrayList();
        }
    };

    public C1EP(C4BJ c4bj, ViewerContext viewerContext) {
        this.A00 = c4bj;
        viewerContext = viewerContext == null ? ViewerContext.A01 : viewerContext;
        ViewerContext viewerContextAx1 = c4bj.Ax1();
        ViewerContext viewerContext2 = ViewerContext.A01;
        if (viewerContextAx1 != viewerContext2) {
            this.A02 = c4bj.Ax1().mUserId;
            if (viewerContext == viewerContext2) {
                viewerContext = c4bj.Ax1();
            }
        } else {
            this.A02 = viewerContext.mUserId;
        }
        this.A01 = viewerContext;
    }

    @Override // p000X.InterfaceC90234Iy
    public Intent Au3() {
        return new Intent();
    }

    @Override // p000X.InterfaceC90234Iy
    public ViewerContext Ax1() {
        return this.A00.Ax1();
    }

    @Override // p000X.InterfaceC90234Iy
    public ViewerContext B3g() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC90234Iy
    public ViewerContext B40() {
        ViewerContext viewerContext = this.A01;
        if (Objects.equal(viewerContext.mUserId, this.A02)) {
            return null;
        }
        return viewerContext;
    }

    @Override // p000X.InterfaceC90234Iy
    public ViewerContext BO7() {
        if (((Boolean) ViewerContext.A02.get()).booleanValue() && C18P.A0N(FbInjector.A00()).A4u) {
            ((C0NX) AbstractC272018e.A05(66216)).ACl("Code running within an Executor has erroneously injected a ViewerContext or derived data.", 817904728).report();
        }
        List list = (List) this.A03.get();
        if (!list.isEmpty()) {
            return (ViewerContext) list.get(AnonymousClass001.A05(list));
        }
        ViewerContext viewerContext = this.A01;
        String str = viewerContext.mUserId;
        String str2 = this.A02;
        if (!Objects.equal(str, str2)) {
            return viewerContext;
        }
        C4BJ c4bj = this.A00;
        ViewerContext viewerContextAx1 = c4bj.Ax1();
        if (Objects.equal(viewerContextAx1.mUserId, str2)) {
            return viewerContextAx1;
        }
        c4bj.BYw();
        return ViewerContext.A01;
    }

    @Override // p000X.InterfaceC90234Iy
    public ViewerContext BO8() {
        return BO7();
    }

    @Override // p000X.InterfaceC90234Iy
    public void Chh() {
        List list = (List) this.A03.get();
        if (list.isEmpty()) {
            throw AnonymousClass001.A14();
        }
        list.remove(AnonymousClass001.A05(list));
    }

    @Override // p000X.InterfaceC90234Iy
    public InterfaceC90984Mo Cjs(final ViewerContext viewerContext) {
        if (viewerContext == null) {
            return InterfaceC90984Mo.A01;
        }
        ViewerContext viewerContextAx1 = this.A00.Ax1();
        ((List) this.A03.get()).add(viewerContext);
        if (viewerContext != viewerContextAx1) {
            String str = viewerContext.mUserId;
            String str2 = viewerContextAx1.mUserId;
            if (str == null) {
                str = StrictModeDI.empty;
            }
            if (str2 == null) {
                str2 = StrictModeDI.empty;
            }
            AbstractC77903je.A01(str, 817893305, str2, "call to VCMForUserScope.pushViewerContext");
        }
        return new InterfaceC90984Mo() { // from class: X.3Nr
            @Override // p000X.InterfaceC90984Mo, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                C1EP c1ep = this.A00;
                if (!c1ep.BO7().mUserId.equals(viewerContext.mUserId)) {
                    throw AnonymousClass001.A0P("Attempting to close a PushedViewerContext while another was pushed");
                }
                c1ep.Chh();
            }
        };
    }

    @Override // p000X.InterfaceC90234Iy
    public void D2S(ViewerContext viewerContext) {
        throw AnonymousClass001.A0p();
    }
}
