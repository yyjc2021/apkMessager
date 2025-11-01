package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.widget.listview.BetterListView;
import java.util.List;

/* loaded from: classes7.dex */
public final class HDV implements Runnable {
    public static final String __redex_internal_original_name = "BaseViewportMonitor$onListViewChanged$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C35872H5k A01;
    public final /* synthetic */ InterfaceC182428iC A02;

    public HDV(FbUserSession fbUserSession, C35872H5k c35872H5k, InterfaceC182428iC interfaceC182428iC) {
        this.A01 = c35872H5k;
        this.A00 = fbUserSession;
        this.A02 = interfaceC182428iC;
    }

    @Override // java.lang.Runnable
    public void run() {
        C35872H5k c35872H5k = this.A01;
        if (c35872H5k.A0D) {
            InterfaceC182428iC interfaceC182428iC = this.A02;
            C35874H5m c35874H5m = (C35874H5m) interfaceC182428iC;
            BetterListView betterListView = c35874H5m.A00;
            if (betterListView == null || betterListView.getAdapter() == null) {
                return;
            }
            int firstVisiblePosition = c35874H5m.A00.getFirstVisiblePosition();
            c35872H5k.A00 = firstVisiblePosition;
            if (firstVisiblePosition != -1) {
                c35872H5k.A01 = c35874H5m.A00.getLastVisiblePosition();
                C0SJ c0sj = c35872H5k.A03;
                C0SJ c0sj2 = c35872H5k.A02;
                c0sj.A09(c0sj2);
                C0SJ c0sj3 = c35872H5k.A04;
                c0sj3.clear();
                for (int i = c35872H5k.A00; i <= c35872H5k.A01 && i < interfaceC182428iC.getCount(); i++) {
                    Object itemAtPosition = c35874H5m.A00.getItemAtPosition(i);
                    if (itemAtPosition != null) {
                        if (c0sj2.put(itemAtPosition, itemAtPosition) == null) {
                            TM8 tm8 = c35872H5k.A06;
                            if (tm8 != null) {
                                tm8.A00(c35872H5k.A0B, interfaceC182428iC, itemAtPosition, "onAdapterDataChanged");
                            }
                            C24750yX.A0C(c35874H5m.A00.getChildAt(i - c35872H5k.A00));
                            List list = c35872H5k.A0C;
                            int size = list.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                list.get(i2);
                                list.get(i2);
                            }
                        }
                        if (c0sj3.put(itemAtPosition, itemAtPosition) == null) {
                            List list2 = c35872H5k.A0C;
                            int size2 = list2.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                list2.get(i3);
                            }
                        }
                        c0sj.remove(itemAtPosition);
                    }
                    c35872H5k.A05.remove(Integer.valueOf(i));
                }
                int size3 = c0sj.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    if (c0sj2.remove(c0sj.A04(i4)) != null) {
                        List list3 = c35872H5k.A0C;
                        int size4 = list3.size();
                        for (int i5 = 0; i5 < size4; i5++) {
                            list3.get(i5);
                        }
                    }
                }
                c0sj.clear();
            }
        }
    }
}
