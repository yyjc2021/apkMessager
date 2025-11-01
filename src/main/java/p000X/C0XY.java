package p000X;

import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

/* renamed from: X.0XY */
/* loaded from: classes.dex */
public abstract class C0XY extends Fragment {
    public static final String __redex_internal_original_name = "ListFragment";
    public View A00;
    public View A01;
    public View A02;
    public ListAdapter A03;
    public ListView A04;
    public TextView A05;
    public boolean A06;
    public final Handler A07 = new Handler();
    public final Runnable A09 = new Runnable() { // from class: X.0XW
        public static final String __redex_internal_original_name = "ListFragment$1";

        @Override // java.lang.Runnable
        public void run() {
            ListView listView = this.A00.A04;
            listView.focusableViewAvailable(listView);
        }
    };
    public final AdapterView.OnItemClickListener A08 = new AdapterView.OnItemClickListener() { // from class: X.0XX
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            this.A00.A06(view, i);
        }
    };

    public static void A01(C0XY c0xy) {
        int i;
        View view;
        int i2;
        if (c0xy.A04 == null) {
            View view2 = c0xy.getView();
            if (view2 == null) {
                throw AnonymousClass001.A0P("Content view not yet created");
            }
            if (view2 instanceof ListView) {
                c0xy.A04 = (ListView) view2;
            } else {
                TextView textView = (TextView) view2.findViewById(16711681);
                c0xy.A05 = textView;
                if (textView == null) {
                    c0xy.A00 = view2.findViewById(R.id.empty);
                } else {
                    textView.setVisibility(8);
                }
                c0xy.A02 = view2.findViewById(16711682);
                c0xy.A01 = view2.findViewById(16711683);
                View viewFindViewById = view2.findViewById(R.id.list);
                if (!(viewFindViewById instanceof ListView)) {
                    if (viewFindViewById != null) {
                        throw AnonymousClass001.A0T("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                    }
                    throw AnonymousClass001.A0T("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                }
                ListView listView = (ListView) viewFindViewById;
                c0xy.A04 = listView;
                View view3 = c0xy.A00;
                if (view3 != null) {
                    listView.setEmptyView(view3);
                }
            }
            c0xy.A06 = true;
            c0xy.A04.setOnItemClickListener(c0xy.A08);
            ListAdapter listAdapter = c0xy.A03;
            if (listAdapter == null) {
                if (c0xy.A02 != null) {
                    i = 0;
                    A01(c0xy);
                    view = c0xy.A02;
                    if (view == null) {
                        throw AnonymousClass001.A0P("Can't be used with a custom content view");
                    }
                    if (c0xy.A06) {
                        c0xy.A06 = false;
                        i2 = 8;
                        view.clearAnimation();
                        c0xy.A01.clearAnimation();
                    }
                }
                c0xy.A07.post(c0xy.A09);
            }
            c0xy.A03 = null;
            c0xy.A03 = listAdapter;
            ListView listView2 = c0xy.A04;
            if (listView2 != null) {
                listView2.setAdapter(listAdapter);
                if (!c0xy.A06) {
                    boolean z = c0xy.requireView().getWindowToken() != null;
                    A01(c0xy);
                    view = c0xy.A02;
                    if (view == null) {
                        throw AnonymousClass001.A0P("Can't be used with a custom content view");
                    }
                    if (!c0xy.A06) {
                        c0xy.A06 = true;
                        i = 8;
                        i2 = 0;
                        if (z) {
                            view.startAnimation(AnimationUtils.loadAnimation(c0xy.getContext(), R.anim.fade_out));
                            c0xy.A01.startAnimation(AnimationUtils.loadAnimation(c0xy.getContext(), R.anim.fade_in));
                        } else {
                            view.clearAnimation();
                            c0xy.A01.clearAnimation();
                        }
                    }
                }
            }
            c0xy.A07.post(c0xy.A09);
            c0xy.A02.setVisibility(i);
            c0xy.A01.setVisibility(i2);
            c0xy.A07.post(c0xy.A09);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(389730494);
        this.A07.removeCallbacks(this.A09);
        this.A04 = null;
        this.A06 = false;
        this.A01 = null;
        this.A02 = null;
        this.A00 = null;
        this.A05 = null;
        super.onDestroyView();
        C0DX.A08(749372918, iA02);
    }

    public void A06(View view, int i) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        A01(this);
    }
}
