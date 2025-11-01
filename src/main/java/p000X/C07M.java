package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;

/* renamed from: X.07M */
/* loaded from: classes.dex */
public final class C07M implements LayoutInflater.Factory2 {
    public final C0X0 A00;

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public C07M(C0X0 c0x0) {
        this.A00 = c0x0;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0085 A[PHI: r1 r5
      0x0085: PHI (r1v8 int) = (r1v3 int), (r1v9 int) binds: [B:82:0x007b, B:84:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r5v6 androidx.fragment.app.Fragment) = (r5v1 androidx.fragment.app.Fragment), (r5v8 androidx.fragment.app.Fragment) binds: [B:82:0x007b, B:84:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00cf  */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        int id;
        C069408q c069408qA0f;
        View view2;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.A00);
        }
        Fragment fragmentA0X = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0WE.A00);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !AbstractC11970Wn.A01(context.getClassLoader(), attributeValue)) {
            return null;
        }
        if (view != null) {
            id = view.getId();
            if (id == -1 && resourceId == -1) {
                if (string == null) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0k(attributeSet.getPositionDescription(), ": Must specify unique android:id, android:tag, or have a parent with an id for ", attributeValue));
                }
            }
            fragmentA0X = this.A00.A0a(string);
            if (fragmentA0X == null) {
                if (id != -1) {
                    fragmentA0X = this.A00.A0X(id);
                }
            }
            if (fragmentA0X != null) {
                C0X0 c0x0 = this.A00;
                fragmentA0X = c0x0.A0c().A02(context.getClassLoader(), attributeValue);
                fragmentA0X.mFromLayout = true;
                int i = id;
                if (resourceId != 0) {
                    i = resourceId;
                }
                fragmentA0X.mFragmentId = i;
                fragmentA0X.mContainerId = id;
                fragmentA0X.mTag = string;
                fragmentA0X.mInLayout = true;
                fragmentA0X.mFragmentManager = c0x0;
                AbstractC11930Wj abstractC11930Wj = c0x0.A05;
                fragmentA0X.mHost = abstractC11930Wj;
                fragmentA0X.onInflate(abstractC11930Wj.A01, attributeSet, fragmentA0X.mSavedFragmentState);
                c069408qA0f = c0x0.A0e(fragmentA0X);
            } else if (!fragmentA0X.mInLayout) {
                fragmentA0X.mInLayout = true;
                C0X0 c0x02 = this.A00;
                fragmentA0X.mFragmentManager = c0x02;
                AbstractC11930Wj abstractC11930Wj2 = c0x02.A05;
                fragmentA0X.mHost = abstractC11930Wj2;
                fragmentA0X.onInflate(abstractC11930Wj2.A01, attributeSet, fragmentA0X.mSavedFragmentState);
                c069408qA0f = c0x02.A0f(fragmentA0X);
            } else {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A18(attributeSet.getPositionDescription(), ": Duplicate id 0x", Integer.toHexString(resourceId), ", tag ", string, ", or parent id 0x", Integer.toHexString(id), " with another fragment for ", attributeValue));
            }
            ViewGroup viewGroup = (ViewGroup) view;
            C09V.A01(viewGroup, fragmentA0X);
            fragmentA0X.mContainer = viewGroup;
            c069408qA0f.A07();
            c069408qA0f.A06();
            view2 = fragmentA0X.mView;
            if (view2 == null) {
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (fragmentA0X.mView.getTag() == null) {
                    fragmentA0X.mView.setTag(string);
                }
                fragmentA0X.mView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC269717g(c069408qA0f, this, 0));
                return fragmentA0X.mView;
            }
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0k("Fragment ", attributeValue, " did not create a view."));
        }
        id = 0;
        if (resourceId == -1 || (fragmentA0X = this.A00.A0X(resourceId)) == null) {
            if (string != null) {
                fragmentA0X = this.A00.A0a(string);
                if (fragmentA0X == null) {
                }
            }
        }
        if (fragmentA0X != null) {
        }
        ViewGroup viewGroup2 = (ViewGroup) view;
        C09V.A01(viewGroup2, fragmentA0X);
        fragmentA0X.mContainer = viewGroup2;
        c069408qA0f.A07();
        c069408qA0f.A06();
        view2 = fragmentA0X.mView;
        if (view2 == null) {
        }
    }
}
