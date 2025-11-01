package p000X;

import android.view.View;
import android.view.ViewStub;
import com.google.common.base.Preconditions;

/* renamed from: X.1wV */
/* loaded from: classes2.dex */
public final class C43961wV {
    public View A00;
    public ViewStub A01;
    public InterfaceC76003eL A02;
    public InterfaceC76263er A03;

    public static C43961wV A00(ViewStub viewStub) {
        if (viewStub == null) {
            Preconditions.checkNotNull(viewStub);
            throw C0RU.createAndThrow();
        }
        C43961wV c43961wV = new C43961wV();
        c43961wV.A01 = viewStub;
        return c43961wV;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View A01() {
        ViewStub viewStub;
        if (this.A00 == null && (viewStub = this.A01) != null) {
            if (viewStub.getResources() != null) {
                boolean z = viewStub.getLayoutResource() != 0;
                if (z) {
                    ViewStub viewStub2 = this.A01;
                    C02M.A07("getView: inflate(%s)", viewStub2.getResources().getResourceName(viewStub2.getLayoutResource()), 780004362);
                }
                try {
                    this.A00 = this.A01.inflate();
                    if (z) {
                        C02M.A00(-713338911);
                    }
                    InterfaceC76003eL interfaceC76003eL = this.A02;
                    if (interfaceC76003eL != null) {
                        interfaceC76003eL.C98(this.A00);
                    }
                    InterfaceC76263er interfaceC76263er = this.A03;
                    if (interfaceC76263er != null) {
                        interfaceC76263er.CUX();
                    }
                    this.A01 = null;
                    this.A02 = null;
                } catch (Throwable th) {
                    if (z) {
                        C02M.A00(1836384802);
                    }
                    throw th;
                }
            }
        }
        return this.A00;
    }

    public View A02() {
        View view = this.A00;
        if (view != null || (view = this.A01) != null) {
            return view;
        }
        Preconditions.checkNotNull(view);
        throw C0RU.createAndThrow();
    }

    public void A03() {
        if (A05()) {
            this.A00.setVisibility(8);
            InterfaceC76263er interfaceC76263er = this.A03;
            if (interfaceC76263er != null) {
                interfaceC76263er.C8L();
            }
        }
    }

    public void A04() {
        A01().setVisibility(0);
        InterfaceC76263er interfaceC76263er = this.A03;
        if (interfaceC76263er != null) {
            interfaceC76263er.CUX();
        }
    }

    public boolean A05() {
        return this.A00 != null;
    }

    public boolean A06() {
        return A05() && this.A00.getVisibility() == 0;
    }
}
