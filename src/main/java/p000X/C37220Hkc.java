package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.Hkc */
/* loaded from: classes8.dex */
public final class C37220Hkc extends LayoutInflater {
    public final Context A00;
    public final LayoutInflater A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C37220Hkc(Context context, LayoutInflater layoutInflater) {
        super(context);
        C24750yX.A0G(layoutInflater, 1);
        this.A00 = context;
        this.A02 = true;
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(context);
        C24750yX.A0C(layoutInflaterCloneInContext);
        this.A01 = layoutInflaterCloneInContext;
    }

    @Override // android.view.LayoutInflater
    public LayoutInflater cloneInContext(Context context) {
        C24750yX.A0G(context, 0);
        return new C37220Hkc(context, this.A01);
    }

    @Override // android.view.LayoutInflater
    public Context getContext() {
        return this.A00;
    }

    @Override // android.view.LayoutInflater
    public LayoutInflater.Filter getFilter() {
        LayoutInflater.Filter filter = this.A01.getFilter();
        C24750yX.A0C(filter);
        return filter;
    }

    @Override // android.view.LayoutInflater
    public View inflate(int i, ViewGroup viewGroup, boolean z) throws Resources.NotFoundException {
        int next;
        LayoutInflater layoutInflater = this.A01;
        SparseIntArray sparseIntArray = AbstractC41558Jja.A00;
        C24750yX.A0G(layoutInflater, 2);
        List list = (List) ((SparseArray) AbstractC41558Jja.A02.A00.getValue()).get(i);
        View view = list != null ? (View) AbstractC11850Vz.A04(list) : null;
        if (view != null && AbstractC41558Jja.A00.get(i) == 1) {
            AbstractC165637oT.A12(layoutInflater.getContext());
            Context context = layoutInflater.getContext();
            C24750yX.A0C(context);
            C273418w.A0E(AbstractC41558Jja.A01).execute(new KV4(AbstractC93734aB.A1C(context), i));
        }
        if (this.A02) {
            this.A00.getResources().getResourceEntryName(i);
        }
        if (view == null) {
            return AbstractC22353AkE.A0F(layoutInflater, viewGroup, i, z);
        }
        if (viewGroup == null) {
            return view;
        }
        try {
            C02M.A05("usePreInflatedView", -2062026604);
            try {
                Object tag = view.getTag();
                AttributeSet attributeSetAsAttributeSet = tag instanceof AttributeSet ? (AttributeSet) tag : null;
                if (attributeSetAsAttributeSet == null) {
                    XmlResourceParser layout = this.A00.getResources().getLayout(i);
                    C24750yX.A0C(layout);
                    do {
                        next = layout.next();
                        if (next == 2) {
                            attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                        }
                    } while (next != 1);
                    throw new InflateException(AbstractC10760Rg.A0Z(layout.getPositionDescription(), ": No start tag found!"));
                }
                ViewGroup.LayoutParams layoutParamsGenerateLayoutParams = viewGroup.generateLayoutParams(attributeSetAsAttributeSet);
                if (!z) {
                    view.setLayoutParams(layoutParamsGenerateLayoutParams);
                } else if (layoutParamsGenerateLayoutParams != null) {
                    viewGroup.addView(view, layoutParamsGenerateLayoutParams);
                } else {
                    viewGroup.addView(view);
                }
                C02M.A00(2065013491);
                return view;
            } catch (Throwable th) {
                C02M.A00(-2123271042);
                throw th;
            }
        } catch (XmlPullParserException e) {
            C18960nH.A0H("OptimizedLayoutInflater", AbstractC10760Rg.A0k("Failed to get view attributes for pre-inflated view ", this.A00.getResources().getResourceEntryName(i), ". Inflating normally"), e);
            return AbstractC22353AkE.A0F(layoutInflater, viewGroup, i, z);
        }
    }

    @Override // android.view.LayoutInflater
    public void setFactory(LayoutInflater.Factory factory) {
        this.A01.setFactory(factory);
    }

    @Override // android.view.LayoutInflater
    public void setFactory2(LayoutInflater.Factory2 factory2) {
        this.A01.setFactory2(factory2);
    }

    @Override // android.view.LayoutInflater
    public void setFilter(LayoutInflater.Filter filter) {
        this.A01.setFilter(filter);
    }

    @Override // android.view.LayoutInflater
    public View inflate(int i, ViewGroup viewGroup) {
        View viewInflate = super.inflate(i, viewGroup);
        C24750yX.A0C(viewInflate);
        return viewInflate;
    }

    @Override // android.view.LayoutInflater
    public View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean z) {
        View viewInflate = this.A01.inflate(xmlPullParser, viewGroup, z);
        C24750yX.A0C(viewInflate);
        return viewInflate;
    }

    @Override // android.view.LayoutInflater
    public View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup) {
        View viewInflate = this.A01.inflate(xmlPullParser, viewGroup);
        C24750yX.A0C(viewInflate);
        return viewInflate;
    }
}
