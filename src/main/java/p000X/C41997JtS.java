package p000X;

import android.view.View;
import android.view.ViewStub;
import com.google.common.base.Preconditions;

/* renamed from: X.JtS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41997JtS {
    public int A00;
    public View A01;
    public C41997JtS A02;
    public C40976Ja6 A03;
    public View A04;
    public InterfaceC44346Kv9 A05;
    public Integer A06;

    public C41997JtS(C41997JtS c41997JtS, Integer num, int i) {
        this.A02 = c41997JtS;
        this.A00 = i;
        this.A06 = num;
    }

    public synchronized View A00() {
        View view;
        View viewA00;
        Integer num;
        View viewA002;
        if (this.A04 == null) {
            C41997JtS c41997JtS = this.A02;
            if (c41997JtS != null) {
                viewA00 = c41997JtS.A00();
            } else {
                C40976Ja6 c40976Ja6 = this.A03;
                if (c40976Ja6 != null) {
                    viewA00 = c40976Ja6.A00();
                } else {
                    viewA00 = this.A01;
                    Preconditions.checkNotNull(viewA00);
                }
            }
            View viewFindViewById = viewA00.findViewById(this.A00);
            if (viewFindViewById == null && (num = this.A06) != null) {
                if (c41997JtS != null) {
                    viewA002 = c41997JtS.A00();
                } else {
                    C40976Ja6 c40976Ja62 = this.A03;
                    if (c40976Ja62 != null) {
                        viewA002 = c40976Ja62.A00();
                    } else {
                        viewA002 = this.A01;
                        Preconditions.checkNotNull(viewA002);
                    }
                }
                viewFindViewById = viewA002.findViewById(num.intValue());
            }
            if (viewFindViewById instanceof ViewStub) {
                viewFindViewById = ((ViewStub) viewFindViewById).inflate();
            }
            Preconditions.checkNotNull(viewFindViewById);
            this.A04 = viewFindViewById;
            InterfaceC44346Kv9 interfaceC44346Kv9 = this.A05;
            if (interfaceC44346Kv9 != null) {
                interfaceC44346Kv9.C98(viewFindViewById);
            }
        }
        view = this.A04;
        Preconditions.checkNotNull(view);
        return view;
    }

    public synchronized void A01() {
        View view = this.A04;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public synchronized void A02(InterfaceC44346Kv9 interfaceC44346Kv9) {
        this.A05 = interfaceC44346Kv9;
    }

    public synchronized boolean A03() {
        return AnonymousClass001.A1S(this.A04);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A04() {
        boolean z;
        View view = this.A04;
        if (view != null) {
            z = view.getVisibility() == 0;
        }
        return z;
    }

    public C41997JtS(View view, int i) {
        this.A01 = view;
        this.A00 = i;
    }

    public C41997JtS(C40976Ja6 c40976Ja6, Integer num, int i) {
        this.A03 = c40976Ja6;
        this.A00 = i;
        this.A06 = num;
    }

    public C41997JtS(C41997JtS c41997JtS, int i) {
        this.A02 = c41997JtS;
        this.A00 = i;
    }

    public C41997JtS(View view, Integer num, int i) {
        this.A01 = view;
        this.A00 = i;
        this.A06 = num;
    }
}
