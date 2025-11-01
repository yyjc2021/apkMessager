package p000X;

import android.content.Context;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.threadview.notificationbanner.view.ThreadViewAggregatedNotificationView;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.6WZ */
/* loaded from: classes4.dex */
public final class C6WZ extends C4LP {
    public Context A00;
    public ViewGroup A01;
    public InterfaceC187048r6 A02;
    public C6WX A03;
    public C7SS A04;
    public ThreadViewAggregatedNotificationView A05;
    public SparseArray A06;
    public View A07;
    public InterfaceC76673fl A08;
    public final C0M4 A09;

    public C6WZ(C45U c45u) {
        super("ThreadViewAggregatedNotification");
        Context context = (Context) AbstractC272018e.A09(null, 66026);
        this.A00 = context;
        this.A09 = new C27801Bb(context, 131212);
        this.A08 = c45u.BBz();
        this.A06 = new SparseArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A00(C6WZ c6wz) {
        if (c6wz.A01 != null) {
            int i = c6wz.A04.A00;
            if (i != -1) {
                SparseArray sparseArray = c6wz.A06;
                View view = (View) sparseArray.get(i);
                View view2 = view;
                if (view == null) {
                    View viewInflate = ((LayoutInflater) c6wz.A09.get()).inflate(i, c6wz.A01, false);
                    sparseArray.put(i, viewInflate);
                    view2 = viewInflate;
                }
                C6WX c6wx = c6wz.A03;
                AnonymousClass066.A00(C6WT.A02(c6wx.A00).get(c6wz.A04.A03));
                c6wz.A07 = view2;
                InterfaceC187048r6 interfaceC187048r6 = c6wz.A02;
                if (interfaceC187048r6 != null && (view2 instanceof InterfaceC163757ky)) {
                    ((InterfaceC163757ky) view2).D5T(interfaceC187048r6);
                }
            } else {
                if (c6wz.A05 == null) {
                    ThreadViewAggregatedNotificationView threadViewAggregatedNotificationView = (ThreadViewAggregatedNotificationView) ((LayoutInflater) c6wz.A09.get()).inflate(C01932._name_removed__res_0x7f1e0537, c6wz.A01, false);
                    c6wz.A05 = threadViewAggregatedNotificationView;
                    threadViewAggregatedNotificationView.D5T(c6wz.A02);
                }
                ThreadViewAggregatedNotificationView threadViewAggregatedNotificationView2 = c6wz.A05;
                AnonymousClass066.A00(threadViewAggregatedNotificationView2);
                c6wz.A07 = threadViewAggregatedNotificationView2;
            }
            C2KC.A01(c6wz.A07, C0RG.A01);
            KeyEvent.Callback callback = c6wz.A07;
            AnonymousClass066.A05(callback instanceof InterfaceC163757ky);
            ((InterfaceC163757ky) callback).ABh(c6wz.A03, c6wz.A04);
        }
    }

    @Override // p000X.AnonymousClass482
    public View BNq(ViewGroup viewGroup) {
        boolean zA1T = AnonymousClass001.A1T(this.A01);
        this.A01 = viewGroup;
        if (zA1T) {
            C1BN.A0G(AbstractC272018e.A09(this.A08, 65552));
            A00(this);
        }
        AnonymousClass066.A00(this.A07);
        return this.A07;
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public boolean BWh() {
        return true;
    }
}
