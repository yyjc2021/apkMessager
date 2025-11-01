package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;

/* renamed from: X.HYz */
/* loaded from: classes8.dex */
public abstract class AbstractDialogC36569HYz extends C0RW implements InterfaceC44068KqZ {
    public AbstractC42013Jtn A00;
    public final C0N0 A01;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractDialogC36569HYz(Context context, int i) {
        int i2 = i;
        if (i == 0) {
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040306, typedValueA0g, true);
            i2 = typedValueA0g.resourceId;
        }
        super(context, i2);
        this.A01 = new C0N0() { // from class: X.HZc
            @Override // p000X.C0N0
            public final boolean DE6(KeyEvent keyEvent) {
                return this.A00.A05(keyEvent);
            }
        };
        AbstractC42013Jtn abstractC42013JtnA01 = A01(this);
        if (i == 0) {
            TypedValue typedValueA0g2 = AbstractC36435HSq.A0g();
            context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040306, typedValueA0g2, true);
            i = typedValueA0g2.resourceId;
        }
        ((HZ0) abstractC42013JtnA01).A03 = i;
        abstractC42013JtnA01.A0L();
    }

    public static AbstractC42013Jtn A01(AbstractDialogC36569HYz abstractDialogC36569HYz) {
        AbstractC42013Jtn abstractC42013Jtn = abstractDialogC36569HYz.A00;
        if (abstractC42013Jtn != null) {
            return abstractC42013Jtn;
        }
        boolean z = AbstractC42013Jtn.A04;
        boolean z2 = HZ0.A0o;
        HZ0 hz0 = new HZ0(abstractDialogC36569HYz.getContext(), abstractDialogC36569HYz.getWindow(), abstractDialogC36569HYz, abstractDialogC36569HYz);
        abstractDialogC36569HYz.A00 = hz0;
        return hz0;
    }

    public boolean A05(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // p000X.C0RW, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        A04();
        HZ0 hz0 = (HZ0) A01(this);
        AbstractC36440HSv.A0H(hz0).addView(view, layoutParams);
        HZa.A00(hz0);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        A01(this).A0M();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        C0N0 c0n0 = this.A01;
        if (c0n0 != null) {
            return c0n0.DE6(keyEvent);
        }
        return false;
    }

    @Override // android.app.Dialog
    public View findViewById(int i) {
        HZ0 hz0 = (HZ0) A01(this);
        HZ0.A08(hz0);
        return hz0.A0A.findViewById(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        A01(this).A0J();
    }

    @Override // p000X.C0RW, android.app.Dialog
    public void onCreate(Bundle bundle) {
        HZ0 hz0 = (HZ0) A01(this);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(hz0.A0j);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(hz0);
        } else {
            layoutInflaterFrom.getFactory2();
        }
        super.onCreate(bundle);
        A01(this).A0L();
    }

    @Override // p000X.C0RW, android.app.Dialog
    public void onStop() {
        super.onStop();
        A01(this).A0Q();
    }

    @Override // p000X.C0RW, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        A04();
        HZ0 hz0 = (HZ0) A01(this);
        ViewGroup viewGroupA0H = AbstractC36440HSv.A0H(hz0);
        viewGroupA0H.removeAllViews();
        viewGroupA0H.addView(view, layoutParams);
        HZa.A00(hz0);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        A01(this).A0S(getContext().getString(i));
    }

    @Override // p000X.C0RW, android.app.Dialog
    public void setContentView(View view) {
        A04();
        HZ0 hz0 = (HZ0) A01(this);
        ViewGroup viewGroupA0H = AbstractC36440HSv.A0H(hz0);
        viewGroupA0H.removeAllViews();
        viewGroupA0H.addView(view);
        HZa.A00(hz0);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        A01(this).A0S(charSequence);
    }

    @Override // p000X.C0RW, android.app.Dialog
    public void setContentView(int i) {
        A04();
        A01(this).A0R(i);
    }
}
