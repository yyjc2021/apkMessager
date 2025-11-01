package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.Hkd */
/* loaded from: classes8.dex */
public final class C37221Hkd extends LayoutInflater {
    public static final String[] A00 = {"android.widget.", "android.webkit.", "android.app."};

    public C37221Hkd(Context context) {
        super(context);
    }

    @Override // android.view.LayoutInflater
    public LayoutInflater cloneInContext(Context context) {
        C24750yX.A0G(context, 0);
        return new C37221Hkd(context);
    }

    @Override // android.view.LayoutInflater
    public View inflate(int i, ViewGroup viewGroup, boolean z) throws XmlPullParserException, Resources.NotFoundException, IOException {
        AttributeSet attributeSetAsAttributeSet;
        XmlResourceParser layout;
        int next;
        try {
            layout = getContext().getResources().getLayout(i);
        } catch (XmlPullParserException e) {
            C18960nH.A0R("AsyncLayoutInflater", e, "Failed to cache xml params!");
            attributeSetAsAttributeSet = null;
        }
        do {
            next = layout.next();
            if (next == 2) {
                attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                View viewInflate = super.inflate(i, viewGroup, z);
                viewInflate.setTag(attributeSetAsAttributeSet);
                return viewInflate;
            }
        } while (next != 1);
        throw new InflateException(AbstractC10760Rg.A0Z(layout.getPositionDescription(), ": No start tag found!"));
    }

    @Override // android.view.LayoutInflater
    public View onCreateView(String str, AttributeSet attributeSet) throws InflateException, ClassNotFoundException {
        View viewCreateView;
        C24750yX.A0I(str, attributeSet);
        String[] strArr = A00;
        for (int i = 0; i < 3; i++) {
            try {
                viewCreateView = createView(str, strArr[i], attributeSet);
            } catch (ClassNotFoundException unused) {
            }
            if (viewCreateView != null) {
                return viewCreateView;
            }
        }
        return super.onCreateView(str, attributeSet);
    }
}
