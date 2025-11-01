package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R;

/* renamed from: X.Hzi */
/* loaded from: classes8.dex */
public class DialogC37892Hzi extends DialogC39082Ift implements InterfaceC44088Kqt {
    public RecyclerView A00;
    public AbstractMenuC37525HsK A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC37892Hzi(Context context, AbstractMenuC37525HsK abstractMenuC37525HsK) {
        super(context, 0);
        C24750yX.A0G(context, 1);
        A00(context, this, abstractMenuC37525HsK);
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, DialogC37892Hzi dialogC37892Hzi, AbstractMenuC37525HsK abstractMenuC37525HsK) {
        RecyclerView recyclerView;
        AbstractMenuC37525HsK abstractMenuC37525HsK2 = dialogC37892Hzi.A01;
        if (abstractMenuC37525HsK2 != null) {
            abstractMenuC37525HsK2.A0Q(null);
        }
        dialogC37892Hzi.A01 = abstractMenuC37525HsK;
        if (dialogC37892Hzi.A00 == null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 1, false);
            linearLayoutManager.A0j();
            RecyclerView recyclerView2 = new RecyclerView(context);
            dialogC37892Hzi.A00 = recyclerView2;
            ECG.A1A(recyclerView2, -1, -2);
            RecyclerView recyclerView3 = dialogC37892Hzi.A00;
            if (recyclerView3 != null) {
                recyclerView3.A1G(linearLayoutManager);
                RecyclerView recyclerView4 = dialogC37892Hzi.A00;
                if (recyclerView4 != null) {
                    TypedArray typedArrayObtainStyledAttributes = null;
                    try {
                        typedArrayObtainStyledAttributes = dialogC37892Hzi.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr._name_removed__res_0x7f04010d});
                        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
                        if (drawable == null) {
                            drawable = AbstractC22352AkD.A06(typedArrayObtainStyledAttributes.getColor(0, -1));
                        }
                        typedArrayObtainStyledAttributes.recycle();
                        recyclerView4.setBackgroundDrawable(drawable);
                        RecyclerView recyclerView5 = dialogC37892Hzi.A00;
                        if (recyclerView5 != null) {
                            dialogC37892Hzi.setContentView(recyclerView5);
                            recyclerView = dialogC37892Hzi.A00;
                            if (recyclerView == null) {
                                AbstractMenuC37525HsK abstractMenuC37525HsK3 = dialogC37892Hzi.A01;
                                if (abstractMenuC37525HsK3 != null) {
                                    recyclerView.A19(abstractMenuC37525HsK3);
                                    AbstractMenuC37525HsK abstractMenuC37525HsK4 = dialogC37892Hzi.A01;
                                    if (abstractMenuC37525HsK4 != null) {
                                        abstractMenuC37525HsK4.A0Q(dialogC37892Hzi);
                                        return;
                                    }
                                }
                                C24750yX.A0O("bottomSheetMenu");
                            }
                        }
                    } finally {
                    }
                }
            }
            C24750yX.A0O("recyclerView");
        } else {
            recyclerView = dialogC37892Hzi.A00;
            if (recyclerView == null) {
                C24750yX.A0O("recyclerView");
            }
        }
        throw C0RU.createAndThrow();
    }
}
