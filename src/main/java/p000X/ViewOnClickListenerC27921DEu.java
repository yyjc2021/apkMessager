package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DEu */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27921DEu implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1180$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public ViewOnClickListenerC27921DEu(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f1180$t = i2;
        this.A03 = obj2;
        this.A00 = i;
        this.A02 = obj;
        this.A01 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        if (this.f1180$t != 0) {
            iA05 = C0DX.A05(1468879107);
            C23180AyY c23180AyY = (C23180AyY) this.A03;
            int i2 = this.A00;
            if (i2 == c23180AyY.A00) {
                C23180AyY.A00((View) this.A02, new C22500Ame(i2, 7, this.A01, c23180AyY));
            } else {
                RecyclerView recyclerView = c23180AyY.A01;
                if (recyclerView != null) {
                    recyclerView.A0z(i2);
                }
            }
            i = 688387755;
        } else {
            iA05 = C0DX.A05(1546725918);
            C95K c95k = (C95K) this.A02;
            if (c95k != null) {
                int i3 = this.A00;
                QuickReplyItem quickReplyItem = (QuickReplyItem) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A03;
                if (threadKey == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0B(-192747417, iA05);
                    throw illegalStateExceptionA0O;
                }
                c95k.A00(quickReplyItem, threadKey, i3);
            }
            i = 2097472442;
        }
        C0DX.A0B(i, iA05);
    }
}
