package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.51p */
/* loaded from: classes4.dex */
public final class C51p {
    public final C186188pa A00 = (C186188pa) AbstractC272018e.A05(135);
    public final C186188pa A01 = (C186188pa) AbstractC272018e.A05(136);

    @NeverInline
    public C51q A00(Context context) {
        Activity activity = (Activity) AnonymousClass039.A00(context, Activity.class);
        if (activity != null) {
            return this.A00.A0C(activity);
        }
        throw AnonymousClass001.A0L("Context does not contain an Activity. Did you mean to call get(Fragment)?");
    }

    public InterfaceC165107nL A01(Fragment fragment) {
        Activity activity = (Activity) AnonymousClass039.A00(fragment.getContext(), Activity.class);
        if (activity != null) {
            return this.A00.A0C(activity);
        }
        C186188pa c186188pa = this.A01;
        Context contextRequireContext = fragment.requireContext();
        AbstractC272018e.A0F(c186188pa);
        try {
            return new C44887LAf(contextRequireContext, fragment);
        } finally {
            AbstractC272018e.A0D();
        }
    }
}
