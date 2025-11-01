package p000X;

import android.view.View;
import android.view.ViewStub;
import com.google.common.base.Preconditions;

/* renamed from: X.Ja6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40976Ja6 {
    public ViewStub A00;
    public InterfaceC44346Kv9 A01;
    public View A02;

    public C40976Ja6(ViewStub viewStub) {
        Preconditions.checkNotNull(viewStub);
        this.A00 = viewStub;
    }

    public synchronized View A00() {
        View viewInflate;
        viewInflate = this.A02;
        if (viewInflate == null) {
            ViewStub viewStub = this.A00;
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
                InterfaceC44346Kv9 interfaceC44346Kv9 = this.A01;
                if (interfaceC44346Kv9 != null) {
                    interfaceC44346Kv9.C98(viewInflate);
                }
                this.A02 = viewInflate;
            }
            this.A01 = null;
            this.A00 = null;
        }
        return viewInflate;
    }

    public synchronized void A01() {
        View view = this.A02;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public synchronized boolean A02() {
        return AnonymousClass001.A1S(this.A02);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A03() {
        boolean z;
        View view = this.A02;
        if (view != null) {
            z = view.getVisibility() == 0;
        }
        return z;
    }
}
